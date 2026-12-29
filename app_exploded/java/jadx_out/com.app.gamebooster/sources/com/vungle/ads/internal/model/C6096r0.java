package com.vungle.ads.internal.model;

import java.util.List;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.r0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6096r0 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6096r0 f42163a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42164b;

    static {
        C6096r0 c6096r0 = new C6096r0();
        f42163a = c6096r0;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.BidPayload", c6096r0, 4);
        c9009Gp1.m2796k("version", true);
        c9009Gp1.m2796k("adunit", true);
        c9009Gp1.m2796k("impression", true);
        c9009Gp1.m2796k("ad", true);
        f42164b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(C8916Ex0.f3867a);
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{m10824G, AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(new C1372Uh(c13488v12, 0)), AbstractC10379bz0.m10824G(C6016c.f41956a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42164b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                obj4 = mo2187c.mo2199o(c9009Gp1, 0, C8916Ex0.f3867a, obj4);
                i |= 1;
            } else if (mo4084x == 1) {
                obj3 = mo2187c.mo2199o(c9009Gp1, 1, C13488v12.f58779a, obj3);
                i |= 2;
            } else if (mo4084x == 2) {
                obj2 = mo2187c.mo2199o(c9009Gp1, 2, new C1372Uh(C13488v12.f58779a, 0), obj2);
                i |= 4;
            } else {
                if (mo4084x != 3) {
                    throw new UnknownFieldException(mo4084x);
                }
                obj = mo2187c.mo2199o(c9009Gp1, 3, C6016c.f41956a, obj);
                i |= 8;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6111u0(i, (Integer) obj4, (String) obj3, (List) obj2, (C6071m0) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42164b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6111u0 c6111u0 = (C6111u0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6111u0, "value");
        C9009Gp1 c9009Gp1 = f42164b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6111u0.m28037a(c6111u0, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
