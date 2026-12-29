package com.applovin.reactnative;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.reactnative.AppLovinMAXNativeAdView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC9327Mm1;
import p000.LV1;
import p000.RunnableC7512k5;
import p000.RunnableC7579l;
import p000.TC1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppLovinMAXNativeAdView extends TC1 implements MaxAdRevenueListener, View.OnLayoutChangeListener, ViewGroup.OnHierarchyChangeListener {
    private static final int ADVERTISER_VIEW_TAG = 8;
    private static final int BODY_VIEW_TAG = 4;
    private static final int CALL_TO_ACTION_VIEW_TAG = 5;
    private static final int ICON_VIEW_TAG = 3;
    private static final int MEDIA_VIEW_CONTAINER_TAG = 2;
    private static final int TITLE_LABEL_TAG = 1;
    private MaxNativeAdLoader adLoader;
    private String adUnitId;
    private final List<View> clickableViews;
    private String customData;
    private Map<String, Object> extraParameters;
    private final AtomicBoolean isAdUnitIdSet;
    private final AtomicBoolean isLoading;
    private Map<String, Object> localExtraParameters;
    private View mediaView;
    private MaxAd nativeAd;
    private View optionsView;
    private String placement;
    private final ReactContext reactContext;
    private final Handler renderNativeAdHandler;
    private final RenderNativeAdTask renderNativeAdTask;
    private final int surfaceId;

    public class NativeAdListener extends MaxNativeAdListener {
        public /* synthetic */ NativeAdListener(AppLovinMAXNativeAdView appLovinMAXNativeAdView, int i) {
            this();
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdClicked(MaxAd maxAd) {
            AppLovinMAXModuleImpl.getInstance().sendReactNativeViewEvent(AppLovinMAXNativeAdView.this.surfaceId, AppLovinMAXNativeAdView.this.getId(), AppLovinMAXAdEvents.ON_AD_CLICKED_EVENT, AppLovinMAXModuleImpl.getInstance().getAdInfo(maxAd));
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoadFailed(String str, MaxError maxError) {
            AppLovinMAXNativeAdView.this.isLoading.set(false);
            AppLovinMAXModuleImpl.m15941e("Failed to load native ad for Ad Unit ID " + str + " with error: " + maxError);
            AppLovinMAXModuleImpl.getInstance().sendReactNativeViewEvent(AppLovinMAXNativeAdView.this.surfaceId, AppLovinMAXNativeAdView.this.getId(), AppLovinMAXAdEvents.ON_AD_LOAD_FAILED_EVENT, AppLovinMAXModuleImpl.getInstance().getAdLoadFailedInfo(str, maxError));
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            AppLovinMAXModuleImpl.m15939d("Native ad loaded: " + maxAd);
            if (maxNativeAdView != null) {
                AppLovinMAXNativeAdView.this.isLoading.set(false);
                AppLovinMAXModuleImpl.m15941e("Native ad is of template type, failing ad load...");
                ((RCTEventEmitter) AppLovinMAXNativeAdView.this.reactContext.getJSModule(RCTEventEmitter.class)).receiveEvent(AppLovinMAXNativeAdView.this.getId(), AppLovinMAXAdEvents.ON_AD_LOAD_FAILED_EVENT, AppLovinMAXModuleImpl.getInstance().getAdLoadFailedInfo(AppLovinMAXNativeAdView.this.adUnitId, null));
                return;
            }
            AppLovinMAXNativeAdView.this.maybeDestroyCurrentAd();
            AppLovinMAXNativeAdView.this.nativeAd = maxAd;
            AppLovinMAXNativeAdView.this.sendAdLoadedReactNativeEventForAd(maxAd.getNativeAd());
            AppLovinMAXNativeAdView.this.isLoading.set(false);
        }

        private NativeAdListener() {
        }
    }

    public static class RenderNativeAdTask implements Runnable {
        private final AppLovinMAXNativeAdView nativeAdView;

        public RenderNativeAdTask(AppLovinMAXNativeAdView appLovinMAXNativeAdView) {
            this.nativeAdView = appLovinMAXNativeAdView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            AppLovinMAXNativeAdView.sizeToFit(this.nativeAdView.mediaView, (View) this.nativeAdView.mediaView.getParent());
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/reactnative/AppLovinMAXNativeAdView$RenderNativeAdTask;->run()V");
            CreativeInfoManager.onMaxNativeAdViewRendered(this);
            m15976x311ca4b0();
        }

        /* renamed from: safedk_AppLovinMAXNativeAdView$RenderNativeAdTask_run_bf1e77d8481765928571d804eb08c930 */
        public void m15976x311ca4b0() {
            if (this.nativeAdView.adLoader == null) {
                return;
            }
            MaxNativeAdLoader maxNativeAdLoader = this.nativeAdView.adLoader;
            List<View> list = this.nativeAdView.clickableViews;
            AppLovinMAXNativeAdView appLovinMAXNativeAdView = this.nativeAdView;
            maxNativeAdLoader.m15909a(list, appLovinMAXNativeAdView, appLovinMAXNativeAdView.nativeAd);
            this.nativeAdView.adLoader.m15910b(this.nativeAdView.nativeAd);
            if (this.nativeAdView.mediaView == null || this.nativeAdView.mediaView.getParent() == null) {
                return;
            }
            this.nativeAdView.renderNativeAdHandler.postDelayed(new Runnable() { // from class: com.applovin.reactnative.b
                @Override // java.lang.Runnable
                public final void run() {
                    AppLovinMAXNativeAdView.RenderNativeAdTask.this.lambda$run$0();
                }
            }, 500L);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppLovinMAXNativeAdView(Context context) {
        this(context, null);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/reactnative/AppLovinMAXNativeAdView;-><init>(Landroid/content/Context;)V");
        CreativeInfoManager.onMaxNativeAdCreated(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppLovinMAXNativeAdView(Context p1, StatsEvent p2) {
        super(p1);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/reactnative/AppLovinMAXNativeAdView;-><init>(Landroid/content/Context;)V");
        if ("AppLovin|SafeDK: Execution> Lcom/applovin/reactnative/AppLovinMAXNativeAdView;-><init>(Landroid/content/Context;)V" == 0) {
            return;
        }
        super(p1);
        this.isLoading = new AtomicBoolean();
        this.isAdUnitIdSet = new AtomicBoolean();
        this.renderNativeAdHandler = new Handler(Looper.getMainLooper());
        this.renderNativeAdTask = new RenderNativeAdTask(this);
        this.clickableViews = new ArrayList();
        this.reactContext = (ReactContext) p1;
        this.surfaceId = LV1.m4349E(p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDetachedFromWindow$0() {
        if (getParent() == null) {
            destroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeDestroyCurrentAd() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.nativeAd != null) {
            View view = this.mediaView;
            if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                viewGroup2.removeOnLayoutChangeListener(this);
                viewGroup2.removeView(this.mediaView);
            }
            View view2 = this.optionsView;
            if (view2 != null && (viewGroup = (ViewGroup) view2.getParent()) != null) {
                viewGroup.removeOnLayoutChangeListener(this);
                viewGroup.removeView(this.optionsView);
            }
            this.adLoader.destroy(this.nativeAd);
            this.nativeAd = null;
        }
        this.clickableViews.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendAdLoadedReactNativeEventForAd(MaxNativeAd maxNativeAd) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString(C5126m4.i.f35925G0, maxNativeAd.getTitle());
        createMap.putString(C5126m4.i.f35929I0, maxNativeAd.getAdvertiser());
        createMap.putString("body", maxNativeAd.getBody());
        createMap.putString("callToAction", maxNativeAd.getCallToAction());
        if (maxNativeAd.getStarRating() != null) {
            createMap.putDouble("starRating", maxNativeAd.getStarRating().doubleValue());
        }
        float mediaContentAspectRatio = maxNativeAd.getMediaContentAspectRatio();
        if (mediaContentAspectRatio > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            createMap.putDouble("mediaContentAspectRatio", mediaContentAspectRatio);
        }
        createMap.putBoolean("isIconImageAvailable", (maxNativeAd.getIcon() == null && maxNativeAd.getIconView() == null) ? false : true);
        createMap.putBoolean("isOptionsViewAvailable", maxNativeAd.getOptionsView() != null);
        createMap.putBoolean("isMediaViewAvailable", maxNativeAd.getMediaView() != null);
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putString(C5126m4.i.f35925G0, maxNativeAd.getTitle());
        createMap2.putString(C5126m4.i.f35929I0, maxNativeAd.getAdvertiser());
        createMap2.putString("body", maxNativeAd.getBody());
        createMap2.putString("callToAction", maxNativeAd.getCallToAction());
        if (maxNativeAd.getStarRating() != null) {
            createMap2.putDouble("starRating", maxNativeAd.getStarRating().doubleValue());
        }
        MaxNativeAd.MaxNativeAdImage icon = maxNativeAd.getIcon();
        if (icon != null) {
            if (icon.getUri() != null) {
                createMap2.putString("url", icon.getUri().toString());
            } else if (icon.getDrawable() != null) {
                createMap2.putBoolean("image", true);
            }
        }
        createMap2.putBoolean("isOptionsViewAvailable", maxNativeAd.getOptionsView() != null);
        createMap2.putBoolean("isMediaViewAvailable", maxNativeAd.getMediaView() != null);
        WritableMap adInfo = AppLovinMAXModuleImpl.getInstance().getAdInfo(this.nativeAd);
        adInfo.putMap("nativeAd", createMap);
        adInfo.putMap("nativeAdImpl", createMap2);
        AppLovinMAXModuleImpl.getInstance().sendReactNativeViewEvent(this.surfaceId, getId(), AppLovinMAXAdEvents.ON_AD_LOADED_EVENT, adInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sizeToFit(View view, View view2) {
        if (view == null || view2 == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view2.getHeight(), 1073741824));
        view.layout(0, 0, view2.getWidth(), view2.getHeight());
    }

    public void destroy() {
        maybeDestroyCurrentAd();
        MaxNativeAdLoader maxNativeAdLoader = this.adLoader;
        if (maxNativeAdLoader != null) {
            maxNativeAdLoader.destroy();
            this.adLoader = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void loadAd() {
        if (AppLovinMAXModuleImpl.getInstance().getSdk() == null) {
            AppLovinMAXModuleImpl.logUninitializedAccessError("AppLovinMAXNativeAdView.loadAd");
            return;
        }
        int i = 0;
        if (!this.isLoading.compareAndSet(false, true)) {
            AppLovinMAXModuleImpl.m15941e("Ignoring request to load native ad for Ad Unit ID " + this.adUnitId + ", another ad load in progress");
            return;
        }
        AppLovinMAXModuleImpl.m15939d("Loading a native ad for Ad Unit ID: " + this.adUnitId + "...");
        MaxNativeAdLoader maxNativeAdLoader = this.adLoader;
        if (maxNativeAdLoader == null || !this.adUnitId.equals(maxNativeAdLoader.getAdUnitId())) {
            MaxNativeAdLoader maxNativeAdLoader2 = new MaxNativeAdLoader(this.adUnitId, AppLovinMAXModuleImpl.getInstance().getSdk(), this.reactContext);
            this.adLoader = maxNativeAdLoader2;
            maxNativeAdLoader2.setRevenueListener(this);
            this.adLoader.setNativeAdListener(new NativeAdListener(this, i));
        }
        this.adLoader.setPlacement(this.placement);
        this.adLoader.setCustomData(this.customData);
        Map<String, Object> map = this.extraParameters;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                this.adLoader.setExtraParameter(entry.getKey(), (String) entry.getValue());
            }
        }
        Map<String, Object> map2 = this.localExtraParameters;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                this.adLoader.setLocalExtraParameter(entry2.getKey(), entry2.getValue());
            }
        }
        this.adLoader.loadAd();
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        AppLovinMAXModuleImpl.getInstance().sendReactNativeViewEvent(this.surfaceId, getId(), AppLovinMAXAdEvents.ON_AD_REVENUE_PAID_EVENT, AppLovinMAXModuleImpl.getInstance().getAdInfo(maxAd));
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        view.post(new RunnableC7579l(15, view2, view));
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        post(new RunnableC7512k5(this, 8));
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2 = this.mediaView;
        if (view2 != null && view == view2.getParent()) {
            sizeToFit(this.mediaView, view);
            return;
        }
        View view3 = this.optionsView;
        if (view3 == null || view != view3.getParent()) {
            return;
        }
        sizeToFit(this.optionsView, view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p000.TC1, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void onSetProps() {
        if (this.isAdUnitIdSet.compareAndSet(true, false)) {
            loadAd();
        }
    }

    public void renderNativeAd() {
        this.renderNativeAdHandler.removeCallbacksAndMessages(null);
        this.renderNativeAdHandler.postDelayed(this.renderNativeAdTask, 50L);
    }

    public void setAdUnitId(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.adUnitId = str;
        this.isAdUnitIdSet.set(true);
    }

    public void setAdvertiserView(int i) {
        if (this.nativeAd.getNativeAd().getAdvertiser() == null) {
            return;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Cannot find an advertiser view with tag \"", "\" for ");
            m4814u.append(this.adUnitId);
            AppLovinMAXModuleImpl.m15941e(m4814u.toString());
        } else {
            findViewById.setClickable(true);
            findViewById.setTag(8);
            this.clickableViews.add(findViewById);
        }
    }

    public void setBodyView(int i) {
        if (this.nativeAd.getNativeAd().getBody() == null) {
            return;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Cannot find a body view with tag \"", "\" for ");
            m4814u.append(this.adUnitId);
            AppLovinMAXModuleImpl.m15941e(m4814u.toString());
        } else {
            findViewById.setClickable(true);
            findViewById.setTag(4);
            this.clickableViews.add(findViewById);
        }
    }

    public void setCallToActionView(int i) {
        if (this.nativeAd.getNativeAd().getCallToAction() == null) {
            return;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Cannot find a callToAction view with tag \"", "\" for ");
            m4814u.append(this.adUnitId);
            AppLovinMAXModuleImpl.m15941e(m4814u.toString());
            return;
        }
        findViewById.setClickable(true);
        if (!(findViewById instanceof ViewGroup)) {
            findViewById.setTag(5);
            this.clickableViews.add(findViewById);
        } else if (findViewById.findViewById(5) == null) {
            Button button = new Button(this.reactContext);
            button.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            ((ViewGroup) findViewById).addView(button);
            sizeToFit(button, findViewById);
            button.setTag(5);
            this.clickableViews.add(button);
        }
    }

    public void setCustomData(String str) {
        this.customData = str;
    }

    public void setExtraParameters(ReadableArray readableArray) {
        this.extraParameters = AppLovinMAXUtils.convertReadbleArrayToHashMap(readableArray);
    }

    public void setIconView(int i) {
        ImageView imageView = (ImageView) findViewById(i);
        if (imageView == null) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Cannot find an icon image with tag \"", "\" for ");
            m4814u.append(this.adUnitId);
            AppLovinMAXModuleImpl.m15941e(m4814u.toString());
            return;
        }
        imageView.setClickable(true);
        imageView.setTag(3);
        this.clickableViews.add(imageView);
        MaxNativeAd.MaxNativeAdImage icon = this.nativeAd.getNativeAd().getIcon();
        if (icon == null || icon.getUri() != null || icon.getDrawable() == null) {
            return;
        }
        imageView.setImageDrawable(icon.getDrawable());
    }

    public void setLocalExtraParameters(ReadableArray readableArray) {
        Map<String, Object> convertReadbleArrayToHashMap = AppLovinMAXUtils.convertReadbleArrayToHashMap(readableArray);
        if (convertReadbleArrayToHashMap == null) {
            return;
        }
        Map<String, Object> map = this.localExtraParameters;
        if (map != null) {
            map.putAll(convertReadbleArrayToHashMap);
        } else {
            this.localExtraParameters = convertReadbleArrayToHashMap;
        }
    }

    public void setMediaView(int i) {
        View mediaView = this.nativeAd.getNativeAd().getMediaView();
        this.mediaView = mediaView;
        if (mediaView == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(i);
        if (viewGroup == null) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Cannot find a media view with tag \"", "\" for ");
            m4814u.append(this.adUnitId);
            AppLovinMAXModuleImpl.m15941e(m4814u.toString());
            return;
        }
        this.mediaView.setTag(2);
        this.clickableViews.add(this.mediaView);
        viewGroup.addOnLayoutChangeListener(this);
        ViewGroup viewGroup2 = (ViewGroup) this.mediaView.getParent();
        if (viewGroup2 == null) {
            viewGroup.addView(this.mediaView);
        } else if (viewGroup2 != viewGroup) {
            viewGroup2.removeView(this.mediaView);
            viewGroup.addView(this.mediaView);
        }
        sizeToFit(this.mediaView, viewGroup);
        View view = this.mediaView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setOnHierarchyChangeListener(this);
        }
    }

    public void setOptionsView(int i) {
        View optionsView = this.nativeAd.getNativeAd().getOptionsView();
        this.optionsView = optionsView;
        if (optionsView == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(i);
        if (viewGroup == null) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Cannot find an options view with tag \"", "\" for ");
            m4814u.append(this.adUnitId);
            AppLovinMAXModuleImpl.m15941e(m4814u.toString());
            return;
        }
        viewGroup.addOnLayoutChangeListener(this);
        ViewGroup viewGroup2 = (ViewGroup) this.optionsView.getParent();
        if (viewGroup2 == null) {
            viewGroup.addView(this.optionsView);
        } else if (viewGroup2 != viewGroup) {
            viewGroup2.removeView(this.optionsView);
            viewGroup.addView(this.optionsView);
        }
        sizeToFit(this.optionsView, viewGroup);
    }

    public void setPlacement(String str) {
        this.placement = str;
    }

    public void setTitleView(int i) {
        if (this.nativeAd.getNativeAd().getTitle() == null) {
            return;
        }
        View findViewById = findViewById(i);
        if (findViewById == null) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Cannot find a title view with tag \"", "\" for ");
            m4814u.append(this.adUnitId);
            AppLovinMAXModuleImpl.m15941e(m4814u.toString());
        } else {
            findViewById.setClickable(true);
            findViewById.setTag(1);
            this.clickableViews.add(findViewById);
        }
    }

    public void updateAssetView(int i, String str) {
        if ("TitleView".equals(str)) {
            setTitleView(i);
            return;
        }
        if ("AdvertiserView".equals(str)) {
            setAdvertiserView(i);
            return;
        }
        if ("BodyView".equals(str)) {
            setBodyView(i);
            return;
        }
        if ("CallToActionView".equals(str)) {
            setCallToActionView(i);
            return;
        }
        if ("IconView".equals(str)) {
            setIconView(i);
        } else if ("OptionsView".equals(str)) {
            setOptionsView(i);
        } else if ("MediaView".equals(str)) {
            setMediaView(i);
        }
    }
}
