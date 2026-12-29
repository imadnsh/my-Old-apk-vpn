package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʔ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3998 implements InterfaceC4096 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4740 f31374;

    /* renamed from: ｋ */
    public final /* synthetic */ C4431 f31375;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4671 f31376;

    /* renamed from: ﾒ */
    public final /* synthetic */ ArrayList f31377;

    public C3998(ArrayList arrayList, C4671 c4671, C4431 c4431, C4740 c4740) {
        this.f31377 = arrayList;
        this.f31376 = c4671;
        this.f31375 = c4431;
        this.f31374 = c4740;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4096
    /* renamed from: ﾒ */
    public final void mo20608() {
        this.f31377.add(0, this);
        C4671 c4671 = this.f31376;
        C4431 c4431 = this.f31375;
        c4671.m20968(c4431, c4431.f32835, this.f31374, this.f31377);
        this.f31377.remove(0);
    }
}
