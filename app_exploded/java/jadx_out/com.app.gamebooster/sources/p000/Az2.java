package p000;

import android.os.Process;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;
import org.apache.commons.net.imap.IMAPSClient;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Az2 extends Thread implements InterfaceC12824qx2 {

    /* renamed from: j */
    public static final SecureRandom f731j = new SecureRandom();

    /* renamed from: a */
    public final int f732a;

    /* renamed from: b */
    public String f733b;

    /* renamed from: e */
    public Boolean f736e;

    /* renamed from: h */
    public String f739h;

    /* renamed from: i */
    public WebSocket f740i;

    /* renamed from: c */
    public boolean f734c = false;

    /* renamed from: d */
    public long f735d = 0;

    /* renamed from: f */
    public boolean f737f = false;

    /* renamed from: g */
    public boolean f738g = false;

    public Az2(int i, String str) {
        m405e().getBytes();
        this.f732a = i;
        this.f733b = str.replace(AbstractC5606d.f39678u, "");
        this.f736e = Boolean.FALSE;
    }

    /* renamed from: e */
    public static String m405e() {
        StringBuilder sb = new StringBuilder(4096);
        for (int i = 0; i < 4096; i++) {
            sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(f731j.nextInt(62)));
        }
        return sb.toString();
    }

    /* renamed from: f */
    public static void m406f(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C12658pw2(8));
                TrustManager[] trustManagerArr = {new C12984rw2(9)};
                SSLContext sSLContext = SSLContext.getInstance(IMAPSClient.DEFAULT_PROTOCOL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: a */
    public final void mo408a() {
        this.f737f = true;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: b */
    public final void mo409b() {
        this.f736e = Boolean.TRUE;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: c */
    public final boolean mo410c() {
        return this.f734c;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: d */
    public final boolean mo411d() {
        return this.f738g;
    }

    /* renamed from: g */
    public final void m412g() {
        OkHttpClient okHttpClient = new OkHttpClient();
        this.f740i = okHttpClient.newWebSocket(new Request.Builder().url("wss://" + this.f733b + "/server-ws/").build(), new C13156sz2(this));
        okHttpClient.dispatcher().executorService().shutdown();
    }

    /* renamed from: h */
    public final void m413h() {
        HttpURLConnection httpURLConnection;
        int i = this.f732a;
        try {
            this.f739h = UUID.randomUUID().toString();
            this.f735d = 0L;
            m412g();
            Thread.sleep(1000L);
            String str = AbstractC5606d.f39678u + this.f733b + "/server-http/upload-ws?a=" + System.currentTimeMillis();
            EDebug.m27038l("UploadWorkerThread::startTest() -> " + str + " | " + Thread.currentThread().getName() + " " + Process.myTid());
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setFixedLengthStreamingMode(1048576000);
            httpURLConnection.setRequestProperty("sc-client-id", this.f739h);
            m406f(httpURLConnection);
            this.f738g = true;
            while (!this.f737f) {
                EDebug.m27038l("#" + i + " Waiting for a command...");
                try {
                    Thread.sleep(10L);
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            EDebug.m27039l("Connected:%d:%s", Integer.valueOf(i), this.f733b);
            byte[] bytes = m405e().getBytes();
            long currentTimeMillis = System.currentTimeMillis();
            do {
                outputStream.write(bytes, 0, 4096);
                outputStream.flush();
            } while (!this.f736e.booleanValue());
            EDebug.m27039l("run:Break:%d:%s|%d", Integer.valueOf(i), this.f733b, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
        if (this.f736e.booleanValue()) {
            httpURLConnection.getResponseCode();
            EDebug.m27039l("run:Stop:%d:%s", Integer.valueOf(i), this.f733b);
            EDebug.m27038l("UploadWorkerThread STOP -> " + Thread.currentThread().getName() + " " + Process.myTid());
            this.f734c = true;
            return;
        }
        if (i == -1) {
            throw new Exception("RECURSIVE CALL FOR -1 THREAD");
        }
        String str2 = this.f733b;
        if (str2.contains("&retry=")) {
            str2 = str2.substring(0, str2.lastIndexOf("&retry="));
        }
        this.f733b = str2 + "&retry=" + UUID.randomUUID().toString();
        EDebug.m27039l("!!! run RECURSIVE CALL %d|%s", Integer.valueOf(i), this.f733b);
        httpURLConnection.disconnect();
        m413h();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        m413h();
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: a */
    public final synchronized long mo407a() {
        return this.f735d;
    }
}
