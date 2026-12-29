package p000;

import android.content.Context;
import android.os.Bundle;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.ironsource.C5126m4;
import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L91 implements InterfaceC13933xn0 {

    /* renamed from: a */
    public final InterfaceC8842Dn0 f8457a;

    /* renamed from: L91$a */
    public static final class C0749a {
        public /* synthetic */ C0749a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0749a() {
        }
    }

    static {
        new C0749a(null);
    }

    public L91(InterfaceC8842Dn0 interfaceC8842Dn0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC8842Dn0, "_workManager");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f8457a = interfaceC8842Dn0;
    }

    /* renamed from: a */
    public final C13770wn0 m4285a(Context context, Bundle bundle) {
        JSONObject jSONObject;
        String str;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(bundle, "bundle");
        C13770wn0 c13770wn0 = new C13770wn0();
        C10468ca1.f22613a.getClass();
        if (!C10468ca1.m11064b(bundle)) {
            return c13770wn0;
        }
        String str2 = "n";
        if (bundle.containsKey("o")) {
            try {
                JSONObject jSONObject2 = new JSONObject(bundle.getString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM));
                if (jSONObject2.has("a")) {
                    jSONObject = jSONObject2.getJSONObject("a");
                    AbstractC10379bz0.m10862n(jSONObject);
                } else {
                    jSONObject = new JSONObject();
                }
                JSONArray jSONArray = new JSONArray(bundle.getString("o"));
                bundle.remove("o");
                int length = jSONArray.length();
                int i = 0;
                while (i < length) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    String string = jSONObject3.getString(str2);
                    jSONObject3.remove(str2);
                    if (jSONObject3.has("i")) {
                        String string2 = jSONObject3.getString("i");
                        jSONObject3.remove("i");
                        str = string2;
                    } else {
                        str = string;
                    }
                    String str3 = str2;
                    jSONObject3.put("id", str);
                    jSONObject3.put("text", string);
                    if (jSONObject3.has("p")) {
                        jSONObject3.put(C5126m4.i.f35933K0, jSONObject3.getString("p"));
                        jSONObject3.remove("p");
                    }
                    i++;
                    str2 = str3;
                }
                jSONObject.put("actionButtons", jSONArray);
                jSONObject.put("actionId", "__DEFAULT__");
                if (!jSONObject2.has("a")) {
                    jSONObject2.put("a", jSONObject);
                }
                bundle.putString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM, jSONObject2.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        C9406Nz0.f10562a.getClass();
        JSONObject m5079a = C9406Nz0.m5079a(bundle);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        EnumC9952Yb1 enumC9952Yb1 = bundle.getBoolean("is_restoring", false) ? EnumC9952Yb1.SHADE_RESTORE : null;
        C12430ob1 c12430ob1 = C12430ob1.f54082a;
        String string3 = bundle.getString("pri", "0");
        AbstractC10379bz0.m10864p(string3, "getString(...)");
        Integer.parseInt(string3);
        c12430ob1.getClass();
        C10468ca1.f22613a.getClass();
        String m11063a = C10468ca1.m11063a(m5079a.optString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM, null));
        int i2 = bundle.containsKey("android_notif_id") ? bundle.getInt("android_notif_id") : 0;
        AbstractC10379bz0.m10862n(m11063a);
        c13770wn0.f59967a = ((NotificationGenerationWorkManager) this.f8457a).m25003a(context, m11063a, i2, m5079a, currentTimeMillis, enumC9952Yb1);
        return c13770wn0;
    }
}
