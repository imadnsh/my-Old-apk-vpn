package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.w0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2839w0 {

    /* renamed from: a */
    protected final C2782l f26232a;

    /* renamed from: b */
    protected final JSONObject f26233b;

    /* renamed from: com.applovin.impl.w0$a */
    public enum a {
        NONE(0),
        IS_AL_GDPR(1000),
        IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT(1001),
        HAS_TERMS_OF_SERVICE_URI(1002);


        /* renamed from: a */
        private final int f26239a;

        a(int i) {
            this.f26239a = i;
        }

        /* renamed from: b */
        public int m15486b() {
            return this.f26239a;
        }
    }

    /* renamed from: com.applovin.impl.w0$b */
    public enum b {
        ALERT,
        POST_ALERT,
        EVENT,
        REINIT,
        CMP_LOAD,
        CMP_SHOW,
        DECISION
    }

    public C2839w0(JSONObject jSONObject, C2782l c2782l) {
        this.f26232a = c2782l;
        this.f26233b = jSONObject;
    }

    /* renamed from: a */
    public static C2839w0 m15476a(JSONObject jSONObject, C2782l c2782l) {
        b m15477c = m15477c(JsonUtils.getString(jSONObject, "type", null));
        return m15477c == b.ALERT ? new C2848x0(jSONObject, c2782l) : m15477c == b.EVENT ? new C2866z0(jSONObject, c2782l) : new C2839w0(jSONObject, c2782l);
    }

    /* renamed from: b */
    public String m15480b() {
        return JsonUtils.getString(this.f26233b, "decision_type", null);
    }

    /* renamed from: c */
    public int m15482c() {
        return JsonUtils.getInt(this.f26233b, "id", -1);
    }

    /* renamed from: d */
    public b m15483d() {
        return m15477c(m15484e());
    }

    /* renamed from: e */
    public String m15484e() {
        return JsonUtils.getString(this.f26233b, "type", null);
    }

    public String toString() {
        return "ConsentFlowState{id=" + m15482c() + ", type=" + m15483d() + "}";
    }

    /* renamed from: c */
    private static b m15477c(String str) {
        if ("alert".equalsIgnoreCase(str)) {
            return b.ALERT;
        }
        if ("post_alert".equalsIgnoreCase(str)) {
            return b.POST_ALERT;
        }
        if ("event".equalsIgnoreCase(str)) {
            return b.EVENT;
        }
        if ("cmp_load".equalsIgnoreCase(str)) {
            return b.CMP_LOAD;
        }
        if ("cmp_show".equalsIgnoreCase(str)) {
            return b.CMP_SHOW;
        }
        if ("decision".equalsIgnoreCase(str)) {
            return b.DECISION;
        }
        if ("reinit".equalsIgnoreCase(str)) {
            return b.REINIT;
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Invalid type provided: ", str));
    }

    /* renamed from: b */
    public String m15481b(String str) {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f26233b, str, (JSONObject) null);
        JSONArray m34595m = AbstractC13186t92.m34595m("replacements", jSONObject);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < m34595m.length(); i++) {
            String obj = JsonUtils.getObjectAtIndex(m34595m, i, "").toString();
            if ("<APP_NAME>".equalsIgnoreCase(obj)) {
                String str2 = (String) this.f26232a.m14612B().m14798N().get("app_name");
                if (StringUtils.isValidString(str2)) {
                    arrayList.add(str2);
                } else {
                    arrayList.add(C2782l.m14575a("THIS_APP"));
                }
            } else {
                arrayList.add(obj);
            }
        }
        return C2782l.m14576a(JsonUtils.getString(jSONObject, "key", null), arrayList);
    }

    /* renamed from: a */
    public a m15479a() {
        return m15475a(m15480b());
    }

    /* renamed from: a */
    public int m15478a(Boolean bool) {
        int i = JsonUtils.getInt(this.f26233b, "destination_state_id", -1);
        if (i > 0) {
            return i;
        }
        if (bool != null) {
            return bool.booleanValue() ? JsonUtils.getInt(this.f26233b, "destination_state_id_true", -1) : JsonUtils.getInt(this.f26233b, "destination_state_id_false", -1);
        }
        throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "Decision needed for state: "));
    }

    /* renamed from: a */
    private static a m15475a(String str) {
        if ("is_al_gdpr".equalsIgnoreCase(str)) {
            return a.IS_AL_GDPR;
        }
        if ("is_eligible_for_terms_and_privacy_policy_alert".equalsIgnoreCase(str)) {
            return a.IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT;
        }
        if ("has_terms_of_service_uri".equalsIgnoreCase(str)) {
            return a.HAS_TERMS_OF_SERVICE_URI;
        }
        return a.NONE;
    }
}
