package com.unity3d.services.banners.bridge;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.unity3d.ads.BannerShowListenerWithOnFailedToShow;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.ShowConfigurationInternal;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.services.UnityAdsSDK;
import com.unity3d.services.banners.BannerErrorCode;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.BannerViewCache;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.p020di.IServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.WeakHashMap;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13935xn2;
import p000.M10;

@Metadata(m32049d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001e\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b!\u0010\u0014J\u0019\u0010\"\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\"\u0010\u0014J\u0019\u0010#\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b#\u0010\u0014J\u0019\u0010$\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b$\u0010\u0014J3\u0010'\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b'\u0010(¨\u0006)"}, m32050d2 = {"Lcom/unity3d/services/banners/bridge/BannerBridge;", "", "<init>", "()V", "Lcom/unity3d/services/banners/BannerView;", "bannerAdView", "", "bannerAdId", "placementId", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "LTi2;", "onBannerLoaded", "(Lcom/unity3d/services/banners/BannerView;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;)V", "Lorg/json/JSONObject;", "data", "", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "(Lorg/json/JSONObject;)Z", "destroy", "(Ljava/lang/String;)V", "", "left", "top", "right", "bottom", "", "alpha", "resize", "(Ljava/lang/String;IIIIF)V", "visibility", "visibilityChanged", "(Ljava/lang/String;I)V", "didLoad", "didDestroy", "didAttach", "didDetach", "Lcom/unity3d/services/banners/UnityBannerSize;", "bannerSize", "load", "(Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/services/banners/UnityBannerSize;Lcom/unity3d/ads/UnityAdsLoadOptions;)V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BannerBridge {
    public static final BannerBridge INSTANCE = new BannerBridge();

    private BannerBridge() {
    }

    public static final void destroy(String bannerAdId) {
    }

    public static final void didAttach(String bannerAdId) {
    }

    public static final void didDestroy(String bannerAdId) {
    }

    public static final void didDetach(String bannerAdId) {
    }

    public static final void didLoad(String bannerAdId) {
    }

    private final boolean isHeaderBidding(JSONObject data) {
        if (data == null) {
            return false;
        }
        return data.has("adMarkup");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onBannerLoaded(BannerView bannerAdView, final String bannerAdId, final String placementId, final UnityAdsLoadOptions loadOptions) {
        final BannerView bannerView;
        final BannerView.IListener listener = bannerAdView.getListener();
        final BannerView bannerView2 = BannerViewCache.getInstance().getBannerView(bannerAdId);
        M10 m10 = M10.PUBLIC_ERROR_CODE_SHOW_INTERNAL;
        if (bannerView2 == null) {
            if (listener != null) {
                listener.onBannerFailedToLoad(bannerAdView, new BannerErrorInfo("Banner view not found in cache during show", BannerErrorCode.NATIVE_ERROR, m10.getNumber()));
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        if (bannerView2.isAttachedToWindow()) {
            if (BannerViewCache.getInstance().getBannerView(bannerAdId) != null) {
                UnityAdsShowOptions unityAdsShowOptions = new UnityAdsShowOptions();
                unityAdsShowOptions.setObjectId(loadOptions.getObjectId());
                IServiceProvider iServiceProvider = null;
                Object[] objArr = 0;
                if (loadOptions.loadConfiguration != null) {
                    unityAdsShowOptions.showConfiguration = new ShowConfigurationInternal(null, null, 3, null);
                }
                new UnityAdsSDK(iServiceProvider, 1, objArr == true ? 1 : 0).show(placementId, unityAdsShowOptions, new BannerBridge$onBannerLoaded$1$2(listener, bannerAdView));
            } else if (listener instanceof BannerShowListenerWithOnFailedToShow) {
                ((BannerShowListenerWithOnFailedToShow) listener).onBannerFailedToShow(bannerAdView, new BannerErrorInfo("Banner view not found in cache during show", BannerErrorCode.NATIVE_ERROR, m10.getNumber()));
            }
            bannerView = bannerAdView;
        } else {
            bannerView = bannerAdView;
            bannerView2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.unity3d.services.banners.bridge.BannerBridge$onBannerLoaded$$inlined$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                    bannerView2.removeOnAttachStateChangeListener(this);
                    if (BannerViewCache.getInstance().getBannerView(bannerAdId) == null) {
                        BannerView.IListener iListener = listener;
                        if (iListener instanceof BannerShowListenerWithOnFailedToShow) {
                            AbstractC10379bz0.m10863o(iListener, "null cannot be cast to non-null type com.unity3d.ads.BannerShowListenerWithOnFailedToShow");
                            ((BannerShowListenerWithOnFailedToShow) listener).onBannerFailedToShow(bannerView, new BannerErrorInfo("Banner view not found in cache during show", BannerErrorCode.NATIVE_ERROR, M10.PUBLIC_ERROR_CODE_SHOW_INTERNAL.getNumber()));
                            return;
                        }
                        return;
                    }
                    UnityAdsShowOptions unityAdsShowOptions2 = new UnityAdsShowOptions();
                    unityAdsShowOptions2.setObjectId(loadOptions.getObjectId());
                    if (loadOptions.loadConfiguration != null) {
                        unityAdsShowOptions2.showConfiguration = new ShowConfigurationInternal(null, null, 3, null);
                    }
                    new UnityAdsSDK(null, 1, null).show(placementId, unityAdsShowOptions2, new BannerBridge$onBannerLoaded$1$2(listener, bannerView));
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                }
            });
        }
        if (listener != null) {
            listener.onBannerLoaded(bannerView);
        }
    }

    public static final void resize(String bannerAdId, int left, int top, int right, int bottom, float alpha) {
    }

    public static final void visibilityChanged(String bannerAdId, int visibility) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void load(final String placementId, final String bannerAdId, UnityBannerSize bannerSize, final UnityAdsLoadOptions loadOptions) {
        AbstractC10379bz0.m10865q(loadOptions, HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
        final BannerView bannerView = BannerViewCache.getInstance().getBannerView(bannerAdId);
        if (bannerView == null) {
            return;
        }
        if (loadOptions.getObjectId() == null) {
            loadOptions.setObjectId(bannerAdId);
        }
        new UnityAdsSDK(null, 1, 0 == true ? 1 : 0).load(placementId, loadOptions, new InternalLoadListener() { // from class: com.unity3d.services.banners.bridge.BannerBridge$load$listener$1
            @Override // com.unity3d.ads.core.domain.InternalLoadListener
            public void onAdLoadFail(UnityAdsError error) {
                AbstractC10379bz0.m10865q(error, "error");
                BannerView bannerView2 = BannerViewCache.getInstance().getBannerView(bannerAdId);
                if (bannerView2 == null || bannerView2.getListener() == null) {
                    return;
                }
                bannerView2.getListener().onBannerFailedToLoad(bannerView2, BannerErrorInfo.fromLoadError(error));
            }

            @Override // com.unity3d.ads.core.domain.InternalLoadListener
            public void onAdLoaded(AdObject adObject) {
                AbstractC10379bz0.m10865q(adObject, "adObject");
                BannerBridge.INSTANCE.onBannerLoaded(bannerView, bannerAdId, placementId, loadOptions);
            }
        }, bannerSize);
    }
}
