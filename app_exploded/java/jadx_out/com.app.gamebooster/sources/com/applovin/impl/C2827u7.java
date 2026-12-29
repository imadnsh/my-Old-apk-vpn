package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5126m4;
import io.sentry.util.C7391g;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.u7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2827u7 extends AbstractC2770b implements InterfaceC2834v4 {

    /* renamed from: A */
    private final Set f26046A;

    /* renamed from: q */
    private final String f26047q;

    /* renamed from: r */
    private final String f26048r;

    /* renamed from: s */
    private final C2561d8 f26049s;

    /* renamed from: t */
    private final long f26050t;

    /* renamed from: u */
    private final C2601h8 f26051u;

    /* renamed from: v */
    private final C2855x7 f26052v;

    /* renamed from: w */
    private final String f26053w;

    /* renamed from: x */
    private final C2846w7 f26054x;

    /* renamed from: y */
    private final C2731q4 f26055y;

    /* renamed from: z */
    private final Set f26056z;

    /* renamed from: com.applovin.impl.u7$b */
    public static class b {

        /* renamed from: a */
        private JSONObject f26057a;

        /* renamed from: b */
        private JSONObject f26058b;

        /* renamed from: c */
        private C2782l f26059c;

        /* renamed from: d */
        private long f26060d;

        /* renamed from: e */
        private String f26061e;

        /* renamed from: f */
        private String f26062f;

        /* renamed from: g */
        private C2561d8 f26063g;

        /* renamed from: h */
        private C2601h8 f26064h;

        /* renamed from: i */
        private C2855x7 f26065i;

        /* renamed from: j */
        private C2846w7 f26066j;

        /* renamed from: k */
        private Set f26067k;

        /* renamed from: l */
        private Set f26068l;

        /* renamed from: b */
        public b m15364b(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f26058b = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No full ad response specified.");
        }

        /* renamed from: b */
        public b m15362b(String str) {
            this.f26061e = str;
            return this;
        }

        /* renamed from: b */
        public b m15363b(Set set) {
            this.f26067k = set;
            return this;
        }

        /* renamed from: a */
        public b m15360a(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f26057a = jSONObject;
                return this;
            }
            throw new IllegalArgumentException("No ad object specified.");
        }

        /* renamed from: a */
        public b m15355a(C2782l c2782l) {
            if (c2782l != null) {
                this.f26059c = c2782l;
                return this;
            }
            throw new IllegalArgumentException("No sdk specified.");
        }

        /* renamed from: a */
        public b m15358a(String str) {
            this.f26062f = str;
            return this;
        }

        /* renamed from: a */
        public b m15353a(C2561d8 c2561d8) {
            this.f26063g = c2561d8;
            return this;
        }

        /* renamed from: a */
        public b m15354a(C2601h8 c2601h8) {
            this.f26064h = c2601h8;
            return this;
        }

        /* renamed from: a */
        public b m15357a(C2855x7 c2855x7) {
            this.f26065i = c2855x7;
            return this;
        }

        /* renamed from: a */
        public b m15356a(C2846w7 c2846w7) {
            this.f26066j = c2846w7;
            return this;
        }

        /* renamed from: a */
        public b m15359a(Set set) {
            this.f26068l = set;
            return this;
        }

        /* renamed from: a */
        public b m15352a(long j) {
            this.f26060d = j;
            return this;
        }

        /* renamed from: a */
        public C2827u7 m15361a() {
            return new C2827u7(this);
        }
    }

    /* renamed from: com.applovin.impl.u7$c */
    public enum c {
        COMPANION_AD,
        VIDEO
    }

    /* renamed from: com.applovin.impl.u7$d */
    public enum d {
        IMPRESSION,
        VIDEO_CLICK,
        COMPANION_CLICK,
        VIDEO,
        COMPANION,
        INDUSTRY_ICON_IMPRESSION,
        INDUSTRY_ICON_CLICK,
        ERROR
    }

    /* renamed from: h1 */
    private Set m15303h1() {
        C2855x7 c2855x7 = this.f26052v;
        return c2855x7 != null ? c2855x7.m15688b() : Collections.EMPTY_SET;
    }

    /* renamed from: k1 */
    private String m15304k1() {
        String stringFromAdObject = getStringFromAdObject("vimp_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ List m15305o(C2648m5 c2648m5) {
        return AbstractC2817t7.m15160a(AbstractC13186t92.m34596n(c2648m5, "vimp_urls"), getClCode(), null, m15304k1(), m14318L(), m14323N0(), this.sdk);
    }

    /* renamed from: o1 */
    private Set m15306o1() {
        C2601h8 c2601h8 = this.f26051u;
        return c2601h8 != null ? c2601h8.m12529b() : Collections.EMPTY_SET;
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: B */
    public List mo14302B() {
        List m15160a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C7391g(this, 4));
        }
        synchronized (this.adObjectLock) {
            m15160a = AbstractC2817t7.m15160a(getJsonObjectFromAdObject("vimp_urls", new JSONObject()), getClCode(), null, m15304k1(), m14318L(), m14323N0(), this.sdk);
        }
        return m15160a;
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: C0 */
    public boolean mo14305C0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE) && m15311f1() != null;
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: D0 */
    public boolean mo14235D0() {
        return getBooleanFromAdObject("vast_is_streaming", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: G0 */
    public void mo14236G0() {
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: K */
    public String mo14237K() {
        return this.f26053w;
    }

    /* renamed from: a */
    public Set m15307a(d dVar, String str) {
        return m15308a(dVar, new String[]{str});
    }

    /* renamed from: d */
    public void m15309d(String str) {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            c2648m5.m13032b("html_template", str);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html_template", str);
        }
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: e0 */
    public Uri mo14241e0() {
        return m15311f1();
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2827u7) || !super.equals(obj)) {
            return false;
        }
        C2827u7 c2827u7 = (C2827u7) obj;
        String str = this.f26047q;
        if (str == null ? c2827u7.f26047q != null : !str.equals(c2827u7.f26047q)) {
            return false;
        }
        String str2 = this.f26048r;
        if (str2 == null ? c2827u7.f26048r != null : !str2.equals(c2827u7.f26048r)) {
            return false;
        }
        C2561d8 c2561d8 = this.f26049s;
        if (c2561d8 == null ? c2827u7.f26049s != null : !c2561d8.equals(c2827u7.f26049s)) {
            return false;
        }
        C2601h8 c2601h8 = this.f26051u;
        if (c2601h8 == null ? c2827u7.f26051u != null : !c2601h8.equals(c2827u7.f26051u)) {
            return false;
        }
        C2855x7 c2855x7 = this.f26052v;
        if (c2855x7 == null ? c2827u7.f26052v != null : !c2855x7.equals(c2827u7.f26052v)) {
            return false;
        }
        C2846w7 c2846w7 = this.f26054x;
        if (c2846w7 == null ? c2827u7.f26054x != null : !c2846w7.equals(c2827u7.f26054x)) {
            return false;
        }
        Set set = this.f26056z;
        if (set == null ? c2827u7.f26056z != null : !set.equals(c2827u7.f26056z)) {
            return false;
        }
        Set set2 = this.f26046A;
        Set set3 = c2827u7.f26046A;
        return set2 != null ? set2.equals(set3) : set3 == null;
    }

    /* renamed from: f1 */
    public Uri m15311f1() {
        C2601h8 c2601h8 = this.f26051u;
        if (c2601h8 != null) {
            return c2601h8.m12530c();
        }
        return null;
    }

    /* renamed from: g1 */
    public C2855x7 m15312g1() {
        return this.f26052v;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        return this.f26050t;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        List m12534g;
        C2601h8 c2601h8 = this.f26051u;
        return (c2601h8 == null || (m12534g = c2601h8.m12534g()) == null || m12534g.size() <= 0) ? false : true;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.f26047q;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f26048r;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        C2561d8 c2561d8 = this.f26049s;
        int hashCode4 = (hashCode3 + (c2561d8 != null ? c2561d8.hashCode() : 0)) * 31;
        C2601h8 c2601h8 = this.f26051u;
        int hashCode5 = (hashCode4 + (c2601h8 != null ? c2601h8.hashCode() : 0)) * 31;
        C2855x7 c2855x7 = this.f26052v;
        int hashCode6 = (hashCode5 + (c2855x7 != null ? c2855x7.hashCode() : 0)) * 31;
        C2846w7 c2846w7 = this.f26054x;
        int hashCode7 = (hashCode6 + (c2846w7 != null ? c2846w7.hashCode() : 0)) * 31;
        Set set = this.f26056z;
        int hashCode8 = (hashCode7 + (set != null ? set.hashCode() : 0)) * 31;
        Set set2 = this.f26046A;
        return hashCode8 + (set2 != null ? set2.hashCode() : 0);
    }

    /* renamed from: i1 */
    public String m15313i1() {
        return getStringFromAdObject("html_template", "");
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject("omsdk_enabled", Boolean.TRUE) && this.f26054x != null;
    }

    /* renamed from: j1 */
    public c m15314j1() {
        return "companion_ad".equalsIgnoreCase(getStringFromAdObject("vast_first_caching_operation", "companion_ad")) ? c.COMPANION_AD : c.VIDEO;
    }

    /* renamed from: l1 */
    public C2505a8 m15315l1() {
        C2601h8 c2601h8 = this.f26051u;
        if (c2601h8 != null) {
            return c2601h8.m12533f();
        }
        return null;
    }

    /* renamed from: m1 */
    public long m15316m1() {
        return getLongFromAdObject("real_close_delay", 0L);
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: n0 */
    public Uri mo14251n0() {
        C2611i8 m15319q1 = m15319q1();
        if (m15319q1 != null) {
            return m15319q1.m12670e();
        }
        return null;
    }

    /* renamed from: n1 */
    public C2561d8 m15317n1() {
        return this.f26049s;
    }

    /* renamed from: p1 */
    public C2601h8 m15318p1() {
        return this.f26051u;
    }

    /* renamed from: q1 */
    public C2611i8 m15319q1() {
        Long m14046f = AbstractC2747s0.m14046f(this.sdk);
        return this.f26051u.m12528a(m14046f != null ? m14046f.longValue() : 0L);
    }

    /* renamed from: r1 */
    public boolean m15320r1() {
        return m15315l1() != null;
    }

    /* renamed from: s1 */
    public boolean m15321s1() {
        return getBooleanFromAdObject("vast_immediate_ad_load", Boolean.TRUE);
    }

    /* renamed from: t1 */
    public void m15322t1() {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            c2648m5.m13033c("vast_is_streaming");
            return;
        }
        synchronized (this.adObjectLock) {
            this.adObject.remove("vast_is_streaming");
        }
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public String toString() {
        return "VastAd{title='" + this.f26047q + "', adDescription='" + this.f26048r + "', systemInfo=" + this.f26049s + ", videoCreative=" + this.f26051u + ", companionAd=" + this.f26052v + ", adVerifications=" + this.f26054x + ", impressionTrackers=" + this.f26056z + ", errorTrackers=" + this.f26046A + '}';
    }

    /* renamed from: u1 */
    public boolean m15323u1() {
        return getBooleanFromAdObject("cache_companion_ad", Boolean.TRUE);
    }

    /* renamed from: v1 */
    public boolean m15324v1() {
        return getBooleanFromAdObject("cache_video", Boolean.TRUE);
    }

    /* renamed from: w1 */
    public boolean m15325w1() {
        return getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", Boolean.FALSE);
    }

    /* renamed from: x1 */
    public boolean m15326x1() {
        return getBooleanFromAdObject("iopms", Boolean.FALSE);
    }

    /* renamed from: y1 */
    public boolean m15327y1() {
        return getBooleanFromAdObject("iopmsfsr", Boolean.TRUE);
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: z0 */
    public boolean mo14255z0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    private C2827u7(b bVar) {
        super(bVar.f26057a, bVar.f26058b, bVar.f26059c);
        this.f26047q = bVar.f26061e;
        this.f26049s = bVar.f26063g;
        this.f26048r = bVar.f26062f;
        this.f26051u = bVar.f26064h;
        this.f26052v = bVar.f26065i;
        this.f26054x = bVar.f26066j;
        this.f26056z = bVar.f26067k;
        this.f26046A = bVar.f26068l;
        this.f26055y = new C2731q4(this);
        Uri mo14251n0 = mo14251n0();
        if (mo14251n0 != null) {
            this.f26053w = mo14251n0.toString();
        } else {
            this.f26053w = "";
        }
        this.f26050t = bVar.f26060d;
    }

    /* renamed from: a */
    public Set m15308a(d dVar, String[] strArr) {
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15050a("VastAd", "Retrieving trackers of type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'...");
        }
        if (dVar == d.IMPRESSION) {
            return this.f26056z;
        }
        if (dVar == d.VIDEO_CLICK) {
            return m15306o1();
        }
        if (dVar == d.COMPANION_CLICK) {
            return m15303h1();
        }
        if (dVar == d.VIDEO) {
            return m15301a(c.VIDEO, strArr);
        }
        if (dVar == d.COMPANION) {
            return m15301a(c.COMPANION_AD, strArr);
        }
        if (dVar == d.INDUSTRY_ICON_CLICK) {
            return m15315l1().m11578b();
        }
        if (dVar == d.INDUSTRY_ICON_IMPRESSION) {
            return m15315l1().m11582f();
        }
        if (dVar == d.ERROR) {
            return this.f26046A;
        }
        this.sdk.m14635Q();
        if (C2803p.m15039a()) {
            this.sdk.m14635Q().m15053b("VastAd", "Failed to retrieve trackers of invalid type '" + dVar + "' and events '" + Arrays.toString(strArr) + "'");
        }
        return Collections.EMPTY_SET;
    }

    /* renamed from: e1 */
    public C2846w7 m15310e1() {
        return this.f26054x;
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public C2731q4 getAdEventTracker() {
        return this.f26055y;
    }

    /* renamed from: a */
    private Set m15301a(c cVar, String[] strArr) {
        Map m15690d;
        C2855x7 c2855x7;
        C2601h8 c2601h8;
        if (strArr != null && strArr.length > 0) {
            if (cVar == c.VIDEO && (c2601h8 = this.f26051u) != null) {
                m15690d = c2601h8.m12532e();
            } else {
                m15690d = (cVar != c.COMPANION_AD || (c2855x7 = this.f26052v) == null) ? null : c2855x7.m15690d();
            }
            HashSet hashSet = new HashSet();
            if (m15690d != null && !m15690d.isEmpty()) {
                for (String str : strArr) {
                    if (m15690d.containsKey(str)) {
                        hashSet.addAll((Collection) m15690d.get(str));
                    }
                }
            }
            return Collections.unmodifiableSet(hashSet);
        }
        return Collections.EMPTY_SET;
    }

    /* renamed from: a */
    public static C2827u7 m15300a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", (JSONObject) null);
        if (jSONObject2 == null) {
            return null;
        }
        bVar.f26058b = jSONObject2;
        JSONObject jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, "ads", new JSONArray()), 0, (JSONObject) null);
        if (jSONObject3 == null) {
            return null;
        }
        bVar.f26057a = jSONObject3;
        bVar.f26059c = c2782l;
        bVar.f26060d = JsonUtils.getLong(jSONObject, "created_at_millis", 0L);
        bVar.f26061e = JsonUtils.getString(jSONObject, C5126m4.i.f35925G0, "");
        bVar.f26062f = JsonUtils.getString(jSONObject, "ad_description", "");
        bVar.f26063g = C2561d8.m12119a(JsonUtils.getJSONObject(jSONObject, "system_info", (JSONObject) null), c2782l);
        bVar.f26064h = C2601h8.m12525a(JsonUtils.getJSONObject(jSONObject, "video_creative", (JSONObject) null), c2782l);
        bVar.f26065i = C2855x7.m15687a(JsonUtils.getJSONObject(jSONObject, "companion_ad", (JSONObject) null), c2782l);
        bVar.f26066j = C2846w7.m15511a(JsonUtils.getJSONObject(jSONObject, "ad_verifications", (JSONObject) null), c2782l);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "impression_trackers", new JSONArray());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            C2571e8 m12175a = C2571e8.m12175a(JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null), c2782l);
            if (m12175a != null) {
                hashSet.add(m12175a);
            }
        }
        bVar.f26067k = hashSet;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "error_trackers", new JSONArray());
        HashSet hashSet2 = new HashSet();
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            C2571e8 m12175a2 = C2571e8.m12175a(JsonUtils.getJSONObject(jSONArray2, i2, (JSONObject) null), c2782l);
            if (m12175a2 != null) {
                hashSet2.add(m12175a2);
            }
        }
        bVar.f26068l = hashSet2;
        C2827u7 c2827u7 = new C2827u7(bVar);
        JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONObject, "cached_ad_html_resources_urls", new JSONObject());
        Iterator<String> keys = jSONObject4.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String string = JsonUtils.getString(jSONObject4, next, null);
            if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                c2827u7.m14353a(next, string);
            }
        }
        return c2827u7;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "created_at_millis", this.f26050t);
        JsonUtils.putString(jSONObject, C5126m4.i.f35925G0, this.f26047q);
        JsonUtils.putString(jSONObject, "ad_description", this.f26048r);
        C2561d8 c2561d8 = this.f26049s;
        if (c2561d8 != null) {
            JsonUtils.putJSONObject(jSONObject, "system_info", c2561d8.mo11577a());
        }
        C2601h8 c2601h8 = this.f26051u;
        if (c2601h8 != null) {
            JsonUtils.putJSONObject(jSONObject, "video_creative", c2601h8.mo11577a());
        }
        C2855x7 c2855x7 = this.f26052v;
        if (c2855x7 != null) {
            JsonUtils.putJSONObject(jSONObject, "companion_ad", c2855x7.mo11577a());
        }
        C2846w7 c2846w7 = this.f26054x;
        if (c2846w7 != null) {
            JsonUtils.putJSONObject(jSONObject, "ad_verifications", c2846w7.mo11577a());
        }
        if (this.f26056z != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f26056z.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C2571e8) it.next()).mo11577a());
            }
            JsonUtils.putJsonArray(jSONObject, "impression_trackers", jSONArray);
        }
        if (this.f26046A != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.f26046A.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((C2571e8) it2.next()).mo11577a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_trackers", jSONArray2);
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : m14383m().entrySet()) {
            JsonUtils.putString(jSONObject2, (String) entry.getKey(), (String) entry.getValue());
        }
        JsonUtils.putJSONObject(jSONObject, "cached_ad_html_resources_urls", jSONObject2);
        C2648m5 c2648m5 = this.synchronizedFullResponse;
        if (c2648m5 != null) {
            JsonUtils.putJSONObject(jSONObject, "full_response", c2648m5.m13022a());
            return jSONObject;
        }
        synchronized (this.fullResponseLock) {
            JsonUtils.putJSONObject(jSONObject, "full_response", this.fullResponse);
        }
        return jSONObject;
    }
}
