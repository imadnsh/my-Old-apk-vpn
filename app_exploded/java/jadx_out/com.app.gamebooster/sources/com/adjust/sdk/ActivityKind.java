package com.adjust.sdk;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5192n4;
import com.speedchecker.android.sdk.Models.Config.Debug;
import p000.AbstractC8546z4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public enum ActivityKind {
    UNKNOWN,
    SESSION,
    EVENT,
    CLICK,
    ATTRIBUTION,
    REVENUE,
    REATTRIBUTION,
    INFO,
    GDPR,
    AD_REVENUE,
    DISABLE_THIRD_PARTY_SHARING,
    SUBSCRIPTION,
    THIRD_PARTY_SHARING,
    MEASUREMENT_CONSENT,
    PURCHASE_VERIFICATION;

    public static ActivityKind fromString(String str) {
        return "session".equals(str) ? SESSION : "event".equals(str) ? EVENT : C5192n4.f36676d.equals(str) ? CLICK : "attribution".equals(str) ? ATTRIBUTION : Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH.equals(str) ? INFO : Debug.UNIQUE_ID_GDPR_MODE.equals(str) ? GDPR : "ad_revenue".equals(str) ? AD_REVENUE : FirebaseAnalytics.Param.SUBSCRIPTION.equals(str) ? SUBSCRIPTION : "third_party_sharing".equals(str) ? THIRD_PARTY_SHARING : "measurement_consent".equals(str) ? MEASUREMENT_CONSENT : "purchase_verification".equals(str) ? PURCHASE_VERIFICATION : UNKNOWN;
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (AbstractC8546z4.f61613a[ordinal()]) {
            case 1:
                return "session";
            case 2:
                return "event";
            case 3:
                return C5192n4.f36676d;
            case 4:
                return "attribution";
            case 5:
                return Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH;
            case 6:
                return Debug.UNIQUE_ID_GDPR_MODE;
            case 7:
                return "ad_revenue";
            case 8:
                return FirebaseAnalytics.Param.SUBSCRIPTION;
            case 9:
                return "third_party_sharing";
            case 10:
                return "measurement_consent";
            case 11:
                return "purchase_verification";
            default:
                return "unknown";
        }
    }
}
