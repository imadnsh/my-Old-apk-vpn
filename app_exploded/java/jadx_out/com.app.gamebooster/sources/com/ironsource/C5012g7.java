package com.ironsource;

import android.content.Context;
import com.ironsource.C4933c7;
import com.ironsource.environment.ContextProvider;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.g7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5012g7 {

    /* renamed from: a */
    private static final String f35105a = "adunit_data";

    /* renamed from: a */
    public void m21802a(String str, Object obj) {
        C4952d7.m21421b().m21432b(str, obj);
    }

    /* renamed from: a */
    public void m21806a(Map<String, Object> map) {
        C4952d7.m21421b().m21429a(map);
    }

    /* renamed from: a */
    public void m21804a(String str, JSONArray jSONArray) {
        C4952d7.m21421b().m21427a(str, jSONArray);
    }

    /* renamed from: a */
    public void m21805a(String str, JSONObject jSONObject) {
        C4952d7.m21421b().m21428a(str, jSONObject);
    }

    /* renamed from: a */
    public void m21799a(Context context) {
        C4952d7.m21421b().m21433c(context);
    }

    /* renamed from: a */
    public void m21800a(String str) {
        C4952d7.m21421b().m21431b(str);
    }

    /* renamed from: a */
    public void m21803a(String str, Object obj, C4933c7.a aVar) {
        try {
            String name = aVar.name();
            C4952d7 m21421b = C4952d7.m21421b();
            JSONObject optJSONObject = m21421b.m21430b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(f35105a);
            if (optJSONObject == null) {
                m21421b.m21432b(f35105a, IronSourceNetworkBridge.jsonObjectInit().put(name, IronSourceNetworkBridge.jsonObjectInit().put(str, obj)));
                return;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(name);
            if (optJSONObject2 == null) {
                m21421b.m21432b(f35105a, optJSONObject.put(name, IronSourceNetworkBridge.jsonObjectInit().put(str, obj)));
            } else {
                m21421b.m21432b(f35105a, optJSONObject.put(name, optJSONObject2.put(str, obj)));
            }
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    /* renamed from: a */
    public void m21801a(String str, C4933c7.a aVar) {
        JSONObject optJSONObject;
        try {
            String name = aVar.name();
            C4952d7 m21421b = C4952d7.m21421b();
            JSONObject optJSONObject2 = m21421b.m21430b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(f35105a);
            if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject(name)) == null || optJSONObject.remove(str) == null) {
                return;
            }
            m21421b.m21432b(f35105a, optJSONObject2.put(name, optJSONObject));
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
        }
    }
}
