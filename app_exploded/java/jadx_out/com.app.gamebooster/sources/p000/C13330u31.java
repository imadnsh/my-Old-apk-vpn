package p000;

import android.os.Looper;

/* renamed from: u31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C13330u31 extends SP0 {
    @Override // p000.SP0
    /* renamed from: i */
    public void mo6708i(Object obj) {
        SP0.m6700a("setValue");
        this.f13865g++;
        this.f13863e = obj;
        m6702c(null);
    }

    /* renamed from: j */
    public final void m34838j(Object obj) {
        boolean z;
        synchronized (this.f13859a) {
            z = this.f13864f == SP0.f13858k;
            this.f13864f = obj;
        }
        if (z) {
            C0373Fh m2337e0 = C0373Fh.m2337e0();
            RunnableC1464W3 runnableC1464W3 = this.f13868j;
            C1290TP c1290tp = m2337e0.f4461p;
            if (c1290tp.f14689r == null) {
                synchronized (c1290tp.f14687p) {
                    try {
                        if (c1290tp.f14689r == null) {
                            c1290tp.f14689r = C1290TP.m6997e0(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            c1290tp.f14689r.post(runnableC1464W3);
        }
    }
}
