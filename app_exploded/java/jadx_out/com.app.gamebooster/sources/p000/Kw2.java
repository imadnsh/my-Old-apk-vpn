package p000;

import android.os.Process;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.ironsource.C3335Cc;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.imap.IMAPSClient;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Kw2 extends Thread {

    /* renamed from: g */
    public static Long f8282g = 0L;

    /* renamed from: h */
    public static int f8283h = 0;

    /* renamed from: a */
    public final int f8284a;

    /* renamed from: b */
    public String f8285b;

    /* renamed from: c */
    public boolean f8286c = false;

    /* renamed from: d */
    public long f8287d = 0;

    /* renamed from: e */
    public Boolean f8288e;

    /* renamed from: f */
    public String f8289f;

    public Kw2(int i, String str) {
        Boolean bool = Boolean.FALSE;
        this.f8289f = "";
        this.f8284a = i;
        this.f8285b = str;
        this.f8288e = bool;
    }

    /* renamed from: a */
    public static Long m4209a() {
        return f8282g;
    }

    /* renamed from: b */
    public static void m4210b(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C12658pw2(0));
                TrustManager[] trustManagerArr = {new C12984rw2(1)};
                SSLContext sSLContext = SSLContext.getInstance(IMAPSClient.DEFAULT_PROTOCOL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i = this.f8284a;
        try {
            EDebug.m27039l("run:Start:%d:%s", Integer.valueOf(i), this.f8285b);
            long currentTimeMillis = System.currentTimeMillis();
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f8285b).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(false);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setRequestMethod(C3335Cc.f28222a);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Connection", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
            m4210b(httpURLConnection);
            try {
                String headerField = httpURLConnection.getHeaderField("CF-Cache-Status");
                this.f8289f = headerField;
                if (headerField != null && !headerField.isEmpty()) {
                    Rx2.f13543a += this.f8289f + ";";
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            try {
                f8283h = httpURLConnection.getResponseCode();
                InputStream inputStream = httpURLConnection.getInputStream();
                f8282g = Long.valueOf(System.currentTimeMillis() - currentTimeMillis);
                EDebug.m27039l("Connected:%d:%s", Integer.valueOf(i), this.f8285b);
                byte[] bArr = new byte[4096];
                do {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    } else {
                        this.f8287d += read;
                    }
                } while (!this.f8288e.booleanValue());
                inputStream.close();
            } catch (Exception unused) {
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                throw th;
            }
            httpURLConnection.disconnect();
            if (!this.f8288e.booleanValue()) {
                if (i == -1) {
                    throw new Exception("RECURSIVE CALL FOR -1 THREAD");
                }
                String str = this.f8285b;
                if (str.contains("&retry=")) {
                    str = str.substring(0, str.lastIndexOf("&retry="));
                }
                this.f8285b = str + "&retry=" + UUID.randomUUID().toString();
                run();
            }
        } catch (Exception unused2) {
        }
        EDebug.m27039l("run:Stop:%d:%s", Integer.valueOf(i), this.f8285b);
        EDebug.m27038l("DownloadWorkerThread STOP -> " + Thread.currentThread().getName() + " " + Process.myTid());
        this.f8286c = true;
    }
}
