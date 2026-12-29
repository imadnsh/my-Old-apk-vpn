package com.applovin.mediation.ads;

import android.content.Context;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class MaxAppOpenAd {

    /* renamed from: a */
    private final MaxFullscreenAdImpl f26454a;

    public MaxAppOpenAd(String str) {
        this(str, C2782l.m14609p());
    }

    public void destroy() {
        this.f26454a.logApiCall("destroy()");
        this.f26454a.destroy();
    }

    public String getAdUnitId() {
        return this.f26454a.getAdUnitId();
    }

    public boolean isLoading() {
        boolean isLoading = this.f26454a.isLoading();
        this.f26454a.logApiCall("isLoading() " + isLoading + " for ad unit id " + this.f26454a.getAdUnitId());
        return isLoading;
    }

    public boolean isReady() {
        boolean isReady = this.f26454a.isReady();
        this.f26454a.logApiCall("isReady() " + isReady + " for ad unit id " + this.f26454a.getAdUnitId());
        return isReady;
    }

    public boolean isShowing() {
        boolean isShowing = this.f26454a.isShowing();
        this.f26454a.logApiCall("isShowing() " + isShowing + " for ad unit id " + this.f26454a.getAdUnitId());
        return isShowing;
    }

    public void loadAd() {
        this.f26454a.logApiCall("loadAd()");
        this.f26454a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f26454a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f26454a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        this.f26454a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f26454a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f26454a.logApiCall(AbstractC0804Lz.m4594k("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.f26454a.setExtraParameter(str, str2);
    }

    public void setListener(MaxAdListener maxAdListener) {
        this.f26454a.logApiCall("setListener(listener=" + maxAdListener + ")");
        this.f26454a.setListener(maxAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f26454a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f26454a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f26454a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f26454a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f26454a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f26454a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd() {
        showAd(null);
    }

    public String toString() {
        return "" + this.f26454a;
    }

    @Deprecated
    public MaxAppOpenAd(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public void showAd(String str) {
        showAd(str, null);
    }

    @Deprecated
    public MaxAppOpenAd(String str, AppLovinSdk appLovinSdk) {
        this(str, appLovinSdk, C2782l.m14609p());
    }

    public void showAd(String str, String str2) {
        this.f26454a.logApiCall(AbstractC0804Lz.m4594k("showAd(placement=", str, ", customData=", str2, ")"));
        AbstractC2817t7.m15202b(str2, "MaxAppOpenAd");
        this.f26454a.showAd(str, str2, null);
    }

    private MaxAppOpenAd(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC2671a.logApiCall("MaxAppOpenAd", "MaxAppOpenAd(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        this.f26454a = new MaxFullscreenAdImpl(str.trim(), MaxAdFormat.APP_OPEN, null, "MaxAppOpenAd", appLovinSdk.m15979a(), context);
    }
}
