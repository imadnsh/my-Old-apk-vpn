package com.applovin.impl.sdk.p011ad;

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import com.applovin.impl.AbstractC2627k4;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.AbstractC2745r8;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2594h1;
import com.applovin.impl.C2648m5;
import com.applovin.impl.C2814t4;
import com.applovin.impl.InterfaceC2834v4;
import com.applovin.impl.adview.AbstractC2516e;
import com.applovin.impl.adview.C2523l;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.C10502cl2;
import p000.C12732qP1;
import p000.C6745iD;
import p000.C8585zg;
import p000.InterfaceC9418Oe0;
import p000.Zw2;

/* renamed from: com.applovin.impl.sdk.ad.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC2770b extends AppLovinAdImpl implements InterfaceC2834v4 {

    /* renamed from: d */
    private final Map f25581d;

    /* renamed from: e */
    private final AtomicBoolean f25582e;

    /* renamed from: f */
    private final AtomicBoolean f25583f;

    /* renamed from: g */
    private final AtomicReference f25584g;

    /* renamed from: h */
    private final Bundle f25585h;

    /* renamed from: i */
    private String f25586i;

    /* renamed from: j */
    private long f25587j;

    /* renamed from: k */
    private String f25588k;

    /* renamed from: l */
    private int f25589l;

    /* renamed from: m */
    private int f25590m;

    /* renamed from: n */
    private String f25591n;

    /* renamed from: o */
    private d f25592o;

    /* renamed from: p */
    private List f25593p;

    /* renamed from: com.applovin.impl.sdk.ad.b$b */
    public enum b {
        UNSPECIFIED,
        DISMISS,
        DO_NOT_DISMISS
    }

    /* renamed from: com.applovin.impl.sdk.ad.b$c */
    public enum c {
        DEFAULT,
        ACTIVITY_PORTRAIT,
        ACTIVITY_LANDSCAPE
    }

    /* renamed from: com.applovin.impl.sdk.ad.b$d */
    public class d {

        /* renamed from: a */
        public final int f25602a;

        /* renamed from: b */
        public final int f25603b;

        /* renamed from: c */
        public final int f25604c;

        /* renamed from: d */
        public final int f25605d;

        /* renamed from: e */
        public final int f25606e;

        private d() {
            this.f25602a = AppLovinSdkUtils.dpToPx(C2782l.m14609p(), AbstractC2770b.this.m14388p());
            this.f25603b = AppLovinSdkUtils.dpToPx(C2782l.m14609p(), AbstractC2770b.this.m14392r());
            this.f25604c = AppLovinSdkUtils.dpToPx(C2782l.m14609p(), AbstractC2770b.this.m14385n());
            this.f25605d = AppLovinSdkUtils.dpToPx(C2782l.m14609p(), ((Integer) ((AppLovinAdBase) AbstractC2770b.this).sdk.m14652a(C2548c5.f23756o1)).intValue());
            this.f25606e = AppLovinSdkUtils.dpToPx(C2782l.m14609p(), ((Integer) ((AppLovinAdBase) AbstractC2770b.this).sdk.m14652a(C2548c5.f23747n1)).intValue());
        }
    }

    /* renamed from: com.applovin.impl.sdk.ad.b$e */
    public enum e {
        RESIZE_ASPECT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT
    }

    public AbstractC2770b(JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        super(jSONObject, jSONObject2, c2782l);
        this.f25581d = AbstractC8432xM.m35727m();
        this.f25582e = new AtomicBoolean();
        this.f25583f = new AtomicBoolean();
        this.f25584g = new AtomicReference();
        this.f25585h = new Bundle();
        this.f25593p = new ArrayList();
    }

    /* renamed from: G */
    private List m14260G() {
        return getIntegerListFromAdObject("multi_close_style", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ List m14283j(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_tab_shown_urls"), getClCode(), (String) null, this.sdk);
    }

    /* renamed from: j0 */
    private String m14284j0() {
        String stringFromAdObject = getStringFromAdObject("video_end_url", null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static /* synthetic */ Map m14286l(C2648m5 c2648m5) {
        try {
            return JsonUtils.toStringMap(c2648m5.m13023a("http_headers_for_postbacks", new JSONObject()));
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: A0 */
    public AtomicBoolean m14301A0() {
        return this.f25582e;
    }

    /* renamed from: B0 */
    public boolean m14303B0() {
        return getBooleanFromAdObject("lhs_skip_button", (Boolean) this.sdk.m14652a(C2548c5.f23658d2));
    }

    /* renamed from: C0 */
    public boolean mo14305C0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE);
    }

    /* renamed from: D0 */
    public abstract boolean mo14235D0();

    /* renamed from: E */
    public boolean m14307E() {
        return getBooleanFromAdObject("playback_requires_user_action", Boolean.TRUE);
    }

    /* renamed from: E0 */
    public boolean m14308E0() {
        return getBooleanFromAdObject("web_contents_debugging_enabled", Boolean.valueOf(AbstractC2817t7.m15237j(C2782l.m14609p()) || AbstractC2817t7.m15233h(C2782l.m14609p()) || ((Boolean) this.sdk.m14652a(C2548c5.f23477G6)).booleanValue()));
    }

    /* renamed from: F */
    public List m14309F() {
        List m14260G = m14260G();
        if (m14260G == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(m14260G.size());
        Iterator it = m14260G.iterator();
        while (it.hasNext()) {
            arrayList.add(m14348a(((Integer) it.next()).intValue()));
        }
        return arrayList;
    }

    /* renamed from: F0 */
    public void m14310F0() {
        this.f25590m++;
        m14395s0();
    }

    /* renamed from: G0 */
    public abstract void mo14236G0();

    /* renamed from: H */
    public List m14311H() {
        return getIntegerListFromAdObject("multi_close_delay_graphic", null);
    }

    /* renamed from: H0 */
    public boolean m14312H0() {
        return getBooleanFromAdObject("aarwdc", (Boolean) this.sdk.m14652a(C2548c5.f23433B2));
    }

    /* renamed from: I */
    public Uri m14313I() {
        String stringFromAdObject = getStringFromAdObject("mute_image", "https://assets.applovin.com/sound_off.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: I0 */
    public boolean m14314I0() {
        return getBooleanFromAdObject("always_reward_user", (Boolean) this.sdk.m14652a(C2548c5.f23729l1));
    }

    /* renamed from: J */
    public List m14315J() {
        String stringFromAdObject = getStringFromAdObject("optional_html_resources", null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : Collections.EMPTY_LIST;
    }

    /* renamed from: J0 */
    public boolean m14316J0() {
        return getBooleanFromAdObject("should_apply_mute_setting_to_poststitial", Boolean.FALSE);
    }

    /* renamed from: K */
    public abstract String mo14237K();

    /* renamed from: K0 */
    public boolean m14317K0() {
        return this.f25583f.get();
    }

    /* renamed from: L */
    public Map m14318L() {
        HashMap hashMap = new HashMap();
        try {
            C2648m5 c2648m5 = this.synchronizedAdObject;
            hashMap.putAll(c2648m5 != null ? (Map) c2648m5.m13018a(new C12732qP1(24)) : JsonUtils.toStringMap(getJsonObjectFromAdObject("http_headers_for_postbacks", new JSONObject())));
        } catch (JSONException e2) {
            this.sdk.m14635Q();
            if (C2803p.m15039a()) {
                this.sdk.m14635Q().m15051a("DirectAd", "Failed to retrieve http headers for postbacks", e2);
            }
        }
        if (getBooleanFromAdObject("use_webview_ua_for_postbacks", Boolean.FALSE)) {
            hashMap.put("User-Agent", AbstractC2745r8.m14008a());
        }
        return hashMap;
    }

    /* renamed from: L0 */
    public boolean m14319L0() {
        return m14337U0() || m14333S0() || m14335T0();
    }

    /* renamed from: M */
    public b m14320M() {
        String stringFromAdObject = getStringFromAdObject("poststitial_dismiss_type", null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            if ("dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return b.DISMISS;
            }
            if ("no_dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return b.DO_NOT_DISMISS;
            }
        }
        return b.UNSPECIFIED;
    }

    /* renamed from: M0 */
    public boolean m14321M0() {
        return getBooleanFromAdObject("serfaad", (Boolean) this.sdk.m14652a(C2548c5.f23567S0));
    }

    /* renamed from: N */
    public int m14322N() {
        return getColorFromAdObject("postitial_progress_bar_color", -922746881);
    }

    /* renamed from: N0 */
    public boolean m14323N0() {
        return getBooleanFromAdObject("fire_postbacks_from_webview", Boolean.FALSE);
    }

    /* renamed from: O */
    public long m14324O() {
        return getLongFromAdObject("postitial_progress_bar_total_ms", -1L);
    }

    /* renamed from: O0 */
    public boolean m14325O0() {
        return getBooleanFromAdObject("should_forward_close_button_tapped_to_poststitial", Boolean.FALSE);
    }

    /* renamed from: P */
    public List m14326P() {
        return getStringListFromAdObject("pbpn", this.sdk.m14674c(C2548c5.f23597V6));
    }

    /* renamed from: P0 */
    public boolean m14327P0() {
        return getBooleanFromAdObject("fmsstwvoar", Boolean.FALSE);
    }

    /* renamed from: Q */
    public long m14328Q() {
        long longFromAdObject = getLongFromAdObject("report_reward_duration", -1L);
        if (longFromAdObject >= 0) {
            return TimeUnit.SECONDS.toMillis(longFromAdObject);
        }
        return -1L;
    }

    /* renamed from: Q0 */
    public boolean m14329Q0() {
        return getBooleanFromAdObject("sftbpn", Boolean.FALSE);
    }

    /* renamed from: R */
    public int m14330R() {
        return getIntFromAdObject("report_reward_percent", -1);
    }

    /* renamed from: R0 */
    public boolean m14331R0() {
        return getBooleanFromAdObject("fvcetwv", Boolean.FALSE);
    }

    /* renamed from: S */
    public List m14332S() {
        String stringFromAdObject = getStringFromAdObject("required_html_resources", null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : Collections.EMPTY_LIST;
    }

    /* renamed from: S0 */
    public boolean m14333S0() {
        return getStringListFromAdObject("system_bars_hide_list", this.sdk.m14674c(C2548c5.f23425A2)).contains("navigation");
    }

    /* renamed from: T */
    public int m14334T() {
        return this.f25589l;
    }

    /* renamed from: T0 */
    public boolean m14335T0() {
        return getStringListFromAdObject("system_bars_hide_list", this.sdk.m14674c(C2548c5.f23425A2)).contains("none");
    }

    /* renamed from: U */
    public int m14336U() {
        return this.f25590m;
    }

    /* renamed from: U0 */
    public boolean m14337U0() {
        return getStringListFromAdObject("system_bars_hide_list", this.sdk.m14674c(C2548c5.f23425A2)).contains("status");
    }

    /* renamed from: V */
    public List m14338V() {
        String stringFromAdObject = getStringFromAdObject("resource_cache_prefix", null);
        ArrayList arrayList = stringFromAdObject != null ? new ArrayList(CollectionUtils.explode(stringFromAdObject)) : new ArrayList(this.sdk.m14674c(C2548c5.f23471G0));
        if (AbstractC2817t7.m15237j(C2782l.m14609p())) {
            arrayList.add("https://p.applov.in/");
        }
        return arrayList;
    }

    /* renamed from: V0 */
    public boolean m14339V0() {
        return getBooleanFromAdObject("avoms", Boolean.FALSE);
    }

    /* renamed from: W */
    public List m14340W() {
        return getStringListFromAdObject("rea", m14332S());
    }

    /* renamed from: W0 */
    public boolean m14341W0() {
        return getBooleanFromAdObject("report_reward_percent_include_close_delay", Boolean.TRUE);
    }

    /* renamed from: X */
    public AbstractC2516e.a m14342X() {
        int intFromAdObject = getIntFromAdObject("skip_style", -1);
        return intFromAdObject == -1 ? m14390q() : m14348a(intFromAdObject);
    }

    /* renamed from: X0 */
    public boolean m14343X0() {
        return getBooleanFromAdObject("require_interaction_for_click", Boolean.FALSE);
    }

    /* renamed from: Y */
    public List m14344Y() {
        return getStringListFromAdObject("substrings_for_disabled_click_logic", Collections.EMPTY_LIST);
    }

    /* renamed from: Y0 */
    public boolean m14345Y0() {
        return getBooleanFromAdObject("sruifwvc", Boolean.FALSE);
    }

    /* renamed from: Z */
    public c m14346Z() {
        c cVar = c.DEFAULT;
        String upperCase = getStringFromAdObject("ad_target", cVar.toString()).toUpperCase(Locale.ENGLISH);
        return "ACTIVITY_PORTRAIT".equalsIgnoreCase(upperCase) ? c.ACTIVITY_PORTRAIT : "ACTIVITY_LANDSCAPE".equalsIgnoreCase(upperCase) ? c.ACTIVITY_LANDSCAPE : cVar;
    }

    /* renamed from: Z0 */
    public boolean m14347Z0() {
        return m14372g() >= 0;
    }

    /* renamed from: a0 */
    public String m14355a0() {
        return this.f25591n;
    }

    /* renamed from: a1 */
    public boolean m14356a1() {
        return getBooleanFromAdObject("respect_adview_fully_watched", Boolean.FALSE);
    }

    /* renamed from: b0 */
    public String m14360b0() {
        return this.f25588k;
    }

    /* renamed from: b1 */
    public boolean m14361b1() {
        return getBooleanFromAdObject("sscomt", Boolean.FALSE);
    }

    /* renamed from: c0 */
    public List m14364c0() {
        return this.f25593p;
    }

    /* renamed from: c1 */
    public boolean m14365c1() {
        return getBooleanFromAdObject("sudbia", (Boolean) this.sdk.m14652a(C2548c5.f23589U6));
    }

    /* renamed from: d0 */
    public Uri m14367d0() {
        String stringFromAdObject = getStringFromAdObject("unmute_image", "https://assets.applovin.com/sound_on.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    /* renamed from: d1 */
    public boolean m14368d1() {
        return getBooleanFromAdObject("upiosp", Boolean.FALSE);
    }

    /* renamed from: e */
    public List m14369e() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 11));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("ad_closed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    /* renamed from: e0 */
    public abstract Uri mo14241e0();

    /* renamed from: f */
    public long m14370f() {
        return getLongFromAdObject("ad_dismiss_delay_on_app_launch_ms", TimeUnit.SECONDS.toMillis(3L));
    }

    /* renamed from: f0 */
    public long m14371f0() {
        return getLongFromAdObject("close_delay", 0L);
    }

    /* renamed from: g */
    public long m14372g() {
        return getLongFromAdObject("ad_reshow_delay_on_app_launch_ms", -1L);
    }

    /* renamed from: g0 */
    public long m14373g0() {
        return TimeUnit.SECONDS.toMillis(getLongFromAdObject("close_delay_max_buffering_time_seconds", 5L));
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public abstract AbstractC2627k4 getAdEventTracker();

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", null);
    }

    public Bundle getCustomTabsHeaders() {
        Map hashMap;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            hashMap = (Map) c2648m5.m13018a(new Zw2(this, 10));
        } else {
            try {
                hashMap = JsonUtils.toStringMap(getJsonObjectFromAdObject("custom_tabs_http_headers", new JSONObject()));
            } catch (JSONException e2) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15051a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e2);
                }
                hashMap = new HashMap();
            }
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : hashMap.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (getBooleanFromAdObject("custom_tabs_should_use_webview_ua", Boolean.FALSE)) {
            bundle.putString("User-Agent", AbstractC2745r8.m14008a());
        }
        return bundle;
    }

    public List getCustomTabsNavigationAbortedPostbacks() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 2));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List getCustomTabsNavigationFailedPostbacks() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 5));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List getCustomTabsNavigationFinishedPostbacks() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 6));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List getCustomTabsNavigationStartedPostbacks() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 4));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public C2594h1 getCustomTabsSettings() {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (C2594h1) c2648m5.m13018a(new C12732qP1(23));
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("custom_tabs_settings", null);
        if (jsonObjectFromAdObject != null) {
            return new C2594h1(jsonObjectFromAdObject);
        }
        return null;
    }

    public List getCustomTabsTabHiddenPostbacks() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 0));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List getCustomTabsTabShownPostbacks() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 7));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    public List getCustomTabsWarmupUrls() {
        return getStringListFromAdObject("custom_tabs_warmup_urls", Collections.EMPTY_LIST);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", null);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public List getOpenMeasurementVerificationScriptResources() {
        List m14267a;
        Zw2 zw2 = new Zw2(this, 8);
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C10502cl2(zw2, 2));
        }
        synchronized (this.adObjectLock) {
            m14267a = m14267a(getJsonArrayFromAdObject("omid_verification_script_resources", null));
        }
        return m14267a;
    }

    /* renamed from: h */
    public long m14374h() {
        return getLongFromAdObject("ardorpgm", ((Long) this.sdk.m14652a(C2548c5.f23654c7)).longValue());
    }

    /* renamed from: h0 */
    public int m14375h0() {
        return AbstractC2817t7.m15207c(getIntFromAdObject("video_completion_percent", -1));
    }

    /* renamed from: i */
    public Bundle m14376i() {
        return this.f25585h;
    }

    /* renamed from: i0 */
    public List m14377i0() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 3));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("video_end_urls", new JSONObject()), getClCode(), m14284j0(), this.sdk);
        }
        return m15159a;
    }

    public boolean isCustomTabsClientWarmupEnabled() {
        return getBooleanFromAdObject("custom_tabs_client_warmup_enabled", Boolean.FALSE);
    }

    public boolean isCustomTabsEnabled() {
        return getBooleanFromAdObject("custom_tabs_enabled", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public abstract boolean isOpenMeasurementEnabled();

    /* renamed from: k */
    public List m14379k() {
        List m15159a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 9));
        }
        synchronized (this.adObjectLock) {
            m15159a = AbstractC2817t7.m15159a(getJsonObjectFromAdObject("app_killed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return m15159a;
    }

    /* renamed from: k0 */
    public e m14380k0() {
        String stringFromAdObject = getStringFromAdObject("video_gravity", null);
        return "top".equals(stringFromAdObject) ? e.TOP : "bottom".equals(stringFromAdObject) ? e.BOTTOM : "left".equals(stringFromAdObject) ? e.LEFT : "right".equals(stringFromAdObject) ? e.RIGHT : e.RESIZE_ASPECT;
    }

    /* renamed from: l0 */
    public int m14382l0() {
        return getColorFromAdObject("progress_bar_color", -922746881);
    }

    /* renamed from: m */
    public Map m14383m() {
        return this.f25581d;
    }

    /* renamed from: m0 */
    public boolean m14384m0() {
        return getBooleanFromAdObject("progress_bar_enabled", Boolean.FALSE);
    }

    /* renamed from: n */
    public int m14385n() {
        return getIntFromAdObject("close_button_horizontal_margin", ((Integer) this.sdk.m14652a(C2548c5.f23560R1)).intValue());
    }

    /* renamed from: n0 */
    public abstract Uri mo14251n0();

    /* renamed from: o */
    public d m14386o() {
        if (this.f25592o == null) {
            this.f25592o = new d();
        }
        return this.f25592o;
    }

    /* renamed from: o0 */
    public int m14387o0() {
        return getIntFromAdObject("whalt", AbstractC2817t7.m15186a(getSize()) ? 1 : ((Boolean) this.sdk.m14652a(C2548c5.f23725k6)).booleanValue() ? 0 : -1);
    }

    /* renamed from: p0 */
    public C2523l m14389p0() {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (C2523l) c2648m5.m13018a(new C12732qP1(22));
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("web_view_settings", null);
        if (jsonObjectFromAdObject != null) {
            return new C2523l(jsonObjectFromAdObject);
        }
        return null;
    }

    /* renamed from: q0 */
    public List m14391q0() {
        return CollectionUtils.explode(getStringFromAdObject("wlh", null));
    }

    /* renamed from: r0 */
    public List m14393r0() {
        return CollectionUtils.explode(getStringFromAdObject("wls", ""));
    }

    /* renamed from: s0 */
    public void m14395s0() {
        this.f25589l++;
    }

    public boolean shouldCustomTabsTrackEvents() {
        return getBooleanFromAdObject("custom_tabs_should_track_events", Boolean.FALSE);
    }

    /* renamed from: t0 */
    public boolean m14397t0() {
        return this.f25589l > 0;
    }

    /* renamed from: u0 */
    public boolean m14399u0() {
        return getBooleanFromAdObject("bvde", (Boolean) this.sdk.m14652a(C2548c5.f23779q6));
    }

    /* renamed from: v0 */
    public boolean m14401v0() {
        return getBooleanFromAdObject("lhs_close_button", (Boolean) this.sdk.m14652a(C2548c5.f23552Q1));
    }

    /* renamed from: w0 */
    public boolean m14403w0() {
        return getBooleanFromAdObject("forward_lifecycle_events_to_webview", Boolean.FALSE);
    }

    /* renamed from: x0 */
    public boolean m14405x0() {
        return getBooleanFromAdObject("gase", Boolean.FALSE);
    }

    /* renamed from: y0 */
    public boolean m14407y0() {
        return getBooleanFromAdObject("lock_current_orientation", Boolean.FALSE);
    }

    /* renamed from: z0 */
    public abstract boolean mo14255z0();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ List m14276d(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_navigation_aborted_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ List m14279f(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_navigation_finished_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public /* synthetic */ List m14280g(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_navigation_started_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static /* synthetic */ C2594h1 m14281h(C2648m5 c2648m5) {
        JSONObject m13023a = c2648m5.m13023a("custom_tabs_settings", (JSONObject) null);
        if (m13023a != null) {
            return new C2594h1(m13023a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ List m14282i(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_tab_hidden_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public /* synthetic */ List m14287m(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "video_end_urls"), getClCode(), m14284j0(), this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static /* synthetic */ C2523l m14288n(C2648m5 c2648m5) {
        JSONObject m13023a = c2648m5.m13023a("web_view_settings", (JSONObject) null);
        if (m13023a != null) {
            return new C2523l(m13023a);
        }
        return null;
    }

    /* renamed from: A */
    public long m14300A() {
        return this.f25587j;
    }

    /* renamed from: B */
    public List mo14302B() {
        List m15160a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new Zw2(this, 1));
        }
        synchronized (this.adObjectLock) {
            m15160a = AbstractC2817t7.m15160a(getJsonObjectFromAdObject("imp_urls", new JSONObject()), getClCode(), null, null, m14318L(), m14323N0(), this.sdk);
        }
        return m15160a;
    }

    /* renamed from: C */
    public int m14304C() {
        return getIntFromAdObject("mdafra", ((Integer) this.sdk.m14652a(C2548c5.f23575T0)).intValue());
    }

    /* renamed from: D */
    public int m14306D() {
        return getIntFromAdObject("mraorpg", ((Integer) this.sdk.m14652a(C2548c5.f23645b7)).intValue());
    }

    /* renamed from: b */
    public void m14358b(String str) {
        this.f25591n = str;
    }

    /* renamed from: c */
    public void m14363c(String str) {
        this.f25588k = str;
    }

    /* renamed from: p */
    public int m14388p() {
        return getIntFromAdObject("close_button_size", ((Integer) this.sdk.m14652a(C2548c5.f23568S1)).intValue());
    }

    /* renamed from: q */
    public AbstractC2516e.a m14390q() {
        List m14260G = m14260G();
        int intFromAdObject = getIntFromAdObject("close_style", (m14260G == null || m14260G.size() <= 0) ? -1 : ((Integer) m14260G.get(0)).intValue());
        return intFromAdObject == -1 ? m14261a(hasVideoUrl()) : m14348a(intFromAdObject);
    }

    /* renamed from: r */
    public int m14392r() {
        return getIntFromAdObject("close_button_top_margin", ((Integer) this.sdk.m14652a(C2548c5.f23576T1)).intValue());
    }

    /* renamed from: s */
    public long m14394s() {
        List m14311H = m14311H();
        long longFromAdObject = getLongFromAdObject("close_delay_graphic", (m14311H == null || m14311H.size() <= 0) ? 0L : ((Integer) m14311H.get(0)).intValue());
        if (longFromAdObject == -1 || longFromAdObject == -2) {
            return 0L;
        }
        return longFromAdObject;
    }

    /* renamed from: t */
    public int m14396t() {
        return getColorFromAdObject("countdown_color", -922746881);
    }

    /* renamed from: u */
    public int m14398u() {
        return getIntFromAdObject("countdown_length", 0);
    }

    /* renamed from: v */
    public boolean m14400v() {
        return getBooleanFromAdObject("dismiss_on_skip", Boolean.FALSE);
    }

    /* renamed from: w */
    public String m14402w() {
        return this.f25586i;
    }

    /* renamed from: x */
    public int m14404x() {
        return getIntFromAdObject("poststitial_dismiss_forward_delay_millis", -1);
    }

    /* renamed from: y */
    public int m14406y() {
        return getIntFromAdObject("poststitial_shown_forward_delay_millis", -1);
    }

    /* renamed from: z */
    public int m14408z() {
        return AbstractC2817t7.m15137a(getIntFromAdObject("graphic_completion_percent", -1), 90);
    }

    /* renamed from: a */
    public void m14352a(String str) {
        this.f25586i = str;
    }

    /* renamed from: b */
    public void m14359b(boolean z) {
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            c2648m5.m13026a("html_resources_cached", z);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putBoolean(this.adObject, "html_resources_cached", z);
        }
    }

    /* renamed from: c */
    public long m14362c() {
        return getLongFromAdObject("batfort", TimeUnit.SECONDS.toMillis(1L));
    }

    /* renamed from: l */
    public String m14381l() {
        String stringFromAdObject = getStringFromAdObject("base_url", "/");
        if ("null".equalsIgnoreCase(stringFromAdObject)) {
            return null;
        }
        return stringFromAdObject;
    }

    /* renamed from: c */
    private String m14273c(MotionEvent motionEvent, boolean z) {
        String stringFromAdObject = getStringFromAdObject("click_tracking_url", null);
        Map m14268a = m14268a(motionEvent, z);
        if (stringFromAdObject != null) {
            return StringUtils.replace(stringFromAdObject, m14268a);
        }
        return null;
    }

    /* renamed from: a */
    public void m14350a(long j) {
        this.f25587j = j;
    }

    /* renamed from: a */
    public void m14354a(List list) {
        this.f25593p = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ List m14267a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            try {
                URL url = new URL(JsonUtils.getString(jSONObject, "url", null));
                String string = JsonUtils.getString(jSONObject, "vendor_key", null);
                String string2 = JsonUtils.getString(jSONObject, "parameters", null);
                if (StringUtils.isValidString(string) && StringUtils.isValidString(string2)) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                }
            } catch (Throwable th) {
                this.sdk.m14635Q();
                if (C2803p.m15039a()) {
                    this.sdk.m14635Q().m15051a("DirectAd", "Failed to parse OMID verification script resource", th);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ Map m14275c(C2648m5 c2648m5) {
        try {
            return JsonUtils.toStringMap(c2648m5.m13023a("custom_tabs_http_headers", new JSONObject()));
        } catch (JSONException e2) {
            this.sdk.m14635Q();
            if (C2803p.m15039a()) {
                this.sdk.m14635Q().m15051a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e2);
            }
            return new HashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ List m14278e(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "custom_tabs_navigation_failed_urls"), getClCode(), (String) null, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ List m14285k(C2648m5 c2648m5) {
        return AbstractC2817t7.m15160a(AbstractC13186t92.m34596n(c2648m5, "imp_urls"), getClCode(), null, null, m14318L(), m14323N0(), this.sdk);
    }

    /* renamed from: j */
    public C2814t4 m14378j() {
        return (C2814t4) this.f25584g.getAndSet(null);
    }

    /* renamed from: d */
    public void m14366d() {
        this.f25583f.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ List m14272b(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "app_killed_urls"), getClCode(), (String) null, this.sdk);
    }

    /* renamed from: b */
    private List m14271b(MotionEvent motionEvent, boolean z) {
        List m15161a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            return (List) c2648m5.m13018a(new C6745iD(this, motionEvent, z));
        }
        synchronized (this.adObjectLock) {
            m15161a = AbstractC2817t7.m15161a(getJsonObjectFromAdObject("click_tracking_urls", new JSONObject()), m14268a(motionEvent, z), m14273c(motionEvent, z), m14318L(), m14323N0(), this.sdk);
        }
        return m15161a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ List m14263a(InterfaceC9418Oe0 interfaceC9418Oe0, C2648m5 c2648m5) {
        return (List) interfaceC9418Oe0.apply(c2648m5.m13021a("omid_verification_script_resources", (JSONArray) null));
    }

    /* renamed from: a */
    public void m14353a(String str, String str2) {
        this.f25581d.put(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ List m14266a(C2648m5 c2648m5) {
        return AbstractC2817t7.m15159a(AbstractC13186t92.m34596n(c2648m5, "ad_closed_urls"), getClCode(), (String) null, this.sdk);
    }

    /* renamed from: b */
    public List m14357b(MotionEvent motionEvent) {
        List m15161a;
        C2648m5 c2648m5 = this.synchronizedAdObject;
        if (c2648m5 != null) {
            m15161a = (List) c2648m5.m13018a(new C8585zg(25, this, motionEvent));
        } else {
            synchronized (this.adObjectLock) {
                m15161a = AbstractC2817t7.m15161a(getJsonObjectFromAdObject("video_click_tracking_urls", new JSONObject()), m14268a(motionEvent, true), null, m14318L(), m14323N0(), this.sdk);
            }
        }
        return m15161a.isEmpty() ? m14271b(motionEvent, true) : m15161a;
    }

    /* renamed from: a */
    public List m14349a(MotionEvent motionEvent) {
        return m14271b(motionEvent, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ List m14265a(MotionEvent motionEvent, boolean z, C2648m5 c2648m5) {
        return AbstractC2817t7.m15161a(AbstractC13186t92.m34596n(c2648m5, "click_tracking_urls"), m14268a(motionEvent, z), m14273c(motionEvent, z), m14318L(), m14323N0(), this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ List m14264a(MotionEvent motionEvent, C2648m5 c2648m5) {
        return AbstractC2817t7.m15161a(AbstractC13186t92.m34596n(c2648m5, "video_click_tracking_urls"), m14268a(motionEvent, true), null, m14318L(), m14323N0(), this.sdk);
    }

    /* renamed from: a */
    private Map m14268a(MotionEvent motionEvent, boolean z) {
        Point m13652b = AbstractC2710p0.m13652b(C2782l.m14609p());
        HashMap hashMap = new HashMap(7);
        hashMap.put("{CLCODE}", getClCode());
        hashMap.put("{CLICK_X}", String.valueOf(motionEvent != null ? motionEvent.getRawX() : -1.0f));
        hashMap.put("{CLICK_Y}", String.valueOf(motionEvent != null ? motionEvent.getRawY() : -1.0f));
        hashMap.put("{SCREEN_WIDTH}", String.valueOf(m13652b.x));
        hashMap.put("{SCREEN_HEIGHT}", String.valueOf(m13652b.y));
        hashMap.put("{IS_VIDEO_CLICK}", String.valueOf(z));
        return hashMap;
    }

    /* renamed from: a */
    public void m14351a(C2814t4 c2814t4) {
        this.f25584g.set(c2814t4);
    }

    /* renamed from: a */
    private AbstractC2516e.a m14261a(boolean z) {
        return z ? AbstractC2516e.a.WHITE_ON_TRANSPARENT : AbstractC2516e.a.WHITE_ON_BLACK;
    }

    /* renamed from: a */
    public AbstractC2516e.a m14348a(int i) {
        if (i == 1) {
            return AbstractC2516e.a.WHITE_ON_TRANSPARENT;
        }
        if (i == 2) {
            return AbstractC2516e.a.INVISIBLE;
        }
        if (i == 3) {
            return AbstractC2516e.a.TRANSPARENT_SKIP;
        }
        return AbstractC2516e.a.WHITE_ON_BLACK;
    }
}
