package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.Handler;
import java.util.LinkedHashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ח */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4154 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4145 f31948;

    /* renamed from: ｋ */
    public final /* synthetic */ LinkedHashMap f31949;

    /* renamed from: ﾇ */
    public final /* synthetic */ Context f31950;

    public C4154(C4145 c4145, Context context, LinkedHashMap linkedHashMap) {
        this.f31948 = c4145;
        this.f31950 = context;
        this.f31949 = linkedHashMap;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f31948.f31928 = AbstractC4622.m20895().mo20911();
        this.f31948.m20679(this.f31950, this.f31949, new C4175(this));
        AbstractC4622 m20895 = AbstractC4622.m20895();
        C4167 c4167 = new C4167(this);
        C4623 c4623 = (C4623) m20895;
        Handler handler = c4623.f33580;
        if (handler != null) {
            handler.post(new C4676(c4623, c4167));
        }
    }
}
