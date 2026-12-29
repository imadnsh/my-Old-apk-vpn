package com.unity3d.ads;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.safedk.android.utils.C5668j;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.p020di.ServiceKey;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.unity3d.services.core.properties.ClientProperties;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.IF1;
import p000.InterfaceC1218SG;
import p000.M10;
import p000.QI1;
import p000.RunnableC9134Iy0;

@UnityAdsExperimental
@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m32050d2 = {"Lcom/unity3d/ads/RewardedOffersAd;", "", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "safeCallbackInvoke", "<init>", "(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;)V", "Landroid/content/Context;", "context", "Lcom/unity3d/ads/ShowConfiguration;", C5668j.f41191c, "Lcom/unity3d/ads/RewardedOffersShowListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LTi2;", "show", "(Landroid/content/Context;Lcom/unity3d/ads/ShowConfiguration;Lcom/unity3d/ads/RewardedOffersShowListener;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;", "Lcom/unity3d/ads/AdExpiredListener;", "onAdExpired", "Lcom/unity3d/ads/AdExpiredListener;", "getOnAdExpired", "()Lcom/unity3d/ads/AdExpiredListener;", "setOnAdExpired", "(Lcom/unity3d/ads/AdExpiredListener;)V", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RewardedOffersAd {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AdObject adObject;
    private AdExpiredListener<RewardedOffersAd> onAdExpired;
    private final SafeCallbackInvoke safeCallbackInvoke;

    @Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m32050d2 = {"Lcom/unity3d/ads/RewardedOffersAd$Companion;", "", "<init>", "()V", "", "exception", "Lcom/unity3d/ads/UnityAdsError;", "unexpectedLoadError", "(Ljava/lang/Throwable;)Lcom/unity3d/ads/UnityAdsError;", "Lcom/unity3d/ads/LoadConfiguration;", C5668j.f41191c, "Lcom/unity3d/ads/LoadListener;", "Lcom/unity3d/ads/RewardedOffersAd;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LTi2;", "load", "(Lcom/unity3d/ads/LoadConfiguration;Lcom/unity3d/ads/LoadListener;)V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void load$lambda$0(LoadListener loadListener) {
            loadListener.onAdLoaded(null, new UnityAdsError(M10.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED.getNumber(), UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final UnityAdsError unexpectedLoadError(Throwable exception) {
            return new UnityAdsError(M10.PUBLIC_ERROR_CODE_INIT_UNKNOWN.getNumber(), "Unity Ads SDK load failed due to unexpected error: " + exception.getMessage());
        }

        public final void load(LoadConfiguration configuration, LoadListener<RewardedOffersAd> listener) {
            AbstractC10379bz0.m10865q(configuration, C5668j.f41191c);
            AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            if (ClientProperties.getApplicationContext() == null) {
                Utilities.wrapCustomerListener(new RunnableC9134Iy0(listener, 2));
            } else {
                AbstractC13263th0.m34687G((InterfaceC1218SG) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(ServiceProvider.NAMED_LOAD_SCOPE, IF1.f6249a.mo3768b(InterfaceC1218SG.class))), null, null, new RewardedOffersAd$Companion$load$2(configuration, listener, null), 3);
            }
        }

        private Companion() {
        }
    }

    public RewardedOffersAd(AdObject adObject, SafeCallbackInvoke safeCallbackInvoke) {
        InterfaceC1218SG scope;
        AbstractC10379bz0.m10865q(adObject, "adObject");
        AbstractC10379bz0.m10865q(safeCallbackInvoke, "safeCallbackInvoke");
        this.adObject = adObject;
        this.safeCallbackInvoke = safeCallbackInvoke;
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (scope = adPlayer.getScope()) == null) {
            return;
        }
        AbstractC13263th0.m34687G(scope, null, null, new RewardedOffersAd$1$1(this, null), 3);
    }

    public static final void load(LoadConfiguration loadConfiguration, LoadListener<RewardedOffersAd> loadListener) {
        INSTANCE.load(loadConfiguration, loadListener);
    }

    public static /* synthetic */ void show$default(RewardedOffersAd rewardedOffersAd, Context context, ShowConfiguration showConfiguration, RewardedOffersShowListener rewardedOffersShowListener, int i, Object obj) {
        if ((i & 2) != 0) {
            showConfiguration = null;
        }
        if ((i & 4) != 0) {
            rewardedOffersShowListener = null;
        }
        rewardedOffersAd.show(context, showConfiguration, rewardedOffersShowListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$1(RewardedOffersShowListener rewardedOffersShowListener, RewardedOffersAd rewardedOffersAd) {
        if (rewardedOffersShowListener != null) {
            M10 m10 = M10.PUBLIC_ERROR_CODE_SHOW_INTERNAL;
            rewardedOffersShowListener.onFailed(rewardedOffersAd, new UnityAdsError(m10.getNumber(), UnityAdsErrorKt.getShowErrorMsg(m10)));
        }
    }

    public final AdExpiredListener<RewardedOffersAd> getOnAdExpired() {
        return this.onAdExpired;
    }

    public final void setOnAdExpired(AdExpiredListener<RewardedOffersAd> adExpiredListener) {
        this.onAdExpired = adExpiredListener;
    }

    public final void show(Context context, ShowConfiguration configuration, RewardedOffersShowListener listener) {
        if (ClientProperties.getApplicationContext() == null) {
            Utilities.wrapCustomerListener(new QI1(0, listener, this));
        } else {
            AbstractC13263th0.m34687G((InterfaceC1218SG) ServiceProvider.INSTANCE.getRegistry().resolveService(new ServiceKey(ServiceProvider.NAMED_SHOW_SCOPE, IF1.f6249a.mo3768b(InterfaceC1218SG.class))), null, null, new RewardedOffersAd$show$2(configuration, this, context, listener, null), 3);
        }
    }
}
