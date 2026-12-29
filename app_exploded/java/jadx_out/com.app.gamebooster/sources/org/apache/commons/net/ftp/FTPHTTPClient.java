package org.apache.commons.net.ftp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.Inet6Address;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.net.util.Base64;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class FTPHTTPClient extends FTPClient {
    private static final byte[] CRLF = {13, 10};
    private final Base64 base64;
    private final Charset charset;
    private final String proxyHost;
    private final String proxyPassword;
    private final int proxyPort;
    private final String proxyUsername;
    private String tunnelHost;

    public FTPHTTPClient(String str, int i, String str2, String str3, Charset charset) {
        this.base64 = new Base64();
        this.proxyHost = str;
        this.proxyPort = i;
        this.proxyUsername = str2;
        this.proxyPassword = str3;
        this.tunnelHost = null;
        this.charset = charset;
    }

    private BufferedReader tunnelHandshake(String str, int i, InputStream inputStream, OutputStream outputStream) throws IOException, UnsupportedEncodingException {
        String str2 = "CONNECT " + str + ":" + i + " HTTP/1.1";
        String str3 = "Host: " + str + ":" + i;
        this.tunnelHost = str;
        outputStream.write(str2.getBytes(this.charset));
        byte[] bArr = CRLF;
        outputStream.write(bArr);
        outputStream.write(str3.getBytes(this.charset));
        outputStream.write(bArr);
        if (this.proxyUsername != null && this.proxyPassword != null) {
            outputStream.write(("Proxy-Authorization: Basic " + this.base64.encodeToString((this.proxyUsername + ":" + this.proxyPassword).getBytes(this.charset))).getBytes(this.charset));
        }
        outputStream.write(bArr);
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, getCharset()));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null || readLine.isEmpty()) {
                break;
            }
            arrayList.add(readLine);
        }
        if (arrayList.size() == 0) {
            throw new IOException("No response from proxy");
        }
        String str4 = (String) arrayList.get(0);
        if (!str4.startsWith("HTTP/") || str4.length() < 12) {
            throw new IOException("Invalid response from proxy: ".concat(str4));
        }
        if ("200".equals(str4.substring(9, 12))) {
            return bufferedReader;
        }
        StringBuilder sb = new StringBuilder("HTTPTunnelConnector: connection failed\r\nResponse received from the proxy:\r\n");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\r\n");
        }
        throw new IOException(sb.toString());
    }

    @Override // org.apache.commons.net.ftp.FTPClient
    @Deprecated
    public Socket _openDataConnection_(int i, String str) throws IOException {
        return super._openDataConnection_(i, str);
    }

    @Override // org.apache.commons.net.SocketClient
    public void connect(String str, int i) throws SocketException, IOException {
        Socket createSocket = this._socketFactory_.createSocket(this.proxyHost, this.proxyPort);
        this._socket_ = createSocket;
        this._input_ = createSocket.getInputStream();
        OutputStream outputStream = this._socket_.getOutputStream();
        this._output_ = outputStream;
        try {
            super._connectAction_(tunnelHandshake(str, i, this._input_, outputStream));
        } catch (Exception e) {
            IOException iOException = new IOException("Could not connect to " + str + " using port " + i);
            iOException.initCause(e);
            throw iOException;
        }
    }

    @Override // org.apache.commons.net.ftp.FTPClient
    public Socket _openDataConnection_(String str, String str2) throws IOException {
        String str3;
        if (getDataConnectionMode() != 2) {
            throw new IllegalStateException("Only passive connection mode supported");
        }
        boolean z = getRemoteAddress() instanceof Inet6Address;
        if ((isUseEPSVwithIPv4() || z) && epsv() == 229) {
            _parseExtendedPassiveModeReply(this._replyLines.get(0));
            str3 = this.tunnelHost;
        } else {
            if (z || pasv() != 227) {
                return null;
            }
            _parsePassiveModeReply(this._replyLines.get(0));
            str3 = getPassiveHost();
        }
        Socket createSocket = this._socketFactory_.createSocket(this.proxyHost, this.proxyPort);
        tunnelHandshake(str3, getPassivePort(), createSocket.getInputStream(), createSocket.getOutputStream());
        if (getRestartOffset() > 0 && !restart(getRestartOffset())) {
            createSocket.close();
            return null;
        }
        if (FTPReply.isPositivePreliminary(sendCommand(str, str2))) {
            return createSocket;
        }
        createSocket.close();
        return null;
    }

    public FTPHTTPClient(String str, int i, String str2, String str3) {
        this(str, i, str2, str3, StandardCharsets.UTF_8);
    }

    public FTPHTTPClient(String str, int i) {
        this(str, i, null, null);
    }

    public FTPHTTPClient(String str, int i, Charset charset) {
        this(str, i, null, null, charset);
    }
}
