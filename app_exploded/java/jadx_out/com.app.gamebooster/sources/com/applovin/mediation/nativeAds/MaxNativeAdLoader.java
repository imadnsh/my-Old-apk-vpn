package com.applovin.mediation.nativeAds;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.List;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class MaxNativeAdLoader {

    /* renamed from: a */
    private final MaxNativeAdLoaderImpl f26475a;

    public MaxNativeAdLoader(String str) {
        this(str, C2782l.m14609p());
    }

    /* renamed from: a */
    public void m15909a(List<View> list, ViewGroup viewGroup, MaxAd maxAd) {
        this.f26475a.logApiCall("a()");
        this.f26475a.registerClickableViews(list, viewGroup, maxAd);
    }

    /* renamed from: b */
    public void m15910b(MaxAd maxAd) {
        this.f26475a.logApiCall("b()");
        this.f26475a.handleNativeAdViewRendered(maxAd);
    }

    public void destroy() {
        this.f26475a.logApiCall("destroy()");
        this.f26475a.destroy();
    }

    public String getAdUnitId() {
        return this.f26475a.getAdUnitId();
    }

    public String getPlacement() {
        this.f26475a.logApiCall("getPlacement()");
        return this.f26475a.getPlacement();
    }

    public void loadAd() {
        loadAd(null);
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;->render(Lcom/applovin/mediation/nativeAds/MaxNativeAdView;Lcom/applovin/mediation/MaxAd;)Z");
        CreativeInfoManager.onMaxNativeAdLoaded(maxNativeAdView, maxAd);
        return safedk_MaxNativeAdLoader_render_15e187b196d84406225bb047dba3a142(maxNativeAdView, maxAd);
    }

    public boolean safedk_MaxNativeAdLoader_render_15e187b196d84406225bb047dba3a142(MaxNativeAdView p0, MaxAd p1) {
        this.f26475a.logApiCall("render(adView=" + p0 + ", ad=" + p1 + ")");
        return this.f26475a.render(p0, p1);
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f26475a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f26475a.setAdReviewListener(maxAdReviewListener);
    }

    public void setCustomData(String str) {
        this.f26475a.logApiCall("setCustomData(value=" + str + ")");
        this.f26475a.setCustomData(str);
    }

    public void setExtraParameter(String str, String str2) {
        this.f26475a.logApiCall(AbstractC0804Lz.m4594k("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.f26475a.setExtraParameter(str, str2);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f26475a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f26475a.setLocalExtraParameter(str, obj);
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        this.f26475a.logApiCall("setNativeAdListener(listener=" + maxNativeAdListener + ")");
        this.f26475a.setNativeAdListener(maxNativeAdListener);
    }

    public void setPlacement(String str) {
        this.f26475a.logApiCall("setPlacement(placement=" + str + ")");
        this.f26475a.setPlacement(str);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f26475a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f26475a.setRevenueListener(maxAdRevenueListener);
    }

    @Deprecated
    public MaxNativeAdLoader(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public void loadAd(MaxNativeAdView maxNativeAdView) {
        this.f26475a.logApiCall("loadAd(adView=" + maxNativeAdView + ")");
        this.f26475a.loadAd(maxNativeAdView);
    }

    @Deprecated
    public MaxNativeAdLoader(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC2671a.logApiCall("MaxNativeAdLoader", "MaxNativeAdLoader(adUnitId=" + str + ", sdk=" + appLovinSdk + ")");
        if (str != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Empty ad unit ID specified");
            }
            if (appLovinSdk == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            if (context != null) {
                this.f26475a = new MaxNativeAdLoaderImpl(str, appLovinSdk.m15979a());
                return;
            }
            throw new IllegalArgumentException("No context specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void destroy(MaxAd maxAd) {
        this.f26475a.logApiCall("destroy(nativeAd=" + maxAd + ")");
        this.f26475a.destroy(maxAd);
    }
}
