package com.safedk.android.internal;

import android.support.annotation.NonNull;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* renamed from: com.safedk.android.internal.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5653f extends InputStream {

    /* renamed from: a */
    private static final String f41033a = "SafeDKInputStream";

    /* renamed from: b */
    private final boolean f41034b;

    /* renamed from: c */
    private final String f41035c;

    /* renamed from: d */
    private final String f41036d;

    /* renamed from: e */
    private final InputStream f41037e;

    /* renamed from: j */
    private Map<String, List<String>> f41042j;

    /* renamed from: l */
    private HttpURLConnection f41044l;

    /* renamed from: g */
    private boolean f41039g = false;

    /* renamed from: h */
    private boolean f41040h = false;

    /* renamed from: i */
    private int f41041i = 0;

    /* renamed from: k */
    private ByteArrayOutputStream f41043k = new ByteArrayOutputStream();

    /* renamed from: f */
    private final long f41038f = System.currentTimeMillis();

    public C5653f(String str, String str2, InputStream inputStream, Map<String, List<String>> map, boolean z) {
        this.f41035c = str;
        this.f41036d = str2;
        this.f41037e = inputStream;
        this.f41042j = map;
        this.f41034b = z;
    }

    /* renamed from: a */
    public void m26746a(HttpURLConnection httpURLConnection) {
        this.f41044l = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f41037e == null) {
            return 0;
        }
        int read = this.f41037e.read();
        if (read >= 0) {
            try {
                this.f41043k.write(read);
            } catch (Throwable th) {
                try {
                    Logger.m26790e(f41033a, th.getMessage());
                } catch (Throwable th2) {
                }
            }
        }
        return read;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] b) throws IOException {
        if (this.f41037e == null) {
            return 0;
        }
        int read = this.f41037e.read(b);
        m26739a(b, 0, read);
        return read;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] b, int off, int len) throws IOException {
        if (this.f41037e != null) {
            int read = this.f41037e.read(b, off, len);
            m26739a(b, off, read);
            return read;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.f41037e != null) {
            return this.f41037e.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public long skip(long n) throws IOException {
        if (this.f41037e != null) {
            return this.f41037e.skip(n);
        }
        return 0L;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f41037e != null) {
            this.f41037e.reset();
        }
    }

    /* renamed from: a */
    private int m26738a(ByteArrayOutputStream byteArrayOutputStream) {
        if (byteArrayOutputStream != null) {
            return byteArrayOutputStream.size();
        }
        return 0;
    }

    /* renamed from: b */
    private void m26741b() {
        int read;
        do {
            try {
                read = this.f41037e.read();
                if (read > 0) {
                    this.f41043k.write(read);
                }
            } catch (Exception e) {
                Logger.m26788d(f41033a, "read all before close - exception= ", e.getMessage());
                return;
            }
        } while (read > 0);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            try {
                if (this.f41037e != null) {
                    m26741b();
                    int m26738a = m26738a(this.f41043k);
                    int m26743c = m26743c(this.f41042j);
                    if (m26743c != m26738a && !this.f41040h) {
                        if (m26743c > -1) {
                            Logger.m26788d(f41033a, "Attempt to close the stream, ", this, ", before reading all of it has been made! amount read: ", Integer.valueOf(m26738a), ", content size: ", Integer.valueOf(m26743c), " sdk: ", this.f41035c);
                        }
                    }
                    Logger.m26788d(f41033a, "closing the stream, ", this, ", with amount read: ", Integer.valueOf(m26738a));
                    this.f41037e.close();
                }
            } catch (Throwable th) {
                Logger.m26788d(f41033a, "Exception closing input stream : ", th.getMessage(), th);
            }
        } finally {
            m26745a("sc");
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        if (this.f41037e != null) {
            return this.f41037e.markSupported();
        }
        return false;
    }

    /* renamed from: a */
    public void m26744a() {
        if (!this.f41039g) {
            m26745a("cd");
        }
    }

    /* renamed from: a */
    private void m26739a(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            try {
                if (this.f41043k != null) {
                    this.f41043k.write(bArr, i, i2);
                }
            } catch (Throwable th) {
                try {
                    Logger.m26790e(f41033a, th.getMessage(), th);
                    return;
                } catch (Throwable th2) {
                    return;
                }
            }
        }
        if (m26742b(this.f41042j) && i2 == -1) {
            m26745a("sr-lc");
        }
        if (this.f41034b && this.f41043k != null) {
            int m26743c = m26743c(this.f41042j);
            int size = this.f41043k.size();
            if (m26743c > -1) {
                if (m26743c == size) {
                    m26745a("sr-cs");
                }
            } else if (m26740a(this.f41042j) && i2 < this.f41041i) {
                m26745a("sr-rb");
            }
            this.f41041i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0 A[Catch: Throwable -> 0x00c6, TRY_LEAVE, TryCatch #1 {Throwable -> 0x00c6, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x000e, B:11:0x0017, B:14:0x001c, B:16:0x0029, B:18:0x003a, B:20:0x0042, B:22:0x004e, B:27:0x005b, B:31:0x0066, B:34:0x00b7, B:36:0x00c0, B:39:0x0072, B:41:0x009b, B:42:0x00b5, B:43:0x00ab, B:45:0x0052), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b A[Catch: Throwable -> 0x00c6, TryCatch #1 {Throwable -> 0x00c6, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x000e, B:11:0x0017, B:14:0x001c, B:16:0x0029, B:18:0x003a, B:20:0x0042, B:22:0x004e, B:27:0x005b, B:31:0x0066, B:34:0x00b7, B:36:0x00c0, B:39:0x0072, B:41:0x009b, B:42:0x00b5, B:43:0x00ab, B:45:0x0052), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab A[Catch: Throwable -> 0x00c6, TryCatch #1 {Throwable -> 0x00c6, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x000e, B:11:0x0017, B:14:0x001c, B:16:0x0029, B:18:0x003a, B:20:0x0042, B:22:0x004e, B:27:0x005b, B:31:0x0066, B:34:0x00b7, B:36:0x00c0, B:39:0x0072, B:41:0x009b, B:42:0x00b5, B:43:0x00ab, B:45:0x0052), top: B:2:0x0002 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m26745a(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 1
            r1 = 0
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r2 = r11.f41042j     // Catch: java.lang.Throwable -> Lc6
            boolean r2 = m26742b(r2)     // Catch: java.lang.Throwable -> Lc6
            if (r2 != 0) goto L17
            java.io.ByteArrayOutputStream r2 = r11.f41043k     // Catch: java.lang.Throwable -> Lc6
            if (r2 == 0) goto L17
            java.io.ByteArrayOutputStream r2 = r11.f41043k     // Catch: java.lang.Throwable -> Lc6
            int r2 = r2.size()     // Catch: java.lang.Throwable -> Lc6
            if (r2 != 0) goto L17
            return
        L17:
            boolean r2 = r11.f41039g     // Catch: java.lang.Throwable -> Lc6
            if (r2 == 0) goto L1c
            return
        L1c:
            r11.f41039g = r0     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r2 = r11.f41035c     // Catch: java.lang.Throwable -> Lc6
            com.safedk.android.analytics.brandsafety.creatives.b r2 = com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.m25940k(r2)     // Catch: java.lang.Throwable -> Lc6
            if (r2 == 0) goto L36
            com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration r3 = com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration.SUPPORTS_GZIP_CONTENT     // Catch: java.lang.Throwable -> Lc6
            boolean r3 = r2.m25998b(r3)     // Catch: java.lang.Throwable -> Lc6
            com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration r4 = com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration.SHOULD_ADD_BYTE_ARRAY_AS_PARAM_ON_AD_FETCHED     // Catch: java.lang.Throwable -> Lc6
            boolean r2 = r2.m25998b(r4)     // Catch: java.lang.Throwable -> Lc6
            goto L38
        L36:
            r2 = 0
            r3 = 0
        L38:
            if (r3 == 0) goto L52
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r3 = r11.f41042j     // Catch: java.lang.Throwable -> Lc6
            boolean r3 = m26740a(r3)     // Catch: java.lang.Throwable -> Lc6
            if (r3 == 0) goto L52
            java.io.ByteArrayOutputStream r3 = r11.f41043k     // Catch: java.lang.Throwable -> Lc6
            byte[] r3 = r3.toByteArray()     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r3 = com.safedk.android.utils.C5661c.m26830a(r3)     // Catch: java.lang.Throwable -> Lc6
            if (r3 != 0) goto L51
            r11.f41039g = r1     // Catch: java.lang.Throwable -> Lc6
            return
        L51:
            goto L58
        L52:
            java.io.ByteArrayOutputStream r3 = r11.f41043k     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lc6
        L58:
            r6 = r3
            if (r6 == 0) goto L64
            int r3 = r6.length()     // Catch: java.lang.Throwable -> Lc6
            if (r3 != 0) goto L62
            goto L64
        L62:
            r3 = 0
            goto L66
        L64:
            r3 = 1
        L66:
            java.lang.String r4 = r11.f41035c     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r5 = "com.inneractive"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> Lc6
            if (r4 == 0) goto L72
            if (r3 != 0) goto Lb7
        L72:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc6
            r3.<init>()     // Catch: java.lang.Throwable -> Lc6
            long r4 = r11.f41038f     // Catch: java.lang.Throwable -> Lc6
            r3.append(r4)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r4 = ";"
            r3.append(r4)     // Catch: java.lang.Throwable -> Lc6
            r3.append(r12)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r12 = ";"
            r3.append(r12)     // Catch: java.lang.Throwable -> Lc6
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc6
            long r7 = r11.f41038f     // Catch: java.lang.Throwable -> Lc6
            r12 = 0
            long r9 = r4 - r7
            r3.append(r9)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r9 = r3.toString()     // Catch: java.lang.Throwable -> Lc6
            if (r2 == 0) goto Lab
            java.lang.String r4 = r11.f41035c     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r5 = r11.f41036d     // Catch: java.lang.Throwable -> Lc6
            java.io.ByteArrayOutputStream r12 = r11.f41043k     // Catch: java.lang.Throwable -> Lc6
            byte[] r7 = r12.toByteArray()     // Catch: java.lang.Throwable -> Lc6
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r8 = r11.f41042j     // Catch: java.lang.Throwable -> Lc6
            com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.m25898a(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lc6
            goto Lb5
        Lab:
            java.lang.String r4 = r11.f41035c     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r5 = r11.f41036d     // Catch: java.lang.Throwable -> Lc6
            r7 = 0
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r8 = r11.f41042j     // Catch: java.lang.Throwable -> Lc6
            com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.m25898a(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lc6
        Lb5:
            r11.f41040h = r0     // Catch: java.lang.Throwable -> Lc6
        Lb7:
            r12 = 0
            r11.f41043k = r12     // Catch: java.lang.Throwable -> Lc6
            r11.f41042j = r12     // Catch: java.lang.Throwable -> Lc6
            java.net.HttpURLConnection r12 = r11.f41044l     // Catch: java.lang.Throwable -> Lc6
            if (r12 == 0) goto Lc5
            java.net.HttpURLConnection r12 = r11.f41044l     // Catch: java.lang.Throwable -> Lc6
            com.safedk.android.internal.partials.NetworkBridge.disposeOfConnectionToStreamMapping(r12)     // Catch: java.lang.Throwable -> Lc6
        Lc5:
            goto Ld6
        Lc6:
            r12 = move-exception
            java.lang.String r2 = "SafeDKInputStream"
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r12 = r12.getMessage()     // Catch: java.lang.Throwable -> Ld5
            r0[r1] = r12     // Catch: java.lang.Throwable -> Ld5
            com.safedk.android.utils.Logger.m26790e(r2, r0)     // Catch: java.lang.Throwable -> Ld5
            goto Ld6
        Ld5:
            r12 = move-exception
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.internal.C5653f.m26745a(java.lang.String):void");
    }

    /* renamed from: a */
    private static boolean m26740a(Map<String, List<String>> map) {
        List<String> list;
        return (map == null || (list = map.get("Content-Encoding")) == null || !list.contains("gzip")) ? false : true;
    }

    /* renamed from: b */
    private static boolean m26742b(Map<String, List<String>> map) {
        List<String> list;
        return (map == null || (list = map.get("Transfer-Encoding")) == null || !list.contains("chunked")) ? false : true;
    }

    /* renamed from: c */
    private static int m26743c(Map<String, List<String>> map) {
        List<String> list;
        if (map != null && (list = map.get("Content-Length")) != null) {
            return Integer.parseInt(list.get(0));
        }
        return -1;
    }
}
