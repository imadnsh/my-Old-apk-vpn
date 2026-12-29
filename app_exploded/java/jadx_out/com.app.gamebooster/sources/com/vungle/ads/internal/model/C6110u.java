package com.vungle.ads.internal.model;

import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5611t;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6110u implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6110u f42189a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42190b;

    static {
        C6110u c6110u = new C6110u();
        f42189a = c6110u;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.AdPayload.PlacementAdUnit", c6110u, 3);
        c9009Gp1.m2796k("placement_reference_id", true);
        c9009Gp1.m2796k(C5611t.f40054c, true);
        c9009Gp1.m2796k("csb", true);
        f42190b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(C13488v12.f58779a), AbstractC10379bz0.m10824G(C6040g.f41991a), AbstractC10379bz0.m10824G(C6055j.f42040a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42190b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                obj3 = mo2187c.mo2199o(c9009Gp1, 0, C13488v12.f58779a, obj3);
                i |= 1;
            } else if (mo4084x == 1) {
                obj2 = mo2187c.mo2199o(c9009Gp1, 1, C6040g.f41991a, obj2);
                i |= 2;
            } else {
                if (mo4084x != 2) {
                    throw new UnknownFieldException(mo4084x);
                }
                obj = mo2187c.mo2199o(c9009Gp1, 2, C6055j.f42040a, obj);
                i |= 4;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6120w(i, (String) obj3, (C6050i) obj2, (C6065l) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42190b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6120w c6120w = (C6120w) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6120w, "value");
        C9009Gp1 c9009Gp1 = f42190b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6120w.m28044a(c6120w, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
