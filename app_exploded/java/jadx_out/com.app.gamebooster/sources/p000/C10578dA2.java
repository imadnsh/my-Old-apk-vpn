package p000;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: dA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10578dA2 {

    /* renamed from: d */
    public static final C10578dA2 f43205d;

    /* renamed from: a */
    public WeakReference f43206a;

    /* renamed from: b */
    public boolean f43207b;

    /* renamed from: c */
    public boolean f43208c;

    static {
        C10578dA2 c10578dA2 = new C10578dA2();
        c10578dA2.f43207b = false;
        c10578dA2.f43208c = false;
        f43205d = c10578dA2;
    }

    /* renamed from: a */
    public final void m28789a(boolean z, boolean z2) {
        if ((z2 || z) == (this.f43208c || this.f43207b)) {
            return;
        }
        Iterator it = Collections.unmodifiableCollection(Px2.f12065c.f12066a).iterator();
        while (it.hasNext()) {
            AbstractC0535I5 abstractC0535I5 = ((Xw2) it.next()).f18140e;
            boolean z3 = z2 || z;
            if (((C11825kr2) abstractC0535I5.f6184e).get() != null) {
                C6505eZ.f44227k.m29151r(abstractC0535I5.m3422h(), "setDeviceLockState", z3 ? "locked" : "unlocked");
            }
        }
    }
}
