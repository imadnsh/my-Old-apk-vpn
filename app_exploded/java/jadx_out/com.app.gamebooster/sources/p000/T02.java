package p000;

import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T02 implements Runnable {

    /* renamed from: a */
    public final C12971rs1 f14310a;

    /* renamed from: b */
    public final RZ1 f14311b;

    /* renamed from: c */
    public final boolean f14312c;

    /* renamed from: d */
    public final int f14313d;

    public T02(C12971rs1 c12971rs1, RZ1 rz1, boolean z, int i) {
        AbstractC10379bz0.m10865q(c12971rs1, "processor");
        AbstractC10379bz0.m10865q(rz1, "token");
        this.f14310a = c12971rs1;
        this.f14311b = rz1;
        this.f14312c = z;
        this.f14313d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean m33980d;
        Av2 m33982b;
        if (this.f14312c) {
            C12971rs1 c12971rs1 = this.f14310a;
            RZ1 rz1 = this.f14311b;
            int i = this.f14313d;
            c12971rs1.getClass();
            String str = rz1.f13213a.f15078a;
            synchronized (c12971rs1.f56509k) {
                m33982b = c12971rs1.m33982b(str);
            }
            m33980d = C12971rs1.m33980d(str, m33982b, i);
        } else {
            C12971rs1 c12971rs12 = this.f14310a;
            RZ1 rz12 = this.f14311b;
            int i2 = this.f14313d;
            c12971rs12.getClass();
            String str2 = rz12.f13213a.f15078a;
            synchronized (c12971rs12.f56509k) {
                try {
                    if (c12971rs12.f56504f.get(str2) != null) {
                        C13996y80.m35989h().m35991e(C12971rs1.f56498l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                    } else {
                        Set set = (Set) c12971rs12.f56506h.get(str2);
                        if (set != null && set.contains(rz12)) {
                            m33980d = C12971rs1.m33980d(str2, c12971rs12.m33982b(str2), i2);
                        }
                    }
                    m33980d = false;
                } finally {
                }
            }
        }
        C13996y80.m35989h().m35991e(C13996y80.m35990l("StopWorkRunnable"), "StopWorkRunnable for " + this.f14311b.f13213a.f15078a + "; Processor.stopWork = " + m33980d);
    }
}
