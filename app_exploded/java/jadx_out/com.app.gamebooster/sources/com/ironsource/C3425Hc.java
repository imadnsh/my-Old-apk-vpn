package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.IronSourceNetwork;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Hc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3425Hc implements InterfaceC3407Gc {
    @Override // com.ironsource.InterfaceC3407Gc
    /* renamed from: a */
    public void mo18435a(C4955da c4955da) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        try {
            IronSourceNetwork.destroyAd(c4955da);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.ADAPTER_API.verbose("destroy ad with identifier: " + c4955da.m21449e() + " failed. error: " + e.getMessage());
        }
    }
}
