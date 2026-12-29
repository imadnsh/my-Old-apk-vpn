package p000;

import android.content.Context;

/* renamed from: t9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8153t9 {

    /* renamed from: a */
    public final Context f57579a;

    /* renamed from: b */
    public final InterfaceC2015cR f57580b;

    /* renamed from: c */
    public final long f57581c;

    /* renamed from: d */
    public final InterfaceC12947rk1 f57582d;

    public C8153t9(Context context, InterfaceC2015cR interfaceC2015cR, long j, InterfaceC12947rk1 interfaceC12947rk1) {
        this.f57579a = context;
        this.f57580b = interfaceC2015cR;
        this.f57581c = j;
        this.f57582d = interfaceC12947rk1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C8153t9.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
        C8153t9 c8153t9 = (C8153t9) obj;
        return AbstractC10379bz0.m10859k(this.f57579a, c8153t9.f57579a) && AbstractC10379bz0.m10859k(this.f57580b, c8153t9.f57580b) && C8604zz.m36409c(this.f57581c, c8153t9.f57581c) && AbstractC10379bz0.m10859k(this.f57582d, c8153t9.f57582d);
    }

    public final int hashCode() {
        int hashCode = (this.f57580b.hashCode() + (this.f57579a.hashCode() * 31)) * 31;
        int i = C8604zz.f62155h;
        return this.f57582d.hashCode() + AbstractC9327Mm1.m4799f(hashCode, 31, this.f57581c);
    }
}
