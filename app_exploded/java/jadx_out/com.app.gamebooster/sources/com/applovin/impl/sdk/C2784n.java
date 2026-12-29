package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.webkit.MimeTypeMap;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adjust.sdk.Constants;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2607i4;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2635l2;
import com.applovin.impl.C2854x6;
import com.applovin.impl.InterfaceC2625k2;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.C5126m4;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.RunnableC13189tA2;

/* renamed from: com.applovin.impl.sdk.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2784n {

    /* renamed from: b */
    private final C2782l f25805b;

    /* renamed from: c */
    private final C2803p f25806c;

    /* renamed from: f */
    private final boolean f25809f;

    /* renamed from: a */
    private final String f25804a = "FileManager";

    /* renamed from: d */
    private final Object f25807d = new Object();

    /* renamed from: e */
    private final Set f25808e = new HashSet();

    /* renamed from: g */
    private final InterfaceC2625k2 f25810g = m14813a();

    public C2784n(C2782l c2782l) {
        this.f25805b = c2782l;
        this.f25806c = c2782l.m14635Q();
        this.f25809f = ((Boolean) c2782l.m14652a(C2548c5.f23591V0)).booleanValue();
    }

    /* renamed from: e */
    private boolean m14832e(File file) {
        if (file == null) {
            return false;
        }
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f25807d) {
            try {
                if (this.f25808e.contains(absolutePath)) {
                    return false;
                }
                m14831d(file);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    private boolean m14833g(File file) {
        if (C2803p.m15039a()) {
            this.f25806c.m15050a("FileManager", "Removing file " + file.getName() + " from filesystem...");
        }
        try {
            m14831d(file);
            boolean delete = file.delete();
            if (!delete) {
                HashMap<String, String> hashMap = CollectionUtils.hashMap("path", file.getAbsolutePath());
                hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, m14825b(file));
                this.f25805b.m14617E().m12564a(C2595h2.f24292c1, "removeFile", hashMap);
            }
            m14834h(file);
            return delete;
        } catch (Throwable th) {
            try {
                if (C2803p.m15039a()) {
                    this.f25806c.m15051a("FileManager", "Failed to remove file " + file.getName() + " from filesystem!", th);
                }
                this.f25805b.m14617E().m14049a("FileManager", "removeFile", th);
                m14834h(file);
                return false;
            } catch (Throwable th2) {
                m14834h(file);
                throw th2;
            }
        }
    }

    /* renamed from: h */
    private void m14834h(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f25807d) {
            try {
                if (!this.f25808e.remove(absolutePath)) {
                    this.f25805b.m14617E().m12564a(C2595h2.f24292c1, "unlockFile", CollectionUtils.hashMap("path", absolutePath));
                }
                this.f25807d.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public void m14850c(AbstractC2770b abstractC2770b, Context context) {
        this.f25805b.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25805b, false, "removeCachedResourcesForAd", new RunnableC13189tA2(this, abstractC2770b, context, 0)), C2609i6.b.CACHING);
    }

    /* renamed from: d */
    public byte[] m14853d(String str, Context context) {
        File m14836a = m14836a(str, context);
        if (m14836a != null && m14836a.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(m14836a);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read < 0) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            fileInputStream.close();
                            return byteArray;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
            } catch (Throwable th) {
                if (C2803p.m15039a()) {
                    this.f25806c.m15051a("FileManager", "Failed to read cached file: " + str, th);
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public String m14855f(File file) {
        if (file == null) {
            return null;
        }
        if (C2803p.m15039a()) {
            this.f25806c.m15050a("FileManager", "Reading resource from filesystem: " + file.getName());
        }
        boolean z = true;
        try {
            try {
                try {
                    try {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                m14831d(file);
                                String m14840a = m14840a(fileInputStream);
                                boolean z2 = m14840a == null;
                                fileInputStream.close();
                                if (z2 && ((Boolean) this.f25805b.m14652a(C2548c5.f23527N0)).booleanValue()) {
                                    m14843a(file, "removeFileAfterReadFail");
                                }
                                m14834h(file);
                                return m14840a;
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (z && ((Boolean) this.f25805b.m14652a(C2548c5.f23527N0)).booleanValue()) {
                                m14843a(file, "removeFileAfterReadFail");
                            }
                            m14834h(file);
                            throw th;
                        }
                    } catch (IOException e) {
                        if (C2803p.m15039a()) {
                            this.f25806c.m15050a("FileManager", "Failed to read file: " + file.getName() + e);
                        }
                        this.f25806c.m15052a("FileManager", e);
                        this.f25805b.m14617E().m14049a("FileManager", "readFileIO", e);
                        if (((Boolean) this.f25805b.m14652a(C2548c5.f23527N0)).booleanValue()) {
                            m14843a(file, "removeFileAfterReadFail");
                        }
                        m14834h(file);
                        return null;
                    }
                } catch (Throwable th4) {
                    if (C2803p.m15039a()) {
                        this.f25806c.m15051a("FileManager", "Unknown failure to read file.", th4);
                    }
                    this.f25806c.m15052a("FileManager", th4);
                    this.f25805b.m14617E().m14049a("FileManager", "readFile", th4);
                    if (((Boolean) this.f25805b.m14652a(C2548c5.f23527N0)).booleanValue()) {
                        m14843a(file, "removeFileAfterReadFail");
                    }
                    m14834h(file);
                    return null;
                }
            } catch (FileNotFoundException e2) {
                if (C2803p.m15039a()) {
                    this.f25806c.m15054d("FileManager", "File not found. " + e2);
                }
                this.f25806c.m15052a("FileManager", e2);
                this.f25805b.m14617E().m14049a("FileManager", "readFileNotFound", e2);
                if (0 != 0 && ((Boolean) this.f25805b.m14652a(C2548c5.f23527N0)).booleanValue()) {
                    m14843a(file, "removeFileAfterReadFail");
                }
                m14834h(file);
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            z = false;
        }
    }

    /* renamed from: a */
    private InterfaceC2625k2 m14813a() {
        if (((Boolean) this.f25805b.m14652a(C2548c5.f23856z3)).booleanValue()) {
            try {
                return new C2607i4(this.f25805b);
            } catch (Throwable th) {
                if (C2803p.m15039a()) {
                    this.f25806c.m15051a("FileManager", "Error instantiating OkHttpLoader, falling back to HttpUrlConnectionLoader", th);
                }
                this.f25805b.m14617E().m14049a("FileManager", "instantiateOkHttpLoader", th);
            }
        }
        return new C2635l2(this.f25805b);
    }

    /* renamed from: c */
    private boolean m14829c(File file) {
        boolean contains;
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f25807d) {
            contains = this.f25808e.contains(absolutePath);
        }
        return contains;
    }

    /* renamed from: b */
    public void m14848b(Context context) {
        if (this.f25805b.m14622G0()) {
            if (C2803p.m15039a()) {
                this.f25806c.m15050a("FileManager", "Compacting cache...");
            }
            long m14812a = m14812a(context);
            boolean m14820a = m14820a(m14812a, context);
            if (((Boolean) this.f25805b.m14652a(C2548c5.f23639b1)).booleanValue()) {
                StringBuilder sb = new StringBuilder("cache_size_megabytes=");
                sb.append(m14820a ? 0L : m14811a(m14812a));
                this.f25805b.m14716x0().m12568d(C2595h2.f24299f, CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, sb.toString()));
            }
        }
    }

    /* renamed from: c */
    private List m14828c(Context context) {
        File[] listFiles;
        File m14830d = m14830d(context);
        if (m14830d.isDirectory() && (listFiles = m14830d.listFiles()) != null) {
            return Arrays.asList(listFiles);
        }
        return Collections.EMPTY_LIST;
    }

    /* renamed from: a */
    public File m14836a(String str, Context context) {
        return m14814a(str, true, context);
    }

    /* renamed from: e */
    public void m14854e(Context context) {
        try {
            m14836a(".nomedia", context);
            File file = new File(m14830d(context), ".nomedia");
            if (m14844a(file)) {
                return;
            }
            if (C2803p.m15039a()) {
                this.f25806c.m15050a("FileManager", "Creating .nomedia file at " + file.getAbsolutePath());
            }
            if (file.createNewFile()) {
                return;
            }
            if (C2803p.m15039a()) {
                this.f25806c.m15053b("FileManager", "Failed to create .nomedia file");
            }
            this.f25805b.m14617E().m12563a(C2595h2.f24292c1, "createNoMediaFile");
        } catch (IOException e) {
            if (C2803p.m15039a()) {
                this.f25806c.m15051a("FileManager", "Failed to create .nomedia file", e);
            }
        }
    }

    /* renamed from: a */
    private File m14814a(String str, boolean z, Context context) {
        if (!StringUtils.isValidString(str)) {
            if (C2803p.m15039a()) {
                this.f25806c.m15050a("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Looking up cached resource: ", str, this.f25806c, "FileManager");
        }
        if (str.contains(C5126m4.i.f35933K0)) {
            str = str.replace("/", "_").replace(".", "_");
        }
        File m14830d = m14830d(context);
        File file = new File(m14830d, str);
        if (!z) {
            return file;
        }
        try {
            m14830d.mkdirs();
            return file;
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25806c.m15051a("FileManager", "Unable to make cache directory at " + m14830d, th);
            }
            this.f25805b.m14617E().m14049a("FileManager", "createCacheDir", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14826b(AbstractC2770b abstractC2770b, Context context) {
        if (abstractC2770b.mo14251n0() == null) {
            return;
        }
        m14833g(m14836a(abstractC2770b.mo14251n0().getLastPathSegment(), context));
    }

    /* renamed from: c */
    public boolean m14851c(String str, Context context) {
        if (this.f25809f) {
            return m14849b(str, context);
        }
        boolean z = false;
        File m14814a = m14814a(str, false, context);
        if (!m14832e(m14814a)) {
            return false;
        }
        if (m14814a.exists() && !m14814a.isDirectory()) {
            z = true;
        }
        m14834h(m14814a);
        return z;
    }

    /* renamed from: d */
    public void m14852d(AbstractC2770b abstractC2770b, Context context) {
        this.f25805b.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25805b, false, "removeCachedVideoResourceForAd", new RunnableC13189tA2(this, abstractC2770b, context, 1)), C2609i6.b.CACHING);
    }

    /* renamed from: b */
    private String m14825b(File file) {
        try {
            boolean exists = file.exists();
            boolean isDirectory = file.isDirectory();
            String[] list = file.list();
            boolean z = false;
            boolean z2 = isDirectory && list != null && list.length == 0;
            File parentFile = file.getParentFile();
            boolean z3 = parentFile != null && parentFile.exists();
            if (z3 && parentFile.canWrite()) {
                z = true;
            }
            return "fileExists: " + exists + "\nisDirectory: " + isDirectory + "\nisEmptyDirectory: " + z2 + "\nparentDirectoryExists: " + z3 + "\nisParentDirectoryWritable: " + z;
        } catch (Throwable th) {
            return "Error retrieving file deletion failure reason: " + th;
        }
    }

    /* renamed from: d */
    private void m14831d(File file) {
        String absolutePath = file.getAbsolutePath();
        synchronized (this.f25807d) {
            boolean add = this.f25808e.add(absolutePath);
            while (!add) {
                try {
                    this.f25807d.wait();
                    add = this.f25808e.add(absolutePath);
                } catch (InterruptedException e) {
                    if (C2803p.m15039a()) {
                        this.f25806c.m15051a("FileManager", "Lock '" + absolutePath + "' interrupted", e);
                    }
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /* renamed from: b */
    private long m14824b() {
        long longValue = ((Long) this.f25805b.m14652a(C2548c5.f23439C0)).longValue();
        if (longValue >= 0) {
            return longValue;
        }
        return -1L;
    }

    /* renamed from: d */
    private File m14830d(Context context) {
        return new File(context.getFilesDir(), "al");
    }

    /* renamed from: b */
    public boolean m14849b(String str, Context context) {
        return m14844a(m14814a(str, false, context));
    }

    /* renamed from: a */
    public String m14840a(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = inputStream.read(bArr, 0, 8192);
                    if (read >= 0) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString(Constants.ENCODING);
                        byteArrayOutputStream.close();
                        return byteArrayOutputStream2;
                    }
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f25806c.m15052a("FileManager", th);
            this.f25805b.m14617E().m14049a("FileManager", "readInputStreamAsString", th);
            return null;
        }
    }

    /* renamed from: a */
    public boolean m14846a(InputStream inputStream, File file, boolean z) {
        return m14823a(inputStream, file, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x0282 A[Catch: all -> 0x0288, TRY_LEAVE, TryCatch #7 {all -> 0x0288, blocks: (B:185:0x027c, B:187:0x0282), top: B:184:0x027c }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127 A[Catch: all -> 0x012d, TryCatch #10 {all -> 0x012d, blocks: (B:56:0x0121, B:58:0x0127, B:59:0x0130), top: B:55:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0145  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m14823a(java.io.InputStream r20, java.io.File r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C2784n.m14823a(java.io.InputStream, java.io.File, boolean, boolean):boolean");
    }

    /* renamed from: a */
    public boolean m14845a(File file, String str, String str2, List list, int i, String str3, Map map) {
        return m14821a(file, str, str2, list, true, i, str3, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private boolean m14821a(File file, String str, String str2, List list, boolean z, int i, String str3, Map map) {
        String str4 = str;
        HashMap<String, String> hashMap = CollectionUtils.hashMap("url", str4);
        String str5 = str2;
        CollectionUtils.putStringIfValid("source", str5, hashMap);
        Map map2 = map;
        hashMap.putAll(map2);
        this.f25805b.m14683g().m12568d(C2595h2.f24262O, hashMap);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = 1;
        while (i2 <= i) {
            if (m14822a(file, str4, str5, list, z, str3, map2)) {
                m14819a(true, str, str2, i2, elapsedRealtime, map);
                return true;
            }
            i2++;
            str4 = str;
            str5 = str2;
            map2 = map;
        }
        m14819a(false, str, str2, i, elapsedRealtime, map);
        return false;
    }

    /* renamed from: a */
    private boolean m14822a(File file, String str, String str2, List list, boolean z, String str3, Map map) {
        File file2 = StringUtils.isValidString(str2) ? new File(file.getParentFile(), m14842a(file.getName(), str2)) : file;
        Boolean bool = (Boolean) this.f25805b.m14652a(C2548c5.f23599W0);
        if (bool.booleanValue()) {
            m14831d(file2);
        }
        if (m14844a(file2)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("File exists for ", str, this.f25806c, "FileManager");
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("url", str);
            CollectionUtils.putStringIfValid("source", str2, hashMap);
            hashMap.putAll(map);
            this.f25805b.m14683g().m12568d(C2595h2.f24264P, hashMap);
            if (((Boolean) this.f25805b.m14652a(C2548c5.f23615Y0)).booleanValue() && !file2.setLastModified(System.currentTimeMillis())) {
                if (C2803p.m15039a()) {
                    this.f25806c.m15053b("FileManager", "Failed to refresh cache TTL for " + file2.getName());
                }
                this.f25805b.m14617E().m12564a(C2595h2.f24292c1, "setLastModifiedFailed", hashMap);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            InputStream m14837a = m14837a(str, str2, list, z, map);
            try {
                if (C2803p.m15039a()) {
                    this.f25806c.m15050a("FileManager", "Caching " + file2.getAbsolutePath() + "...");
                }
                boolean m14823a = m14823a(m14837a, file2, false, bool.booleanValue());
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                Map m14815a = m14815a(file2.getAbsolutePath(), str, str2, elapsedRealtime2, map);
                if (m14823a) {
                    if (C2803p.m15039a()) {
                        this.f25806c.m15050a("FileManager", "Caching completed for " + file2);
                    }
                    m14816a(file2.length(), elapsedRealtime2, str, str3, m14815a);
                } else {
                    if (C2803p.m15039a()) {
                        this.f25806c.m15053b("FileManager", "Unable to cache " + file2.getAbsolutePath());
                    }
                    this.f25805b.m14683g().m12568d(C2595h2.f24276V, m14815a);
                }
                if (m14837a != null) {
                    m14837a.close();
                }
                if (bool.booleanValue()) {
                    m14834h(file2);
                }
                return m14823a;
            } finally {
            }
        } catch (Throwable th) {
            try {
                this.f25806c.m15052a("FileManager", th);
                this.f25805b.m14617E().m14049a("FileManager", "loadAndCacheResource", th);
                if (bool.booleanValue()) {
                    m14834h(file2);
                }
                return false;
            } finally {
                if (bool.booleanValue()) {
                    m14834h(file2);
                }
            }
        }
    }

    /* renamed from: a */
    public byte[] m14847a(String str, List list, String str2, Map map) {
        byte[] byteArray;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            InputStream m14837a = m14837a(str, (String) null, list, true, map);
            if (m14837a != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = m14837a.read(bArr);
                        if (read < 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                } finally {
                }
            } else {
                byteArray = null;
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            Map m14815a = m14815a((String) null, str, (String) null, elapsedRealtime2, map);
            if (byteArray != null) {
                m14816a(byteArray.length, elapsedRealtime2, str, str2, m14815a);
            } else {
                this.f25805b.m14683g().m12568d(C2595h2.f24276V, m14815a);
            }
            if (m14837a == null) {
                return byteArray;
            }
            m14837a.close();
            return byteArray;
        } catch (Throwable th) {
            this.f25806c.m15052a("FileManager", th);
            this.f25805b.m14617E().m14049a("FileManager", "downloadResource", th);
            return null;
        }
    }

    /* renamed from: a */
    private void m14816a(long j, long j2, String str, String str2, Map map) {
        double m15215d = AbstractC2817t7.m15215d(j2);
        double m15206c = AbstractC2817t7.m15206c(j);
        long j3 = (long) (m15206c / m15215d);
        CollectionUtils.putObjectToStringIfValid("network_throughput_kbps", Long.valueOf(j3), map);
        CollectionUtils.putObjectToStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, Double.valueOf(m15206c), map);
        this.f25805b.m14683g().m12568d(C2595h2.f24274U, map);
        this.f25805b.m14682f0().m12501b(j3, str, str2);
    }

    /* renamed from: a */
    private Map m14815a(String str, String str2, String str3, long j, Map map) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap("url", str2);
        CollectionUtils.putStringIfValid("path", str, hashMap);
        CollectionUtils.putStringIfValid("source", str3, hashMap);
        CollectionUtils.putObjectToStringIfValid("duration_ms", Long.valueOf(j), hashMap);
        hashMap.putAll(map);
        return hashMap;
    }

    /* renamed from: a */
    private void m14819a(boolean z, String str, String str2, int i, long j, Map map) {
        C2595h2 c2595h2 = z ? C2595h2.f24266Q : C2595h2.f24268R;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        HashMap hashMap = new HashMap(3);
        hashMap.put("attempt_number", Integer.toString(i));
        hashMap.put("url", str);
        hashMap.put("duration_ms", String.valueOf(elapsedRealtime));
        CollectionUtils.putStringIfValid("source", str2, hashMap);
        hashMap.putAll(map);
        this.f25805b.m14683g().m12568d(c2595h2, hashMap);
    }

    /* renamed from: a */
    public InputStream m14837a(String str, String str2, List list, boolean z, Map map) {
        if (z && !AbstractC2817t7.m15189a(str, list)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Domain is not whitelisted, skipping precache for url: ", str, this.f25806c, "FileManager");
            }
            return null;
        }
        String httpsString = StringUtils.toHttpsString(str);
        if (C2803p.m15039a()) {
            this.f25806c.m15050a("FileManager", "Loading " + httpsString + "...");
        }
        HashMap<String, String> hashMap = CollectionUtils.hashMap("url", httpsString);
        CollectionUtils.putStringIfValid("source", str2, hashMap);
        hashMap.putAll(map);
        this.f25805b.m14683g().m12568d(C2595h2.f24270S, hashMap);
        try {
            return this.f25810g.mo12618a(httpsString, str2, map);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25806c.m15051a("FileManager", "Error loading " + httpsString, th);
            }
            this.f25805b.m14617E().m14053a("FileManager", "loadResource", th, CollectionUtils.hashMap("url", httpsString));
            return null;
        }
    }

    /* renamed from: a */
    public String m14842a(String str, String str2) {
        return AbstractC8323vk.m35212w(str, ".", str2);
    }

    /* renamed from: a */
    public int m14835a(String str, AbstractC2770b abstractC2770b) {
        List m14340W = abstractC2770b.m14340W();
        if (abstractC2770b.m14321M0() || m14340W.contains(str)) {
            return abstractC2770b.m14304C();
        }
        return 1;
    }

    /* renamed from: a */
    public String m14841a(String str) {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    /* renamed from: a */
    public String m14838a(Context context, String str, String str2, List list, boolean z, int i, String str3, Map map) {
        return m14839a(context, str, str2, list, z, false, i, str3, map);
    }

    /* renamed from: a */
    public String m14839a(Context context, String str, String str2, List list, boolean z, boolean z2, int i, String str3, Map map) {
        if (!StringUtils.isValidString(str)) {
            if (C2803p.m15039a()) {
                this.f25806c.m15050a("FileManager", "Nothing to cache, skipping...");
            }
            this.f25805b.m14617E().m12563a(C2595h2.f24292c1, "cacheResource");
            return null;
        }
        String m15152a = AbstractC2817t7.m15152a(Uri.parse(str), str2, this.f25805b);
        File m14836a = m14836a(m15152a, context);
        if (!m14821a(m14836a, str, (String) null, list, z, i, str3, map)) {
            return null;
        }
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Caching succeeded for file ", m15152a, this.f25806c, "FileManager");
        }
        return z2 ? Uri.fromFile(m14836a).toString() : m15152a;
    }

    /* renamed from: a */
    private long m14812a(Context context) {
        boolean z;
        long m14824b = m14824b();
        boolean z2 = m14824b != -1;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List m14674c = this.f25805b.m14674c(C2548c5.f23479H0);
        long j = 0;
        for (File file : m14828c(context)) {
            if (!z2 || m14674c.contains(file.getName()) || m14829c(file) || seconds - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) <= m14824b) {
                z = false;
            } else {
                if (C2803p.m15039a()) {
                    this.f25806c.m15050a("FileManager", "File " + file.getName() + " has expired, removing...");
                }
                z = m14833g(file);
            }
            if (!z) {
                j += file.length();
            }
        }
        return j;
    }

    /* renamed from: a */
    private boolean m14820a(long j, Context context) {
        long intValue = ((Integer) this.f25805b.m14652a(C2548c5.f23447D0)).intValue();
        if (intValue == -1) {
            if (C2803p.m15039a()) {
                this.f25806c.m15050a("FileManager", "Cache has no maximum size set; skipping drop...");
            }
            return false;
        }
        if (m14811a(j) > intValue) {
            if (C2803p.m15039a()) {
                this.f25806c.m15050a("FileManager", "Cache has exceeded maximum size; dropping...");
            }
            Iterator it = m14828c(context).iterator();
            while (it.hasNext()) {
                m14833g((File) it.next());
            }
            return true;
        }
        if (C2803p.m15039a()) {
            this.f25806c.m15050a("FileManager", "Cache is present but under size limit; not dropping...");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14817a(AbstractC2770b abstractC2770b, Context context) {
        Iterator it = new ArrayList(abstractC2770b.m14383m().keySet()).iterator();
        while (it.hasNext()) {
            m14833g(m14836a(Uri.parse((String) it.next()).getLastPathSegment(), context));
        }
        Uri mo14251n0 = abstractC2770b.mo14251n0();
        if (mo14251n0 != null) {
            m14833g(m14836a(mo14251n0.getLastPathSegment(), context));
        }
    }

    /* renamed from: a */
    public void m14843a(File file, String str) {
        if (C2803p.m15039a()) {
            this.f25806c.m15050a("FileManager", "Removing file " + file.getName() + " for source " + str + ".");
        }
        try {
            if (file.delete()) {
                return;
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("path", file.getAbsolutePath());
            hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, m14825b(file));
            this.f25805b.m14617E().m12564a(C2595h2.f24292c1, str, hashMap);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25806c.m15051a("FileManager", "Failed to remove file " + file.getName() + " from filesystem after failed operation.", th);
            }
            this.f25805b.m14617E().m14049a("FileManager", str, th);
        }
    }

    /* renamed from: a */
    private long m14811a(long j) {
        return j / 1048576;
    }

    /* renamed from: a */
    public boolean m14844a(File file) {
        return (file == null || !file.exists() || file.isDirectory()) ? false : true;
    }
}
