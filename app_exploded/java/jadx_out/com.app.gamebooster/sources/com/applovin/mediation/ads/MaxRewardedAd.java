package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.MaxRewardedAdImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.HN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class MaxRewardedAd implements MaxFullscreenAdImpl.InterfaceC2662a {

    /* renamed from: b */
    private static final Map f26457b = new HashMap();

    /* renamed from: c */
    private static final Object f26458c = new Object();

    /* renamed from: d */
    private static WeakReference f26459d = new WeakReference(null);

    /* renamed from: a */
    private final MaxRewardedAdImpl f26460a;

    private MaxRewardedAd(String str, AppLovinSdk appLovinSdk, Context context) {
        this.f26460a = new MaxRewardedAdImpl(str.trim(), MaxAdFormat.REWARDED, this, "MaxRewardedAd", appLovinSdk.m15979a(), context);
    }

    public static MaxRewardedAd getInstance(String str) {
        return getInstance(str, C2782l.m14609p());
    }

    public void destroy() {
        this.f26460a.logApiCall("destroy()");
        synchronized (f26458c) {
            f26457b.remove(this.f26460a.getAdUnitId());
        }
        this.f26460a.destroy();
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC2662a
    public Activity getActivity() {
        this.f26460a.logApiCall("getActivity()");
        return (Activity) f26459d.get();
    }

    public String getAdUnitId() {
        return this.f26460a.getAdUnitId();
    }

    public boolean isLoading() {
        boolean isLoading = this.f26460a.isLoading();
        this.f26460a.logApiCall("isLoading() " + isLoading + " for ad unit id " + this.f26460a.getAdUnitId());
        return isLoading;
    }

    public boolean isReady() {
        boolean isReady = this.f26460a.isReady();
        this.f26460a.logApiCall("isReady() " + isReady + " for ad unit id " + this.f26460a.getAdUnitId());
        return isReady;
    }

    public boolean isShowing() {
        boolean isShowing = this.f26460a.isShowing();
        this.f26460a.logApiCall("isShowing() " + isShowing + " for ad unit id " + this.f26460a.getAdUnitId());
        return isShowing;
    }

    public void loadAd() {
        this.f26460a.logApiCall("loadAd()");
        this.f26460a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        this.f26460a.logApiCall("setAdReviewListener(listener=" + maxAdReviewListener + ")");
        this.f26460a.setAdReviewListener(maxAdReviewListener);
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        this.f26460a.logApiCall("setExpirationListener(listener=" + maxAdExpirationListener + ")");
        this.f26460a.setExpirationListener(maxAdExpirationListener);
    }

    public void setExtraParameter(String str, String str2) {
        this.f26460a.logApiCall(AbstractC0804Lz.m4594k("setExtraParameter(key=", str, ", value=", str2, ")"));
        this.f26460a.setExtraParameter(str, str2);
    }

    public void setListener(MaxRewardedAdListener maxRewardedAdListener) {
        this.f26460a.logApiCall("setListener(listener=" + maxRewardedAdListener + ")");
        this.f26460a.setListener(maxRewardedAdListener);
    }

    public void setLocalExtraParameter(String str, Object obj) {
        this.f26460a.logApiCall("setLocalExtraParameter(key=" + str + ", value=" + obj + ")");
        this.f26460a.setLocalExtraParameter(str, obj);
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        this.f26460a.logApiCall("setRequestListener(listener=" + maxAdRequestListener + ")");
        this.f26460a.setRequestListener(maxAdRequestListener);
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        this.f26460a.logApiCall("setRevenueListener(listener=" + maxAdRevenueListener + ")");
        this.f26460a.setRevenueListener(maxAdRevenueListener);
    }

    public void showAd(Activity activity) {
        showAd((String) null, activity);
    }

    public String toString() {
        return "" + this.f26460a;
    }

    @Deprecated
    public static MaxRewardedAd getInstance(String str, Context context) {
        return getInstance(str, AppLovinSdk.getInstance(context), context);
    }

    public void showAd(String str, Activity activity) {
        showAd(str, (String) null, activity);
    }

    @Deprecated
    public static MaxRewardedAd getInstance(String str, AppLovinSdk appLovinSdk, Context context) {
        AbstractC2671a.logApiCall("MaxRewardedAd", "getInstance(adUnitId=" + str + ", sdk=" + appLovinSdk + ", context=" + context + ")");
        if (str != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Empty ad unit ID specified");
            }
            if (context == null) {
                throw new IllegalArgumentException("No context specified");
            }
            if (appLovinSdk != null) {
                if (context instanceof Activity) {
                    f26459d = new WeakReference((Activity) context);
                }
                synchronized (f26458c) {
                    try {
                        Map map = f26457b;
                        MaxRewardedAd maxRewardedAd = (MaxRewardedAd) map.get(str);
                        if (maxRewardedAd != null) {
                            return maxRewardedAd;
                        }
                        MaxRewardedAd maxRewardedAd2 = new MaxRewardedAd(str, appLovinSdk, context);
                        map.put(str, maxRewardedAd2);
                        return maxRewardedAd2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void showAd(String str, String str2, Activity activity) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.f26460a;
        StringBuilder m34593k = AbstractC13186t92.m34593k("showAd(placement=", str, ", customData=", str2, ", activity=");
        m34593k.append(activity);
        m34593k.append(")");
        maxRewardedAdImpl.logApiCall(m34593k.toString());
        AbstractC2817t7.m15202b(str2, "MaxRewardedAd");
        this.f26460a.showAd(str, str2, activity);
    }

    public void showAd(ViewGroup viewGroup, HN0 hn0, Activity activity) {
        showAd((String) null, viewGroup, hn0, activity);
    }

    public void showAd(String str, ViewGroup viewGroup, HN0 hn0, Activity activity) {
        showAd(str, null, viewGroup, hn0, activity);
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, HN0 hn0, Activity activity) {
        MaxRewardedAdImpl maxRewardedAdImpl = this.f26460a;
        StringBuilder m34593k = AbstractC13186t92.m34593k("showAd(placement=", str, ", customData=", str2, ", containerView=");
        m34593k.append(viewGroup);
        m34593k.append(", lifecycle=");
        m34593k.append(hn0);
        m34593k.append(", activity=");
        m34593k.append(activity);
        m34593k.append(")");
        maxRewardedAdImpl.logApiCall(m34593k.toString());
        this.f26460a.showAd(str, str2, viewGroup, hn0, activity);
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
        this.f26460a.logApiCall(AbstractC0804Lz.m4594k("showAd(placement=", str, ", customData=", str2, ")"));
        AbstractC2817t7.m15202b(str2, "MaxRewardedAd");
        this.f26460a.showAd(str, str2, getActivity());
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
        MaxRewardedAdImpl maxRewardedAdImpl = this.f26460a;
        StringBuilder m34593k = AbstractC13186t92.m34593k("showAd(placement=", str, ", customData=", str2, ", containerView=");
        m34593k.append(viewGroup);
        m34593k.append(", lifecycle=");
        m34593k.append(hn0);
        m34593k.append(")");
        maxRewardedAdImpl.logApiCall(m34593k.toString());
        this.f26460a.showAd(str, str2, viewGroup, hn0, getActivity());
    }
}
