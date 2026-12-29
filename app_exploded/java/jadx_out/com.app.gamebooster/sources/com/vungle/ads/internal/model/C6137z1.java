package com.vungle.ads.internal.model;

import androidx.media3.common.C1848C;
import com.ironsource.C3480Kd;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C8125sp;
import p000.C8726Bj0;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.z1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6137z1 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6137z1 f42244a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42245b;

    static {
        C6137z1 c6137z1 = new C6137z1();
        f42244a = c6137z1;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.ConfigPayload", c6137z1, 21);
        c9009Gp1.m2796k("reuse_assets", true);
        c9009Gp1.m2796k("config", true);
        c9009Gp1.m2796k("endpoints", true);
        c9009Gp1.m2796k("log_metrics", true);
        c9009Gp1.m2796k(C3480Kd.f28848c, true);
        c9009Gp1.m2796k("user", true);
        c9009Gp1.m2796k("config_extension", true);
        c9009Gp1.m2796k("disable_ad_id", true);
        c9009Gp1.m2796k("ri_enabled", true);
        c9009Gp1.m2796k("session_timeout", true);
        c9009Gp1.m2796k("wait_for_connectivity_for_tpat", true);
        c9009Gp1.m2796k("sdk_session_timeout", true);
        c9009Gp1.m2796k("signals_disabled", true);
        c9009Gp1.m2796k("fpd_enabled", true);
        c9009Gp1.m2796k("rta_debugging", true);
        c9009Gp1.m2796k("config_last_validated_ts", true);
        c9009Gp1.m2796k("auto_redirect", true);
        c9009Gp1.m2796k("enable_ot", true);
        c9009Gp1.m2796k("prewarm_webview", true);
        c9009Gp1.m2796k("vm_templates", true);
        c9009Gp1.m2796k("ilrd", true);
        f42245b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(C6025d2.f41972a);
        InterfaceC14014yF0 m10824G2 = AbstractC10379bz0.m10824G(C6048h2.f42006a);
        InterfaceC14014yF0 m10824G3 = AbstractC10379bz0.m10824G(C6063k2.f42070a);
        InterfaceC14014yF0 m10824G4 = AbstractC10379bz0.m10824G(C6026d3.f41974a);
        InterfaceC14014yF0 m10824G5 = AbstractC10379bz0.m10824G(new C1372Uh(C6114u3.f42206a, 0));
        InterfaceC14014yF0 m10824G6 = AbstractC10379bz0.m10824G(C6044g3.f41995a);
        C13488v12 c13488v12 = C13488v12.f58779a;
        InterfaceC14014yF0 m10824G7 = AbstractC10379bz0.m10824G(c13488v12);
        C8125sp c8125sp = C8125sp.f57232a;
        InterfaceC14014yF0 m10824G8 = AbstractC10379bz0.m10824G(c8125sp);
        InterfaceC14014yF0 m10824G9 = AbstractC10379bz0.m10824G(c8125sp);
        C8916Ex0 c8916Ex0 = C8916Ex0.f3867a;
        return new InterfaceC14014yF0[]{m10824G, m10824G2, m10824G3, m10824G4, m10824G5, m10824G6, m10824G7, m10824G8, m10824G9, AbstractC10379bz0.m10824G(c8916Ex0), AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(c8916Ex0), AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(QT0.f12489a), AbstractC10379bz0.m10824G(C6007a2.f41942a), AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(new C8726Bj0(c13488v12, c8916Ex0, 1)), AbstractC10379bz0.m10824G(C6113u2.f42204a)};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        Object obj;
        Object obj2;
        int i;
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42245b;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(c9009Gp1);
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        Object obj6 = null;
        Object obj7 = null;
        Object obj8 = null;
        Object obj9 = null;
        Object obj10 = null;
        Object obj11 = null;
        Object obj12 = null;
        Object obj13 = null;
        Object obj14 = null;
        Object obj15 = null;
        Object obj16 = null;
        Object obj17 = null;
        Object obj18 = null;
        Object obj19 = null;
        Object obj20 = null;
        Object obj21 = null;
        Object obj22 = null;
        Object obj23 = null;
        boolean z = true;
        int i2 = 0;
        while (true) {
            Object obj24 = obj4;
            if (!z) {
                Object obj25 = obj5;
                mo2187c.mo2186b(c9009Gp1);
                return new C6059j3(i2, (C6037f2) obj23, (C6058j2) obj22, (C6073m2) obj21, (C6038f3) obj20, (List) obj19, (C6054i3) obj18, (String) obj17, (Boolean) obj24, (Boolean) obj25, (Integer) obj16, (Boolean) obj15, (Integer) obj14, (Boolean) obj13, (Boolean) obj12, (Boolean) obj11, (Long) obj10, (C6019c2) obj9, (Boolean) obj8, (Boolean) obj7, (Map) obj6, (C6020c3) obj3);
            }
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            Object obj26 = obj5;
            switch (mo4084x) {
                case -1:
                    obj = obj3;
                    z = false;
                    obj4 = obj24;
                    obj5 = obj26;
                    obj3 = obj;
                case 0:
                    obj = obj3;
                    obj2 = obj21;
                    obj23 = mo2187c.mo2199o(c9009Gp1, 0, C6025d2.f41972a, obj23);
                    obj4 = obj24;
                    i = 1;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 1:
                    obj = obj3;
                    obj2 = obj21;
                    obj22 = mo2187c.mo2199o(c9009Gp1, 1, C6048h2.f42006a, obj22);
                    obj4 = obj24;
                    i = 2;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 2:
                    obj = obj3;
                    obj2 = mo2187c.mo2199o(c9009Gp1, 2, C6063k2.f42070a, obj21);
                    obj4 = obj24;
                    i = 4;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 3:
                    obj = obj3;
                    obj20 = mo2187c.mo2199o(c9009Gp1, 3, C6026d3.f41974a, obj20);
                    obj2 = obj21;
                    obj4 = obj24;
                    i = 8;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 4:
                    obj = obj3;
                    obj19 = mo2187c.mo2199o(c9009Gp1, 4, new C1372Uh(C6114u3.f42206a, 0), obj19);
                    obj2 = obj21;
                    obj4 = obj24;
                    i = 16;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 5:
                    obj = obj3;
                    i = 32;
                    obj18 = mo2187c.mo2199o(c9009Gp1, 5, C6044g3.f41995a, obj18);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 6:
                    obj = obj3;
                    i = 64;
                    obj17 = mo2187c.mo2199o(c9009Gp1, 6, C13488v12.f58779a, obj17);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 7:
                    obj = obj3;
                    obj4 = mo2187c.mo2199o(c9009Gp1, 7, C8125sp.f57232a, obj24);
                    i = 128;
                    obj2 = obj21;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 8:
                    obj = obj3;
                    i = 256;
                    obj26 = mo2187c.mo2199o(c9009Gp1, 8, C8125sp.f57232a, obj26);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 9:
                    obj = obj3;
                    i = 512;
                    obj16 = mo2187c.mo2199o(c9009Gp1, 9, C8916Ex0.f3867a, obj16);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 10:
                    obj = obj3;
                    i = 1024;
                    obj15 = mo2187c.mo2199o(c9009Gp1, 10, C8125sp.f57232a, obj15);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 11:
                    obj = obj3;
                    i = 2048;
                    obj14 = mo2187c.mo2199o(c9009Gp1, 11, C8916Ex0.f3867a, obj14);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 12:
                    obj = obj3;
                    i = 4096;
                    obj13 = mo2187c.mo2199o(c9009Gp1, 12, C8125sp.f57232a, obj13);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 13:
                    obj = obj3;
                    i = 8192;
                    obj12 = mo2187c.mo2199o(c9009Gp1, 13, C8125sp.f57232a, obj12);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 14:
                    obj = obj3;
                    i = 16384;
                    obj11 = mo2187c.mo2199o(c9009Gp1, 14, C8125sp.f57232a, obj11);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 15:
                    obj = obj3;
                    i = 32768;
                    obj10 = mo2187c.mo2199o(c9009Gp1, 15, QT0.f12489a, obj10);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 16:
                    obj = obj3;
                    Object mo2199o = mo2187c.mo2199o(c9009Gp1, 16, C6007a2.f41942a, obj9);
                    i = C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    obj9 = mo2199o;
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 17:
                    obj = obj3;
                    i = 131072;
                    obj8 = mo2187c.mo2199o(c9009Gp1, 17, C8125sp.f57232a, obj8);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 18:
                    obj = obj3;
                    i = 262144;
                    obj7 = mo2187c.mo2199o(c9009Gp1, 18, C8125sp.f57232a, obj7);
                    obj2 = obj21;
                    obj4 = obj24;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 19:
                    obj = obj3;
                    i = 524288;
                    obj6 = mo2187c.mo2199o(c9009Gp1, 19, new C8726Bj0(C13488v12.f58779a, C8916Ex0.f3867a, 1), obj6);
                    obj2 = obj21;
                    obj4 = obj24;
                    obj16 = obj16;
                    i2 |= i;
                    obj21 = obj2;
                    obj5 = obj26;
                    obj3 = obj;
                case 20:
                    obj3 = mo2187c.mo2199o(c9009Gp1, 20, C6113u2.f42204a, obj3);
                    i2 |= 1048576;
                    obj4 = obj24;
                    obj5 = obj26;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42245b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6059j3 c6059j3 = (C6059j3) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6059j3, "value");
        C9009Gp1 c9009Gp1 = f42245b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6059j3.m27923a(c6059j3, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
