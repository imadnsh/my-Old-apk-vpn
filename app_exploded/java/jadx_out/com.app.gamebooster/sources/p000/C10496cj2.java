package p000;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.EnumMap;

/* renamed from: cj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10496cj2 extends AbstractC0595J2 {
    /* renamed from: m */
    public static void m11135m(Bundle bundle, EnumMap enumMap, String str, FirebaseAnalytics.ConsentType consentType) {
        if (bundle.containsKey(str)) {
            enumMap.put((EnumMap) consentType, (FirebaseAnalytics.ConsentType) (bundle.getBoolean(str) ? FirebaseAnalytics.ConsentStatus.GRANTED : FirebaseAnalytics.ConsentStatus.DENIED));
        }
    }
}
