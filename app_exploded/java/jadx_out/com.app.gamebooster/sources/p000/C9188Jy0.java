package p000;

import com.ironsource.C3566P9;
import com.ironsource.InterfaceC3584Q9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: Jy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9188Jy0 implements InterfaceC3584Q9 {

    /* renamed from: a */
    public final C3566P9 f7536a;

    /* renamed from: b */
    public InterfaceC9296Ly0 f7537b;

    public C9188Jy0(C3566P9 c3566p9) {
        this.f7536a = c3566p9;
        c3566p9.m19332a(this);
    }

    @Override // com.ironsource.InterfaceC3584Q9
    public final void onAdInstanceDidBecomeVisible() {
        IronLog.CALLBACK.info("InterstitialAdListener onInterstitialAdShown adInfo: " + this.f7536a.m19334b());
        InterfaceC9296Ly0 interfaceC9296Ly0 = this.f7537b;
        if (interfaceC9296Ly0 != null) {
            interfaceC9296Ly0.onInterstitialAdShown(this);
        }
    }

    @Override // com.ironsource.InterfaceC3584Q9
    public final void onAdInstanceDidClick() {
        IronLog.CALLBACK.info("InterstitialAdListener onInterstitialAdClicked adInfo: " + this.f7536a.m19334b());
        InterfaceC9296Ly0 interfaceC9296Ly0 = this.f7537b;
        if (interfaceC9296Ly0 != null) {
            interfaceC9296Ly0.onInterstitialAdClicked(this);
        }
    }

    @Override // com.ironsource.InterfaceC3584Q9
    public final void onAdInstanceDidDismiss() {
        IronLog.CALLBACK.info("InterstitialAdListener onInterstitialAdDismissed adInfo: " + this.f7536a.m19334b());
        InterfaceC9296Ly0 interfaceC9296Ly0 = this.f7537b;
        if (interfaceC9296Ly0 != null) {
            interfaceC9296Ly0.onInterstitialAdDismissed(this);
        }
    }

    @Override // com.ironsource.InterfaceC3584Q9
    public final void onAdInstanceDidFailedToShow(IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        IronLog.CALLBACK.info("InterstitialAdListener onInterstitialAdFailedToShow error : " + ironSourceError + " adInfo: " + this.f7536a.m19334b());
        InterfaceC9296Ly0 interfaceC9296Ly0 = this.f7537b;
        if (interfaceC9296Ly0 != null) {
            interfaceC9296Ly0.onInterstitialAdFailedToShow(this, ironSourceError);
        }
    }

    @Override // com.ironsource.InterfaceC3584Q9
    public final void onAdInstanceDidReward(String str, int i) {
    }

    @Override // com.ironsource.InterfaceC3584Q9
    public final void onAdInstanceDidShow() {
        IronLog.CALLBACK.info("InterstitialAdListener onInterstitialAdShown adInfo: " + this.f7536a.m19334b());
        InterfaceC9296Ly0 interfaceC9296Ly0 = this.f7537b;
        if (interfaceC9296Ly0 != null) {
            interfaceC9296Ly0.onInterstitialAdShown(this);
        }
    }
}
