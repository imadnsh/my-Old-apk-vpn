package com.vungle.ads.internal.model;

import androidx.media3.common.C1848C;
import com.ironsource.C4933c7;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13184t90;
import p000.C13488v12;
import p000.C8125sp;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;
import p000.QT0;

/* renamed from: com.vungle.ads.internal.model.m3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6074m3 implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6074m3 f42100a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f42101b;

    static {
        C6074m3 c6074m3 = new C6074m3();
        f42100a = c6074m3;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.DeviceNode.VungleExt", c6074m3, 23);
        c9009Gp1.m2796k("is_google_play_services_available", true);
        c9009Gp1.m2796k("app_set_id", true);
        c9009Gp1.m2796k("app_set_id_scope", true);
        c9009Gp1.m2796k("battery_level", true);
        c9009Gp1.m2796k("battery_state", true);
        c9009Gp1.m2796k("battery_saver_enabled", true);
        c9009Gp1.m2796k("connection_type", true);
        c9009Gp1.m2796k("connection_type_detail", true);
        c9009Gp1.m2796k("locale", true);
        c9009Gp1.m2796k("language", true);
        c9009Gp1.m2796k("time_zone", true);
        c9009Gp1.m2796k("volume_level", true);
        c9009Gp1.m2796k("sound_enabled", true);
        c9009Gp1.m2796k("is_tv", true);
        c9009Gp1.m2796k("sd_card_available", true);
        c9009Gp1.m2796k("is_sideload_enabled", true);
        c9009Gp1.m2796k(C4933c7.f34710l1, true);
        c9009Gp1.m2796k("amazon_advertising_id", true);
        c9009Gp1.m2796k("sit", true);
        c9009Gp1.m2796k("oit", true);
        c9009Gp1.m2796k("ort", true);
        c9009Gp1.m2796k("obt", true);
        c9009Gp1.m2796k("gp_version", true);
        f42101b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(c13488v12);
        C8916Ex0 c8916Ex0 = C8916Ex0.f3867a;
        InterfaceC14014yF0 m10824G2 = AbstractC10379bz0.m10824G(c8916Ex0);
        InterfaceC14014yF0 m10824G3 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G4 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G5 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G6 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G7 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G8 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G9 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G10 = AbstractC10379bz0.m10824G(c13488v12);
        QT0 qt0 = QT0.f12489a;
        InterfaceC14014yF0 m10824G11 = AbstractC10379bz0.m10824G(qt0);
        InterfaceC14014yF0 m10824G12 = AbstractC10379bz0.m10824G(qt0);
        InterfaceC14014yF0 m10824G13 = AbstractC10379bz0.m10824G(qt0);
        InterfaceC14014yF0 m10824G14 = AbstractC10379bz0.m10824G(qt0);
        InterfaceC14014yF0 m10824G15 = AbstractC10379bz0.m10824G(c13488v12);
        C8125sp c8125sp = C8125sp.f57232a;
        C13184t90 c13184t90 = C13184t90.f57583a;
        return new InterfaceC14014yF0[]{c8125sp, m10824G, m10824G2, c13184t90, m10824G3, c8916Ex0, m10824G4, m10824G5, m10824G6, m10824G7, m10824G8, c13184t90, c8916Ex0, c8125sp, c8916Ex0, c8125sp, m10824G9, m10824G10, m10824G11, m10824G12, m10824G13, m10824G14, m10824G15};
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        Object obj;
        Object obj2;
        int i;
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C9009Gp1 c9009Gp1 = f42101b;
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
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z = true;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        boolean z4 = false;
        Object obj17 = null;
        while (z) {
            Object obj18 = obj4;
            int mo4084x = mo2187c.mo4084x(c9009Gp1);
            Object obj19 = obj5;
            switch (mo4084x) {
                case -1:
                    obj = obj19;
                    obj2 = obj3;
                    z = false;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 0:
                    obj = obj19;
                    obj2 = obj3;
                    z2 = mo2187c.mo2180D(c9009Gp1, 0);
                    obj16 = obj16;
                    i = 1;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 1:
                    obj = obj19;
                    obj2 = obj3;
                    obj16 = mo2187c.mo2199o(c9009Gp1, 1, C13488v12.f58779a, obj16);
                    obj18 = obj18;
                    i = 2;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 2:
                    obj2 = obj3;
                    obj = obj19;
                    obj18 = mo2187c.mo2199o(c9009Gp1, 2, C8916Ex0.f3867a, obj18);
                    i = 4;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 3:
                    obj2 = obj3;
                    f = mo2187c.mo2207w(c9009Gp1, 3);
                    obj = obj19;
                    i = 8;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 4:
                    obj2 = obj3;
                    obj = mo2187c.mo2199o(c9009Gp1, 4, C13488v12.f58779a, obj19);
                    i = 16;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 5:
                    i = 32;
                    i3 = mo2187c.mo2197l(c9009Gp1, 5);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 6:
                    i = 64;
                    obj15 = mo2187c.mo2199o(c9009Gp1, 6, C13488v12.f58779a, obj15);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 7:
                    i = 128;
                    obj14 = mo2187c.mo2199o(c9009Gp1, 7, C13488v12.f58779a, obj14);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 8:
                    i = 256;
                    obj13 = mo2187c.mo2199o(c9009Gp1, 8, C13488v12.f58779a, obj13);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 9:
                    i = 512;
                    obj12 = mo2187c.mo2199o(c9009Gp1, 9, C13488v12.f58779a, obj12);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 10:
                    i = 1024;
                    obj11 = mo2187c.mo2199o(c9009Gp1, 10, C13488v12.f58779a, obj11);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 11:
                    i = 2048;
                    f2 = mo2187c.mo2207w(c9009Gp1, 11);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 12:
                    i = 4096;
                    i4 = mo2187c.mo2197l(c9009Gp1, 12);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 13:
                    i = 8192;
                    z3 = mo2187c.mo2180D(c9009Gp1, 13);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 14:
                    i = 16384;
                    i5 = mo2187c.mo2197l(c9009Gp1, 14);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 15:
                    i = 32768;
                    z4 = mo2187c.mo2180D(c9009Gp1, 15);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 16:
                    Object mo2199o = mo2187c.mo2199o(c9009Gp1, 16, C13488v12.f58779a, obj10);
                    i = C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    obj10 = mo2199o;
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 17:
                    i = 131072;
                    obj9 = mo2187c.mo2199o(c9009Gp1, 17, C13488v12.f58779a, obj9);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 18:
                    i = 262144;
                    obj8 = mo2187c.mo2199o(c9009Gp1, 18, QT0.f12489a, obj8);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 19:
                    i = 524288;
                    obj7 = mo2187c.mo2199o(c9009Gp1, 19, QT0.f12489a, obj7);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 20:
                    i = 1048576;
                    obj6 = mo2187c.mo2199o(c9009Gp1, 20, QT0.f12489a, obj6);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 21:
                    i = 2097152;
                    obj17 = mo2187c.mo2199o(c9009Gp1, 21, QT0.f12489a, obj17);
                    obj = obj19;
                    obj2 = obj3;
                    i2 |= i;
                    obj4 = obj18;
                    obj3 = obj2;
                    obj5 = obj;
                case 22:
                    obj3 = mo2187c.mo2199o(c9009Gp1, 22, C13488v12.f58779a, obj3);
                    i2 |= 4194304;
                    obj4 = obj18;
                    obj5 = obj19;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
        Object obj20 = obj5;
        mo2187c.mo2186b(c9009Gp1);
        return new C6084o3(i2, z2, (String) obj16, (Integer) obj4, f, (String) obj20, i3, (String) obj15, (String) obj14, (String) obj13, (String) obj12, (String) obj11, f2, i4, z3, i5, z4, (String) obj10, (String) obj9, (Long) obj8, (Long) obj7, (Long) obj6, (Long) obj17, (String) obj3);
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42101b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6084o3 c6084o3 = (C6084o3) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6084o3, "value");
        C9009Gp1 c9009Gp1 = f42101b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6084o3.m27983a(c6084o3, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
