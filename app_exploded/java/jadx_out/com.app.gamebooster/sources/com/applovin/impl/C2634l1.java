package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.l1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2634l1 {

    /* renamed from: a */
    private final String f24683a;

    /* renamed from: b */
    private final String f24684b;

    /* renamed from: c */
    private final boolean f24685c;

    public C2634l1(JSONObject jSONObject, C2782l c2782l) {
        this.f24683a = JsonUtils.getString(jSONObject, "name", "");
        this.f24684b = JsonUtils.getString(jSONObject, "description", "");
        List list = JsonUtils.getList(jSONObject, "existence_classes", null);
        if (list != null) {
            this.f24685c = AbstractC2817t7.m15190a(list);
        } else {
            this.f24685c = AbstractC2817t7.m15187a(JsonUtils.getString(jSONObject, "existence_class", ""));
        }
    }

    /* renamed from: a */
    public String m12878a() {
        return this.f24684b;
    }

    /* renamed from: b */
    public String m12879b() {
        return this.f24683a;
    }

    /* renamed from: c */
    public boolean m12880c() {
        return this.f24685c;
    }

    /* renamed from: a */
    public static boolean m12877a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str2 == null || AbstractC2817t7.m15139a(str2, str) != 1) {
            return str3 == null || AbstractC2817t7.m15139a(str3, str) != -1;
        }
        return false;
    }
}
