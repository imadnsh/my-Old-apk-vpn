package p000;

import java.net.DatagramSocket;
import java.util.TreeMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Qy2 extends Thread implements Kx2 {

    /* renamed from: a */
    public QU1 f12817a;

    /* renamed from: b */
    public Iw2 f12818b;

    /* renamed from: c */
    public DatagramSocket f12819c;

    /* renamed from: d */
    public volatile boolean f12820d;

    /* renamed from: e */
    public short f12821e;

    /* renamed from: f */
    public String f12822f;

    /* renamed from: g */
    public int f12823g;

    /* renamed from: h */
    public int f12824h;

    /* renamed from: i */
    public int f12825i;

    /* renamed from: j */
    public int f12826j;

    /* renamed from: k */
    public long f12827k;

    /* renamed from: l */
    public long f12828l;

    /* renamed from: m */
    public int f12829m;

    /* renamed from: n */
    public int f12830n;

    /* renamed from: o */
    public int f12831o;

    /* renamed from: p */
    public String f12832p;

    /* renamed from: q */
    public C12990ry2[] f12833q;

    @Override // p000.Kx2
    /* renamed from: a */
    public final String mo4211a() {
        return "UDP";
    }

    @Override // p000.Kx2
    /* renamed from: b */
    public final String mo4212b() {
        return this.f12822f;
    }

    @Override // p000.Kx2
    /* renamed from: c */
    public final long mo4213c() {
        return this.f12827k;
    }

    @Override // p000.Kx2
    /* renamed from: d */
    public final long mo4214d() {
        return this.f12828l;
    }

    @Override // p000.Kx2
    /* renamed from: e */
    public final Integer mo4215e() {
        return Integer.valueOf(this.f12824h);
    }

    @Override // p000.Kx2
    /* renamed from: f */
    public final Integer mo4216f() {
        return Integer.valueOf(this.f12826j);
    }

    @Override // p000.Kx2
    /* renamed from: g */
    public final Integer mo4217g() {
        return Integer.valueOf(this.f12821e);
    }

    @Override // p000.Kx2
    /* renamed from: h */
    public final Integer mo4218h() {
        return Integer.valueOf(this.f12825i);
    }

    @Override // p000.Kx2
    /* renamed from: i */
    public final Integer mo4219i() {
        return Integer.valueOf(this.f12829m);
    }

    @Override // p000.Kx2
    /* renamed from: j */
    public final Integer mo4220j() {
        return 0;
    }

    @Override // p000.Kx2
    /* renamed from: k */
    public final Integer mo4221k() {
        return Integer.valueOf(this.f12831o);
    }

    @Override // p000.Kx2
    /* renamed from: m */
    public final C12990ry2[] mo4222m() {
        return this.f12833q;
    }

    @Override // p000.Kx2
    /* renamed from: n */
    public final Integer mo4223n() {
        return Integer.valueOf(this.f12830n);
    }

    @Override // p000.Kx2
    /* renamed from: o */
    public final TreeMap mo4224o() {
        return this.f12818b.f6730h;
    }

    @Override // p000.Kx2
    /* renamed from: p */
    public final String mo4225p() {
        return this.f12832p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        if (r1 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        r1.f6723a = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        r4.f12817a.mo1237a(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (r1 == null) goto L18;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r4 = this;
            r0 = 0
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r4.f12827k = r1     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.net.DatagramSocket r1 = new java.net.DatagramSocket     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r1.<init>()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r4.f12819c = r1     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            Ly2 r1 = new Ly2     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r2 = 0
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r1.start()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
        L17:
            boolean r2 = r1.isAlive()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            if (r2 != 0) goto L2c
            java.lang.String r2 = "Waiting for ReceiverThread..."
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r2)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r2 = 100
            p000.Sw2.m6848m(r2)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            goto L17
        L28:
            r1 = move-exception
            goto L6b
        L2a:
            r1 = move-exception
            goto L5c
        L2c:
            Iw2 r1 = r4.f12818b     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r1.start()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            Ly2 r1 = new Ly2     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r2 = 1
            r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r1.start()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r1.join()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            Iw2 r1 = r4.f12818b     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r1.f6723a = r0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r4.f12820d = r0     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r4.f12828l = r1     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.net.DatagramSocket r1 = r4.f12819c
            if (r1 == 0) goto L50
            r1.close()
        L50:
            Iw2 r1 = r4.f12818b
            if (r1 == 0) goto L56
        L54:
            r1.f6723a = r0
        L56:
            QU1 r1 = r4.f12817a
            r1.mo1237a(r0)
            return
        L5c:
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r1)     // Catch: java.lang.Throwable -> L28
            java.net.DatagramSocket r1 = r4.f12819c
            if (r1 == 0) goto L66
            r1.close()
        L66:
            Iw2 r1 = r4.f12818b
            if (r1 == 0) goto L56
            goto L54
        L6b:
            java.net.DatagramSocket r2 = r4.f12819c
            if (r2 == 0) goto L72
            r2.close()
        L72:
            Iw2 r2 = r4.f12818b
            if (r2 == 0) goto L78
            r2.f6723a = r0
        L78:
            QU1 r2 = r4.f12817a
            r2.mo1237a(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Qy2.run():void");
    }
}
