package p000;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.EnumMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* renamed from: aj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class CallableC10170aj2 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f20295a;

    /* renamed from: b */
    public final /* synthetic */ C10496cj2 f20296b;

    /* renamed from: c */
    public final /* synthetic */ Bundle f20297c;

    public /* synthetic */ CallableC10170aj2(C10496cj2 c10496cj2, Bundle bundle, int i) {
        this.f20295a = i;
        this.f20296b = c10496cj2;
        this.f20297c = bundle;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f20295a) {
            case 0:
                C10496cj2 c10496cj2 = this.f20296b;
                c10496cj2.getClass();
                Bundle bundle = this.f20297c;
                Set<String> keySet = bundle.keySet();
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance((Context) c10496cj2.f6811b);
                for (String str : keySet) {
                    firebaseAnalytics.setUserProperty(str, (String) bundle.get(str));
                }
                break;
            case 1:
                C10496cj2 c10496cj22 = this.f20296b;
                c10496cj22.getClass();
                EnumMap enumMap = new EnumMap(FirebaseAnalytics.ConsentType.class);
                FirebaseAnalytics.ConsentType consentType = FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE;
                Bundle bundle2 = this.f20297c;
                C10496cj2.m11135m(bundle2, enumMap, "analytics_storage", consentType);
                C10496cj2.m11135m(bundle2, enumMap, "ad_storage", FirebaseAnalytics.ConsentType.AD_STORAGE);
                C10496cj2.m11135m(bundle2, enumMap, "ad_user_data", FirebaseAnalytics.ConsentType.AD_USER_DATA);
                C10496cj2.m11135m(bundle2, enumMap, "ad_personalization", FirebaseAnalytics.ConsentType.AD_PERSONALIZATION);
                FirebaseAnalytics.getInstance((Context) c10496cj22.f6811b).setConsent(enumMap);
                break;
            default:
                FirebaseAnalytics.getInstance((Context) this.f20296b.f6811b).setDefaultEventParameters(this.f20297c);
                break;
        }
        return null;
    }
}
