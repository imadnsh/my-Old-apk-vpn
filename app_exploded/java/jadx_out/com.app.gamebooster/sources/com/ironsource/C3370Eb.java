package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import p000.AN0;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;

/* renamed from: com.ironsource.Eb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3370Eb {

    /* renamed from: com.ironsource.Eb$a */
    public static final class a implements InterfaceC5237pb {

        /* renamed from: a */
        final /* synthetic */ AN0 f28339a;

        public a(AN0 an0) {
            this.f28339a = an0;
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdClicked(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayRewardedAdListener.onAdClicked() adInfo: " + c12400oN0);
            this.f28339a.onAdClicked(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdClosed(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayRewardedAdListener.onAdClosed() adInfo: " + c12400oN0);
            this.f28339a.onAdClosed(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdDisplayFailed(C12235nN0 c12235nN0, C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12235nN0, "error");
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayRewardedAdListener.onAdDisplayFailed() adInfo: " + c12400oN0 + " error: " + c12235nN0);
            this.f28339a.onAdDisplayFailed(c12235nN0, c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdDisplayed(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayRewardedAdListener.onAdDisplayed() adInfo: " + c12400oN0);
            this.f28339a.onAdDisplayed(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdInfoChanged(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayRewardedAdListener.onAdInfoChanged() adInfo: " + c12400oN0);
            this.f28339a.onAdInfoChanged(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdLoadFailed(C12235nN0 c12235nN0) {
            AbstractC10379bz0.m10865q(c12235nN0, "error");
            IronLog.CALLBACK.info("LevelPlayRewardedAdListener.onAdLoadFailed() error: " + c12235nN0);
            this.f28339a.onAdLoadFailed(c12235nN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdLoaded(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayRewardedAdListener.onAdLoaded() adInfo: " + c12400oN0);
            this.f28339a.onAdLoaded(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdRewarded(LevelPlayReward levelPlayReward, C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(levelPlayReward, C5336t.f37825j);
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayRewardedAdListener.onAdRewarded() reward: " + levelPlayReward + " adInfo: " + c12400oN0);
            this.f28339a.onAdRewarded(levelPlayReward, c12400oN0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final InterfaceC5237pb m18215b(AN0 an0) {
        return new a(an0);
    }
}
