package com.applovin.sdk;

import android.content.Context;
import com.applovin.impl.AbstractC2727q0;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AppLovinPrivacySettings {
    public static Boolean getAdditionalConsentStatus(int i) {
        C2782l m15227f = AbstractC2817t7.m15227f();
        if (m15227f != null) {
            return m15227f.m14708t0().m12290a(i);
        }
        C2803p.m15046h("AppLovinPrivacySettings", "Unable to retrieve additional consent status");
        return null;
    }

    public static Boolean getPurposeConsentStatus(int i) {
        C2782l m15227f = AbstractC2817t7.m15227f();
        if (m15227f != null) {
            return m15227f.m14708t0().m12291b(i);
        }
        C2803p.m15046h("AppLovinPrivacySettings", "Unable to retrieve purpose consent status");
        return null;
    }

    public static Boolean getSpecialFeatureOptInStatus(int i) {
        C2782l m15227f = AbstractC2817t7.m15227f();
        if (m15227f != null) {
            return m15227f.m14708t0().m12293c(i);
        }
        C2803p.m15046h("AppLovinPrivacySettings", "Unable to retrieve special feature opt in status");
        return null;
    }

    public static Boolean getTcfVendorConsentStatus(int i) {
        C2782l m15227f = AbstractC2817t7.m15227f();
        if (m15227f != null) {
            return m15227f.m14708t0().m12295d(i);
        }
        C2803p.m15046h("AppLovinPrivacySettings", "Unable to retrieve TCF vendor consent status");
        return null;
    }

    public static boolean hasUserConsent() {
        return hasUserConsent(C2782l.m14609p());
    }

    public static boolean isDoNotSell() {
        return isDoNotSell(C2782l.m14609p());
    }

    public static boolean isDoNotSellSet() {
        return isDoNotSellSet(C2782l.m14609p());
    }

    public static boolean isUserConsentSet() {
        return isUserConsentSet(C2782l.m14609p());
    }

    public static void setDoNotSell(boolean z) {
        setDoNotSell(z, C2782l.m14609p());
    }

    public static void setHasUserConsent(boolean z) {
        setHasUserConsent(z, C2782l.m14609p());
    }

    @Deprecated
    public static boolean hasUserConsent(Context context) {
        Boolean m13775b = AbstractC2727q0.m13769b().m13775b(context);
        if (m13775b != null) {
            return m13775b.booleanValue();
        }
        return false;
    }

    @Deprecated
    public static boolean isDoNotSell(Context context) {
        Boolean m13775b = AbstractC2727q0.m13764a().m13775b(context);
        if (m13775b != null) {
            return m13775b.booleanValue();
        }
        return false;
    }

    @Deprecated
    public static boolean isDoNotSellSet(Context context) {
        return AbstractC2727q0.m13764a().m13775b(context) != null;
    }

    @Deprecated
    public static boolean isUserConsentSet(Context context) {
        return AbstractC2727q0.m13769b().m13775b(context) != null;
    }

    @Deprecated
    public static void setDoNotSell(boolean z, Context context) {
        C2803p.m15045g("AppLovinPrivacySettings", "setDoNotSell()");
        if (AbstractC2727q0.m13768a(z, context)) {
            AppLovinSdk.getInstance(context).reinitialize(null, Boolean.valueOf(z));
        }
    }

    @Deprecated
    public static void setHasUserConsent(boolean z, Context context) {
        C2803p.m15045g("AppLovinPrivacySettings", "setHasUserConsent()");
        if (AbstractC2727q0.m13770b(z, context)) {
            AppLovinSdk.getInstance(context).reinitialize(Boolean.valueOf(z), null);
        }
    }
}
