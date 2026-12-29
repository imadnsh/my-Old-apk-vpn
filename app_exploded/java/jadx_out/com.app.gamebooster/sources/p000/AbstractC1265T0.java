package p000;

import sun.misc.Unsafe;

/* renamed from: T0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC1265T0 {
    /* renamed from: a */
    public static /* synthetic */ boolean m6894a(Unsafe unsafe, AbstractC1657Z0 abstractC1657Z0, long j, C0530I0 c0530i0, C0530I0 c0530i02) {
        while (!unsafe.compareAndSwapObject(abstractC1657Z0, j, c0530i0, c0530i02)) {
            if (unsafe.getObject(abstractC1657Z0, j) != c0530i0) {
                return false;
            }
        }
        return true;
    }
}
