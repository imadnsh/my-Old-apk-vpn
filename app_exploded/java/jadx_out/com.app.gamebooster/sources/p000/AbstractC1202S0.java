package p000;

import sun.misc.Unsafe;

/* renamed from: S0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC1202S0 {
    /* renamed from: a */
    public static /* synthetic */ boolean m6557a(Unsafe unsafe, AbstractC1657Z0 abstractC1657Z0, long j, C1526X0 c1526x0, C1526X0 c1526x02) {
        while (!unsafe.compareAndSwapObject(abstractC1657Z0, j, c1526x0, c1526x02)) {
            if (unsafe.getObject(abstractC1657Z0, j) != c1526x0) {
                return false;
            }
        }
        return true;
    }
}
