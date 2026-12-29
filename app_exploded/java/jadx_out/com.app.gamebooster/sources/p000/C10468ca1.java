package p000;

import android.os.Bundle;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: ca1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10468ca1 {

    /* renamed from: a */
    public static final C10468ca1 f22613a = new C10468ca1();

    private C10468ca1() {
    }

    /* renamed from: a */
    public static String m11063a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("i")) {
                return jSONObject.optString("i", null);
            }
            PS0.m5634a("Not a OneSignal formatted JSON string. No 'i' field in custom.", null);
            return null;
        } catch (JSONException unused) {
            PS0.m5634a("Not a OneSignal formatted JSON String, error parsing string as JSON.", null);
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m11064b(Bundle bundle) {
        String str = null;
        if (bundle != null && !bundle.isEmpty()) {
            String string = bundle.getString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM, null);
            if (string != null) {
                str = m11063a(string);
            } else {
                PS0.m5634a("Not a OneSignal formatted Bundle. No 'custom' field in the bundle.", null);
            }
        }
        return str != null;
    }
}
