package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.InterfaceC13705wN0;

/* renamed from: com.ironsource.sb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5294sb {

    /* renamed from: com.ironsource.sb$a */
    public static final class a implements InterfaceC5237pb {

        /* renamed from: a */
        final /* synthetic */ InterfaceC13705wN0 f37282a;

        public a(InterfaceC13705wN0 interfaceC13705wN0) {
            this.f37282a = interfaceC13705wN0;
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdClicked(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayInterstitialAdListener.onAdClicked() adInfo: " + c12400oN0);
            this.f37282a.onAdClicked(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdClosed(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayInterstitialAdListener.onAdClosed() adInfo: " + c12400oN0);
            this.f37282a.onAdClosed(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdDisplayFailed(C12235nN0 c12235nN0, C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12235nN0, "error");
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayInterstitialAdListener.onAdDisplayFailed() adInfo: " + c12400oN0 + " error: " + c12235nN0);
            this.f37282a.onAdDisplayFailed(c12235nN0, c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdDisplayed(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayInterstitialAdListener.onAdDisplayed() adInfo: " + c12400oN0);
            this.f37282a.onAdDisplayed(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdInfoChanged(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayInterstitialAdListener.onAdInfoChanged() adInfo: " + c12400oN0);
            this.f37282a.onAdInfoChanged(c12400oN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdLoadFailed(C12235nN0 c12235nN0) {
            AbstractC10379bz0.m10865q(c12235nN0, "error");
            IronLog.CALLBACK.info("LevelPlayInterstitialAdListener.onAdLoaded() error: " + c12235nN0);
            this.f37282a.onAdLoadFailed(c12235nN0);
        }

        @Override // com.ironsource.InterfaceC5237pb
        public void onAdLoaded(C12400oN0 c12400oN0) {
            AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
            IronLog.CALLBACK.info("LevelPlayInterstitialAdListener.onAdLoaded() adInfo: " + c12400oN0);
            this.f37282a.onAdLoaded(c12400oN0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final InterfaceC5237pb m23709b(InterfaceC13705wN0 interfaceC13705wN0) {
        return new a(interfaceC13705wN0);
    }
}
