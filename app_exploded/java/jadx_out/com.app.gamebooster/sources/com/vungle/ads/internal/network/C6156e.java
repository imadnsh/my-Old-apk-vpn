package com.vungle.ads.internal.network;

import com.ironsource.C3335Cc;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13160t10;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.network.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6156e implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6156e f42284a = new C6156e();

    /* renamed from: b */
    public static final /* synthetic */ C13160t10 f42285b;

    static {
        C13160t10 c13160t10 = new C13160t10("com.vungle.ads.internal.network.HttpMethod", 2);
        c13160t10.m2796k(C3335Cc.f28222a, false);
        c13160t10.m2796k("POST", false);
        f42285b = c13160t10;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        return new InterfaceC14014yF0[0];
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return EnumC6160g.values()[interfaceC0415GM.mo2178B(f42285b)];
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f42285b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        EnumC6160g enumC6160g = (EnumC6160g) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(enumC6160g, "value");
        i00.mo3401n(f42285b, enumC6160g.ordinal());
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
