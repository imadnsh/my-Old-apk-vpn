package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C8125sp;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.n2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6078n2 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6078n2 f42104a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42105b;

    static {
        C6078n2 c6078n2 = new C6078n2();
        f42104a = c6078n2;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", c6078n2, 6);
        c9009Gp1.m2796k("is_country_data_protected", true);
        c9009Gp1.m2796k("consent_title", true);
        c9009Gp1.m2796k("consent_message", true);
        c9009Gp1.m2796k("consent_message_version", true);
        c9009Gp1.m2796k("button_accept", true);
        c9009Gp1.m2796k("button_deny", true);
        f42105b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(C8125sp.f57232a);
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{m10824G, AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42105b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        Object obj6 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            switch (mo4084x) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj6 = mo2187c.mo2199o(c9009Gp1, 0, C8125sp.f57232a, obj6);
                    i |= 1;
                    break;
                case 1:
                    obj5 = mo2187c.mo2199o(c9009Gp1, 1, C13488v12.f58779a, obj5);
                    i |= 2;
                    break;
                case 2:
                    obj4 = mo2187c.mo2199o(c9009Gp1, 2, C13488v12.f58779a, obj4);
                    i |= 4;
                    break;
                case 3:
                    obj3 = mo2187c.mo2199o(c9009Gp1, 3, C13488v12.f58779a, obj3);
                    i |= 8;
                    break;
                case 4:
                    obj2 = mo2187c.mo2199o(c9009Gp1, 4, C13488v12.f58779a, obj2);
                    i |= 16;
                    break;
                case 5:
                    obj = mo2187c.mo2199o(c9009Gp1, 5, C13488v12.f58779a, obj);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6088p2(i, (Boolean) obj6, (String) obj5, (String) obj4, (String) obj3, (String) obj2, (String) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42105b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6088p2 c6088p2 = (C6088p2) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6088p2, "value");
        C9009Gp1 c9009Gp1 = f42105b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6088p2.m28010a(c6088p2, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
