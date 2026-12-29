package com.vungle.ads.internal.model;

import com.speedchecker.android.sdk.Models.Config.Debug;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$$serializer;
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

/* renamed from: com.vungle.ads.internal.model.v1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6117v1 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6117v1 f42210a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42211b;

    static {
        C6117v1 c6117v1 = new C6117v1();
        f42210a = c6117v1;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.CommonRequestBody.User", c6117v1, 5);
        c9009Gp1.m2796k(Debug.UNIQUE_ID_GDPR_MODE, true);
        c9009Gp1.m2796k("ccpa", true);
        c9009Gp1.m2796k("coppa", true);
        c9009Gp1.m2796k("fpd", true);
        c9009Gp1.m2796k("iab", true);
        f42211b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(C6057j1.f42045a), AbstractC10379bz0.m10824G(C6136z0.f42242a), AbstractC10379bz0.m10824G(C6018c1.f41958a), AbstractC10379bz0.m10824G(FirstPartyData$$serializer.INSTANCE), AbstractC10379bz0.m10824G(C6072m1.f42092a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42211b;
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
                obj5 = mo2187c.mo2199o(c9009Gp1, 0, C6057j1.f42045a, obj5);
                i |= 1;
            } else if (mo4084x == 1) {
                obj4 = mo2187c.mo2199o(c9009Gp1, 1, C6136z0.f42242a, obj4);
                i |= 2;
            } else if (mo4084x == 2) {
                obj3 = mo2187c.mo2199o(c9009Gp1, 2, C6018c1.f41958a, obj3);
                i |= 4;
            } else if (mo4084x == 3) {
                obj2 = mo2187c.mo2199o(c9009Gp1, 3, FirstPartyData$$serializer.INSTANCE, obj2);
                i |= 8;
            } else {
                if (mo4084x != 4) {
                    throw new UnknownFieldException(mo4084x);
                }
                obj = mo2187c.mo2199o(c9009Gp1, 4, C6072m1.f42092a, obj);
                i |= 16;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6127x1(i, (C6067l1) obj5, (C6012b1) obj4, (C6030e1) obj3, (FirstPartyData) obj2, (C6082o1) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42211b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6127x1 c6127x1 = (C6127x1) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6127x1, "value");
        C9009Gp1 c9009Gp1 = f42211b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6127x1.m28056a(c6127x1, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
