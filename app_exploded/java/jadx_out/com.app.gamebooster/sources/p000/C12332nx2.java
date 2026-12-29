package p000;

import com.speedchecker.android.sdk.Public.EDebug;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.TreeMap;

/* renamed from: nx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12332nx2 extends Thread implements Kx2 {

    /* renamed from: a */
    public CY1 f53647a;

    /* renamed from: b */
    public Iw2 f53648b;

    /* renamed from: c */
    public Socket f53649c;

    /* renamed from: d */
    public volatile boolean f53650d;

    /* renamed from: e */
    public String f53651e;

    /* renamed from: f */
    public int f53652f;

    /* renamed from: g */
    public int f53653g;

    /* renamed from: h */
    public int f53654h;

    /* renamed from: i */
    public short f53655i;

    /* renamed from: j */
    public int f53656j;

    /* renamed from: k */
    public long f53657k;

    /* renamed from: l */
    public long f53658l;

    /* renamed from: m */
    public Boolean f53659m;

    /* renamed from: n */
    public int f53660n;

    /* renamed from: o */
    public int f53661o;

    /* renamed from: p */
    public int f53662p;

    /* renamed from: q */
    public String f53663q;

    /* renamed from: r */
    public C12990ry2[] f53664r;

    /* renamed from: s */
    public InputStream f53665s;

    /* renamed from: t */
    public OutputStream f53666t;

    @Override // p000.Kx2
    /* renamed from: a */
    public final String mo4211a() {
        return "TCP";
    }

    @Override // p000.Kx2
    /* renamed from: b */
    public final String mo4212b() {
        return this.f53651e;
    }

    @Override // p000.Kx2
    /* renamed from: c */
    public final long mo4213c() {
        return this.f53657k;
    }

    @Override // p000.Kx2
    /* renamed from: d */
    public final long mo4214d() {
        return this.f53658l;
    }

    @Override // p000.Kx2
    /* renamed from: e */
    public final Integer mo4215e() {
        return Integer.valueOf(this.f53653g);
    }

    @Override // p000.Kx2
    /* renamed from: f */
    public final Integer mo4216f() {
        return Integer.valueOf(this.f53656j);
    }

    @Override // p000.Kx2
    /* renamed from: g */
    public final Integer mo4217g() {
        return Integer.valueOf(this.f53655i);
    }

    @Override // p000.Kx2
    /* renamed from: h */
    public final Integer mo4218h() {
        return Integer.valueOf(this.f53654h);
    }

    @Override // p000.Kx2
    /* renamed from: i */
    public final Integer mo4219i() {
        return Integer.valueOf(this.f53660n);
    }

    @Override // p000.Kx2
    /* renamed from: j */
    public final Integer mo4220j() {
        return Integer.valueOf(this.f53662p);
    }

    @Override // p000.Kx2
    /* renamed from: k */
    public final Integer mo4221k() {
        return 0;
    }

    @Override // p000.Kx2
    /* renamed from: m */
    public final C12990ry2[] mo4222m() {
        return this.f53664r;
    }

    @Override // p000.Kx2
    /* renamed from: n */
    public final Integer mo4223n() {
        return Integer.valueOf(this.f53661o);
    }

    @Override // p000.Kx2
    /* renamed from: o */
    public final TreeMap mo4224o() {
        return this.f53648b.f6730h;
    }

    @Override // p000.Kx2
    /* renamed from: p */
    public final String mo4225p() {
        return this.f53663q;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        CY1 cy1;
        try {
            try {
                this.f53657k = System.currentTimeMillis();
                EDebug.m27038l("AkamaiTCPTest::STARTED!");
                Socket socket = new Socket();
                this.f53649c = socket;
                socket.setSoLinger(true, 0);
                this.f53649c.setSoTimeout(this.f53656j);
                Boolean bool = this.f53659m;
                if (bool != null) {
                    this.f53649c.setTcpNoDelay(bool.booleanValue());
                }
                this.f53649c.connect(new InetSocketAddress(this.f53651e, this.f53652f), this.f53656j);
                C11028fx2 c11028fx2 = new C11028fx2(this, 0);
                c11028fx2.start();
                while (!c11028fx2.isAlive()) {
                    EDebug.m27038l("Waiting for ReceiverThread...");
                    Sw2.m6848m(100L);
                }
                this.f53648b.start();
                C11028fx2 c11028fx22 = new C11028fx2(this, 1);
                c11028fx22.start();
                c11028fx22.join();
                this.f53648b.f6723a = false;
                this.f53650d = false;
                this.f53658l = System.currentTimeMillis();
                try {
                    Socket socket2 = this.f53649c;
                    if (socket2 != null) {
                        socket2.close();
                    }
                } catch (IOException e) {
                    EDebug.m27040l(e);
                }
                Iw2 iw2 = this.f53648b;
                if (iw2 != null) {
                    iw2.f6723a = false;
                }
                cy1 = this.f53647a;
                if (cy1 == null) {
                    return;
                }
            } catch (Exception e2) {
                EDebug.m27040l(e2);
                try {
                    Socket socket3 = this.f53649c;
                    if (socket3 != null) {
                        socket3.close();
                    }
                } catch (IOException e3) {
                    EDebug.m27040l(e3);
                }
                Iw2 iw22 = this.f53648b;
                if (iw22 != null) {
                    iw22.f6723a = false;
                }
                cy1 = this.f53647a;
                if (cy1 == null) {
                    return;
                }
            }
            cy1.mo1237a(false);
        } finally {
        }
    }
}
