package com.vungle.ads.internal.model;

import com.speedchecker.android.sdk.Models.Config.Debug;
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

/* renamed from: com.vungle.ads.internal.model.g3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6044g3 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6044g3 f41995a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f41996b;

    static {
        C6044g3 c6044g3 = new C6044g3();
        f41995a = c6044g3;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.ConfigPayload.UserPrivacy", c6044g3, 2);
        c9009Gp1.m2796k(Debug.UNIQUE_ID_GDPR_MODE, true);
        c9009Gp1.m2796k("iab", true);
        f41996b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[]{AbstractC10379bz0.m10824G(C6078n2.f42104a), AbstractC10379bz0.m10824G(C6093q2.f42158a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f41996b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            if (mo4084x == -1) {
                z = false;
            } else if (mo4084x == 0) {
                obj2 = mo2187c.mo2199o(c9009Gp1, 0, C6078n2.f42104a, obj2);
                i |= 1;
            } else {
                if (mo4084x != 1) {
                    throw new UnknownFieldException(mo4084x);
                }
                obj = mo2187c.mo2199o(c9009Gp1, 1, C6093q2.f42158a, obj);
                i |= 2;
            }
        }
        mo2187c.mo2186b(c9009Gp1);
        return new C6054i3(i, (C6088p2) obj2, (C6108t2) obj);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f41996b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6054i3 c6054i3 = (C6054i3) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6054i3, "value");
        C9009Gp1 c9009Gp1 = f41996b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6054i3.m27916a(c6054i3, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
