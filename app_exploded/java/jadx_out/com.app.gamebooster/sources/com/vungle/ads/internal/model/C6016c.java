package com.vungle.ads.internal.model;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C8125sp;
import p000.C8356wF;
import p000.C8726Bj0;
import p000.C9009Gp1;
import p000.I00;
import p000.IF1;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;
import p000.QT0;
import p000.XD0;

/* renamed from: com.vungle.ads.internal.model.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6016c implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6016c f41956a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f41957b;

    static {
        C6016c c6016c = new C6016c();
        f41956a = c6016c;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.AdPayload", c6016c, 7);
        c9009Gp1.m2796k("ads", true);
        c9009Gp1.m2796k("config", true);
        c9009Gp1.m2796k("expiryWindowStart", true);
        c9009Gp1.m2796k("mraidFiles", true);
        c9009Gp1.m2796k("incentivizedTextSettings", true);
        c9009Gp1.m2796k("assetsFullyDownloaded", true);
        c9009Gp1.m2796k("indexFilePath", true);
        f41957b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(new C1372Uh(C6110u.f42189a, 0));
        InterfaceC14014yF0 m10824G2 = AbstractC10379bz0.m10824G(C6137z1.f42244a);
        InterfaceC14014yF0 m10824G3 = AbstractC10379bz0.m10824G(QT0.f12489a);
        XD0 mo3768b = IF1.f6249a.mo3768b(ConcurrentHashMap.class);
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{m10824G, m10824G2, m10824G3, new C8356wF(mo3768b, new InterfaceC14014yF0[]{c13488v12, c13488v12}), new C8726Bj0(c13488v12, c13488v12, 1), C8125sp.f57232a, AbstractC10379bz0.m10824G(c13488v12)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f41957b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean z2 = false;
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
                    obj6 = mo2187c.mo2199o(c9009Gp1, 0, new C1372Uh(C6110u.f42189a, 0), obj6);
                    i |= 1;
                    break;
                case 1:
                    obj5 = mo2187c.mo2199o(c9009Gp1, 1, C6137z1.f42244a, obj5);
                    i |= 2;
                    break;
                case 2:
                    obj4 = mo2187c.mo2199o(c9009Gp1, 2, QT0.f12489a, obj4);
                    i |= 4;
                    break;
                case 3:
                    XD0 mo3768b = IF1.f6249a.mo3768b(ConcurrentHashMap.class);
                    C13488v12 c13488v12 = C13488v12.f58779a;
                    obj3 = mo2187c.mo2209z(c9009Gp1, 3, new C8356wF(mo3768b, new InterfaceC14014yF0[]{c13488v12, c13488v12}), obj3);
                    i |= 8;
                    break;
                case 4:
                    C13488v12 c13488v122 = C13488v12.f58779a;
                    obj2 = mo2187c.mo2209z(c9009Gp1, 4, new C8726Bj0(c13488v122, c13488v122, 1), obj2);
                    i |= 16;
                    break;
                case 5:
                    z2 = mo2187c.mo2180D(c9009Gp1, 5);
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
        return new C6071m0(i, (List) obj6, (C6059j3) obj5, (Long) obj4, (ConcurrentHashMap) obj3, (Map) obj2, z2, (String) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f41957b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6071m0 c6071m0 = (C6071m0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6071m0, "value");
        C9009Gp1 c9009Gp1 = f41957b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6071m0.m27934a(c6071m0, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
