package com.vungle.ads.internal.model;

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

/* renamed from: com.vungle.ads.internal.model.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6090q implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6090q f42153a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42154b;

    static {
        C6090q c6090q = new C6090q();
        f42153a = c6090q;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.AdPayload.EmbeddedBrowserConfig", c6090q, 4);
        c9009Gp1.m2796k("store_view_pattern", true);
        c9009Gp1.m2796k("ii_url", true);
        c9009Gp1.m2796k("scheme_whitelist", true);
        c9009Gp1.m2796k("appstore_url_pattern", true);
        f42154b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(new C1372Uh(c13488v12, 0)), AbstractC10379bz0.m10824G(c13488v12)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42154b;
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
                obj4 = mo2187c.mo2199o(c9009Gp1, 0, C13488v12.f58779a, obj4);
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
                obj = mo2187c.mo2199o(c9009Gp1, 3, C13488v12.f58779a, obj);
                i |= 8;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6100s(i, (String) obj4, (String) obj3, (List) obj2, (String) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42154b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6100s c6100s = (C6100s) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6100s, "value");
        C9009Gp1 c9009Gp1 = f42154b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6100s.m28027a(c6100s, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
