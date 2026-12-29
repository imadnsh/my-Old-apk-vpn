package com.safedk.android.analytics.brandsafety.creatives;

import com.safedk.android.analytics.brandsafety.creatives.C5602c;
import com.safedk.android.utils.C5665g;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5603d extends C5602c {

    /* renamed from: b */
    private static final String f39459b = "bundleId";

    /* renamed from: c */
    private static final String f39460c = "dynamicMarkup";

    public C5603d(JSONObject jSONObject) {
        super(jSONObject);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.C5602c
    /* renamed from: a */
    public C5602c.a mo26005a() {
        C5602c.a mo26005a = super.mo26005a();
        if (this.f39452a.optString("bundleId", null) == null) {
            mo26005a.f39454b = m26007a(mo26005a.f39456d);
        }
        return mo26005a;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.C5602c
    /* renamed from: a */
    protected String mo26006a(JSONObject jSONObject) throws JSONException {
        return jSONObject.getString(f39460c);
    }

    /* renamed from: a */
    private String m26007a(String str) {
        Matcher matcher = C5665g.m26873a("ad_click_dest[\\s].*?=[\\s].*?\\\"([\\S].*?)\\\"").matcher(str);
        if (matcher.find() && matcher.groupCount() > 0) {
            return matcher.group(1);
        }
        return null;
    }
}
