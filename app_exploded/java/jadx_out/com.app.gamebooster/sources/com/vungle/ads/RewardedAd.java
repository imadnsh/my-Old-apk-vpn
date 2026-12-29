package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.AbstractC6295u;
import com.vungle.ads.internal.C6275t1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0011J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0011J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0011¨\u0006\u001a"}, m32050d2 = {"Lcom/vungle/ads/RewardedAd;", "Lcom/vungle/ads/BaseFullscreenAd;", "Landroid/content/Context;", "context", "", "placementId", "Lcom/vungle/ads/AdConfig;", "adConfig", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/AdConfig;)V", "Lcom/vungle/ads/internal/t1;", "constructAdInternal$vungle_ads_release", "(Landroid/content/Context;)Lcom/vungle/ads/internal/t1;", "constructAdInternal", "userId", "LTi2;", "setUserId", "(Ljava/lang/String;)V", "titleText", "setAlertTitleText", "bodyText", "setAlertBodyText", "closeButtonText", "setAlertCloseButtonText", "continueButtonText", "setAlertContinueButtonText", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RewardedAd extends BaseFullscreenAd {
    public /* synthetic */ RewardedAd(Context context, String str, AdConfig adConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? new AdConfig() : adConfig);
    }

    public final void setAlertBodyText(String bodyText) {
        AbstractC10379bz0.m10865q(bodyText, "bodyText");
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.RewardedAdInternal");
        ((C6275t1) adInternal$vungle_ads_release).m28360a(bodyText);
    }

    public final void setAlertCloseButtonText(String closeButtonText) {
        AbstractC10379bz0.m10865q(closeButtonText, "closeButtonText");
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.RewardedAdInternal");
        ((C6275t1) adInternal$vungle_ads_release).m28361b(closeButtonText);
    }

    public final void setAlertContinueButtonText(String continueButtonText) {
        AbstractC10379bz0.m10865q(continueButtonText, "continueButtonText");
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.RewardedAdInternal");
        ((C6275t1) adInternal$vungle_ads_release).m28362c(continueButtonText);
    }

    public final void setAlertTitleText(String titleText) {
        AbstractC10379bz0.m10865q(titleText, "titleText");
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.RewardedAdInternal");
        ((C6275t1) adInternal$vungle_ads_release).m28363d(titleText);
    }

    public final void setUserId(String userId) {
        AbstractC10379bz0.m10865q(userId, "userId");
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC10379bz0.m10863o(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.RewardedAdInternal");
        ((C6275t1) adInternal$vungle_ads_release).m28364e(userId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedAd(Context context, String str, AdConfig adConfig) {
        super(context, str, adConfig);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(adConfig, "adConfig");
    }

    @Override // com.vungle.ads.BaseAd
    public C6275t1 constructAdInternal$vungle_ads_release(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C6275t1(context);
    }
}
