package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ȓ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3964 implements InterfaceC4776 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4864 f31324;

    /* renamed from: ﻛ */
    public final /* synthetic */ List f31325;

    /* renamed from: ｋ */
    public final /* synthetic */ C4740 f31326;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4431 f31327;

    /* renamed from: ﾒ */
    public final /* synthetic */ C4671 f31328;

    public C3964(C4864 c4864, C4671 c4671, C4431 c4431, C4740 c4740, List list) {
        this.f31324 = c4864;
        this.f31328 = c4671;
        this.f31327 = c4431;
        this.f31326 = c4740;
        this.f31325 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4776
    /* renamed from: ﾒ */
    public final boolean mo20588(ViewOnTouchListenerC4772 viewOnTouchListenerC4772, View view, MotionEvent motionEvent) {
        C4671 c4671 = this.f31328;
        C4431 c4431 = this.f31327;
        C4740 c4740 = this.f31326;
        ArrayList m21061 = C4864.m21061(this.f31324, this.f31325, new Object[]{this, viewOnTouchListenerC4772, view, motionEvent});
        c4671.getClass();
        return c4671.m20968(c4431, c4431.f32835, c4740, m21061).m20885();
    }
}
