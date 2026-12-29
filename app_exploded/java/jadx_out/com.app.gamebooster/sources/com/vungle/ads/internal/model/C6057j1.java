package com.vungle.ads.internal.model;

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
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.j1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6057j1 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6057j1 f42045a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42046b;

    static {
        C6057j1 c6057j1 = new C6057j1();
        f42045a = c6057j1;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.CommonRequestBody.GDPR", c6057j1, 4);
        c9009Gp1.m2796k("consent_status", false);
        c9009Gp1.m2796k("consent_source", false);
        c9009Gp1.m2796k("consent_timestamp", false);
        c9009Gp1.m2796k("consent_message_version", false);
        f42046b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{c13488v12, c13488v12, QT0.f12489a, c13488v12};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42046b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                str = mo2187c.mo2194i(c9009Gp1, 0);
                i |= 1;
            } else if (mo4084x == 1) {
                str2 = mo2187c.mo2194i(c9009Gp1, 1);
                i |= 2;
            } else if (mo4084x == 2) {
                j = mo2187c.mo2202r(c9009Gp1, 2);
                i |= 4;
            } else {
                if (mo4084x != 3) {
                    throw new UnknownFieldException(mo4084x);
                }
                str3 = mo2187c.mo2194i(c9009Gp1, 3);
                i |= 8;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6067l1(i, str, str2, j, str3);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42046b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6067l1 c6067l1 = (C6067l1) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6067l1, "value");
        C9009Gp1 c9009Gp1 = f42046b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6067l1.m27931a(c6067l1, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
