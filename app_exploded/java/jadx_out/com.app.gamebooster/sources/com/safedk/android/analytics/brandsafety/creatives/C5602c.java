package com.safedk.android.analytics.brandsafety.creatives;

import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5602c {

    /* renamed from: b */
    private static final String f39447b = "MraidParser";

    /* renamed from: c */
    private static final String f39448c = "markup";

    /* renamed from: d */
    private static final String f39449d = "advDomain";

    /* renamed from: e */
    private static final String f39450e = "creativeId";

    /* renamed from: f */
    private static final String f39451f = "content";

    /* renamed from: a */
    protected JSONObject f39452a;

    /* renamed from: com.safedk.android.analytics.brandsafety.creatives.c$a */
    public class a {

        /* renamed from: a */
        public String f39453a;

        /* renamed from: b */
        public String f39454b;

        /* renamed from: c */
        public String f39455c;

        /* renamed from: d */
        public String f39456d;

        /* renamed from: e */
        public String f39457e;

        public a() {
        }
    }

    public C5602c(JSONObject jSONObject) {
        this.f39452a = jSONObject;
    }

    /* renamed from: a */
    public a mo26005a() {
        a aVar = new a();
        if (this.f39452a != null) {
            try {
                String string = this.f39452a.getString("content");
                aVar.f39453a = this.f39452a.getString("creativeId");
                aVar.f39455c = this.f39452a.optString(f39449d, null);
                aVar.f39456d = mo26006a(new JSONObject(string));
                Logger.m26788d(f39447b, "mraid Markup (url encoded)=", aVar.f39456d);
                aVar.f39454b = m26002a(aVar.f39456d);
                Logger.m26788d(f39447b, "mraid clickURL = ", aVar.f39454b);
                aVar.f39457e = m26003b(aVar.f39456d);
                Logger.m26788d(f39447b, "mraid videoUrl = ", aVar.f39457e);
            } catch (JSONException e) {
                Logger.m26788d(f39447b, "mraid error ", e.getMessage(), " parsing", this.f39452a.toString());
            }
        }
        return aVar;
    }

    /* renamed from: a */
    protected String mo26006a(JSONObject jSONObject) throws JSONException {
        return jSONObject.getString(f39448c);
    }

    /* renamed from: a */
    private String m26002a(String str) {
        Matcher matcher = C5665g.m26874a("<a.*?id=\"liftoff-link\".*a>", 2).matcher(str);
        if (matcher.find()) {
            return m26004c(matcher.group(0));
        }
        return null;
    }

    /* renamed from: b */
    private String m26003b(String str) {
        Matcher matcher = C5665g.m26874a("videoSrc:%20%22(.*?)%22", 2).matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: c */
    private String m26004c(String str) {
        String m27005e = C5672n.m27005e(C5665g.m26873a("href=\"([^\"]+)\""), str);
        Logger.m26788d(f39447b, "found click url: ", m27005e);
        return m27005e;
    }
}
