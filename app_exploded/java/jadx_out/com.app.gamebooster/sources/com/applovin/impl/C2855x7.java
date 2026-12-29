package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.x7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2855x7 implements InterfaceC2834v4 {

    /* renamed from: a */
    private int f26306a;

    /* renamed from: b */
    private int f26307b;

    /* renamed from: c */
    private Uri f26308c;

    /* renamed from: d */
    private C2551c8 f26309d;

    /* renamed from: e */
    private final Set f26310e = new HashSet();

    /* renamed from: f */
    private final Map f26311f = new HashMap();

    private C2855x7() {
    }

    /* renamed from: a */
    public static C2855x7 m15686a(C2818t8 c2818t8, C2855x7 c2855x7, AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        C2818t8 m15248c;
        if (c2818t8 == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c2855x7 == null) {
            try {
                c2855x7 = new C2855x7();
            } catch (Throwable th) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("VastCompanionAd", "Error occurred while initializing", th);
                }
                c2782l.m14617E().m14054a("VastCompanionAd", th);
                return null;
            }
        }
        if (c2855x7.f26306a == 0 && c2855x7.f26307b == 0) {
            int parseInt = StringUtils.parseInt((String) c2818t8.m15245a().get("width"));
            int parseInt2 = StringUtils.parseInt((String) c2818t8.m15245a().get("height"));
            if (parseInt > 0 && parseInt2 > 0) {
                c2855x7.f26306a = parseInt;
                c2855x7.f26307b = parseInt2;
            }
        }
        c2855x7.f26309d = C2551c8.m12006a(c2818t8, c2855x7.f26309d, c2782l);
        if (c2855x7.f26308c == null && (m15248c = c2818t8.m15248c("CompanionClickThrough")) != null) {
            String m15250d = m15248c.m15250d();
            if (StringUtils.isValidString(m15250d)) {
                c2855x7.f26308c = Uri.parse(m15250d);
            }
        }
        AbstractC2591g8.m12448a(c2818t8.m15244a("CompanionClickTracking"), c2855x7.f26310e, abstractC2864y7, c2782l);
        AbstractC2591g8.m12446a(c2818t8, c2855x7.f26311f, abstractC2864y7, c2782l);
        return c2855x7;
    }

    /* renamed from: b */
    public Set m15688b() {
        return this.f26310e;
    }

    /* renamed from: c */
    public Uri m15689c() {
        return this.f26308c;
    }

    /* renamed from: d */
    public Map m15690d() {
        return this.f26311f;
    }

    /* renamed from: e */
    public C2551c8 m15691e() {
        return this.f26309d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2855x7)) {
            return false;
        }
        C2855x7 c2855x7 = (C2855x7) obj;
        if (this.f26306a != c2855x7.f26306a || this.f26307b != c2855x7.f26307b) {
            return false;
        }
        Uri uri = this.f26308c;
        if (uri == null ? c2855x7.f26308c != null : !uri.equals(c2855x7.f26308c)) {
            return false;
        }
        C2551c8 c2551c8 = this.f26309d;
        if (c2551c8 == null ? c2855x7.f26309d != null : !c2551c8.equals(c2855x7.f26309d)) {
            return false;
        }
        Set set = this.f26310e;
        if (set == null ? c2855x7.f26310e != null : !set.equals(c2855x7.f26310e)) {
            return false;
        }
        Map map = this.f26311f;
        Map map2 = c2855x7.f26311f;
        return map != null ? map.equals(map2) : map2 == null;
    }

    public int hashCode() {
        int i = ((this.f26306a * 31) + this.f26307b) * 31;
        Uri uri = this.f26308c;
        int hashCode = (i + (uri != null ? uri.hashCode() : 0)) * 31;
        C2551c8 c2551c8 = this.f26309d;
        int hashCode2 = (hashCode + (c2551c8 != null ? c2551c8.hashCode() : 0)) * 31;
        Set set = this.f26310e;
        int hashCode3 = (hashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.f26311f;
        return hashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VastCompanionAd{width=" + this.f26306a + ", height=" + this.f26307b + ", destinationUri=" + this.f26308c + ", nonVideoResource=" + this.f26309d + ", clickTrackers=" + this.f26310e + ", eventTrackers=" + this.f26311f + '}';
    }

    /* renamed from: a */
    public static C2855x7 m15687a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        int i = JsonUtils.getInt(jSONObject, "width", 0);
        int i2 = JsonUtils.getInt(jSONObject, "height", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", null);
        Uri parse = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        C2551c8 m12007a = C2551c8.m12007a(JsonUtils.getJSONObject(jSONObject, "non_video_resource", (JSONObject) null), c2782l);
        JSONArray m34595m = AbstractC13186t92.m34595m("click_trackers", jSONObject);
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < m34595m.length(); i3++) {
            C2571e8 m12175a = C2571e8.m12175a(JsonUtils.getJSONObject(m34595m, i3, (JSONObject) null), c2782l);
            if (m12175a != null) {
                hashSet.add(m12175a);
            }
        }
        C2855x7 c2855x7 = new C2855x7();
        c2855x7.f26306a = i;
        c2855x7.f26307b = i2;
        c2855x7.f26308c = parse;
        c2855x7.f26309d = m12007a;
        c2855x7.f26310e.addAll(hashSet);
        return c2855x7;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "width", this.f26306a);
        JsonUtils.putInt(jSONObject, "height", this.f26307b);
        Uri uri = this.f26308c;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        C2551c8 c2551c8 = this.f26309d;
        JsonUtils.putJSONObject(jSONObject, "non_video_resource", c2551c8 != null ? c2551c8.mo11577a() : null);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f26310e.iterator();
        while (it.hasNext()) {
            jSONArray.put(((C2571e8) it.next()).mo11577a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        return jSONObject;
    }
}
