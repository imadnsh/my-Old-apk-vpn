package com.ironsource;

import com.ironsource.mediationsdk.C5142d;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.B5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3310B5 implements InterfaceC4938cc<String, C5142d.a> {
    @Override // com.ironsource.InterfaceC4938cc
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C5142d.a mo17801a(String str) {
        AbstractC10379bz0.m10865q(str, "input");
        C5142d.a m22569a = C5142d.m22568b().m22569a(IronSourceNetworkBridge.jsonObjectInit(str));
        AbstractC10379bz0.m10864p(m22569a, "getAuctionDataFromResponse(...)");
        return m22569a;
    }
}
