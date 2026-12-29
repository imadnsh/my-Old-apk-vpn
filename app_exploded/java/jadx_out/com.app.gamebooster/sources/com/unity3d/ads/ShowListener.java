package com.unity3d.ads;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/ShowListener;", "UnityAd", "", "unityAd", "LTi2;", "onStarted", "(Ljava/lang/Object;)V", "onClicked", "Lcom/unity3d/ads/ShowFinishState;", "state", "onCompleted", "(Ljava/lang/Object;Lcom/unity3d/ads/ShowFinishState;)V", "Lcom/unity3d/ads/UnityAdsError;", "error", "onFailed", "(Ljava/lang/Object;Lcom/unity3d/ads/UnityAdsError;)V", "Lcom/unity3d/ads/InterstitialShowListener;", "Lcom/unity3d/ads/RewardedOffersShowListener;", "Lcom/unity3d/ads/RewardedShowListener;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface ShowListener<UnityAd> {
    void onClicked(UnityAd unityAd);

    void onCompleted(UnityAd unityAd, ShowFinishState state);

    void onFailed(UnityAd unityAd, UnityAdsError error);

    void onStarted(UnityAd unityAd);
}
