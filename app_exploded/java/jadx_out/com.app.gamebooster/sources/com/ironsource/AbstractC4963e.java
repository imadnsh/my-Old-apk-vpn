package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
abstract class AbstractC4963e {

    /* renamed from: a */
    private final String f34901a = "eventId";

    /* renamed from: b */
    private final String f34902b = "timestamp";

    /* renamed from: c */
    private final String f34903c = "InterstitialEvents";

    /* renamed from: d */
    private final String f34904d = "events";

    /* renamed from: e */
    private final String f34905e = "events";

    /* renamed from: f */
    JSONObject f34906f;

    /* renamed from: g */
    int f34907g;

    /* renamed from: h */
    private String f34908h;

    /* renamed from: a */
    private String m21554a(int i) {
        return i != 2 ? "events" : "InterstitialEvents";
    }

    /* renamed from: a */
    public abstract String mo17613a();

    /* renamed from: a */
    public abstract String mo17614a(ArrayList<C3526N5> arrayList, JSONObject jSONObject);

    /* renamed from: b */
    public String m21558b() {
        return TextUtils.isEmpty(this.f34908h) ? mo17613a() : this.f34908h;
    }

    /* renamed from: c */
    public abstract String mo17615c();

    /* renamed from: a */
    public JSONObject m21556a(C3526N5 c3526n5) {
        JSONObject jsonObjectInit;
        try {
            String m19103a = c3526n5.m19103a();
            if (!TextUtils.isEmpty(m19103a)) {
                jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(m19103a);
            } else {
                jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            }
            jsonObjectInit.put("eventId", c3526n5.m19108c());
            jsonObjectInit.put("timestamp", c3526n5.m19109d());
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return null;
        }
    }

    /* renamed from: a */
    public String m21555a(JSONArray jSONArray) {
        try {
            if (this.f34906f == null) {
                return "";
            }
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(this.f34906f.toString());
            jsonObjectInit.put("timestamp", IronSourceUtils.m23061e());
            jsonObjectInit.put(m21554a(this.f34907g), jSONArray);
            return jsonObjectInit.toString();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* renamed from: a */
    public void m21557a(String str) {
        this.f34908h = str;
    }
}
