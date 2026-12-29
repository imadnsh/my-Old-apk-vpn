package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ڍ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4202 implements InterfaceC4405 {

    /* renamed from: ﻛ */
    public final /* synthetic */ List f32153;

    /* renamed from: ｋ */
    public final /* synthetic */ C4740 f32154;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4431 f32155;

    /* renamed from: ﾒ */
    public final /* synthetic */ C4791 f32156;

    public C4202(C4791 c4791, C4431 c4431, C4740 c4740, List list) {
        this.f32156 = c4791;
        this.f32155 = c4431;
        this.f32154 = c4740;
        this.f32153 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4405
    /* renamed from: ﾒ */
    public final boolean mo20497(InterfaceC4408 interfaceC4408) {
        C4048 c4048 = this.f32156.f34224;
        C4431 c4431 = this.f32155;
        C4740 c4740 = this.f32154;
        List list = this.f32153;
        AbstractC4109 abstractC4109 = c4048.f31586;
        if (abstractC4109 != null && !abstractC4109.mo20650(interfaceC4408)) {
            return false;
        }
        if (c4048.f31585 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, interfaceC4408);
        C4671 c4671 = c4048.f31585;
        c4671.getClass();
        return c4671.m20968(c4431, c4431.f32835, c4740, arrayList).m20885();
    }
}
