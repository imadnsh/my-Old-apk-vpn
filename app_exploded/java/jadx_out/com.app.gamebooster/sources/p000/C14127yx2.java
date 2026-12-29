package p000;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: yx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14127yx2 extends C14130yy2 {

    /* renamed from: e */
    public static final C14127yx2 f61523e = new C14127yx2(0);

    @Override // p000.C14130yy2
    /* renamed from: a */
    public final void mo31820a(boolean z) {
        Iterator it = Collections.unmodifiableCollection(Px2.f12065c.f12066a).iterator();
        while (it.hasNext()) {
            AbstractC0535I5 abstractC0535I5 = ((Xw2) it.next()).f18140e;
            if (((C11825kr2) abstractC0535I5.f6184e).get() != null) {
                C6505eZ.f44227k.m29151r(abstractC0535I5.m3422h(), "setState", z ? "foregrounded" : "backgrounded", (String) abstractC0535I5.f6181b);
            }
        }
    }

    @Override // p000.C14130yy2
    /* renamed from: d */
    public final boolean mo31821d() {
        Iterator it = Collections.unmodifiableCollection(Px2.f12065c.f12067b).iterator();
        while (it.hasNext()) {
            View view = (View) ((Xw2) it.next()).f18139d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
