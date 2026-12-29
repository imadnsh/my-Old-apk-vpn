package com.ironsource.adqualitysdk.sdk.p016i;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ٽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4195 extends AppOpenAd.AppOpenAdLoadCallback implements InterfaceC4213 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4170 f32135;

    /* renamed from: ﾇ */
    public final C4293 f32136;

    /* renamed from: ﾒ */
    public final AppOpenAd.AppOpenAdLoadCallback f32137;

    public C4195(C4170 c4170, AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback, C4293 c4293) {
        this.f32135 = c4170;
        this.f32137 = appOpenAdLoadCallback;
        this.f32136 = c4293;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f32135.m20649(this, this.f32136, StringFog.decrypt("t1b/bvLR4yeSauBA5vfsCppE7kLpmuIIt0LJQOvY6AKiScNO49A=\n", "9iaPIYK0jWY=\n"), loadAdError);
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f32137;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAdFailedToLoad(loadAdError);
        }
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(AppOpenAd appOpenAd) {
        AppOpenAd appOpenAd2 = appOpenAd;
        this.f32135.m20649(this, this.f32136, StringFog.decrypt("Sz42UeAC+IxuAil/9CT3oWYsJ337SfmjSyoKcfED86k=\n", "Ck5GHpBnls0=\n"), appOpenAd2);
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f32137;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAdLoaded(appOpenAd2);
        }
    }

    public final void onAppOpenAdFailedToLoad(int i) {
        this.f32135.m20649(this, this.f32136, StringFog.decrypt("9DQ7+QXOBSzRCCTXEegKAdkmKtUehQQD9DQ7+QXOBSzRAirfGc4POdoIJNcR\n", "tURLtnWra20=\n"), Integer.valueOf(i));
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f32137;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAppOpenAdFailedToLoad(i);
        }
    }

    public final void onAppOpenAdLoaded(AppOpenAd appOpenAd) {
        this.f32135.m20649(this, this.f32136, StringFog.decrypt("kSgFEpZdxDS0FBo8gnvLGbw6FD6NFsUbkSgFEpZdxDS0FBo8gl3O\n", "0Fh1XeY4qnU=\n"), appOpenAd);
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f32137;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAppOpenAdLoaded(appOpenAd);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4213
    /* renamed from: ﾒ */
    public final Object mo20488() {
        return this.f32137;
    }

    public final void onAppOpenAdFailedToLoad(LoadAdError loadAdError) {
        this.f32135.m20649(this, this.f32136, StringFog.decrypt("2VvS4NrrdNr8Z83Ozs179/RJw8zBoHX12VvS4NrrdNr8bcPGxut+z/dnzc7O2XPv8G7Q3cX8\n", "mCuir6qOGps=\n"), loadAdError);
        AppOpenAd.AppOpenAdLoadCallback appOpenAdLoadCallback = this.f32137;
        if (appOpenAdLoadCallback != null) {
            appOpenAdLoadCallback.onAppOpenAdFailedToLoad(loadAdError);
        }
    }
}
