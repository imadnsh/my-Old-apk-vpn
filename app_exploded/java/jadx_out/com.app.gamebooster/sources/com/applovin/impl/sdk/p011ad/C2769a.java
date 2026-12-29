package com.applovin.impl.sdk.p011ad;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.C2547c4;
import com.applovin.impl.C2637l4;
import com.applovin.impl.C2648m5;
import com.applovin.impl.InterfaceC2834v4;
import com.applovin.impl.adview.AbstractC2516e;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.C10803ed0;

/* renamed from: com.applovin.impl.sdk.ad.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C2769a extends AbstractC2770b implements InterfaceC2834v4 {

    /* renamed from: q */
    private final String f25576q;

    /* renamed from: r */
    private final String f25577r;

    /* renamed from: s */
    private final String f25578s;

    /* renamed from: t */
    private final C2637l4 f25579t;

    /* renamed from: u */
    private C2547c4 f25580u;

    public C2769a(JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        super(jSONObject, jSONObject2, c2782l);
        this.f25576q = m14245h1();
        this.f25577r = m14252o1();
        this.f25578s = m14233n1();
        this.f25579t = new C2637l4(this);
        String m14247j1 = m14247j1();
        if (StringUtils.isValidString(m14247j1)) {
            this.f25580u = new C2547c4(this, m14247j1, c2782l);
        }
    }

    /* renamed from: n1 */
    private String m14233n1() {
        return getStringFromAdObject("stream_url", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m14234o(C2648m5 c2648m5) {
        c2648m5.m13032b(CreativeInfo.f40166al, this.f25576q);
        c2648m5.m13032b("stream_url", this.f25578s);
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: D0 */
    public boolean mo14235D0() {
        return containsKeyForAdObject("stream_url");
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: G0 */
    public void mo14236G0() {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            c2648m5.m13024a(new C10803ed0(this, 4));
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, CreativeInfo.f40166al, this.f25576q);
            JsonUtils.putString(this.adObject, "stream_url", this.f25578s);
        }
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: K */
    public String mo14237K() {
        return this.f25577r;
    }

    /* renamed from: a */
    public void m14238a(Uri uri) {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            c2648m5.m13032b("video", uri.toString());
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "video", uri.toString());
        }
    }

    /* renamed from: b */
    public void m14239b(List list) {
        String m14245h1 = m14245h1();
        if (CollectionUtils.isEmpty(list) || TextUtils.isEmpty(m14245h1)) {
            return;
        }
        Map m14383m = m14383m();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String uri = ((Uri) it.next()).toString();
            String str = (String) m14383m.get(uri);
            if (StringUtils.isValidString(str)) {
                m14245h1 = StringUtils.replace(m14245h1, uri, str);
            }
        }
        m14240d(m14245h1);
    }

    /* renamed from: d */
    public void m14240d(String str) {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            c2648m5.m13032b(CreativeInfo.f40166al, str);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, CreativeInfo.f40166al, str);
        }
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: e0 */
    public Uri mo14241e0() {
        String stringFromAdObject = getStringFromAdObject("video_click_url", "");
        return StringUtils.isValidString(stringFromAdObject) ? Uri.parse(stringFromAdObject) : m14243f1();
    }

    /* renamed from: f1 */
    public Uri m14243f1() {
        String stringFromAdObject = getStringFromAdObject(BrandSafetyEvent.f40601a, "");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: g1 */
    public AbstractC2516e.a m14244g1() {
        return m14348a(getIntFromAdObject("expandable_style", AbstractC2516e.a.INVISIBLE.m11756b()));
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        JSONObject deepCopy;
        JSONObject jSONObject;
        C2648m5 c2648m5 = this.synchronizedFullResponse;
        if (c2648m5 != null) {
            jSONObject = c2648m5.m13022a();
        } else {
            synchronized (this.fullResponseLock) {
                deepCopy = JsonUtils.deepCopy(this.fullResponse);
            }
            jSONObject = deepCopy;
        }
        JSONArray m34595m = AbstractC13186t92.m34595m("ads", jSONObject);
        if (m34595m.length() > 0) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(m34595m, 0, new JSONObject());
            JsonUtils.putString(jSONObject2, CreativeInfo.f40166al, this.f25576q);
            JsonUtils.putString(jSONObject2, "video", this.f25577r);
            JsonUtils.putString(jSONObject2, "stream_url", this.f25578s);
        }
        return jSONObject;
    }

    /* renamed from: h1 */
    public String m14245h1() {
        return getStringFromAdObject(CreativeInfo.f40166al, "");
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        return mo14251n0() != null;
    }

    /* renamed from: i1 */
    public C2547c4 m14246i1() {
        return this.f25580u;
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public boolean isOpenMeasurementEnabled() {
        if (this.sdk.m14684g0().m13606e()) {
            return true;
        }
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    /* renamed from: j1 */
    public String m14247j1() {
        return getStringFromAdObject("mpd_url", "");
    }

    /* renamed from: k1 */
    public float m14248k1() {
        return getFloatFromAdObject("mraid_close_delay_graphic", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: l1 */
    public String m14249l1() {
        return this.f25578s;
    }

    /* renamed from: m1 */
    public int m14250m1() {
        return getIntFromAdObject("required_mpd_segment_cache_percent", 0);
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: n0 */
    public Uri mo14251n0() {
        String m14233n1 = m14233n1();
        if (StringUtils.isValidString(m14233n1)) {
            return Uri.parse(m14233n1);
        }
        String m14252o1 = m14252o1();
        if (StringUtils.isValidString(m14252o1)) {
            return Uri.parse(m14252o1);
        }
        return null;
    }

    /* renamed from: o1 */
    public String m14252o1() {
        return getStringFromAdObject("video", "");
    }

    /* renamed from: p1 */
    public boolean m14253p1() {
        if (this.adObject.has("close_button_expandable_hidden")) {
            return getBooleanFromAdObject("close_button_expandable_hidden", Boolean.FALSE);
        }
        return true;
    }

    /* renamed from: q1 */
    public void m14254q1() {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            c2648m5.m13033c("stream_url");
            return;
        }
        synchronized (this.adObjectLock) {
            this.adObject.remove("stream_url");
        }
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b
    /* renamed from: z0 */
    public boolean mo14255z0() {
        return getBooleanFromFullResponse("is_persisted_ad", false);
    }

    /* renamed from: e1 */
    public long m14242e1() {
        return getLongFromAdObject("ad_load_timeout_ms", 0L);
    }

    @Override // com.applovin.impl.sdk.p011ad.AbstractC2770b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public C2637l4 getAdEventTracker() {
        return this.f25579t;
    }

    /* renamed from: a */
    public static C2769a m14231a(JSONObject jSONObject, C2782l c2782l) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        if (jSONObject == null || (jSONObject2 = JsonUtils.getJSONObject(jSONObject, "full_response", (JSONObject) null)) == null || (jSONObject3 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject2, "ads", new JSONArray()), 0, (JSONObject) null)) == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject3, CreativeInfo.f40166al, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String string2 = JsonUtils.getString(jSONObject3, "video", "");
        JsonUtils.putString(jSONObject3, CreativeInfo.f40166al, JsonUtils.getString(jSONObject, "original_html_source", ""));
        JsonUtils.putString(jSONObject3, "video", JsonUtils.getString(jSONObject, "original_video_uri_string", ""));
        C2769a c2769a = new C2769a(jSONObject3, jSONObject2, c2782l);
        JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONObject, "cached_ad_html_resources_urls", new JSONObject());
        Iterator<String> keys = jSONObject4.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String string3 = JsonUtils.getString(jSONObject4, next, null);
            if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string3)) {
                c2769a.m14353a(next, string3);
            }
        }
        C2547c4 m14246i1 = c2769a.m14246i1();
        if (m14246i1 != null && !m14246i1.m11987f()) {
            return null;
        }
        c2769a.m14240d(string);
        if (StringUtils.isValidString(string2)) {
            c2769a.m14238a(Uri.parse(string2));
        }
        return c2769a;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "original_html_source", this.f25576q);
        JsonUtils.putString(jSONObject, "original_video_uri_string", this.f25577r);
        JsonUtils.putString(jSONObject, "original_video_stream_uri_string", this.f25578s);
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
