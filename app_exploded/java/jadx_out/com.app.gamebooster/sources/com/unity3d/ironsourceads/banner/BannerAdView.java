package com.unity3d.ironsourceads.banner;

import android.widget.FrameLayout;
import com.ironsource.C5008g3;
import com.ironsource.InterfaceC5027h3;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.C1442Vl;
import p000.InterfaceC1777am;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class BannerAdView extends FrameLayout implements InterfaceC5027h3 {

    /* renamed from: a */
    public C5008g3 f41391a;

    /* renamed from: b */
    public InterfaceC1777am f41392b;

    public final C1442Vl getAdInfo() {
        C5008g3 c5008g3 = this.f41391a;
        if (c5008g3 != null) {
            return c5008g3.m21782c();
        }
        AbstractC10379bz0.m10851d0("bannerAdViewInternal");
        throw null;
    }

    public final InterfaceC1777am getListener() {
        return this.f41392b;
    }

    @Override // com.ironsource.InterfaceC5027h3
    public final void onBannerAdClicked() {
        IronLog.CALLBACK.info("BannerAdViewListener onBannerAdClicked adInfo: " + getAdInfo());
        InterfaceC1777am interfaceC1777am = this.f41392b;
        if (interfaceC1777am != null) {
            interfaceC1777am.onBannerAdClicked(this);
        }
    }

    @Override // com.ironsource.InterfaceC5027h3
    public final void onBannerAdShown() {
        IronLog.CALLBACK.info("BannerAdViewListener onBannerAdShown adInfo: " + getAdInfo());
        InterfaceC1777am interfaceC1777am = this.f41392b;
        if (interfaceC1777am != null) {
            interfaceC1777am.onBannerAdShown(this);
        }
    }

    public final void setListener(InterfaceC1777am interfaceC1777am) {
        this.f41392b = interfaceC1777am;
    }
}
