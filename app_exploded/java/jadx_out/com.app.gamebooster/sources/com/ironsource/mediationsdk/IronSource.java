package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.C4933c7;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class IronSource {

    /* renamed from: com.ironsource.mediationsdk.IronSource$a */
    public enum EnumC5137a {
        REWARDED_VIDEO(C4933c7.f34665V0),
        INTERSTITIAL("interstitial"),
        BANNER("banner"),
        NATIVE_AD("nativeAd");


        /* renamed from: a */
        private String f36125a;

        EnumC5137a(String str) {
            this.f36125a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f36125a;
        }
    }

    public static ISDemandOnlyBannerLayout createBannerForDemandOnly(Activity activity, ISBannerSize iSBannerSize) {
        return C5176p.m22887g().mo21400a(activity, iSBannerSize);
    }

    public static void destroyISDemandOnlyBanner(String str) {
        C5176p.m22887g().mo21402e(str);
    }

    public static synchronized String getISDemandOnlyBiddingData(Context context) {
        String mo21399a;
        synchronized (IronSource.class) {
            mo21399a = C5176p.m22887g().mo21399a(context);
        }
        return mo21399a;
    }

    public static boolean isISDemandOnlyInterstitialReady(String str) {
        return C5176p.m22887g().mo21407d(str);
    }

    public static boolean isISDemandOnlyRewardedVideoAvailable(String str) {
        return C5176p.m22887g().mo21412h(str);
    }

    public static void loadISDemandOnlyBanner(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        C5176p.m22887g().mo21401a(activity, iSDemandOnlyBannerLayout, str);
    }

    public static void loadISDemandOnlyInterstitial(Activity activity, String str) {
        C5176p.m22887g().mo21403a(activity, str);
    }

    public static void loadISDemandOnlyRewardedVideo(Activity activity, String str) {
        C5176p.m22887g().mo21411b(activity, str);
    }

    public static void setAdRevenueData(String str, JSONObject jSONObject) {
        C5176p.m22887g().m22914a(str, jSONObject);
    }

    public static void setISDemandOnlyInterstitialListener(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        C5176p.m22887g().mo21404a(iSDemandOnlyInterstitialListener);
    }

    public static void setISDemandOnlyRewardedVideoListener(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        C5176p.m22887g().mo21409a(iSDemandOnlyRewardedVideoListener);
    }

    public static void setMediationType(String str) {
        C5176p.m22887g().mo22418f(str);
    }

    public static void showISDemandOnlyInterstitial(String str) {
        C5176p.m22887g().mo21406c(str);
    }

    public static void showISDemandOnlyRewardedVideo(String str) {
        C5176p.m22887g().mo21410a(str);
    }
}
