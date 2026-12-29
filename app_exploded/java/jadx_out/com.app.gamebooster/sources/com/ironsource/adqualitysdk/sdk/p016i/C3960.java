package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ȉ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3960 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C3932 f31317;

    /* renamed from: ﻛ */
    public final /* synthetic */ MotionEvent f31318;

    /* renamed from: ｋ */
    public final /* synthetic */ View f31319;

    /* renamed from: ﾇ */
    public final /* synthetic */ ViewOnTouchListenerC4772 f31320;

    public C3960(C3932 c3932, ViewOnTouchListenerC4772 viewOnTouchListenerC4772, View view, MotionEvent motionEvent) {
        this.f31317 = c3932;
        this.f31320 = viewOnTouchListenerC4772;
        this.f31319 = view;
        this.f31318 = motionEvent;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f31317.f31264.mo20588(this.f31320, this.f31319, this.f31318);
    }
}
