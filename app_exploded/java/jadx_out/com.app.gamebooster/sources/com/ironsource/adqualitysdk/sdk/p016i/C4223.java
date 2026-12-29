package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import java.util.LinkedHashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ۊ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4223 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4145 f32192;

    /* renamed from: ﻛ */
    public final /* synthetic */ LinkedHashMap f32193;

    /* renamed from: ｋ */
    public final /* synthetic */ Context f32194;

    /* renamed from: ﾇ */
    public final /* synthetic */ C3986 f32195;

    public C4223(C4145 c4145, C3986 c3986, Context context, LinkedHashMap linkedHashMap) {
        this.f32192 = c4145;
        this.f32195 = c3986;
        this.f32194 = context;
        this.f32193 = linkedHashMap;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean mo20896;
        AbstractC3865n.m20532(new C4233(this));
        C4145 c4145 = this.f32192;
        Context context = this.f32194;
        LinkedHashMap linkedHashMap = this.f32193;
        synchronized (c4145) {
            mo20896 = AbstractC4622.m20895().mo20896();
        }
        if (!mo20896) {
            AbstractC3865n.m20537(new C4184(c4145), AbstractC4622.m20895().mo20913());
        }
        AbstractC3865n.m20532(new C4154(c4145, context, linkedHashMap));
    }
}
