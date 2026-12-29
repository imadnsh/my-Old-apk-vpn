package p000;

import android.os.Process;
import androidx.media3.common.C1848C;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.imap.IMAPSClient;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Ry2 extends Thread implements InterfaceC12824qx2 {

    /* renamed from: h */
    public static final SecureRandom f13554h = new SecureRandom();

    /* renamed from: i */
    public static int f13555i = 32768;

    /* renamed from: j */
    public static final String f13556j = m6555d(4096);

    /* renamed from: a */
    public final int f13557a;

    /* renamed from: b */
    public String f13558b;

    /* renamed from: c */
    public boolean f13559c = false;

    /* renamed from: d */
    public long f13560d = 0;

    /* renamed from: f */
    public boolean f13562f = false;

    /* renamed from: g */
    public boolean f13563g = false;

    /* renamed from: e */
    public Boolean f13561e = Boolean.FALSE;

    public Ry2(int i, String str) {
        this.f13557a = i;
        this.f13558b = str;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: a */
    public final void mo408a() {
        this.f13562f = true;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: b */
    public final void mo409b() {
        this.f13561e = Boolean.TRUE;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: c */
    public final boolean mo410c() {
        return this.f13559c;
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: d */
    public final boolean mo411d() {
        return this.f13563g;
    }

    /* renamed from: e */
    public final void m6556e() {
        int i;
        int i2;
        long j;
        String str = f13556j;
        int i3 = this.f13557a;
        try {
            EDebug.m27038l("UploadWorkerThread::startTestUsingContentLength() -> " + this.f13558b + " | " + Thread.currentThread().getName() + " " + Process.myTid());
            synchronized (Ry2.class) {
                i = f13555i;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f13558b).openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpURLConnection.setFixedLengthStreamingMode(i);
            m6554c(httpURLConnection);
            this.f13563g = true;
            while (!this.f13562f) {
                EDebug.m27038l("UploadWorkerThread:: #" + i3 + " Waiting for a command...");
                try {
                    Thread.sleep(10L);
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            int length = str.getBytes().length;
            int i4 = 0;
            while (i4 < i) {
                try {
                    outputStream.write(str.getBytes());
                    i4 += length;
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                }
            }
            outputStream.flush();
            outputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            EDebug.m27038l("UploadWorkerThread::startTestUsingContentLength(): getResponseCode -> " + responseCode);
            if (responseCode == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else {
                        sb.append(readLine);
                    }
                }
                bufferedReader.close();
                try {
                    j = Integer.parseInt(sb.toString().split("=")[1]);
                } catch (Exception unused) {
                    j = i4;
                    EDebug.m27038l("UploadWorkerThread: Unable to parse server result");
                }
                EDebug.m27038l("UploadWorkerThread: Bytes uploaded -> " + j);
                this.f13560d = this.f13560d + j;
            }
            synchronized (Ry2.class) {
                i2 = f13555i;
            }
            if (i2 <= 266240) {
                if (responseCode != 200) {
                    this.f13561e = Boolean.TRUE;
                }
                httpURLConnection.disconnect();
            }
            if (!this.f13561e.booleanValue()) {
                if (i3 == -1) {
                    throw new Exception("RECURSIVE CALL FOR -1 THREAD");
                }
                String str2 = this.f13558b;
                if (str2.contains("&retry=")) {
                    str2 = str2.substring(0, str2.lastIndexOf("&retry="));
                }
                this.f13558b = str2 + "&retry=" + UUID.randomUUID().toString();
                EDebug.m27039l("UploadWorkerThread:: !!! run RECURSIVE CALL %d|%s", Integer.valueOf(i3), this.f13558b);
                httpURLConnection.disconnect();
                m6556e();
                return;
            }
        } catch (Exception e3) {
            EDebug.m27040l(e3);
        }
        EDebug.m27039l("UploadWorkerThread::Stop:%d:%s", Integer.valueOf(i3), this.f13558b);
        this.f13559c = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        m6556e();
    }

    /* renamed from: b */
    public static void m6553b(Integer num) {
        int intValue = (num.intValue() < 1000 ? 8192 : num.intValue() < 4000 ? 16384 : num.intValue() < 16000 ? 32768 : num.intValue() < 32000 ? Integer.valueOf(C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) : num.intValue() < 50000 ? 131072 : num.intValue() < 100000 ? 262144 : num.intValue() < 250000 ? 524288 : 2097152).intValue();
        synchronized (Ry2.class) {
            f13555i = intValue;
        }
    }

    /* renamed from: c */
    public static void m6554c(HttpURLConnection httpURLConnection) {
        try {
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C12658pw2(6));
                TrustManager[] trustManagerArr = {new C12984rw2(7)};
                SSLContext sSLContext = SSLContext.getInstance(IMAPSClient.DEFAULT_PROTOCOL);
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* renamed from: d */
    public static String m6555d(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(f13554h.nextInt(62)));
        }
        return sb.toString();
    }

    @Override // p000.InterfaceC12824qx2
    /* renamed from: a */
    public final long mo407a() {
        return this.f13560d;
    }
}
