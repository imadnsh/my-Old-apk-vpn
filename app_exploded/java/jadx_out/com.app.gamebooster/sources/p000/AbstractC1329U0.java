package p000;

import sun.misc.Unsafe;

/* renamed from: U0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC1329U0 {
    /* renamed from: a */
    public static /* synthetic */ boolean m7213a(Unsafe unsafe, AbstractC1657Z0 abstractC1657Z0, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC1657Z0, j, obj, obj2)) {
            if (unsafe.getObject(abstractC1657Z0, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
