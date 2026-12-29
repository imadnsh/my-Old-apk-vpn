package com.ironsource;

import android.content.Context;
import com.ironsource.C4933c7;
import com.ironsource.environment.ContextProvider;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.e7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4971e7 {

    /* renamed from: a */
    private static final String f34928a = "adunit_data";

    /* renamed from: a */
    public JSONObject m21583a(List<String> list) throws JSONException {
        return m21579a(ContextProvider.getInstance().getApplicationContext(), list);
    }

    /* renamed from: a */
    public JSONObject m21582a(Context context, String[] strArr) throws JSONException {
        return m21581a(m21580a(C4952d7.m21421b().m21430b(context)), strArr);
    }

    /* renamed from: a */
    public JSONObject m21584a(List<String> list, C4933c7.a aVar) throws JSONException {
        return m21581a(m21578a(ContextProvider.getInstance().getApplicationContext(), aVar), (String[]) list.toArray(new String[list.size()]));
    }

    /* renamed from: a */
    private JSONObject m21579a(Context context, List<String> list) throws JSONException {
        return m21581a(m21580a(C4952d7.m21421b().m21430b(context)), (String[]) list.toArray(new String[list.size()]));
    }

    /* renamed from: a */
    public JSONObject m21585a(String[] strArr) throws JSONException {
        return m21581a(m21580a(C4952d7.m21421b().m21430b(ContextProvider.getInstance().getApplicationContext())), strArr);
    }

    /* renamed from: a */
    private JSONObject m21578a(Context context, C4933c7.a aVar) throws JSONException {
        String name = aVar.name();
        JSONObject m21430b = C4952d7.m21421b().m21430b(context);
        JSONObject optJSONObject = m21430b.optJSONObject(f34928a);
        JSONObject m21580a = m21580a(m21430b);
        if (optJSONObject != null && optJSONObject.optJSONObject(name) != null) {
            JSONObject jSONObject = optJSONObject.getJSONObject(name);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                m21580a.putOpt(next, jSONObject.opt(next));
            }
        }
        return m21580a;
    }

    /* renamed from: a */
    private JSONObject m21581a(JSONObject jSONObject, String[] strArr) throws JSONException {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        for (String str : strArr) {
            if (jSONObject.has(str)) {
                jsonObjectInit.put(str, jSONObject.opt(str));
            }
        }
        return jsonObjectInit;
    }

    /* renamed from: a */
    private JSONObject m21580a(JSONObject jSONObject) {
        jSONObject.remove(f34928a);
        return jSONObject;
    }
}
