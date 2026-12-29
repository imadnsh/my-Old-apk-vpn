package org.apache.commons.net.ftp;

import com.adjust.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.ftp.parser.DefaultFTPFileEntryParserFactory;
import org.apache.commons.net.ftp.parser.FTPFileEntryParserFactory;
import org.apache.commons.net.ftp.parser.MLSxEntryParser;
import org.apache.commons.net.p028io.CRLFLineReader;
import org.apache.commons.net.p028io.CopyStreamAdapter;
import org.apache.commons.net.p028io.CopyStreamEvent;
import org.apache.commons.net.p028io.CopyStreamListener;
import org.apache.commons.net.p028io.FromNetASCIIInputStream;
import org.apache.commons.net.p028io.SocketInputStream;
import org.apache.commons.net.p028io.SocketOutputStream;
import org.apache.commons.net.p028io.ToNetASCIIOutputStream;
import org.apache.commons.net.p028io.Util;
import org.apache.commons.net.util.NetConstants;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class FTPClient extends FTP implements Configurable {
    public static final int ACTIVE_LOCAL_DATA_CONNECTION_MODE = 0;
    public static final int ACTIVE_REMOTE_DATA_CONNECTION_MODE = 1;
    public static final String FTP_SYSTEM_TYPE = "org.apache.commons.net.ftp.systemType";
    public static final String FTP_SYSTEM_TYPE_DEFAULT = "org.apache.commons.net.ftp.systemType.default";
    private static final Pattern PARMS_PAT = Pattern.compile("(\\d{1,3},\\d{1,3},\\d{1,3},\\d{1,3}),(\\d{1,3}),(\\d{1,3})");
    public static final int PASSIVE_LOCAL_DATA_CONNECTION_MODE = 2;
    public static final int PASSIVE_REMOTE_DATA_CONNECTION_MODE = 3;
    public static final String SYSTEM_TYPE_PROPERTIES = "/systemType.properties";
    private InetAddress activeExternalHost;
    private int activeMaxPort;
    private int activeMinPort;
    private int bufferSize;
    private FTPClientConfig configuration;
    private long controlKeepAliveTimeoutMillis;
    private CopyStreamListener copyStreamListener;
    private int[] cslDebug;
    private int dataConnectionMode;
    private int dataTimeoutMillis;
    private FTPFileEntryParser entryParser;
    private String entryParserKey;
    private HashMap<String, Set<String>> featuresMap;
    private int fileFormat;
    private int fileStructure;
    private int fileTransferMode;
    private int fileType;
    private boolean listHiddenFiles;
    private FTPFileEntryParserFactory parserFactory;
    private String passiveHost;
    private InetAddress passiveLocalHost;
    private int passivePort;
    private final Random random;
    private int receiveDataSocketBufferSize;
    private boolean remoteVerificationEnabled;
    private InetAddress reportActiveExternalHost;
    private long restartOffset;
    private int sendDataSocketBufferSize;
    private String systemName;
    private boolean useEPSVwithIPv4;
    private int controlKeepAliveReplyTimeoutMillis = 1000;
    private HostnameResolver passiveNatWorkaroundStrategy = new NatServerResolverImpl(this);
    private boolean autodetectEncoding = false;

    public static class CSL implements CopyStreamListener {
        private int acksAcked;
        private final int currentSoTimeoutMillis;
        private final long idleMillis;
        private int ioErrors;
        private int notAcked;
        private final FTPClient parent;
        private long timeMillis = System.currentTimeMillis();

        public CSL(FTPClient fTPClient, long j, int i) throws SocketException {
            this.idleMillis = j;
            this.parent = fTPClient;
            this.currentSoTimeoutMillis = fTPClient.getSoTimeout();
            fTPClient.setSoTimeout(i);
        }

        @Override // org.apache.commons.net.p028io.CopyStreamListener
        public void bytesTransferred(CopyStreamEvent copyStreamEvent) {
            bytesTransferred(copyStreamEvent.getTotalBytesTransferred(), copyStreamEvent.getBytesTransferred(), copyStreamEvent.getStreamSize());
        }

        public int[] cleanUp() throws IOException {
            int i = this.notAcked;
            while (this.notAcked > 0) {
                try {
                    this.parent.getReply();
                    this.notAcked--;
                } catch (SocketTimeoutException unused) {
                } catch (Throwable th) {
                    this.parent.setSoTimeout(this.currentSoTimeoutMillis);
                    throw th;
                }
            }
            this.parent.setSoTimeout(this.currentSoTimeoutMillis);
            return new int[]{this.acksAcked, i, this.notAcked, this.ioErrors};
        }

        @Override // org.apache.commons.net.p028io.CopyStreamListener
        public void bytesTransferred(long j, int i, long j2) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.timeMillis > this.idleMillis) {
                try {
                    this.parent.__noop();
                    this.acksAcked++;
                } catch (SocketTimeoutException unused) {
                    this.notAcked++;
                } catch (IOException unused2) {
                    this.ioErrors++;
                }
                this.timeMillis = currentTimeMillis;
            }
        }
    }

    public interface HostnameResolver {
        String resolve(String str) throws UnknownHostException;
    }

    public static class NatServerResolverImpl implements HostnameResolver {
        private final FTPClient client;

        public NatServerResolverImpl(FTPClient fTPClient) {
            this.client = fTPClient;
        }

        @Override // org.apache.commons.net.ftp.FTPClient.HostnameResolver
        public String resolve(String str) throws UnknownHostException {
            if (!InetAddress.getByName(str).isSiteLocalAddress()) {
                return str;
            }
            InetAddress remoteAddress = this.client.getRemoteAddress();
            return !remoteAddress.isSiteLocalAddress() ? remoteAddress.getHostAddress() : str;
        }
    }

    public static class PropertiesSingleton {
        static final Properties PROPERTIES;

        static {
            Properties properties;
            InputStream resourceAsStream = FTPClient.class.getResourceAsStream(FTPClient.SYSTEM_TYPE_PROPERTIES);
            if (resourceAsStream != null) {
                properties = new Properties();
                try {
                    properties.load(resourceAsStream);
                } catch (IOException unused) {
                } catch (Throwable th) {
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
                try {
                    resourceAsStream.close();
                } catch (IOException unused3) {
                }
            } else {
                properties = null;
            }
            PROPERTIES = properties;
        }

        private PropertiesSingleton() {
        }
    }

    public FTPClient() {
        initDefaults();
        this.dataTimeoutMillis = -1;
        this.remoteVerificationEnabled = true;
        this.parserFactory = new DefaultFTPFileEntryParserFactory();
        this.configuration = null;
        this.listHiddenFiles = false;
        this.useEPSVwithIPv4 = false;
        this.random = new Random();
        this.passiveLocalHost = null;
    }

    private int getActivePort() {
        int i;
        int i2 = this.activeMinPort;
        if (i2 <= 0 || (i = this.activeMaxPort) < i2) {
            return 0;
        }
        return i == i2 ? i : this.random.nextInt((i - i2) + 1) + this.activeMinPort;
    }

    private InputStream getBufferedInputStream(InputStream inputStream) {
        return this.bufferSize > 0 ? new BufferedInputStream(inputStream, this.bufferSize) : new BufferedInputStream(inputStream);
    }

    private OutputStream getBufferedOutputStream(OutputStream outputStream) {
        return this.bufferSize > 0 ? new BufferedOutputStream(outputStream, this.bufferSize) : new BufferedOutputStream(outputStream);
    }

    private InetAddress getHostAddress() {
        InetAddress inetAddress = this.activeExternalHost;
        return inetAddress != null ? inetAddress : getLocalAddress();
    }

    private static Properties getOverrideProperties() {
        return PropertiesSingleton.PROPERTIES;
    }

    private InetAddress getReportHostAddress() {
        InetAddress inetAddress = this.reportActiveExternalHost;
        return inetAddress != null ? inetAddress : getHostAddress();
    }

    private void initDefaults() {
        this.dataConnectionMode = 0;
        this.passiveHost = null;
        this.passivePort = -1;
        this.activeExternalHost = null;
        this.reportActiveExternalHost = null;
        this.activeMinPort = 0;
        this.activeMaxPort = 0;
        this.fileType = 0;
        this.fileStructure = 7;
        this.fileFormat = 4;
        this.fileTransferMode = 10;
        this.restartOffset = 0L;
        this.systemName = null;
        this.entryParser = null;
        this.entryParserKey = "";
        this.featuresMap = null;
    }

    private boolean initFeatureMap() throws IOException {
        String substring;
        String str;
        if (this.featuresMap == null) {
            int feat = feat();
            if (feat == 530) {
                return false;
            }
            boolean isPositiveCompletion = FTPReply.isPositiveCompletion(feat);
            this.featuresMap = new HashMap<>();
            if (!isPositiveCompletion) {
                return false;
            }
            Iterator<String> it = this._replyLines.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.startsWith(" ")) {
                    int indexOf = next.indexOf(32, 1);
                    if (indexOf > 0) {
                        substring = next.substring(1, indexOf);
                        str = next.substring(indexOf + 1);
                    } else {
                        substring = next.substring(1);
                        str = "";
                    }
                    String upperCase = substring.toUpperCase(Locale.ENGLISH);
                    Set<String> set = this.featuresMap.get(upperCase);
                    if (set == null) {
                        set = new HashSet<>();
                        this.featuresMap.put(upperCase, set);
                    }
                    set.add(str);
                }
            }
        }
        return true;
    }

    private CopyStreamListener mergeListeners(CopyStreamListener copyStreamListener) {
        if (copyStreamListener == null) {
            return this.copyStreamListener;
        }
        if (this.copyStreamListener == null) {
            return copyStreamListener;
        }
        CopyStreamAdapter copyStreamAdapter = new CopyStreamAdapter();
        copyStreamAdapter.addCopyStreamListener(copyStreamListener);
        copyStreamAdapter.addCopyStreamListener(this.copyStreamListener);
        return copyStreamAdapter;
    }

    public static String parsePathname(String str) {
        String substring = str.substring(4);
        if (!substring.startsWith("\"")) {
            return substring;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (int i = 1; i < substring.length(); i++) {
            char charAt = substring.charAt(i);
            if (charAt != '\"') {
                if (z) {
                    return sb.toString();
                }
                sb.append(charAt);
            } else if (z) {
                sb.append(charAt);
                z = false;
            } else {
                z = true;
            }
        }
        return z ? sb.toString() : substring;
    }

    private boolean storeFile(FTPCmd fTPCmd, String str, InputStream inputStream) throws IOException {
        return _storeFile(fTPCmd.getCommand(), str, inputStream);
    }

    private OutputStream storeFileStream(FTPCmd fTPCmd, String str) throws IOException {
        return _storeFileStream(fTPCmd.getCommand(), str);
    }

    @Override // org.apache.commons.net.ftp.FTP, org.apache.commons.net.SocketClient
    public void _connectAction_() throws IOException {
        _connectAction_(null);
    }

    public Socket _openDataConnection_(FTPCmd fTPCmd, String str) throws IOException {
        return _openDataConnection_(fTPCmd.getCommand(), str);
    }

    public void _parseExtendedPassiveModeReply(String str) throws MalformedServerReplyException {
        String trim = str.substring(str.indexOf(40) + 1, str.indexOf(41)).trim();
        char charAt = trim.charAt(0);
        char charAt2 = trim.charAt(1);
        char charAt3 = trim.charAt(2);
        char charAt4 = trim.charAt(trim.length() - 1);
        if (charAt != charAt2 || charAt2 != charAt3 || charAt3 != charAt4) {
            throw new MalformedServerReplyException("Could not parse extended passive host information.\nServer Reply: ".concat(trim));
        }
        try {
            int parseInt = Integer.parseInt(trim.substring(3, trim.length() - 1));
            this.passiveHost = getRemoteAddress().getHostAddress();
            this.passivePort = parseInt;
        } catch (NumberFormatException unused) {
            throw new MalformedServerReplyException("Could not parse extended passive host information.\nServer Reply: ".concat(trim));
        }
    }

    public void _parsePassiveModeReply(String str) throws MalformedServerReplyException {
        Matcher matcher = PARMS_PAT.matcher(str);
        if (!matcher.find()) {
            throw new MalformedServerReplyException(AbstractC8323vk.m35202m("Could not parse passive host information.\nServer Reply: ", str));
        }
        this.passiveHost = "0,0,0,0".equals(matcher.group(1)) ? this._socket_.getInetAddress().getHostAddress() : matcher.group(1).replace(',', FilenameUtils.EXTENSION_SEPARATOR);
        try {
            this.passivePort = Integer.parseInt(matcher.group(3)) | (Integer.parseInt(matcher.group(2)) << 8);
            HostnameResolver hostnameResolver = this.passiveNatWorkaroundStrategy;
            if (hostnameResolver != null) {
                try {
                    String resolve = hostnameResolver.resolve(this.passiveHost);
                    if (this.passiveHost.equals(resolve)) {
                        return;
                    }
                    fireReplyReceived(0, "[Replacing PASV mode reply address " + this.passiveHost + " with " + resolve + "]\n");
                    this.passiveHost = resolve;
                } catch (UnknownHostException unused) {
                    throw new MalformedServerReplyException(AbstractC8323vk.m35202m("Could not parse passive host information.\nServer Reply: ", str));
                }
            }
        } catch (NumberFormatException unused2) {
            throw new MalformedServerReplyException(AbstractC8323vk.m35202m("Could not parse passive port information.\nServer Reply: ", str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean _retrieveFile(java.lang.String r10, java.lang.String r11, java.io.OutputStream r12) throws java.io.IOException {
        /*
            r9 = this;
            java.net.Socket r10 = r9._openDataConnection_(r10, r11)
            if (r10 != 0) goto L8
            r10 = 0
            return r10
        L8:
            r11 = 0
            int r0 = r9.fileType     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L20
            org.apache.commons.net.io.FromNetASCIIInputStream r0 = new org.apache.commons.net.io.FromNetASCIIInputStream     // Catch: java.lang.Throwable -> L1c
            java.io.InputStream r1 = r10.getInputStream()     // Catch: java.lang.Throwable -> L1c
            java.io.InputStream r1 = r9.getBufferedInputStream(r1)     // Catch: java.lang.Throwable -> L1c
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L1a:
            r1 = r0
            goto L29
        L1c:
            r0 = move-exception
            r12 = r0
            r12 = r11
            goto L64
        L20:
            java.io.InputStream r0 = r10.getInputStream()     // Catch: java.lang.Throwable -> L1c
            java.io.InputStream r0 = r9.getBufferedInputStream(r0)     // Catch: java.lang.Throwable -> L1c
            goto L1a
        L29:
            long r2 = r9.controlKeepAliveTimeoutMillis     // Catch: java.lang.Throwable -> L3a
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L3f
            org.apache.commons.net.ftp.FTPClient$CSL r0 = new org.apache.commons.net.ftp.FTPClient$CSL     // Catch: java.lang.Throwable -> L3a
            int r4 = r9.controlKeepAliveReplyTimeoutMillis     // Catch: java.lang.Throwable -> L3a
            r0.<init>(r9, r2, r4)     // Catch: java.lang.Throwable -> L3a
            r11 = r0
            goto L3f
        L3a:
            r0 = move-exception
            r12 = r0
            r12 = r11
            r11 = r1
            goto L64
        L3f:
            int r3 = r9.getBufferSize()     // Catch: java.lang.Throwable -> L3a
            org.apache.commons.net.io.CopyStreamListener r6 = r9.mergeListeners(r11)     // Catch: java.lang.Throwable -> L3a
            r7 = 0
            r4 = -1
            r2 = r12
            org.apache.commons.net.p028io.Util.copyStream(r1, r2, r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L3a
            org.apache.commons.net.p028io.Util.closeQuietly(r1)     // Catch: java.lang.Throwable -> L61
            boolean r12 = r9.completePendingCommand()     // Catch: java.lang.Throwable -> L61
            org.apache.commons.net.p028io.Util.closeQuietly(r10)
            if (r11 == 0) goto L60
            int[] r10 = r11.cleanUp()
            r9.cslDebug = r10
        L60:
            return r12
        L61:
            r0 = move-exception
            r12 = r0
            goto L6d
        L64:
            org.apache.commons.net.p028io.Util.closeQuietly(r11)     // Catch: java.lang.Throwable -> L68
            throw r0     // Catch: java.lang.Throwable -> L68
        L68:
            r0 = move-exception
            r11 = r0
            r8 = r12
            r12 = r11
            r11 = r8
        L6d:
            org.apache.commons.net.p028io.Util.closeQuietly(r10)
            if (r11 == 0) goto L78
            int[] r10 = r11.cleanUp()
            r9.cslDebug = r10
        L78:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ftp.FTPClient._retrieveFile(java.lang.String, java.lang.String, java.io.OutputStream):boolean");
    }

    public InputStream _retrieveFileStream(String str, String str2) throws IOException {
        Socket _openDataConnection_ = _openDataConnection_(str, str2);
        if (_openDataConnection_ == null) {
            return null;
        }
        return new SocketInputStream(_openDataConnection_, this.fileType == 0 ? new FromNetASCIIInputStream(getBufferedInputStream(_openDataConnection_.getInputStream())) : _openDataConnection_.getInputStream());
    }

    public boolean _storeFile(String str, String str2, InputStream inputStream) throws IOException {
        Socket _openDataConnection_ = _openDataConnection_(str, str2);
        if (_openDataConnection_ == null) {
            return false;
        }
        OutputStream toNetASCIIOutputStream = this.fileType == 0 ? new ToNetASCIIOutputStream(getBufferedOutputStream(_openDataConnection_.getOutputStream())) : getBufferedOutputStream(_openDataConnection_.getOutputStream());
        long j = this.controlKeepAliveTimeoutMillis;
        CSL csl = j > 0 ? new CSL(this, j, this.controlKeepAliveReplyTimeoutMillis) : null;
        try {
            try {
                Util.copyStream(inputStream, toNetASCIIOutputStream, getBufferSize(), -1L, mergeListeners(csl), false);
                toNetASCIIOutputStream.close();
                _openDataConnection_.close();
                boolean completePendingCommand = completePendingCommand();
                if (csl != null) {
                    this.cslDebug = csl.cleanUp();
                }
                return completePendingCommand;
            } catch (IOException e) {
                Util.closeQuietly(toNetASCIIOutputStream);
                Util.closeQuietly(_openDataConnection_);
                throw e;
            }
        } finally {
        }
    }

    public OutputStream _storeFileStream(String str, String str2) throws IOException {
        Socket _openDataConnection_ = _openDataConnection_(str, str2);
        if (_openDataConnection_ == null) {
            return null;
        }
        return new SocketOutputStream(_openDataConnection_, this.fileType == 0 ? new ToNetASCIIOutputStream(getBufferedOutputStream(_openDataConnection_.getOutputStream())) : _openDataConnection_.getOutputStream());
    }

    public boolean abort() throws IOException {
        return FTPReply.isPositiveCompletion(abor());
    }

    public boolean allocate(int i) throws IOException {
        return FTPReply.isPositiveCompletion(allo(i));
    }

    public boolean appendFile(String str, InputStream inputStream) throws IOException {
        return storeFile(FTPCmd.APPE, str, inputStream);
    }

    public OutputStream appendFileStream(String str) throws IOException {
        return storeFileStream(FTPCmd.APPE, str);
    }

    public boolean changeToParentDirectory() throws IOException {
        return FTPReply.isPositiveCompletion(cdup());
    }

    public boolean changeWorkingDirectory(String str) throws IOException {
        return FTPReply.isPositiveCompletion(cwd(str));
    }

    public boolean completePendingCommand() throws IOException {
        return FTPReply.isPositiveCompletion(getReply());
    }

    @Override // org.apache.commons.net.ftp.Configurable
    public void configure(FTPClientConfig fTPClientConfig) {
        this.configuration = fTPClientConfig;
    }

    public void createParser(String str) throws IOException {
        String property;
        if (this.entryParser == null || !(str == null || this.entryParserKey.equals(str))) {
            if (str != null) {
                this.entryParser = this.parserFactory.createFileEntryParser(str);
                this.entryParserKey = str;
                return;
            }
            FTPClientConfig fTPClientConfig = this.configuration;
            if (fTPClientConfig != null && fTPClientConfig.getServerSystemKey().length() > 0) {
                this.entryParser = this.parserFactory.createFileEntryParser(this.configuration);
                this.entryParserKey = this.configuration.getServerSystemKey();
                return;
            }
            String property2 = System.getProperty(FTP_SYSTEM_TYPE);
            if (property2 == null) {
                property2 = getSystemType();
                Properties overrideProperties = getOverrideProperties();
                if (overrideProperties != null && (property = overrideProperties.getProperty(property2)) != null) {
                    property2 = property;
                }
            }
            if (this.configuration != null) {
                this.entryParser = this.parserFactory.createFileEntryParser(new FTPClientConfig(property2, this.configuration));
            } else {
                this.entryParser = this.parserFactory.createFileEntryParser(property2);
            }
            this.entryParserKey = property2;
        }
    }

    public boolean deleteFile(String str) throws IOException {
        return FTPReply.isPositiveCompletion(dele(str));
    }

    @Override // org.apache.commons.net.ftp.FTP, org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
        super.disconnect();
        initDefaults();
    }

    public boolean doCommand(String str, String str2) throws IOException {
        return FTPReply.isPositiveCompletion(sendCommand(str, str2));
    }

    public String[] doCommandAsStrings(String str, String str2) throws IOException {
        if (FTPReply.isPositiveCompletion(sendCommand(str, str2))) {
            return getReplyStrings();
        }
        return null;
    }

    public void enterLocalActiveMode() {
        this.dataConnectionMode = 0;
        this.passiveHost = null;
        this.passivePort = -1;
    }

    public void enterLocalPassiveMode() {
        this.dataConnectionMode = 2;
        this.passiveHost = null;
        this.passivePort = -1;
    }

    public boolean enterRemoteActiveMode(InetAddress inetAddress, int i) throws IOException {
        if (!FTPReply.isPositiveCompletion(port(inetAddress, i))) {
            return false;
        }
        this.dataConnectionMode = 1;
        this.passiveHost = null;
        this.passivePort = -1;
        return true;
    }

    public boolean enterRemotePassiveMode() throws IOException {
        if (pasv() != 227) {
            return false;
        }
        this.dataConnectionMode = 3;
        _parsePassiveModeReply(this._replyLines.get(0));
        return true;
    }

    public String featureValue(String str) throws IOException {
        String[] featureValues = featureValues(str);
        if (featureValues != null) {
            return featureValues[0];
        }
        return null;
    }

    public String[] featureValues(String str) throws IOException {
        Set<String> set;
        if (initFeatureMap() && (set = this.featuresMap.get(str.toUpperCase(Locale.ENGLISH))) != null) {
            return (String[]) set.toArray(NetConstants.EMPTY_STRING_ARRAY);
        }
        return null;
    }

    public boolean features() throws IOException {
        return FTPReply.isPositiveCompletion(feat());
    }

    public boolean getAutodetectUTF8() {
        return this.autodetectEncoding;
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public int getControlKeepAliveReplyTimeout() {
        return this.controlKeepAliveReplyTimeoutMillis;
    }

    public long getControlKeepAliveTimeout() {
        return this.controlKeepAliveTimeoutMillis / 1000;
    }

    public CopyStreamListener getCopyStreamListener() {
        return this.copyStreamListener;
    }

    @Deprecated
    public int[] getCslDebug() {
        return this.cslDebug;
    }

    public int getDataConnectionMode() {
        return this.dataConnectionMode;
    }

    public FTPFileEntryParser getEntryParser() {
        return this.entryParser;
    }

    public String getListArguments(String str) {
        return getListHiddenFiles() ? str != null ? AbstractC0804Lz.m4595l("-a ", str, new StringBuilder(str.length() + 3)) : "-a" : str;
    }

    public boolean getListHiddenFiles() {
        return this.listHiddenFiles;
    }

    public String getModificationTime(String str) throws IOException {
        if (FTPReply.isPositiveCompletion(mdtm(str))) {
            return getReplyString(0).substring(4);
        }
        return null;
    }

    public String getPassiveHost() {
        return this.passiveHost;
    }

    public InetAddress getPassiveLocalIPAddress() {
        return this.passiveLocalHost;
    }

    public int getPassivePort() {
        return this.passivePort;
    }

    public int getReceiveDataSocketBufferSize() {
        return this.receiveDataSocketBufferSize;
    }

    public long getRestartOffset() {
        return this.restartOffset;
    }

    public int getSendDataSocketBufferSize() {
        return this.sendDataSocketBufferSize;
    }

    public String getSize(String str) throws IOException {
        if (FTPReply.isPositiveCompletion(size(str))) {
            return getReplyString(0).substring(4);
        }
        return null;
    }

    public String getStatus() throws IOException {
        if (FTPReply.isPositiveCompletion(stat())) {
            return getReplyString();
        }
        return null;
    }

    @Deprecated
    public String getSystemName() throws IOException {
        if (this.systemName == null && FTPReply.isPositiveCompletion(syst())) {
            this.systemName = ((String) AbstractC8323vk.m35196g(1, this._replyLines)).substring(4);
        }
        return this.systemName;
    }

    public String getSystemType() throws IOException {
        if (this.systemName == null) {
            if (FTPReply.isPositiveCompletion(syst())) {
                this.systemName = ((String) AbstractC8323vk.m35196g(1, this._replyLines)).substring(4);
            } else {
                String property = System.getProperty(FTP_SYSTEM_TYPE_DEFAULT);
                if (property == null) {
                    throw new IOException("Unable to determine system type - response: " + getReplyString());
                }
                this.systemName = property;
            }
        }
        return this.systemName;
    }

    public boolean hasFeature(FTPCmd fTPCmd) throws IOException {
        return hasFeature(fTPCmd.name());
    }

    public FTPListParseEngine initiateListParsing() throws IOException {
        return initiateListParsing(null);
    }

    public FTPListParseEngine initiateMListParsing() throws IOException {
        return initiateMListParsing(null);
    }

    public boolean isRemoteVerificationEnabled() {
        return this.remoteVerificationEnabled;
    }

    public boolean isUseEPSVwithIPv4() {
        return this.useEPSVwithIPv4;
    }

    public FTPFile[] listDirectories() throws IOException {
        return listDirectories(null);
    }

    public FTPFile[] listFiles() throws IOException {
        return listFiles(null);
    }

    public String listHelp() throws IOException {
        if (FTPReply.isPositiveCompletion(help())) {
            return getReplyString();
        }
        return null;
    }

    public String[] listNames() throws IOException {
        return listNames(null);
    }

    public boolean login(String str, String str2) throws IOException {
        user(str);
        if (FTPReply.isPositiveCompletion(this._replyCode)) {
            return true;
        }
        if (FTPReply.isPositiveIntermediate(this._replyCode)) {
            return FTPReply.isPositiveCompletion(pass(str2));
        }
        return false;
    }

    public boolean logout() throws IOException {
        return FTPReply.isPositiveCompletion(quit());
    }

    public boolean makeDirectory(String str) throws IOException {
        return FTPReply.isPositiveCompletion(mkd(str));
    }

    public Calendar mdtmCalendar(String str) throws IOException {
        String modificationTime = getModificationTime(str);
        if (modificationTime != null) {
            return MLSxEntryParser.parseGMTdateTime(modificationTime);
        }
        return null;
    }

    public FTPFile mdtmFile(String str) throws IOException {
        String modificationTime = getModificationTime(str);
        if (modificationTime == null) {
            return null;
        }
        FTPFile fTPFile = new FTPFile();
        fTPFile.setName(str);
        fTPFile.setRawListing(modificationTime);
        fTPFile.setTimestamp(MLSxEntryParser.parseGMTdateTime(modificationTime));
        return fTPFile;
    }

    public FTPFile[] mlistDir() throws IOException {
        return mlistDir(null);
    }

    public FTPFile mlistFile(String str) throws IOException {
        if (!FTPReply.isPositiveCompletion(sendCommand(FTPCmd.MLST, str))) {
            return null;
        }
        String replyString = getReplyString(1);
        if (replyString.charAt(0) != ' ') {
            replyString = " ".concat(replyString);
        }
        if (replyString.length() >= 3) {
            return MLSxEntryParser.parseEntry(replyString.replaceAll("^\\s+", ""));
        }
        throw new MalformedServerReplyException(AbstractC8323vk.m35203n("Invalid server reply (MLST): '", replyString, "'"));
    }

    public String printWorkingDirectory() throws IOException {
        if (pwd() != 257) {
            return null;
        }
        return parsePathname((String) AbstractC8323vk.m35196g(1, this._replyLines));
    }

    public boolean reinitialize() throws IOException {
        rein();
        if (!FTPReply.isPositiveCompletion(this._replyCode) && (!FTPReply.isPositivePreliminary(this._replyCode) || !FTPReply.isPositiveCompletion(getReply()))) {
            return false;
        }
        initDefaults();
        return true;
    }

    public boolean remoteAppend(String str) throws IOException {
        int i = this.dataConnectionMode;
        if (i == 1 || i == 3) {
            return FTPReply.isPositivePreliminary(appe(str));
        }
        return false;
    }

    public boolean remoteRetrieve(String str) throws IOException {
        int i = this.dataConnectionMode;
        if (i == 1 || i == 3) {
            return FTPReply.isPositivePreliminary(retr(str));
        }
        return false;
    }

    public boolean remoteStore(String str) throws IOException {
        int i = this.dataConnectionMode;
        if (i == 1 || i == 3) {
            return FTPReply.isPositivePreliminary(stor(str));
        }
        return false;
    }

    public boolean remoteStoreUnique() throws IOException {
        int i = this.dataConnectionMode;
        if (i == 1 || i == 3) {
            return FTPReply.isPositivePreliminary(stou());
        }
        return false;
    }

    public boolean removeDirectory(String str) throws IOException {
        return FTPReply.isPositiveCompletion(rmd(str));
    }

    public boolean rename(String str, String str2) throws IOException {
        if (FTPReply.isPositiveIntermediate(rnfr(str))) {
            return FTPReply.isPositiveCompletion(rnto(str2));
        }
        return false;
    }

    public boolean restart(long j) throws IOException {
        this.restartOffset = 0L;
        return FTPReply.isPositiveIntermediate(rest(Long.toString(j)));
    }

    public boolean retrieveFile(String str, OutputStream outputStream) throws IOException {
        return _retrieveFile(FTPCmd.RETR.getCommand(), str, outputStream);
    }

    public InputStream retrieveFileStream(String str) throws IOException {
        return _retrieveFileStream(FTPCmd.RETR.getCommand(), str);
    }

    public boolean sendNoOp() throws IOException {
        return FTPReply.isPositiveCompletion(noop());
    }

    public boolean sendSiteCommand(String str) throws IOException {
        return FTPReply.isPositiveCompletion(site(str));
    }

    public void setActiveExternalIPAddress(String str) throws UnknownHostException {
        this.activeExternalHost = InetAddress.getByName(str);
    }

    public void setActivePortRange(int i, int i2) {
        this.activeMinPort = i;
        this.activeMaxPort = i2;
    }

    public void setAutodetectUTF8(boolean z) {
        this.autodetectEncoding = z;
    }

    public void setBufferSize(int i) {
        this.bufferSize = i;
    }

    public void setControlKeepAliveReplyTimeout(int i) {
        this.controlKeepAliveReplyTimeoutMillis = i;
    }

    public void setControlKeepAliveTimeout(long j) {
        this.controlKeepAliveTimeoutMillis = j * 1000;
    }

    public void setCopyStreamListener(CopyStreamListener copyStreamListener) {
        this.copyStreamListener = copyStreamListener;
    }

    public void setDataTimeout(int i) {
        this.dataTimeoutMillis = i;
    }

    public boolean setFileStructure(int i) throws IOException {
        if (!FTPReply.isPositiveCompletion(stru(i))) {
            return false;
        }
        this.fileStructure = i;
        return true;
    }

    public boolean setFileTransferMode(int i) throws IOException {
        if (!FTPReply.isPositiveCompletion(mode(i))) {
            return false;
        }
        this.fileTransferMode = i;
        return true;
    }

    public boolean setFileType(int i) throws IOException {
        if (!FTPReply.isPositiveCompletion(type(i))) {
            return false;
        }
        this.fileType = i;
        this.fileFormat = 4;
        return true;
    }

    public void setListHiddenFiles(boolean z) {
        this.listHiddenFiles = z;
    }

    public boolean setModificationTime(String str, String str2) throws IOException {
        return FTPReply.isPositiveCompletion(mfmt(str, str2));
    }

    public void setParserFactory(FTPFileEntryParserFactory fTPFileEntryParserFactory) {
        this.parserFactory = fTPFileEntryParserFactory;
    }

    public void setPassiveLocalIPAddress(InetAddress inetAddress) {
        this.passiveLocalHost = inetAddress;
    }

    @Deprecated
    public void setPassiveNatWorkaround(boolean z) {
        if (z) {
            this.passiveNatWorkaroundStrategy = new NatServerResolverImpl(this);
        } else {
            this.passiveNatWorkaroundStrategy = null;
        }
    }

    public void setPassiveNatWorkaroundStrategy(HostnameResolver hostnameResolver) {
        this.passiveNatWorkaroundStrategy = hostnameResolver;
    }

    public void setReceieveDataSocketBufferSize(int i) {
        this.receiveDataSocketBufferSize = i;
    }

    public void setRemoteVerificationEnabled(boolean z) {
        this.remoteVerificationEnabled = z;
    }

    public void setReportActiveExternalIPAddress(String str) throws UnknownHostException {
        this.reportActiveExternalHost = InetAddress.getByName(str);
    }

    public void setRestartOffset(long j) {
        if (j >= 0) {
            this.restartOffset = j;
        }
    }

    public void setSendDataSocketBufferSize(int i) {
        this.sendDataSocketBufferSize = i;
    }

    public void setUseEPSVwithIPv4(boolean z) {
        this.useEPSVwithIPv4 = z;
    }

    public boolean storeUniqueFile(InputStream inputStream) throws IOException {
        return storeFile(FTPCmd.STOU, null, inputStream);
    }

    public OutputStream storeUniqueFileStream() throws IOException {
        return storeFileStream(FTPCmd.STOU, null);
    }

    public boolean structureMount(String str) throws IOException {
        return FTPReply.isPositiveCompletion(smnt(str));
    }

    private FTPListParseEngine initiateListParsing(FTPFileEntryParser fTPFileEntryParser, String str) throws IOException {
        Socket _openDataConnection_ = _openDataConnection_(FTPCmd.LIST, getListArguments(str));
        FTPListParseEngine fTPListParseEngine = new FTPListParseEngine(fTPFileEntryParser, this.configuration);
        if (_openDataConnection_ == null) {
            return fTPListParseEngine;
        }
        try {
            fTPListParseEngine.readServerList(_openDataConnection_.getInputStream(), getControlEncoding());
            Util.closeQuietly(_openDataConnection_);
            completePendingCommand();
            return fTPListParseEngine;
        } catch (Throwable th) {
            Util.closeQuietly(_openDataConnection_);
            throw th;
        }
    }

    @Override // org.apache.commons.net.ftp.FTP
    public void _connectAction_(Reader reader) throws IOException {
        super._connectAction_(reader);
        initDefaults();
        if (this.autodetectEncoding) {
            ArrayList arrayList = new ArrayList(this._replyLines);
            int i = this._replyCode;
            if (hasFeature("UTF8") || hasFeature(Constants.ENCODING)) {
                setControlEncoding(Constants.ENCODING);
                this._controlInput_ = new CRLFLineReader(new InputStreamReader(this._input_, getControlEncoding()));
                this._controlOutput_ = new BufferedWriter(new OutputStreamWriter(this._output_, getControlEncoding()));
            }
            this._replyLines.clear();
            this._replyLines.addAll(arrayList);
            this._replyCode = i;
            this._newReplyString = true;
        }
    }

    @Deprecated
    public Socket _openDataConnection_(int i, String str) throws IOException {
        return _openDataConnection_(FTPCommand.getCommand(i), str);
    }

    public boolean allocate(int i, int i2) throws IOException {
        return FTPReply.isPositiveCompletion(allo(i, i2));
    }

    public boolean hasFeature(String str) throws IOException {
        if (initFeatureMap()) {
            return this.featuresMap.containsKey(str.toUpperCase(Locale.ENGLISH));
        }
        return false;
    }

    public FTPListParseEngine initiateMListParsing(String str) throws IOException {
        Socket _openDataConnection_ = _openDataConnection_(FTPCmd.MLSD, str);
        FTPListParseEngine fTPListParseEngine = new FTPListParseEngine(MLSxEntryParser.getInstance(), this.configuration);
        if (_openDataConnection_ == null) {
            return fTPListParseEngine;
        }
        try {
            fTPListParseEngine.readServerList(_openDataConnection_.getInputStream(), getControlEncoding());
            return fTPListParseEngine;
        } finally {
            Util.closeQuietly(_openDataConnection_);
            completePendingCommand();
        }
    }

    public FTPFile[] listDirectories(String str) throws IOException {
        return listFiles(str, FTPFileFilters.DIRECTORIES);
    }

    public FTPFile[] listFiles(String str) throws IOException {
        return initiateListParsing((String) null, str).getFiles();
    }

    public String listHelp(String str) throws IOException {
        if (FTPReply.isPositiveCompletion(help(str))) {
            return getReplyString();
        }
        return null;
    }

    public String[] listNames(String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        Socket _openDataConnection_ = _openDataConnection_(FTPCmd.NLST, getListArguments(str));
        if (_openDataConnection_ == null) {
            if (_openDataConnection_ != null) {
                _openDataConnection_.close();
            }
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(_openDataConnection_.getInputStream(), getControlEncoding()));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    arrayList.add(readLine);
                } finally {
                }
            }
            bufferedReader.close();
            _openDataConnection_.close();
            if (completePendingCommand()) {
                return (String[]) arrayList.toArray(NetConstants.EMPTY_STRING_ARRAY);
            }
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    _openDataConnection_.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public FTPFile[] mlistDir(String str) throws IOException {
        return initiateMListParsing(str).getFiles();
    }

    public void setPassiveLocalIPAddress(String str) throws UnknownHostException {
        this.passiveLocalHost = InetAddress.getByName(str);
    }

    public boolean storeFile(String str, InputStream inputStream) throws IOException {
        return storeFile(FTPCmd.STOR, str, inputStream);
    }

    public OutputStream storeFileStream(String str) throws IOException {
        return storeFileStream(FTPCmd.STOR, str);
    }

    public boolean storeUniqueFile(String str, InputStream inputStream) throws IOException {
        return storeFile(FTPCmd.STOU, str, inputStream);
    }

    public OutputStream storeUniqueFileStream(String str) throws IOException {
        return storeFileStream(FTPCmd.STOU, str);
    }

    public Socket _openDataConnection_(String str, String str2) throws IOException {
        Socket socket;
        int i = this.dataConnectionMode;
        if (i != 0 && i != 2) {
            return null;
        }
        boolean z = getRemoteAddress() instanceof Inet6Address;
        if (this.dataConnectionMode == 0) {
            ServerSocket createServerSocket = this._serverSocketFactory_.createServerSocket(getActivePort(), 1, getHostAddress());
            try {
                if (z) {
                    if (!FTPReply.isPositiveCompletion(eprt(getReportHostAddress(), createServerSocket.getLocalPort()))) {
                        createServerSocket.close();
                        return null;
                    }
                } else if (!FTPReply.isPositiveCompletion(port(getReportHostAddress(), createServerSocket.getLocalPort()))) {
                    createServerSocket.close();
                    return null;
                }
                long j = this.restartOffset;
                if (j > 0 && !restart(j)) {
                    if (createServerSocket != null) {
                        createServerSocket.close();
                    }
                    return null;
                }
                if (!FTPReply.isPositivePreliminary(sendCommand(str, str2))) {
                    if (createServerSocket != null) {
                        createServerSocket.close();
                    }
                    return null;
                }
                int i2 = this.dataTimeoutMillis;
                if (i2 >= 0) {
                    createServerSocket.setSoTimeout(i2);
                }
                socket = createServerSocket.accept();
                int i3 = this.dataTimeoutMillis;
                if (i3 >= 0) {
                    socket.setSoTimeout(i3);
                }
                int i4 = this.receiveDataSocketBufferSize;
                if (i4 > 0) {
                    socket.setReceiveBufferSize(i4);
                }
                int i5 = this.sendDataSocketBufferSize;
                if (i5 > 0) {
                    socket.setSendBufferSize(i5);
                }
                createServerSocket.close();
            } finally {
            }
        } else {
            if ((isUseEPSVwithIPv4() || z) && epsv() == 229) {
                _parseExtendedPassiveModeReply(this._replyLines.get(0));
            } else {
                if (z || pasv() != 227) {
                    return null;
                }
                _parsePassiveModeReply(this._replyLines.get(0));
            }
            Socket createSocket = this._socketFactory_.createSocket();
            int i6 = this.receiveDataSocketBufferSize;
            if (i6 > 0) {
                createSocket.setReceiveBufferSize(i6);
            }
            int i7 = this.sendDataSocketBufferSize;
            if (i7 > 0) {
                createSocket.setSendBufferSize(i7);
            }
            if (this.passiveLocalHost != null) {
                createSocket.bind(new InetSocketAddress(this.passiveLocalHost, 0));
            }
            int i8 = this.dataTimeoutMillis;
            if (i8 >= 0) {
                createSocket.setSoTimeout(i8);
            }
            createSocket.connect(new InetSocketAddress(this.passiveHost, this.passivePort), this.connectTimeout);
            long j2 = this.restartOffset;
            if (j2 > 0 && !restart(j2)) {
                createSocket.close();
                return null;
            }
            if (!FTPReply.isPositivePreliminary(sendCommand(str, str2))) {
                createSocket.close();
                return null;
            }
            socket = createSocket;
        }
        if (!this.remoteVerificationEnabled || verifyRemote(socket)) {
            return socket;
        }
        InetAddress inetAddress = socket.getInetAddress();
        socket.close();
        throw new IOException("Host attempting data connection " + inetAddress.getHostAddress() + " is not same as server " + getRemoteAddress().getHostAddress());
    }

    public boolean allocate(long j) throws IOException {
        return FTPReply.isPositiveCompletion(allo(j));
    }

    public String getStatus(String str) throws IOException {
        if (FTPReply.isPositiveCompletion(stat(str))) {
            return getReplyString();
        }
        return null;
    }

    public FTPFile[] listFiles(String str, FTPFileFilter fTPFileFilter) throws IOException {
        return initiateListParsing((String) null, str).getFiles(fTPFileFilter);
    }

    public FTPFile[] mlistDir(String str, FTPFileFilter fTPFileFilter) throws IOException {
        return initiateMListParsing(str).getFiles(fTPFileFilter);
    }

    public boolean remoteStoreUnique(String str) throws IOException {
        int i = this.dataConnectionMode;
        if (i == 1 || i == 3) {
            return FTPReply.isPositivePreliminary(stou(str));
        }
        return false;
    }

    public boolean allocate(long j, int i) throws IOException {
        return FTPReply.isPositiveCompletion(allo(j, i));
    }

    public boolean hasFeature(String str, String str2) throws IOException {
        Set<String> set;
        if (initFeatureMap() && (set = this.featuresMap.get(str.toUpperCase(Locale.ENGLISH))) != null) {
            return set.contains(str2);
        }
        return false;
    }

    public boolean setFileType(int i, int i2) throws IOException {
        if (!FTPReply.isPositiveCompletion(type(i, i2))) {
            return false;
        }
        this.fileType = i;
        this.fileFormat = i2;
        return true;
    }

    public boolean login(String str, String str2, String str3) throws IOException {
        user(str);
        if (FTPReply.isPositiveCompletion(this._replyCode)) {
            return true;
        }
        if (!FTPReply.isPositiveIntermediate(this._replyCode)) {
            return false;
        }
        pass(str2);
        if (FTPReply.isPositiveCompletion(this._replyCode)) {
            return true;
        }
        if (FTPReply.isPositiveIntermediate(this._replyCode)) {
            return FTPReply.isPositiveCompletion(acct(str3));
        }
        return false;
    }

    public FTPListParseEngine initiateListParsing(String str) throws IOException {
        return initiateListParsing((String) null, str);
    }

    public FTPListParseEngine initiateListParsing(String str, String str2) throws IOException {
        createParser(str);
        return initiateListParsing(this.entryParser, str2);
    }
}
