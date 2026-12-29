package p000;

import java.util.Set;

/* renamed from: E6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0270E6 extends AbstractC11621je0 {
    @Override // p000.AbstractC11621je0
    /* renamed from: o */
    public final void mo1464o(C8351wA c8351wA, Set set) {
        synchronized (c8351wA) {
            try {
                if (c8351wA.f3991a == null) {
                    c8351wA.f3991a = set;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC11621je0
    /* renamed from: r */
    public final int mo1465r(C8351wA c8351wA) {
        int i;
        synchronized (c8351wA) {
            i = c8351wA.f3992b - 1;
            c8351wA.f3992b = i;
        }
        return i;
    }
}
