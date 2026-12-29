package com.applovin.adview;

import android.content.Context;
import com.applovin.impl.C2739r2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinSdk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AppLovinInterstitialAd {
    public static AppLovinInterstitialAdDialog create() {
        return create(AppLovinSdk.getInstance(C2782l.m14609p()), C2782l.m14609p());
    }

    public String toString() {
        return "AppLovinInterstitialAd{}";
    }

    @Deprecated
    public static AppLovinInterstitialAdDialog create(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (context != null) {
            return new C2739r2(appLovinSdk, context);
        }
        throw new IllegalArgumentException("No context specified");
    }
}
