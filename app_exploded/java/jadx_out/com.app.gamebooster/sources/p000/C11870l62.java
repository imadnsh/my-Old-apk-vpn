package p000;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: l62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11870l62 implements VN0 {

    /* renamed from: a */
    public final Set f51370a = Collections.newSetFromMap(new WeakHashMap());

    @Override // p000.VN0
    public final void onDestroy() {
        Iterator it = AbstractC10992fl2.m29627e(this.f51370a).iterator();
        while (it.hasNext()) {
            ((InterfaceC11218h62) it.next()).onDestroy();
        }
    }

    @Override // p000.VN0
    public final void onStart() {
        Iterator it = AbstractC10992fl2.m29627e(this.f51370a).iterator();
        while (it.hasNext()) {
            ((InterfaceC11218h62) it.next()).onStart();
        }
    }

    @Override // p000.VN0
    public final void onStop() {
        Iterator it = AbstractC10992fl2.m29627e(this.f51370a).iterator();
        while (it.hasNext()) {
            ((InterfaceC11218h62) it.next()).onStop();
        }
    }
}
