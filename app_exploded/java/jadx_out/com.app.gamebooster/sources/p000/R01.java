package p000;

import java.util.ArrayDeque;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class R01 extends XU0 {
    @Override // p000.XU0
    /* renamed from: e */
    public final void mo6157e(Object obj, Object obj2) {
        S01 s01 = (S01) obj;
        s01.getClass();
        ArrayDeque arrayDeque = S01.f13585b;
        synchronized (arrayDeque) {
            arrayDeque.offer(s01);
        }
    }
}
