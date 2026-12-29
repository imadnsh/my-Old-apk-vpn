package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3859l extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4740 f30829;

    /* renamed from: ﻛ */
    public final /* synthetic */ C4431 f30830;

    /* renamed from: ｋ */
    public final /* synthetic */ C4671 f30831;

    /* renamed from: ﾇ */
    public final /* synthetic */ List f30832;

    public C3859l(List list, C4671 c4671, C4431 c4431, C4740 c4740) {
        this.f30832 = list;
        this.f30831 = c4671;
        this.f30830 = c4431;
        this.f30829 = c4740;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f30832.add(0, this);
        C4671 c4671 = this.f30831;
        C4431 c4431 = this.f30830;
        C4740 c4740 = this.f30829;
        List list = this.f30832;
        c4671.getClass();
        c4671.m20968(c4431, c4431.f32835, c4740, list);
        this.f30832.remove(0);
    }
}
