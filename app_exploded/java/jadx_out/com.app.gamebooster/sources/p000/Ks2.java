package p000;

import android.content.Context;
import com.ironsource.mediationsdk.C5142d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Ks2 {

    /* renamed from: a */
    public static int f8247a = 2;

    /* renamed from: a */
    public static Js2 m4203a(Context context) {
        Object m34972o;
        String string;
        AbstractC10379bz0.m10865q(context, C5142d.f36183E);
        try {
            string = context.getSharedPreferences("app_widget_prefs", 0).getString("widget_data", null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (string == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(string);
        JSONArray jSONArray = jSONObject.getJSONArray("recentGames");
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(it.nextInt());
            String string2 = jSONObject2.getString("packageName");
            AbstractC10379bz0.m10864p(string2, "getString(...)");
            String string3 = jSONObject2.getString("name");
            AbstractC10379bz0.m10864p(string3, "getString(...)");
            String string4 = jSONObject2.getString("logoUrl");
            AbstractC10379bz0.m10864p(string4, "getString(...)");
            arrayList.add(new Ns2(string2, string3, string4));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject optJSONObject = jSONObject.optJSONObject("strings");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            AbstractC10379bz0.m10864p(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                linkedHashMap.put(next, optJSONObject.getString(next));
            }
        }
        boolean optBoolean = jSONObject.optBoolean("enabled", true);
        boolean z = jSONObject.getBoolean("isLoggedIn");
        int i = jSONObject.getInt("dailyGGStreak");
        int i2 = jSONObject.getInt("dailyGGMaxStreak");
        int optInt = jSONObject.optInt("dailyGGTodayMinutes", 0);
        String optString = jSONObject.optString("dailyGGDate", "");
        AbstractC10379bz0.m10864p(optString, "optString(...)");
        String optString2 = jSONObject.optString("dailyGGCompletedDate", "");
        AbstractC10379bz0.m10864p(optString2, "optString(...)");
        m34972o = new Js2(optBoolean, z, arrayList, i, i2, optInt, optString, optString2, linkedHashMap);
        return (Js2) (m34972o instanceof C11411iI1 ? null : m34972o);
    }
}
