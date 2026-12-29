package p000;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: jx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11680jx2 extends C14130yy2 {

    /* renamed from: e */
    public static final C11680jx2 f50500e = new C11680jx2(1);

    @Override // p000.C14130yy2
    /* renamed from: a */
    public final void mo31820a(boolean z) {
        Iterator it = Collections.unmodifiableCollection(Vx2.f16595c.f16596a).iterator();
        while (it.hasNext()) {
            AbstractC0535I5 abstractC0535I5 = ((Ww2) it.next()).f17308e;
            if (((C11825kr2) abstractC0535I5.f6184e).get() != null) {
                C8364wN.f59691n.m35383j(abstractC0535I5.m3422h(), "setState", z ? "foregrounded" : "backgrounded", (String) abstractC0535I5.f6181b);
            }
        }
    }

    @Override // p000.C14130yy2
    /* renamed from: d */
    public final boolean mo31821d() {
        Iterator it = Collections.unmodifiableCollection(Vx2.f16595c.f16597b).iterator();
        while (it.hasNext()) {
            View view = (View) ((Ww2) it.next()).f17307d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
