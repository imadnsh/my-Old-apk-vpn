package p000;

import android.graphics.Typeface;

/* renamed from: ga */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C6637ga implements InterfaceC9094Ie0 {

    /* renamed from: a */
    public final /* synthetic */ C6703ha f45660a;

    public /* synthetic */ C6637ga(C6703ha c6703ha) {
        this.f45660a = c6703ha;
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C6703ha c6703ha = this.f45660a;
        InterfaceC12121mh2 m3835b = ((C9141Jb0) c6703ha.f46369e).m3835b((AbstractC9087Ib0) obj, (C12432oc0) obj2, ((C11289hc0) obj3).f46402a, ((C11452ic0) obj4).f47208a);
        if (m3835b instanceof C11958lh2) {
            Object obj5 = ((C11958lh2) m3835b).f51739a;
            AbstractC10379bz0.m10863o(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) obj5;
        }
        C12555pI1 c12555pI1 = new C12555pI1(m3835b, c6703ha.f46374j);
        c6703ha.f46374j = c12555pI1;
        Object obj6 = c12555pI1.f54708d;
        AbstractC10379bz0.m10863o(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj6;
    }
}
