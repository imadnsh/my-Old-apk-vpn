package com.ironsource;

import com.unity3d.mediation.rewarded.LevelPlayReward;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;

/* renamed from: com.ironsource.pb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface InterfaceC5237pb {
    void onAdClicked(C12400oN0 c12400oN0);

    void onAdClosed(C12400oN0 c12400oN0);

    void onAdDisplayFailed(C12235nN0 c12235nN0, C12400oN0 c12400oN0);

    void onAdDisplayed(C12400oN0 c12400oN0);

    void onAdInfoChanged(C12400oN0 c12400oN0);

    void onAdLoadFailed(C12235nN0 c12235nN0);

    void onAdLoaded(C12400oN0 c12400oN0);

    default void onAdRewarded(LevelPlayReward levelPlayReward, C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(levelPlayReward, C5336t.f37825j);
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
    }
}
