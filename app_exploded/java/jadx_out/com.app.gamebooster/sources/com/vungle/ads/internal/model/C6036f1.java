package com.vungle.ads.internal.model;

import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C8125sp;
import p000.C8574zV;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.f1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6036f1 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6036f1 f41983a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f41984b;

    static {
        C6036f1 c6036f1 = new C6036f1();
        f41983a = c6036f1;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.CommonRequestBody.CSBParam", c6036f1, 7);
        c9009Gp1.m2796k("bidfloor", false);
        c9009Gp1.m2796k("phase", false);
        c9009Gp1.m2796k("is_vx_winner", false);
        c9009Gp1.m2796k("parent_auction_id", false);
        c9009Gp1.m2796k("creative_id", false);
        c9009Gp1.m2796k("ad_unit_id", false);
        c9009Gp1.m2796k("ext", true);
        f41984b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{C8574zV.f61850a, C8916Ex0.f3867a, C8125sp.f57232a, c13488v12, c13488v12, c13488v12, AbstractC10379bz0.m10824G(c13488v12)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f41984b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        double d = 0.0d;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z2 = true;
        while (z2) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            switch (mo4084x) {
                case -1:
                    z2 = false;
                    break;
                case 0:
                    d = mo2187c.mo2182F(c9009Gp1, 0);
                    i |= 1;
                    break;
                case 1:
                    i2 = mo2187c.mo2197l(c9009Gp1, 1);
                    i |= 2;
                    break;
                case 2:
                    z = mo2187c.mo2180D(c9009Gp1, 2);
                    i |= 4;
                    break;
                case 3:
                    str = mo2187c.mo2194i(c9009Gp1, 3);
                    i |= 8;
                    break;
                case 4:
                    str2 = mo2187c.mo2194i(c9009Gp1, 4);
                    i |= 16;
                    break;
                case 5:
                    str3 = mo2187c.mo2194i(c9009Gp1, 5);
                    i |= 32;
                    break;
                case 6:
                    obj = mo2187c.mo2199o(c9009Gp1, 6, C13488v12.f58779a, obj);
                    i |= 64;
                    break;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6047h1(i, d, i2, z, str, str2, str3, (String) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f41984b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6047h1 c6047h1 = (C6047h1) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6047h1, "value");
        C9009Gp1 c9009Gp1 = f41984b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6047h1.m27900a(c6047h1, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
