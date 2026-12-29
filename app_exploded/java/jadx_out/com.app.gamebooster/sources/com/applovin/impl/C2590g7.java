package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;
import p000.GD0;

/* renamed from: com.applovin.impl.g7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2590g7 {

    /* renamed from: a */
    private final a f24216a;

    /* renamed from: b */
    private final Integer f24217b;

    /* renamed from: c */
    private final String f24218c;

    /* renamed from: d */
    private final String f24219d;

    /* renamed from: e */
    private Boolean f24220e;

    /* renamed from: com.applovin.impl.g7$a */
    public enum a {
        TCF_VENDOR,
        ATP_NETWORK,
        OTHER;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static a m12438b(int i) {
            return i != 0 ? i != 1 ? OTHER : ATP_NETWORK : TCF_VENDOR;
        }
    }

    public C2590g7(JSONObject jSONObject, String str) {
        this.f24219d = str;
        this.f24216a = a.m12438b(JsonUtils.getInt(jSONObject, "type", a.OTHER.ordinal()));
        this.f24217b = JsonUtils.getInteger(jSONObject, "id", null);
        this.f24218c = JsonUtils.getString(jSONObject, "name", null);
    }

    /* renamed from: a */
    public void m12430a(Boolean bool) {
        this.f24220e = bool;
    }

    /* renamed from: b */
    public String m12431b() {
        return this.f24219d;
    }

    /* renamed from: c */
    public String m12432c() {
        return this.f24218c;
    }

    /* renamed from: d */
    public Integer m12433d() {
        return this.f24217b;
    }

    /* renamed from: e */
    public String m12434e() {
        Boolean bool = this.f24220e;
        return GD0.m2530l(this.f24219d, " - ", new StringBuilder(IOUtils.LINE_SEPARATOR_UNIX), bool != null ? String.valueOf(bool) : AbstractC2727q0.m13769b().m13774a(C2782l.m14609p()));
    }

    /* renamed from: f */
    public a m12435f() {
        return this.f24216a;
    }

    /* renamed from: a */
    public Boolean m12429a() {
        return this.f24220e;
    }
}
