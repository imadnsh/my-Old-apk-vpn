package com.applovin.impl;

import com.applovin.impl.sdk.C2781k;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2783m;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.l7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2640l7 {

    /* renamed from: a */
    private final C2782l f24712a;

    /* renamed from: b */
    private boolean f24713b;

    /* renamed from: c */
    private List f24714c;

    public C2640l7(C2782l c2782l) {
        this.f24712a = c2782l;
        C2568e5 c2568e5 = C2568e5.f23995I;
        this.f24713b = ((Boolean) c2782l.m14654a(c2568e5, Boolean.FALSE)).booleanValue() || C2856y.m15692a(C2782l.m14609p()).m15694a("applovin.sdk.is_test_environment") || AppLovinSdkUtils.isEmulator() || c2782l.m14612B().m14800U();
        c2782l.m14676c(c2568e5);
    }

    /* renamed from: e */
    private void m12935e() {
        C2781k m14709u = this.f24712a.m14709u();
        if (this.f24713b) {
            m14709u.m14559b(this.f24714c);
        } else {
            m14709u.m14553a(this.f24714c);
        }
    }

    /* renamed from: a */
    public void m12937a(String str) {
        if (StringUtils.isValidString(str)) {
            m12938a(Collections.singletonList(str));
        } else {
            m12938a((List) null);
        }
    }

    /* renamed from: b */
    public List m12940b() {
        return this.f24714c;
    }

    /* renamed from: c */
    public boolean m12941c() {
        return this.f24713b;
    }

    /* renamed from: d */
    public boolean m12942d() {
        List list = this.f24714c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* renamed from: a */
    public void m12938a(List list) {
        if (list == null && this.f24714c == null) {
            return;
        }
        if (list == null || !list.equals(this.f24714c)) {
            this.f24714c = list;
            m12935e();
        }
    }

    /* renamed from: a */
    public void m12936a() {
        this.f24712a.m14671b(C2568e5.f23995I, Boolean.TRUE);
    }

    /* renamed from: a */
    public void m12939a(JSONObject jSONObject) {
        if (this.f24713b) {
            return;
        }
        JSONArray m34595m = AbstractC13186t92.m34595m("test_mode_idfas", jSONObject);
        C2783m m14612B = this.f24712a.m14612B();
        boolean m14800U = m14612B.m14800U();
        String m15384a = m14612B.m14806f().m15384a();
        C2783m.b m14795I = m14612B.m14795I();
        this.f24713b = m14800U || JsonUtils.containsCaseInsensitiveString(m15384a, m34595m) || JsonUtils.containsCaseInsensitiveString(m14795I != null ? m14795I.f25799a : null, m34595m);
    }
}
