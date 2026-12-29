package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ঌ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4245 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4145 f32229;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4656 f32230;

    public C4245(C4145 c4145, C4656 c4656) {
        this.f32229 = c4145;
        this.f32230 = c4656;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4145 c4145 = this.f32229;
        C4656 c4656 = this.f32230;
        synchronized (c4145) {
            if (c4145.f31936.get()) {
                AbstractC3865n.m20536(new C4242(c4656));
            } else {
                ((ArrayList) c4145.m20673()).add(c4656);
            }
        }
    }
}
