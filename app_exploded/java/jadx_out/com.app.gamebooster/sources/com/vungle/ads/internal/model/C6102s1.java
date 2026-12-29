package com.vungle.ads.internal.model;

import com.ironsource.C3480Kd;
import java.util.List;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.s1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6102s1 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6102s1 f42175a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42176b;

    static {
        C6102s1 c6102s1 = new C6102s1();
        f42175a = c6102s1;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", c6102s1, 8);
        c9009Gp1.m2796k(C3480Kd.f28848c, true);
        c9009Gp1.m2796k("ad_size", true);
        c9009Gp1.m2796k("mediation_name", true);
        c9009Gp1.m2796k("ad_start_time", true);
        c9009Gp1.m2796k("app_id", true);
        c9009Gp1.m2796k("placement_reference_id", true);
        c9009Gp1.m2796k("user", true);
        c9009Gp1.m2796k("csb", true);
        f42176b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(new C1372Uh(c13488v12, 0)), AbstractC10379bz0.m10824G(C6121w0.f42217a), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(QT0.f12489a), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(C6036f1.f41983a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42176b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        int i = 1;
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        Object obj6 = null;
        Object obj7 = null;
        Object obj8 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            switch (mo4084x) {
                case -1:
                    z = false;
                    break;
                case 0:
                    obj8 = mo2187c.mo2199o(c9009Gp1, 0, new C1372Uh(C13488v12.f58779a, 0), obj8);
                    i2 |= 1;
                    i = 1;
                    break;
                case 1:
                    obj7 = mo2187c.mo2199o(c9009Gp1, i, C6121w0.f42217a, obj7);
                    i2 |= 2;
                    break;
                case 2:
                    obj6 = mo2187c.mo2199o(c9009Gp1, 2, C13488v12.f58779a, obj6);
                    i2 |= 4;
                    break;
                case 3:
                    obj5 = mo2187c.mo2199o(c9009Gp1, 3, QT0.f12489a, obj5);
                    i2 |= 8;
                    break;
                case 4:
                    obj4 = mo2187c.mo2199o(c9009Gp1, 4, C13488v12.f58779a, obj4);
                    i2 |= 16;
                    break;
                case 5:
                    obj3 = mo2187c.mo2199o(c9009Gp1, 5, C13488v12.f58779a, obj3);
                    i2 |= 32;
                    break;
                case 6:
                    obj2 = mo2187c.mo2199o(c9009Gp1, 6, C13488v12.f58779a, obj2);
                    i2 |= 64;
                    break;
                case 7:
                    obj = mo2187c.mo2199o(c9009Gp1, 7, C6036f1.f41983a, obj);
                    i2 |= 128;
                    break;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6112u1(i2, (List) obj8, (C6131y0) obj7, (String) obj6, (Long) obj5, (String) obj4, (String) obj3, (String) obj2, (C6047h1) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42176b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6112u1 c6112u1 = (C6112u1) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6112u1, "value");
        C9009Gp1 c9009Gp1 = f42176b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6112u1.m28041a(c6112u1, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
