package p000;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q50 extends C10928fL1 {

    /* renamed from: e */
    public final HashMap f12230e = new HashMap();

    @Override // p000.C10928fL1
    /* renamed from: a */
    public final C10438cL1 mo5874a(Object obj) {
        return (C10438cL1) this.f12230e.get(obj);
    }

    @Override // p000.C10928fL1
    /* renamed from: b */
    public final Object mo5875b(Object obj) {
        Object mo5875b = super.mo5875b(obj);
        this.f12230e.remove(obj);
        return mo5875b;
    }
}
