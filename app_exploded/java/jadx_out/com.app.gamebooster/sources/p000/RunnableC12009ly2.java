package p000;

import java.util.Collections;
import java.util.Iterator;

/* renamed from: ly2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC12009ly2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ float f51988a;

    /* renamed from: b */
    public final /* synthetic */ K82 f51989b;

    public RunnableC12009ly2(K82 k82, float f) {
        this.f51989b = k82;
        this.f51988a = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8389wm c8389wm = ((Ey2) this.f51989b.f7697b).f3884e;
        float f = this.f51988a;
        c8389wm.f59949b = f;
        if (((Px2) c8389wm.f59952e) == null) {
            c8389wm.f59952e = Px2.f12065c;
        }
        Iterator it = Collections.unmodifiableCollection(((Px2) c8389wm.f59952e).f12067b).iterator();
        while (it.hasNext()) {
            AbstractC0535I5 abstractC0535I5 = ((Xw2) it.next()).f18140e;
            C6505eZ.f44227k.m29151r(abstractC0535I5.m3422h(), "setDeviceVolume", Float.valueOf(f), (String) abstractC0535I5.f6181b);
        }
    }
}
