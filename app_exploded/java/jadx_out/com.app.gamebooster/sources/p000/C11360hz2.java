package p000;

import android.os.Process;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.safedk.android.utils.C5672n;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import org.apache.commons.net.imap.IMAPSClient;

/* renamed from: hz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11360hz2 extends Thread implements InterfaceC12824qx2 {

    /* renamed from: j */
    public static final SecureRandom f46748j = new SecureRandom();

    /* renamed from: a */
    public final int f46749a;

    /* renamed from: b */
    public String f46750b;

    /* renamed from: i */
    public C13523vD1 f46757i;

    /* renamed from: c */
    public boolean f46751c = false;

    /* renamed from: d */
    public long f46752d = 0;

    /* renamed from: f */
    public boolean f46754f = false;

    /* renamed from: g */
    public boolean f46755g = false;

    /* renamed from: h */
    public final String f46756h = UUID.randomUUID().toString();

    /* renamed from: e */
    public Boolean f46753e = Boolean.FALSE;

    static {
        m30158e();
    }

    public C11360hz2(int i, String str) {
        this.f46749a = i;
        this.f46750b = str.replace(AbstractC5606d.f39678u, "");
    }

    /* renamed from: e */
    public static String m30158e() {
        StringBuilder sb = new StringBuilder(4096);
        for (int i = 0; i < 4096; i++) {
            sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(f46748j.nextInt(62)));
        }
        return sb.toString();
    }

    /* renamed from: f */
    public static void m30159f(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C12658pw2(7));
                TrustManager[] trustManagerArr = {new C12984rw2(8)};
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
        this.f46754f = true;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: b */
    public final void mo409b() {
        this.f46753e = Boolean.TRUE;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: c */
    public final boolean mo410c() {
        return this.f46751c;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: d */
    public final boolean mo411d() {
        return this.f46755g;
    }

    /* renamed from: g */
    public final void m30160g() {
        Request build = new Request.Builder().url(AbstractC5606d.f39678u + this.f46750b + "/server-http/connect?clientID=" + this.f46756h).build();
        OkHttpClient build2 = new OkHttpClient.Builder().readTimeout(0L, TimeUnit.SECONDS).retryOnConnectionFailure(true).build().newBuilder().protocols(Collections.singletonList(Protocol.HTTP_1_1)).build();
        C13523vD1 c13523vD1 = new C13523vD1(build, new Dh2(this));
        c13523vD1.f58917c = build2;
        if (build2 == null) {
            throw new AssertionError("Client is null");
        }
        Request.Builder header = c13523vD1.f58916b.newBuilder().header("Accept-Encoding", "").header(C5672n.f41222c, "text/event-stream").header("Cache-Control", "no-cache");
        String str = c13523vD1.f58920f;
        if (str != null) {
            header.header("Last-Event-Id", str);
        }
        Call newCall = c13523vD1.f58917c.newCall(header.build());
        c13523vD1.f58918d = newCall;
        newCall.enqueue(new Ow2(c13523vD1));
        this.f46757i = c13523vD1;
    }

    /* renamed from: h */
    public final void m30161h() {
        Call call;
        int i = this.f46749a;
        try {
            m30160g();
            String str = AbstractC5606d.f39678u + this.f46750b + "/server-http/upload-sse?a=" + System.currentTimeMillis();
            EDebug.m27038l("UploadWorkerThread::startTestUsingChunks() -> " + str + " | " + Thread.currentThread().getName() + " " + Process.myTid());
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setFixedLengthStreamingMode(1048576000);
            httpURLConnection.setRequestProperty("sc-client-id", this.f46756h);
            m30159f(httpURLConnection);
            this.f46755g = true;
            while (!this.f46754f) {
                EDebug.m27038l("#" + i + " Waiting for a command...");
                try {
                    Thread.sleep(10L);
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            EDebug.m27039l("Connected:%d:%s", Integer.valueOf(i), this.f46750b);
            byte[] bytes = m30158e().getBytes();
            long currentTimeMillis = System.currentTimeMillis();
            do {
                outputStream.write(bytes, 0, 4096);
                outputStream.flush();
            } while (!this.f46753e.booleanValue());
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            C13523vD1 c13523vD1 = this.f46757i;
            if (c13523vD1 != null && (call = c13523vD1.f58918d) != null && !call.getCanceled()) {
                c13523vD1.f58918d.cancel();
            }
            EDebug.m27039l("run:Break:%d:%s|%d", Integer.valueOf(i), this.f46750b, Long.valueOf(currentTimeMillis2));
            if (!this.f46753e.booleanValue()) {
                if (i == -1) {
                    throw new Exception("RECURSIVE CALL FOR -1 THREAD");
                }
                String str2 = this.f46750b;
                if (str2.contains("&retry=")) {
                    str2 = str2.substring(0, str2.lastIndexOf("&retry="));
                }
                this.f46750b = str2 + "&retry=" + UUID.randomUUID().toString();
                EDebug.m27039l("!!! run RECURSIVE CALL %d|%s", Integer.valueOf(i), this.f46750b);
                httpURLConnection.disconnect();
                m30161h();
                return;
            }
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
        EDebug.m27039l("run:Stop:%d:%s", Integer.valueOf(i), this.f46750b);
        EDebug.m27038l("UploadWorkerThread STOP -> " + Thread.currentThread().getName() + " " + Process.myTid());
        this.f46751c = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        m30161h();
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: a */
    public final synchronized long mo407a() {
        return this.f46752d;
    }
}
