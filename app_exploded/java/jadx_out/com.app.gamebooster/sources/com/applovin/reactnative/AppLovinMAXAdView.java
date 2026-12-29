package com.applovin.reactnative;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.ads.MaxAdView;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC0804Lz;
import p000.RunnableC0400G7;
import p000.RunnableC7512k5;
import p000.TC1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AppLovinMAXAdView extends TC1 {
    private MaxAdFormat adFormat;
    private String adUnitId;
    private int adViewId;
    private boolean adaptiveBannerEnabled;
    private boolean autoRefreshEnabled;
    private String customData;
    private Map<String, Object> extraParameters;
    private boolean loadOnMount;
    private Map<String, Object> localExtraParameters;
    private String placement;
    private final ReactContext reactContext;
    private AppLovinMAXAdViewUiComponent uiComponent;
    private static final Map<Integer, AppLovinMAXAdViewUiComponent> uiComponentInstances = new HashMap(2);
    private static final Map<Integer, AppLovinMAXAdViewUiComponent> preloadedUiComponentInstances = new HashMap(2);

    public AppLovinMAXAdView(Context context) {
        super(context);
        this.reactContext = (ReactContext) context;
    }

    public static void destroyNativeUIComponentAdView(int i, Promise promise) {
        Map<Integer, AppLovinMAXAdViewUiComponent> map = preloadedUiComponentInstances;
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = map.get(Integer.valueOf(i));
        if (appLovinMAXAdViewUiComponent == null) {
            promise.reject(new IllegalStateException("No preloaded AdView found to destroy"));
            return;
        }
        if (appLovinMAXAdViewUiComponent.hasContainerView()) {
            promise.reject(new IllegalStateException("Cannot destroy - the preloaded AdView is currently in use"));
            return;
        }
        map.remove(Integer.valueOf(i));
        appLovinMAXAdViewUiComponent.detachAdView();
        appLovinMAXAdViewUiComponent.destroy();
        promise.resolve(null);
    }

    public static MaxAdView getInstance(String str) {
        for (Map.Entry<Integer, AppLovinMAXAdViewUiComponent> entry : preloadedUiComponentInstances.entrySet()) {
            if (entry.getValue().getAdUnitId().equals(str)) {
                return entry.getValue().getAdView();
            }
        }
        for (Map.Entry<Integer, AppLovinMAXAdViewUiComponent> entry2 : uiComponentInstances.entrySet()) {
            if (entry2.getValue().getAdUnitId().equals(str)) {
                return entry2.getValue().getAdView();
            }
        }
        return null;
    }

    public static boolean hasPreloadedAdView(int i) {
        return preloadedUiComponentInstances.get(Integer.valueOf(i)) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$maybeAttachAdView$2(String str, MaxAdFormat maxAdFormat) {
        if (AppLovinMAXModuleImpl.getInstance().getSdk() == null) {
            AppLovinMAXModuleImpl.logUninitializedAccessError("AppLovinMAXAdView.maybeAttachAdView");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AppLovinMAXModuleImpl.m15941e("Attempting to attach a native UI component without Ad Unit ID");
            return;
        }
        if (maxAdFormat == null) {
            AppLovinMAXModuleImpl.m15941e("Attempting to attach a native UI component without ad format");
            return;
        }
        if (this.uiComponent != null) {
            AppLovinMAXModuleImpl.m15941e("Attempting to re-attach with existing AdView (" + this.uiComponent.hashCode() + ") for Ad Unit ID " + str);
            return;
        }
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = preloadedUiComponentInstances.get(Integer.valueOf(this.adViewId));
        this.uiComponent = appLovinMAXAdViewUiComponent;
        if (appLovinMAXAdViewUiComponent != null && !appLovinMAXAdViewUiComponent.hasContainerView() && !this.uiComponent.isAdViewAttached()) {
            AppLovinMAXModuleImpl.m15939d("Mounting the preloaded AdView (" + this.adViewId + ") for Ad Unit ID " + str);
            this.uiComponent.setAutoRefreshEnabled(this.autoRefreshEnabled);
            this.uiComponent.attachAdView(this);
            return;
        }
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent2 = new AppLovinMAXAdViewUiComponent(str, maxAdFormat, this.adaptiveBannerEnabled, this.reactContext);
        this.uiComponent = appLovinMAXAdViewUiComponent2;
        int hashCode = appLovinMAXAdViewUiComponent2.hashCode();
        this.adViewId = hashCode;
        uiComponentInstances.put(Integer.valueOf(hashCode), this.uiComponent);
        AppLovinMAXModuleImpl.m15939d("Mounting a new AdView (" + this.adViewId + ") for Ad Unit ID " + str);
        this.uiComponent.setPlacement(this.placement);
        this.uiComponent.setCustomData(this.customData);
        this.uiComponent.setExtraParameters(this.extraParameters);
        this.uiComponent.setLocalExtraParameters(this.localExtraParameters);
        this.uiComponent.setAutoRefreshEnabled(this.autoRefreshEnabled);
        this.uiComponent.attachAdView(this);
        if (this.loadOnMount) {
            this.uiComponent.loadAd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDetachedFromWindow$1() {
        if (getParent() == null) {
            destroy();
            return;
        }
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setAutoRefreshEnabled(this.autoRefreshEnabled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestLayout$0(AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent) {
        appLovinMAXAdViewUiComponent.measureAndLayout(0, 0, getWidth(), getHeight());
    }

    private void maybeAttachAdView() {
        this.reactContext.runOnUiQueueThread(new RunnableC0400G7(this, this.adUnitId, this.adFormat, 4));
    }

    public static void preloadNativeUIComponentAdView(String str, MaxAdFormat maxAdFormat, boolean z, String str2, String str3, Map<String, Object> map, Map<String, Object> map2, Promise promise, ReactContext reactContext) {
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = new AppLovinMAXAdViewUiComponent(str, maxAdFormat, z, reactContext);
        preloadedUiComponentInstances.put(Integer.valueOf(appLovinMAXAdViewUiComponent.hashCode()), appLovinMAXAdViewUiComponent);
        appLovinMAXAdViewUiComponent.setPlacement(str2);
        appLovinMAXAdViewUiComponent.setCustomData(str3);
        appLovinMAXAdViewUiComponent.setExtraParameters(map);
        appLovinMAXAdViewUiComponent.setLocalExtraParameters(map2);
        appLovinMAXAdViewUiComponent.loadAd();
        promise.resolve(Integer.valueOf(appLovinMAXAdViewUiComponent.hashCode()));
    }

    public void destroy() {
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.detachAdView();
            if (this.uiComponent == preloadedUiComponentInstances.get(Integer.valueOf(this.adViewId))) {
                AppLovinMAXModuleImpl.m15939d("Unmounting the preloaded AdView (" + this.adViewId + ") for Ad Unit ID " + this.adUnitId);
                this.uiComponent.setAutoRefreshEnabled(false);
            } else {
                AppLovinMAXModuleImpl.m15939d("Unmounting the AdView (" + this.adViewId + ") to destroy for Ad Unit ID " + this.adUnitId);
                uiComponentInstances.remove(Integer.valueOf(this.adViewId));
                this.uiComponent.destroy();
            }
            this.uiComponent = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void loadAd() {
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.loadAd();
            return;
        }
        AppLovinMAXModuleImpl.m15941e("Attempting to load uninitialized native UI component for " + this.adUnitId);
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setAutoRefreshEnabled(this.autoRefreshEnabled);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setAutoRefreshEnabled(false);
        }
        post(new RunnableC7512k5(this, 7));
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
        maybeAttachAdView();
    }

    @Override // p000.TC1, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        final AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            postDelayed(new Runnable() { // from class: com.applovin.reactnative.a
                @Override // java.lang.Runnable
                public final void run() {
                    AppLovinMAXAdView.this.lambda$requestLayout$0(appLovinMAXAdViewUiComponent);
                }
            }, 500L);
        }
    }

    public void setAdFormat(String str) {
        if (this.uiComponent != null) {
            AppLovinMAXModuleImpl.m15941e("Attempting to set ad format " + str + " after the native UI component is created");
            return;
        }
        if ("BANNER".equalsIgnoreCase(str)) {
            this.adFormat = AppLovinMAXModuleImpl.getDeviceSpecificBannerAdViewAdFormat(this.reactContext);
        } else {
            if (BrandSafetyUtils.f38781o.equalsIgnoreCase(str)) {
                this.adFormat = MaxAdFormat.MREC;
                return;
            }
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Attempting to set an invalid ad format of \"", str, "\" for ");
            m4597n.append(this.adUnitId);
            AppLovinMAXModuleImpl.m15941e(m4597n.toString());
        }
    }

    public void setAdUnitId(String str) {
        if (this.uiComponent == null) {
            this.adUnitId = str;
            return;
        }
        AppLovinMAXModuleImpl.m15941e("Attempting to set Ad Unit ID " + str + " after the native UI component is created");
    }

    public void setAdViewId(int i) {
        this.adViewId = i;
    }

    public void setAdaptiveBannerEnabled(boolean z) {
        this.adaptiveBannerEnabled = z;
    }

    public void setAutoRefreshEnabled(boolean z) {
        this.autoRefreshEnabled = z;
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setAutoRefreshEnabled(z);
        }
    }

    public void setCustomData(String str) {
        this.customData = str;
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setCustomData(str);
        }
    }

    public void setExtraParameters(ReadableArray readableArray) {
        this.extraParameters = AppLovinMAXUtils.convertReadbleArrayToHashMap(readableArray);
    }

    public void setLoadOnMount(boolean z) {
        this.loadOnMount = z;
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

    public void setPlacement(String str) {
        this.placement = str;
        AppLovinMAXAdViewUiComponent appLovinMAXAdViewUiComponent = this.uiComponent;
        if (appLovinMAXAdViewUiComponent != null) {
            appLovinMAXAdViewUiComponent.setPlacement(str);
        }
    }
}
