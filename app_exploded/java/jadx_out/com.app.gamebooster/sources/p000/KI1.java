package p000;

import com.ironsource.C5259qe;
import com.ironsource.InterfaceC5278re;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KI1 implements InterfaceC5278re {

    /* renamed from: a */
    public final C5259qe f7844a;

    /* renamed from: b */
    public MI1 f7845b;

    public KI1(C5259qe c5259qe) {
        this.f7844a = c5259qe;
        c5259qe.m23485a(this);
    }

    @Override // com.ironsource.InterfaceC5278re
    public final void onAdInstanceDidBecomeVisible() {
        IronLog.CALLBACK.info("RewardedAdListener onRewardedAdShown adInfo: " + this.f7844a.m23486b());
        MI1 mi1 = this.f7845b;
        if (mi1 != null) {
            mi1.onRewardedAdShown(this);
        }
    }

    @Override // com.ironsource.InterfaceC5278re
    public final void onRewardedAdClicked() {
        IronLog.CALLBACK.info("RewardedAdListener onRewardedAdClicked adInfo: " + this.f7844a.m23486b());
        MI1 mi1 = this.f7845b;
        if (mi1 != null) {
            mi1.onRewardedAdClicked(this);
        }
    }

    @Override // com.ironsource.InterfaceC5278re
    public final void onRewardedAdDismissed() {
        IronLog.CALLBACK.info("RewardedAdListener onRewardedAdDismissed adInfo: " + this.f7844a.m23486b());
        MI1 mi1 = this.f7845b;
        if (mi1 != null) {
            mi1.onRewardedAdDismissed(this);
        }
    }

    @Override // com.ironsource.InterfaceC5278re
    public final void onRewardedAdFailedToShow(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        IronLog.CALLBACK.info("RewardedAdListener onRewardedAdFailedToShow error: " + ironSourceError + " adInfo: " + this.f7844a.m23486b());
        MI1 mi1 = this.f7845b;
        if (mi1 != null) {
            mi1.onRewardedAdFailedToShow(this, ironSourceError);
        }
    }

    @Override // com.ironsource.InterfaceC5278re
    public final void onRewardedAdShown() {
        IronLog.CALLBACK.info("RewardedAdListener onRewardedAdShown adInfo: " + this.f7844a.m23486b());
        MI1 mi1 = this.f7845b;
        if (mi1 != null) {
            mi1.onRewardedAdShown(this);
        }
    }

    @Override // com.ironsource.InterfaceC5278re
    public final void onUserEarnedReward() {
        IronLog.CALLBACK.info("RewardedAdListener onUserEarnedReward adInfo: " + this.f7844a.m23486b());
        MI1 mi1 = this.f7845b;
        if (mi1 != null) {
            mi1.onUserEarnedReward(this);
        }
    }
}
