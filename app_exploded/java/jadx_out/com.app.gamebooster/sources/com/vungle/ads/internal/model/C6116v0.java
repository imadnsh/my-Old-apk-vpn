package com.vungle.ads.internal.model;

import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.v0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6116v0 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6116v0 f42208a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42209b;

    static {
        C6116v0 c6116v0 = new C6116v0();
        f42208a = c6116v0;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.CommonRequestBody", c6116v0, 5);
        c9009Gp1.m2796k(C5126m4.i.f35930J, false);
        c9009Gp1.m2796k(PangleCreativeInfo.f40277a, true);
        c9009Gp1.m2796k("user", true);
        c9009Gp1.m2796k("ext", true);
        c9009Gp1.m2796k("request", true);
        f42209b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[]{C6064k3.f42072a, AbstractC10379bz0.m10824G(C6081o0.f42108a), AbstractC10379bz0.m10824G(C6117v1.f42210a), AbstractC10379bz0.m10824G(C6087p1.f42134a), AbstractC10379bz0.m10824G(C6102s1.f42175a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42209b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                obj5 = mo2187c.mo2209z(c9009Gp1, 0, C6064k3.f42072a, obj5);
                i |= 1;
            } else if (mo4084x == 1) {
                obj4 = mo2187c.mo2199o(c9009Gp1, 1, C6081o0.f42108a, obj4);
                i |= 2;
            } else if (mo4084x == 2) {
                obj3 = mo2187c.mo2199o(c9009Gp1, 2, C6117v1.f42210a, obj3);
                i |= 4;
            } else if (mo4084x == 3) {
                obj2 = mo2187c.mo2199o(c9009Gp1, 3, C6087p1.f42134a, obj2);
                i |= 8;
            } else {
                if (mo4084x != 4) {
                    throw new UnknownFieldException(mo4084x);
                }
                obj = mo2187c.mo2199o(c9009Gp1, 4, C6102s1.f42175a, obj);
                i |= 16;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6132y1(i, (C6089p3) obj5, (C6091q0) obj4, (C6127x1) obj3, (C6097r1) obj2, (C6112u1) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42209b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6132y1 c6132y1 = (C6132y1) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6132y1, "value");
        C9009Gp1 c9009Gp1 = f42209b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6132y1.m28059a(c6132y1, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
