package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.e8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2571e8 implements InterfaceC2834v4 {

    /* renamed from: a */
    private String f24063a;

    /* renamed from: b */
    private String f24064b;

    /* renamed from: c */
    private String f24065c;

    /* renamed from: d */
    private boolean f24066d;

    /* renamed from: e */
    private long f24067e = -1;

    /* renamed from: f */
    private int f24068f = -1;

    private C2571e8() {
    }

    /* renamed from: a */
    public static C2571e8 m12174a(C2818t8 c2818t8, AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        List<String> explode;
        int size;
        long seconds;
        if (c2818t8 == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String m15250d = c2818t8.m15250d();
            if (TextUtils.isEmpty(m15250d)) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15053b("VastTracker", "Unable to create tracker. Could not find URL.");
                }
                return null;
            }
            C2571e8 c2571e8 = new C2571e8();
            c2571e8.f24065c = m15250d;
            c2571e8.f24063a = (String) c2818t8.m15245a().get("id");
            c2571e8.f24064b = (String) c2818t8.m15245a().get("event");
            c2571e8.f24066d = ((Boolean) c2782l.m14652a(C2548c5.f23805t5)).booleanValue();
            if (abstractC2864y7 != null) {
                c2571e8.f24066d = JsonUtils.getBoolean(abstractC2864y7.m15815b(), "vast_fire_trackers_from_webview", Boolean.valueOf(c2571e8.f24066d)).booleanValue();
            }
            c2571e8.f24068f = m12173a(c2571e8.m12177b(), abstractC2864y7);
            String str = (String) c2818t8.m15245a().get("offset");
            if (StringUtils.isValidString(str)) {
                String trim = str.trim();
                if (trim.contains("%")) {
                    c2571e8.f24068f = StringUtils.parseInt(trim.substring(0, trim.length() - 1));
                    return c2571e8;
                }
                if (trim.contains(":") && (size = (explode = CollectionUtils.explode(trim, ":")).size()) > 0) {
                    int i = size - 1;
                    long j = 0;
                    for (int i2 = i; i2 >= 0; i2--) {
                        String str2 = explode.get(i2);
                        if (StringUtils.isNumeric(str2)) {
                            int parseInt = Integer.parseInt(str2);
                            if (i2 == i) {
                                seconds = parseInt;
                            } else if (i2 == size - 2) {
                                seconds = TimeUnit.MINUTES.toSeconds(parseInt);
                            } else if (i2 == size - 3) {
                                seconds = TimeUnit.HOURS.toSeconds(parseInt);
                            }
                            j += seconds;
                        }
                    }
                    c2571e8.f24067e = j;
                    c2571e8.f24068f = -1;
                }
            }
            return c2571e8;
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("VastTracker", "Error occurred while initializing", th);
            }
            c2782l.m14617E().m14054a("VastTracker", th);
            return null;
        }
    }

    /* renamed from: b */
    public String m12177b() {
        return this.f24064b;
    }

    /* renamed from: c */
    public String m12178c() {
        return this.f24065c;
    }

    /* renamed from: d */
    public boolean m12179d() {
        return this.f24066d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2571e8)) {
            return false;
        }
        C2571e8 c2571e8 = (C2571e8) obj;
        if (this.f24067e != c2571e8.f24067e || this.f24068f != c2571e8.f24068f) {
            return false;
        }
        String str = this.f24063a;
        if (str == null ? c2571e8.f24063a != null : !str.equals(c2571e8.f24063a)) {
            return false;
        }
        String str2 = this.f24064b;
        if (str2 == null ? c2571e8.f24064b == null : str2.equals(c2571e8.f24064b)) {
            return this.f24065c.equals(c2571e8.f24065c);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f24063a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24064b;
        int m34585c = AbstractC13186t92.m34585c((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f24065c);
        long j = this.f24067e;
        return ((m34585c + ((int) (j ^ (j >>> 32)))) * 31) + this.f24068f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastTracker{identifier='");
        sb.append(this.f24063a);
        sb.append("', event='");
        sb.append(this.f24064b);
        sb.append("', uriString='");
        sb.append(this.f24065c);
        sb.append("', offsetSeconds=");
        sb.append(this.f24067e);
        sb.append(", offsetPercent=");
        return AbstractC8323vk.m35204o(sb, this.f24068f, '}');
    }

    /* renamed from: a */
    public boolean m12176a(long j, int i) {
        long j2 = this.f24067e;
        boolean z = j2 >= 0;
        boolean z2 = j >= j2;
        int i2 = this.f24068f;
        return (z && z2) || ((i2 >= 0) && (i >= i2));
    }

    /* renamed from: a */
    private static int m12173a(String str, AbstractC2864y7 abstractC2864y7) {
        if ("start".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(str)) {
            return 25;
        }
        if ("midpoint".equalsIgnoreCase(str)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(str)) {
            return 75;
        }
        if (!"complete".equalsIgnoreCase(str)) {
            return -1;
        }
        if (abstractC2864y7 != null) {
            return abstractC2864y7.m15820g();
        }
        return 95;
    }

    /* renamed from: a */
    public static C2571e8 m12175a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        C2571e8 c2571e8 = new C2571e8();
        String string = JsonUtils.getString(jSONObject, "uri_string", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        c2571e8.f24065c = string;
        c2571e8.f24063a = JsonUtils.getString(jSONObject, "identifier", "");
        c2571e8.f24064b = JsonUtils.getString(jSONObject, "event", "");
        c2571e8.f24067e = JsonUtils.getLong(jSONObject, "offset_seconds", -1L);
        c2571e8.f24068f = JsonUtils.getInt(jSONObject, "offset_percent", -1);
        return c2571e8;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "identifier", this.f24063a);
        JsonUtils.putString(jSONObject, "event", this.f24064b);
        JsonUtils.putString(jSONObject, "uri_string", this.f24065c);
        JsonUtils.putLong(jSONObject, "offset_seconds", this.f24067e);
        JsonUtils.putInt(jSONObject, "offset_percent", this.f24068f);
        return jSONObject;
    }
}
