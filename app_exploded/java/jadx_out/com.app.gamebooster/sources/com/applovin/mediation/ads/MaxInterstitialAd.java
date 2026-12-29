package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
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
import java.lang.ref.WeakReference;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.HN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MaxInterstitialAd implements MaxFullscreenAdImpl.InterfaceC2662a {

    /* renamed from: b */
    private static WeakReference f26455b = new WeakReference(null);

    /* renamed from: a */
    private final MaxFullscreenAdImpl f26456a;

    public MaxInterstitialAd(String str) {
        this(str, C2782l.m14609p());
    }

    public void destroy() {
        this.f26456a.logApiCall("destroy()");
        this.f26456a.destroy();
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC2662a
    public Activity getActivity() {
        this.f26456a.logApiCall("getActivity()");
        return (Activity) f26455b.get();
    }

    public String getAdUnitId() {
        return this.f26456a.getAdUnitId();
    }

    public boolean isLoading() {
        boolean isLoading = this.f26456a.isLoading();
        this.f26456a.logApiCall("isLoading() " + isLoading + " for ad unit id " + this.f26456a.getAdUnitId());
        return isLoading;
    }

    public boolean isReady() {
        boolean isReady = this.f26456a.isReady();
        this.f26456a.logApiCall("isReady() " + isReady + " for ad unit id " + this.f26456a.getAdUnitId());
        return isReady;
    }

    public boolean isShowing() {
        boolean isShowing = this.f26456a.isShowing();
        this.f26456a.logApiCall("isShowing() " + isShowing + " for ad unit id " + this.f26456a.getAdUnitId());
        return isShowing;
    }

    public void loadAd() {
        this.f26456a.logApiCall("loadAd()");
        this.f26456a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f26456a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f26456a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        this.f26456a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f26456a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f26456a.logApiCall(AbstractC0804Lz.m4594k("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.f26456a.setExtraParameter(str, str2);
    }

    public void setListener(MaxAdListener maxAdListener) {
        this.f26456a.logApiCall("setListener(listener=" + maxAdListener + ")");
        this.f26456a.setListener(maxAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f26456a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f26456a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f26456a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f26456a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f26456a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f26456a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd(Activity activity) {
        showAd((String) null, activity);
    }

    public String toString() {
        return "" + this.f26456a;
    }

    @Deprecated
    public MaxInterstitialAd(String str, Context context) {
        this(str, AppLovinSdk.getInstance(context), context);
    }

    public void showAd(String str, Activity activity) {
        showAd(str, (String) null, activity);
    }

    @Deprecated
    public MaxInterstitialAd(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC2671a.logApiCall("MaxInterstitialAd", "MaxInterstitialAd(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        if (str != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Empty ad unit ID specified");
            }
            if (context == null) {
                throw new IllegalArgumentException("No context specified");
            }
            if (appLovinSdk != null) {
                if (context instanceof Activity) {
                    f26455b = new WeakReference((Activity) context);
                }
                this.f26456a = new MaxFullscreenAdImpl(str.trim(), MaxAdFormat.INTERSTITIAL, this, "MaxInterstitialAd", appLovinSdk.m15979a(), context);
                return;
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void showAd(String str, String str2, Activity activity) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.f26456a;
        StringBuilder m34593k = AbstractC13186t92.m34593k("showAd(placement=", str, ", customData=", str2, ", activity=");
        m34593k.append(activity);
        m34593k.append(")");
        maxFullscreenAdImpl.logApiCall(m34593k.toString());
        AbstractC2817t7.m15202b(str2, "MaxInterstitialAd");
        this.f26456a.showAd(str, str2, activity);
    }

    public void showAd(ViewGroup viewGroup, HN0 hn0, Activity activity) {
        showAd((String) null, viewGroup, hn0, activity);
    }

    public void showAd(String str, ViewGroup viewGroup, HN0 hn0, Activity activity) {
        showAd(str, null, viewGroup, hn0, activity);
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, HN0 hn0, Activity activity) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.f26456a;
        StringBuilder m34593k = AbstractC13186t92.m34593k("showAd(placement=", str, ", customData=", str2, ", containerView=");
        m34593k.append(viewGroup);
        m34593k.append(", lifecycle=");
        m34593k.append(hn0);
        m34593k.append(", activity=");
        m34593k.append(activity);
        m34593k.append(")");
        maxFullscreenAdImpl.logApiCall(m34593k.toString());
        this.f26456a.showAd(str, str2, viewGroup, hn0, activity);
    }

    @Deprecated
    public void showAd() {
        showAd((String) null);
    }

    @Deprecated
    public void showAd(String str) {
        showAd(str, (String) null);
    }

    @Deprecated
    public void showAd(String str, String str2) {
        this.f26456a.logApiCall(AbstractC0804Lz.m4594k("showAd(placement=", str, ", customData=", str2, ")"));
        AbstractC2817t7.m15202b(str2, "MaxInterstitialAd");
        this.f26456a.showAd(str, str2, getActivity());
    }

    @Deprecated
    public void showAd(ViewGroup viewGroup, HN0 hn0) {
        showAd((String) null, viewGroup, hn0);
    }

    @Deprecated
    public void showAd(String str, ViewGroup viewGroup, HN0 hn0) {
        showAd(str, (String) null, viewGroup, hn0);
    }

    @Deprecated
    public void showAd(String str, String str2, ViewGroup viewGroup, HN0 hn0) {
        MaxFullscreenAdImpl maxFullscreenAdImpl = this.f26456a;
        StringBuilder m34593k = AbstractC13186t92.m34593k("showAd(placement=", str, ", customData=", str2, ", containerView=");
        m34593k.append(viewGroup);
        m34593k.append(", lifecycle=");
        m34593k.append(hn0);
        m34593k.append(")");
        maxFullscreenAdImpl.logApiCall(m34593k.toString());
        this.f26456a.showAd(str, str2, viewGroup, hn0, getActivity());
    }
}
