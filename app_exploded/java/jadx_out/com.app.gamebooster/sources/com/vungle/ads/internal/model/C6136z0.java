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

/* renamed from: com.vungle.ads.internal.model.z0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6136z0 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6136z0 f42242a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42243b;

    static {
        C6136z0 c6136z0 = new C6136z0();
        f42242a = c6136z0;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.CommonRequestBody.CCPA", c6136z0, 1);
        c9009Gp1.m2796k("status", false);
        f42243b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[]{C13488v12.f58779a};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42243b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        String str = null;
        boolean z = true;
        int i = 0;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else {
                if (mo4084x != 0) {
                    throw new UnknownFieldException(mo4084x);
                }
                str = mo2187c.mo2194i(c9009Gp1, 0);
                i = 1;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6012b1(i, str);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42243b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6012b1 c6012b1 = (C6012b1) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6012b1, "value");
        C9009Gp1 c9009Gp1 = f42243b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6012b1.m27885a(c6012b1, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
