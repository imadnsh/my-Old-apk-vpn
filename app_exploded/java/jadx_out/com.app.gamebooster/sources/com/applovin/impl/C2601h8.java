package com.applovin.impl;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.C8579za;

/* renamed from: com.applovin.impl.h8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2601h8 implements InterfaceC2834v4 {

    /* renamed from: a */
    private List f24384a;

    /* renamed from: b */
    private List f24385b;

    /* renamed from: c */
    private int f24386c;

    /* renamed from: d */
    private Uri f24387d;

    /* renamed from: e */
    private final Set f24388e;

    /* renamed from: f */
    private C2505a8 f24389f;

    /* renamed from: g */
    private final Map f24390g;

    private C2601h8() {
        List list = Collections.EMPTY_LIST;
        this.f24384a = list;
        this.f24385b = list;
        this.f24388e = new HashSet();
        this.f24390g = new HashMap();
    }

    /* renamed from: a */
    public static C2601h8 m12524a(C2818t8 c2818t8, C2601h8 c2601h8, AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        C2818t8 m15248c;
        C2505a8 m11575a;
        List m15244a;
        C2818t8 m15248c2;
        List m12526a;
        C2818t8 m15248c3;
        int m12523a;
        if (c2818t8 == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (abstractC2864y7 == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c2601h8 == null) {
            try {
                c2601h8 = new C2601h8(abstractC2864y7);
            } catch (Throwable th) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("VastVideoCreative", "Error occurred while initializing", th);
                }
                c2782l.m14617E().m14054a("VastVideoCreative", th);
                return null;
            }
        }
        if (c2601h8.f24386c == 0 && (m15248c3 = c2818t8.m15248c("Duration")) != null && (m12523a = m12523a(m15248c3.m15250d(), c2782l)) > 0) {
            c2601h8.f24386c = m12523a;
        }
        C2818t8 m15248c4 = c2818t8.m15248c("MediaFiles");
        if (m15248c4 != null && (m12526a = m12526a(m15248c4, c2782l)) != null && m12526a.size() > 0) {
            List list = c2601h8.f24384a;
            if (list != null) {
                m12526a.addAll(list);
            }
            c2601h8.f24384a = m12526a;
        }
        C2818t8 m15248c5 = c2818t8.m15248c("VideoClicks");
        if (m15248c5 != null) {
            if (c2601h8.f24387d == null && (m15248c2 = m15248c5.m15248c("ClickThrough")) != null) {
                String m15250d = m15248c2.m15250d();
                if (StringUtils.isValidString(m15250d)) {
                    c2601h8.f24387d = Uri.parse(m15250d);
                }
            }
            AbstractC2591g8.m12448a(m15248c5.m15244a("ClickTracking"), c2601h8.f24388e, abstractC2864y7, c2782l);
        }
        C2818t8 m15248c6 = c2818t8.m15248c("Icons");
        if (m15248c6 != null && (m11575a = C2505a8.m11575a((m15248c = m15248c6.m15248c("Icon")), c2782l)) != null) {
            C2818t8 m15248c7 = m15248c.m15248c("IconClicks");
            if (m15248c7 != null && (m15244a = m15248c7.m15244a("IconClickTracking")) != null) {
                AbstractC2591g8.m12448a(m15244a, m11575a.f23187a, abstractC2864y7, c2782l);
            }
            List m15244a2 = m15248c.m15244a("IconViewTracking");
            if (m15244a2 != null) {
                AbstractC2591g8.m12448a(m15244a2, m11575a.f23188b, abstractC2864y7, c2782l);
            }
            c2601h8.f24389f = m11575a;
        }
        AbstractC2591g8.m12446a(c2818t8, c2601h8.f24390g, abstractC2864y7, c2782l);
        return c2601h8;
    }

    /* renamed from: c */
    public Uri m12530c() {
        return this.f24387d;
    }

    /* renamed from: d */
    public int m12531d() {
        return this.f24386c;
    }

    /* renamed from: e */
    public Map m12532e() {
        return this.f24390g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2601h8)) {
            return false;
        }
        C2601h8 c2601h8 = (C2601h8) obj;
        if (this.f24386c != c2601h8.f24386c) {
            return false;
        }
        List list = this.f24384a;
        if (list == null ? c2601h8.f24384a != null : !list.equals(c2601h8.f24384a)) {
            return false;
        }
        Uri uri = this.f24387d;
        if (uri == null ? c2601h8.f24387d != null : !uri.equals(c2601h8.f24387d)) {
            return false;
        }
        Set set = this.f24388e;
        if (set == null ? c2601h8.f24388e != null : !set.equals(c2601h8.f24388e)) {
            return false;
        }
        Map map = this.f24390g;
        Map map2 = c2601h8.f24390g;
        return map != null ? map.equals(map2) : map2 == null;
    }

    /* renamed from: f */
    public C2505a8 m12533f() {
        return this.f24389f;
    }

    /* renamed from: g */
    public List m12534g() {
        return this.f24384a;
    }

    public int hashCode() {
        List list = this.f24384a;
        int hashCode = (((list != null ? list.hashCode() : 0) * 31) + this.f24386c) * 31;
        Uri uri = this.f24387d;
        int hashCode2 = (hashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        Set set = this.f24388e;
        int hashCode3 = (hashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map map = this.f24390g;
        return hashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.f24384a + ", durationSeconds=" + this.f24386c + ", destinationUri=" + this.f24387d + ", clickTrackers=" + this.f24388e + ", eventTrackers=" + this.f24390g + ", industryIcon=" + this.f24389f + '}';
    }

    /* renamed from: b */
    public Set m12529b() {
        return this.f24388e;
    }

    private C2601h8(AbstractC2864y7 abstractC2864y7) {
        List list = Collections.EMPTY_LIST;
        this.f24384a = list;
        this.f24385b = list;
        this.f24388e = new HashSet();
        this.f24390g = new HashMap();
        this.f24385b = abstractC2864y7.m15819f();
    }

    /* renamed from: a */
    private static int m12523a(String str, C2782l c2782l) {
        try {
            if (CollectionUtils.explode(str, ":").size() == 3) {
                return (int) (TimeUnit.HOURS.toSeconds(StringUtils.parseInt(r1.get(0))) + TimeUnit.MINUTES.toSeconds(StringUtils.parseInt(r1.get(1))) + StringUtils.parseInt(r1.get(2)));
            }
        } catch (Throwable unused) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("VastVideoCreative", "Unable to parse duration from \"" + str + "\"");
            }
        }
        return 0;
    }

    /* renamed from: a */
    private static List m12526a(C2818t8 c2818t8, C2782l c2782l) {
        List m15244a = c2818t8.m15244a("MediaFile");
        ArrayList arrayList = new ArrayList(m15244a.size());
        List<String> explode = CollectionUtils.explode((String) c2782l.m14652a(C2548c5.f23652c5));
        List<String> explode2 = CollectionUtils.explode((String) c2782l.m14652a(C2548c5.f23643b5));
        Iterator it = m15244a.iterator();
        while (it.hasNext()) {
            C2611i8 m12664a = C2611i8.m12664a((C2818t8) it.next(), c2782l);
            if (m12664a != null) {
                try {
                    String m12668c = m12664a.m12668c();
                    if (StringUtils.isValidString(m12668c) && !explode.contains(m12668c)) {
                        arrayList.add(m12664a);
                    } else {
                        if (((Boolean) c2782l.m14652a(C2548c5.f23661d5)).booleanValue()) {
                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(m12664a.m12670e().toString());
                            if (StringUtils.isValidString(fileExtensionFromUrl) && !explode2.contains(fileExtensionFromUrl)) {
                                arrayList.add(m12664a);
                            }
                        }
                        c2782l.m14635Q();
                        if (C2803p.m15039a()) {
                            c2782l.m14635Q().m15057k("VastVideoCreative", "Video file not supported: " + m12664a);
                        }
                    }
                } catch (Throwable th) {
                    c2782l.m14635Q();
                    if (C2803p.m15039a()) {
                        c2782l.m14635Q().m15051a("VastVideoCreative", "Failed to validate video file: " + m12664a, th);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* renamed from: a */
    public C2611i8 m12528a(long j) {
        List list = this.f24384a;
        C2611i8 c2611i8 = null;
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        for (String str : this.f24385b) {
            for (C2611i8 c2611i82 : this.f24384a) {
                String m12668c = c2611i82.m12668c();
                if (StringUtils.isValidString(m12668c) && str.equalsIgnoreCase(m12668c)) {
                    arrayList.add(c2611i82);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        ArrayList<C2611i8> arrayList2 = arrayList;
        if (isEmpty) {
            arrayList2 = this.f24384a;
        }
        Collections.sort(arrayList2, new C8579za(28));
        for (C2611i8 c2611i83 : arrayList2) {
            if (c2611i83.m12667b() > j) {
                break;
            }
            c2611i8 = c2611i83;
        }
        return c2611i8 != null ? c2611i8 : (C2611i8) arrayList2.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ int m12522a(C2611i8 c2611i8, C2611i8 c2611i82) {
        return Long.compare(c2611i8.m12667b(), c2611i82.m12667b());
    }

    /* renamed from: a */
    public static C2601h8 m12525a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        C2601h8 c2601h8 = new C2601h8();
        JSONArray m34595m = AbstractC13186t92.m34595m("video_files", jSONObject);
        c2601h8.f24384a = new ArrayList();
        for (int i = 0; i < m34595m.length(); i++) {
            C2611i8 m12665a = C2611i8.m12665a(JsonUtils.getJSONObject(m34595m, i, (JSONObject) null), c2782l);
            if (m12665a != null) {
                c2601h8.f24384a.add(m12665a);
            }
        }
        c2601h8.f24385b = JsonUtils.getStringList(jSONObject, "preferred_video_file_types", Collections.EMPTY_LIST);
        c2601h8.f24386c = JsonUtils.getInt(jSONObject, "duration_seconds", 0);
        String string = JsonUtils.getString(jSONObject, "destination_uri", null);
        c2601h8.f24387d = StringUtils.isValidString(string) ? Uri.parse(string) : null;
        JSONArray m34595m2 = AbstractC13186t92.m34595m("click_trackers", jSONObject);
        for (int i2 = 0; i2 < m34595m2.length(); i2++) {
            C2571e8 m12175a = C2571e8.m12175a(JsonUtils.getJSONObject(m34595m2, i2, (JSONObject) null), c2782l);
            if (m12175a != null) {
                c2601h8.f24388e.add(m12175a);
            }
        }
        c2601h8.f24389f = C2505a8.m11576a(JsonUtils.getJSONObject(jSONObject, "industry_icon", (JSONObject) null), c2782l);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "event_trackers", new JSONObject());
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            HashSet hashSet = new HashSet();
            String next = keys.next();
            JSONArray m34595m3 = AbstractC13186t92.m34595m(next, jSONObject2);
            for (int i3 = 0; i3 < m34595m3.length(); i3++) {
                C2571e8 m12175a2 = C2571e8.m12175a(JsonUtils.getJSONObject(m34595m3, i3, (JSONObject) null), c2782l);
                if (m12175a2 != null) {
                    hashSet.add(m12175a2);
                }
            }
            c2601h8.f24390g.put(next, hashSet);
        }
        return c2601h8;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        List list = this.f24384a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C2611i8) it.next()).mo11577a());
            }
        }
        JsonUtils.putJsonArray(jSONObject, "video_files", jSONArray);
        JsonUtils.putJsonArray(jSONObject, "preferred_video_file_types", new JSONArray((Collection) this.f24385b));
        JsonUtils.putInt(jSONObject, "duration_seconds", this.f24386c);
        Uri uri = this.f24387d;
        JsonUtils.putString(jSONObject, "destination_uri", uri == null ? null : uri.toString());
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.f24388e.iterator();
        while (it2.hasNext()) {
            jSONArray2.put(((C2571e8) it2.next()).mo11577a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray2);
        C2505a8 c2505a8 = this.f24389f;
        if (c2505a8 != null) {
            JsonUtils.putJSONObject(jSONObject, "industry_icon", c2505a8.mo11577a());
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str : this.f24390g.keySet()) {
            Set set = (Set) this.f24390g.get(str);
            if (set != null) {
                JSONArray jSONArray3 = new JSONArray();
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put(((C2571e8) it3.next()).mo11577a());
                }
                JsonUtils.putJsonArray(jSONObject2, str, jSONArray3);
            }
        }
        JsonUtils.putJSONObject(jSONObject, "event_trackers", jSONObject2);
        return jSONObject;
    }
}
