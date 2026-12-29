package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ڋ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4200 extends AbstractRunnableC4637 {

    /* renamed from: ﻏ */
    public final /* synthetic */ C4145 f32144;

    /* renamed from: ﻐ */
    public final /* synthetic */ AbstractRunnableC4637 f32145;

    /* renamed from: ﻛ */
    public final /* synthetic */ AbstractC3992 f32146;

    /* renamed from: ｋ */
    public final /* synthetic */ Context f32147;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f32148;

    public C4200(C4145 c4145, String str, Context context, AbstractC3992 abstractC3992, AbstractRunnableC4637 abstractRunnableC4637) {
        this.f32144 = c4145;
        this.f32148 = str;
        this.f32147 = context;
        this.f32146 = abstractC3992;
        this.f32145 = abstractRunnableC4637;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (this.f32144.f31936.get()) {
            return;
        }
        AbstractC3865n.m20536(new C4207(this, this.f32148.toLowerCase()));
    }
}
