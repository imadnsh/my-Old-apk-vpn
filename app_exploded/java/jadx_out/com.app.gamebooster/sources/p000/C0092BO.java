package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import com.ironsource.C3335Cc;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: BO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0092BO extends AbstractC7696mm {

    /* renamed from: e */
    public final boolean f1017e;

    /* renamed from: f */
    public final int f1018f;

    /* renamed from: g */
    public final int f1019g;

    /* renamed from: h */
    public final C10251bA2 f1020h;

    /* renamed from: i */
    public final C10251bA2 f1021i;

    /* renamed from: j */
    public C1221SJ f1022j;

    /* renamed from: k */
    public HttpURLConnection f1023k;

    /* renamed from: l */
    public InputStream f1024l;

    /* renamed from: m */
    public boolean f1025m;

    /* renamed from: n */
    public int f1026n;

    /* renamed from: o */
    public long f1027o;

    /* renamed from: p */
    public long f1028p;

    public C0092BO(int i, int i2, boolean z, C10251bA2 c10251bA2) {
        super(true);
        this.f1018f = i;
        this.f1019g = i2;
        this.f1017e = z;
        this.f1020h = c10251bA2;
        this.f1021i = new C10251bA2(16);
    }

    /* renamed from: r */
    public static void m524r(HttpURLConnection httpURLConnection, long j) {
        if (httpURLConnection == null || Util.SDK_INT > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) Assertions.checkNotNull(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        try {
            InputStream inputStream = this.f1024l;
            if (inputStream != null) {
                long j = this.f1027o;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.f1028p;
                }
                m524r(this.f1023k, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new HttpDataSource$HttpDataSourceException(e, 2000, 3);
                }
            }
        } finally {
            this.f1024l = null;
            m525n();
            if (this.f1025m) {
                this.f1025m = false;
                m32532k();
            }
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f1023k;
        return httpURLConnection == null ? C11896lG1.f51448g : new C0026AO(httpURLConnection.getHeaderFields());
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.f1023k;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* renamed from: n */
    public final void m525n() {
        HttpURLConnection httpURLConnection = this.f1023k;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.m10129e("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f1023k = null;
        }
    }

    /* renamed from: o */
    public final URL m526o(URL url, String str) {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !C5614g.f40092e.equals(protocol)) {
                throw new HttpDataSource$HttpDataSourceException(AbstractC8323vk.m35202m("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.f1017e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e) {
            throw new HttpDataSource$HttpDataSourceException(e, 2001, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0125 A[Catch: IOException -> 0x0130, TRY_LEAVE, TryCatch #4 {IOException -> 0x0130, blocks: (B:19:0x011d, B:21:0x0125), top: B:18:0x011d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    @Override // p000.InterfaceC0955OJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long open(p000.C1221SJ r27) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0092BO.open(SJ):long");
    }

    /* renamed from: p */
    public final HttpURLConnection m527p(C1221SJ c1221sj) {
        HttpURLConnection m528q;
        URL url = new URL(c1221sj.f13780a.toString());
        int i = c1221sj.f13782c;
        byte[] bArr = c1221sj.f13783d;
        long j = c1221sj.f13785f;
        long j2 = c1221sj.f13786g;
        int i2 = 1;
        int i3 = 0;
        boolean z = (c1221sj.f13788i & 1) == 1;
        if (!this.f1017e) {
            return m528q(url, i, bArr, j, j2, z, true, c1221sj.f13784e);
        }
        while (true) {
            int i4 = i3 + 1;
            if (i3 > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException(AbstractC9327Mm1.m4805l(i4, "Too many redirects: ")), 2001, 1);
            }
            m528q = m528q(url, i, bArr, j, j2, z, false, c1221sj.f13784e);
            int responseCode = m528q.getResponseCode();
            String headerField = m528q.getHeaderField("Location");
            if ((i == i2 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                m528q.disconnect();
                url = m526o(url, headerField);
            } else {
                if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                m528q.disconnect();
                url = m526o(url, headerField);
                bArr = null;
                i = 1;
            }
            i3 = i4;
            i2 = 1;
        }
        return m528q;
    }

    /* renamed from: q */
    public final HttpURLConnection m528q(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) {
        String sb;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f1018f);
        httpURLConnection.setReadTimeout(this.f1019g);
        HashMap hashMap = new HashMap();
        C10251bA2 c10251bA2 = this.f1020h;
        if (c10251bA2 != null) {
            hashMap.putAll(c10251bA2.m10601M());
        }
        hashMap.putAll(this.f1021i.m10601M());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = AbstractC9000Gl0.f5221a;
        if (j == 0 && j2 == -1) {
            sb = null;
        } else {
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "bytes=", "-");
            if (j2 != -1) {
                m4815v.append((j + j2) - 1);
            }
            sb = m4815v.toString();
        }
        if (sb != null) {
            httpURLConnection.setRequestProperty("Range", sb);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        int i2 = C1221SJ.f13779j;
        if (i == 1) {
            str = C3335Cc.f28222a;
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.f1027o;
            if (j != -1) {
                long j2 = j - this.f1028p;
                if (j2 == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j2);
            }
            int read = ((InputStream) Util.castNonNull(this.f1024l)).read(bArr, i, i2);
            if (read != -1) {
                this.f1028p += read;
                m32531j(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            throw HttpDataSource$HttpDataSourceException.m10144a(e, 2);
        }
    }

    /* renamed from: s */
    public final void m529s(long j) {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int read = ((InputStream) Util.castNonNull(this.f1024l)).read(bArr, 0, (int) Math.min(j, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), 2000, 1);
            }
            if (read == -1) {
                throw new HttpDataSource$HttpDataSourceException();
            }
            j -= read;
            m32531j(read);
        }
    }
}
