package com.ironsource.mediationsdk;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3289A2;
import com.ironsource.C3315Ba;
import com.ironsource.C3327C4;
import com.ironsource.C3415H2;
import com.ironsource.C3526N5;
import com.ironsource.C4927c1;
import com.ironsource.C4933c7;
import com.ironsource.C4957dc;
import com.ironsource.C5198na;
import com.ironsource.C5264r0;
import com.ironsource.C5285s2;
import com.ironsource.C5366ua;
import com.ironsource.C5396w2;
import com.ironsource.EnumC3544O5;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.InterfaceC5190n2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5159p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5142d {

    /* renamed from: A */
    public static final boolean f36179A = false;

    /* renamed from: B */
    public static final String f36180B = "loadGrace";

    /* renamed from: C */
    public static final String f36181C = "mra";

    /* renamed from: D */
    public static final String f36182D = "next";

    /* renamed from: E */
    public static final String f36183E = "ctx";

    /* renamed from: F */
    private static C5142d f36184F = new C5142d();

    /* renamed from: c */
    public static final String f36185c = "auctionId";

    /* renamed from: d */
    public static final String f36186d = "armData";

    /* renamed from: e */
    public static final String f36187e = "larmData";

    /* renamed from: f */
    public static final String f36188f = "isAdUnitCapped";

    /* renamed from: g */
    public static final String f36189g = "settings";

    /* renamed from: h */
    public static final String f36190h = "waterfall";

    /* renamed from: i */
    public static final String f36191i = "genericParams";

    /* renamed from: j */
    public static final String f36192j = "configurations";

    /* renamed from: k */
    public static final String f36193k = "instances";

    /* renamed from: l */
    public static final String f36194l = "${AUCTION_LOSS}";

    /* renamed from: m */
    public static final String f36195m = "${AUCTION_MBR}";

    /* renamed from: n */
    public static final String f36196n = "${AUCTION_PRICE}";

    /* renamed from: o */
    public static final String f36197o = "${DYNAMIC_DEMAND_SOURCE}";

    /* renamed from: p */
    public static final String f36198p = "${INSTANCE}";

    /* renamed from: q */
    public static final String f36199q = "${INSTANCE_TYPE}";

    /* renamed from: r */
    public static final String f36200r = "${PLACEMENT_NAME}";

    /* renamed from: s */
    private static final String f36201s = "adMarkup";

    /* renamed from: t */
    private static final String f36202t = "dynamicDemandSource";

    /* renamed from: u */
    private static final String f36203u = "params";

    /* renamed from: v */
    public static final String f36204v = "dlpl";

    /* renamed from: w */
    public static final String f36205w = "adUnit";

    /* renamed from: x */
    public static final String f36206x = "parallelLoad";

    /* renamed from: y */
    public static final String f36207y = "bidderExclusive";

    /* renamed from: z */
    public static final String f36208z = "showPriorityEnabled";

    /* renamed from: a */
    private final AtomicBoolean f36209a = new AtomicBoolean(false);

    /* renamed from: b */
    private final InterfaceC3528N7 f36210b = C4957dc.m21521o0().mo20255a();

    /* renamed from: com.ironsource.mediationsdk.d$a */
    public static class a {

        /* renamed from: a */
        private String f36211a;

        /* renamed from: b */
        private List<C3415H2> f36212b;

        /* renamed from: c */
        private C3415H2 f36213c;

        /* renamed from: d */
        private JSONObject f36214d;

        /* renamed from: e */
        private JSONObject f36215e;

        /* renamed from: f */
        private int f36216f;

        /* renamed from: g */
        private String f36217g;

        /* renamed from: h */
        private InterfaceC5190n2 f36218h;

        public a(String str) {
            this.f36211a = str;
        }

        /* renamed from: a */
        public String m22587a() {
            return this.f36211a;
        }

        /* renamed from: b */
        public JSONObject m22588b() {
            return this.f36215e;
        }

        /* renamed from: c */
        public int m22589c() {
            return this.f36216f;
        }

        /* renamed from: d */
        public String m22590d() {
            return this.f36217g;
        }

        /* renamed from: e */
        public C3415H2 m22591e() {
            return this.f36213c;
        }

        /* renamed from: f */
        public JSONObject m22592f() {
            return this.f36214d;
        }

        /* renamed from: g */
        public InterfaceC5190n2 m22593g() {
            return this.f36218h;
        }

        /* renamed from: h */
        public List<C3415H2> m22594h() {
            return this.f36212b;
        }

        /* renamed from: a */
        public InterfaceC5159p m22586a(String str) {
            InterfaceC5190n2 interfaceC5190n2 = this.f36218h;
            if (interfaceC5190n2 != null) {
                return interfaceC5190n2.mo23092a(str);
            }
            return new InterfaceC5159p.b();
        }
    }

    /* renamed from: com.ironsource.mediationsdk.d$b */
    public static class b implements Runnable {

        /* renamed from: d */
        private static final int f36219d = 15000;

        /* renamed from: a */
        private String f36220a;

        /* renamed from: b */
        private String f36221b;

        /* renamed from: c */
        private String f36222c;

        public b(String str, String str2, String str3) {
            this.f36220a = str;
            this.f36221b = str2;
            this.f36222c = str3;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x007b A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x0020, B:9:0x0055, B:11:0x007b, B:12:0x0082, B:16:0x0080), top: B:2:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0080 A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x0020, B:9:0x0055, B:11:0x007b, B:12:0x0082, B:16:0x0080), top: B:2:0x0020 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r9 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r9.f36220a
                r0.append(r1)
                java.lang.String r1 = ";"
                r0.append(r1)
                java.lang.String r2 = r9.f36221b
                r0.append(r2)
                r0.append(r1)
                java.lang.String r2 = r9.f36222c
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                java.net.URL r2 = new java.net.URL     // Catch: java.lang.Exception -> L7e
                java.lang.String r3 = r9.f36222c     // Catch: java.lang.Exception -> L7e
                r2.<init>(r3)     // Catch: java.lang.Exception -> L7e
                java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Exception -> L7e
                java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Exception -> L7e
                java.lang.String r3 = "GET"
                r2.setRequestMethod(r3)     // Catch: java.lang.Exception -> L7e
                r3 = 15000(0x3a98, float:2.102E-41)
                r2.setReadTimeout(r3)     // Catch: java.lang.Exception -> L7e
                r2.setConnectTimeout(r3)     // Catch: java.lang.Exception -> L7e
                r2.connect()     // Catch: java.lang.Exception -> L7e
                int r3 = com.safedk.android.internal.partials.IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(r2)     // Catch: java.lang.Exception -> L7e
                java.lang.String r4 = r2.getResponseMessage()     // Catch: java.lang.Exception -> L7e
                com.safedk.android.internal.partials.IronSourceNetworkBridge.httpUrlConnectionDisconnect(r2)     // Catch: java.lang.Exception -> L7e
                r2 = 200(0xc8, float:2.8E-43)
                r5 = 1
                if (r3 == r2) goto L54
                r2 = 204(0xcc, float:2.86E-43)
                if (r3 != r2) goto L52
                goto L54
            L52:
                r2 = 0
                goto L55
            L54:
                r2 = r5
            L55:
                org.json.JSONObject r6 = com.safedk.android.internal.partials.IronSourceNetworkBridge.jsonObjectInit()     // Catch: java.lang.Exception -> L7e
                java.lang.String r7 = "provider"
                java.lang.String r8 = "Mediation"
                org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Exception -> L7e
                java.lang.String r7 = "programmatic"
                org.json.JSONObject r5 = r6.put(r7, r5)     // Catch: java.lang.Exception -> L7e
                java.lang.String r6 = "ext1"
                org.json.JSONObject r5 = r5.put(r6, r0)     // Catch: java.lang.Exception -> L7e
                java.lang.String r6 = "errorCode"
                org.json.JSONObject r3 = r5.put(r6, r3)     // Catch: java.lang.Exception -> L7e
                java.lang.String r5 = "reason"
                org.json.JSONObject r3 = r3.put(r5, r4)     // Catch: java.lang.Exception -> L7e
                if (r2 == 0) goto L80
                com.ironsource.O5 r2 = com.ironsource.EnumC3544O5.f29224S4     // Catch: java.lang.Exception -> L7e
                goto L82
            L7e:
                r2 = move-exception
                goto L93
            L80:
                com.ironsource.O5 r2 = com.ironsource.EnumC3544O5.f29184N4     // Catch: java.lang.Exception -> L7e
            L82:
                com.ironsource.N5 r4 = new com.ironsource.N5     // Catch: java.lang.Exception -> L7e
                r4.<init>(r2, r3)     // Catch: java.lang.Exception -> L7e
                com.ironsource.Y7 r2 = com.ironsource.C4957dc.m21521o0()     // Catch: java.lang.Exception -> L7e
                com.ironsource.O1 r2 = r2.mo20263q()     // Catch: java.lang.Exception -> L7e
                r2.mo17760a(r4)     // Catch: java.lang.Exception -> L7e
                return
            L93:
                com.ironsource.C4 r3 = com.ironsource.C3327C4.m17884d()
                r3.m17887a(r2)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Send auction url failed with params - "
                r3.<init>(r4)
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = r2.getMessage()
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                r1.error(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C5142d.b.run():void");
        }
    }

    /* renamed from: com.ironsource.mediationsdk.d$c */
    public enum c {
        NOT_SECURE,
        SECURE
    }

    /* renamed from: b */
    public static C5142d m22568b() {
        return f36184F;
    }

    /* renamed from: a */
    public a m22569a(JSONObject jSONObject) throws JSONException {
        String optString = jSONObject.optString("auctionId");
        if (TextUtils.isEmpty(optString)) {
            throw new JSONException("Invalid auction response - auction id is missing");
        }
        a aVar = new a(optString);
        if (jSONObject.has("settings")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("settings");
            aVar.f36213c = new C3415H2(jSONObject2);
            r3 = jSONObject2.has(f36186d) ? jSONObject2.optJSONObject(f36186d) : null;
            if (jSONObject2.has("genericParams")) {
                aVar.f36214d = jSONObject2.optJSONObject("genericParams");
            }
            if (jSONObject2.has("configurations")) {
                aVar.f36215e = jSONObject2.optJSONObject("configurations");
            }
            if (jSONObject2.has(f36193k)) {
                aVar.f36218h = new InterfaceC5190n2.a(jSONObject2.optJSONObject(f36193k));
            }
        }
        aVar.f36212b = new ArrayList();
        if (jSONObject.has(f36190h)) {
            JSONArray jSONArray = jSONObject.getJSONArray(f36190h);
            for (int i = 0; i < jSONArray.length(); i++) {
                C3415H2 c3415h2 = new C3415H2(jSONArray.getJSONObject(i), i, r3);
                if (!c3415h2.m18519n()) {
                    aVar.f36216f = 1002;
                    aVar.f36217g = "waterfall " + i;
                    IronLog.INTERNAL.verbose("AuctionResponseItem " + i + " not valid - parsing error");
                    throw new JSONException("invalid response");
                }
                aVar.f36212b.add(c3415h2);
            }
        }
        return aVar;
    }

    /* renamed from: c */
    public String m22577c(String str) {
        String str2 = "";
        try {
            if (!TextUtils.isEmpty(str) && C3315Ba.m17843a(str)) {
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
                if (jsonObjectInit.has("params")) {
                    JSONObject jSONObject = jsonObjectInit.getJSONObject("params");
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose("parameters = " + jSONObject);
                    if (jSONObject.has("dynamicDemandSource")) {
                        str2 = jSONObject.getString("dynamicDemandSource");
                        ironLog.verbose("demand source = " + str2);
                        return str2;
                    }
                }
            }
            return "";
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("exception " + e.getMessage());
            return str2;
        }
    }

    /* renamed from: b */
    public Map<String, String> m22576b(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
            if (jsonObjectInit.has("params")) {
                JSONObject jSONObject = jsonObjectInit.getJSONObject("params");
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof String) {
                        hashMap.put(next, (String) obj);
                    }
                }
            }
            return hashMap;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("exception " + e.getMessage());
            return hashMap;
        }
    }

    /* renamed from: a */
    private c m22566a() {
        c cVar = c.SECURE;
        return Build.VERSION.SDK_INT >= 28 ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() ? c.NOT_SECURE : cVar : (ContextProvider.getInstance().getApplicationContext().getApplicationInfo().flags & C1848C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? c.NOT_SECURE : cVar;
    }

    /* renamed from: a */
    public JSONObject m22573a(C5164h c5164h) throws JSONException {
        ISBannerSize iSBannerSize;
        int i;
        IronSource.EnumC5137a m22751d = c5164h.m22751d();
        boolean m22773w = c5164h.m22773w();
        Map<String, Object> m22761i = c5164h.m22761i();
        List<String> m22765n = c5164h.m22765n();
        C5285s2 m22757f = c5164h.m22757f();
        int m22768r = c5164h.m22768r();
        ISBannerSize m22759g = c5164h.m22759g();
        C5366ua m22767q = c5164h.m22767q();
        boolean m22769s = c5164h.m22769s();
        boolean m22770t = c5164h.m22770t();
        ArrayList<C3289A2> m22764m = c5164h.m22764m();
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        JSONObject jsonObjectInit2 = IronSourceNetworkBridge.jsonObjectInit();
        String m22766p = c5164h.m22766p();
        if (m22766p != null) {
            JSONObject jsonObjectInit3 = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit3.put(C4933c7.f34748y0, 1);
            jsonObjectInit3.put(C4933c7.f34647P0, m22757f != null ? m22757f.mo20224a(m22766p) : "");
            iSBannerSize = m22759g;
            jsonObjectInit3.put(C4933c7.f34650Q0, true);
            jsonObjectInit2.put(m22766p, jsonObjectInit3);
        } else {
            iSBannerSize = m22759g;
        }
        Iterator<String> it = m22761i.keySet().iterator();
        while (true) {
            Iterator<String> it2 = it;
            if (!it.hasNext()) {
                break;
            }
            String next = it2.next();
            C5366ua c5366ua = m22767q;
            JSONObject jsonObjectInit4 = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit4.put(C4933c7.f34748y0, 2);
            Map<String, Object> map = m22761i;
            jsonObjectInit4.put(C4933c7.f34721p0, new JSONObject((Map) m22761i.get(next)));
            jsonObjectInit4.put(C4933c7.f34647P0, m22757f != null ? m22757f.mo20224a(next) : "");
            jsonObjectInit4.put("ts", m22770t ? 1 : 0);
            jsonObjectInit2.put(next, jsonObjectInit4);
            it = it2;
            m22767q = c5366ua;
            m22761i = map;
        }
        C5366ua c5366ua2 = m22767q;
        for (String str : m22765n) {
            JSONObject jsonObjectInit5 = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit5.put(C4933c7.f34748y0, 1);
            jsonObjectInit5.put(C4933c7.f34647P0, m22757f != null ? m22757f.mo20224a(str) : "");
            jsonObjectInit2.put(str, jsonObjectInit5);
        }
        Iterator<C3289A2> it3 = m22764m.iterator();
        while (it3.hasNext()) {
            C3289A2 next2 = it3.next();
            JSONObject jsonObjectInit6 = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit6.put(C4933c7.f34748y0, next2.m17578e() ? 2 : 1);
            Map<String, Object> m17579f = next2.m17579f();
            if (!m17579f.isEmpty()) {
                jsonObjectInit6.put(C4933c7.f34721p0, new JSONObject(m17579f));
            }
            jsonObjectInit6.put(C4933c7.f34647P0, m22757f != null ? m22757f.mo20224a(next2.m17580g()) : "");
            jsonObjectInit6.put("ts", m22770t ? 1 : 0);
            if (!next2.m17581h().isEmpty()) {
                jsonObjectInit6.put(f36204v, next2.m17581h());
            }
            jsonObjectInit2.put(next2.m17580g(), jsonObjectInit6);
        }
        jsonObjectInit.put(C4933c7.f34745x0, jsonObjectInit2);
        if (c5164h.m22775y()) {
            i = 1;
            jsonObjectInit.put(C4933c7.f34636L1, 1);
        } else {
            i = 1;
        }
        if (c5164h.m22772v()) {
            jsonObjectInit.put(C4933c7.f34633K1, i);
        }
        new C5198na().m23135b(ContextProvider.getInstance().getApplicationContext());
        JSONObject m24544a = new C5396w2(C4927c1.m21266a(m22751d)).m24544a();
        m22575a(m24544a, false);
        m24544a.put("sd", m22768r);
        C5264r0 m22748c = c5164h.m22748c();
        if (m22748c != null) {
            m24544a.put(C4933c7.f34602A0, IronSourceNetworkBridge.jsonObjectInit().put("sd", m22748c.m23525y()));
        }
        m24544a.put(C4933c7.f34644O0, m22566a().ordinal());
        if (c5366ua2 != null) {
            m24544a.put(C4933c7.f34746x1, c5366ua2.m24392i());
        }
        jsonObjectInit.put(C4933c7.f34736u0, m24544a);
        if (iSBannerSize != null) {
            JSONObject jsonObjectInit7 = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit7.put(C4933c7.f34727r0, iSBannerSize.getDescription());
            jsonObjectInit7.put(C4933c7.f34733t0, iSBannerSize.getWidth());
            jsonObjectInit7.put(C4933c7.f34730s0, iSBannerSize.getHeight());
            jsonObjectInit.put(C4933c7.f34724q0, jsonObjectInit7);
        }
        jsonObjectInit.put(C4933c7.f34709l0, m22751d.toString());
        if (c5164h.m22745b() != null) {
            jsonObjectInit.put("adf", c5164h.m22745b());
        }
        if (c5164h.m22754e() != null) {
            jsonObjectInit.put("mediationAdUnitId", c5164h.m22754e());
        }
        if (c5164h.m22774x() != null) {
            jsonObjectInit.put(C4933c7.f34718o0, c5164h.m22774x());
        }
        jsonObjectInit.put(C4933c7.f34739v0, !m22773w ? 1 : 0);
        if (c5164h.m22760h() != null) {
            jsonObjectInit.put(C4933c7.f34624H1, IronSourceNetworkBridge.jsonObjectInit().put(C4933c7.f34627I1, c5164h.m22760h()));
        } else {
            Object remove = m24544a.remove(C4933c7.f34624H1);
            if (remove != null) {
                jsonObjectInit.put(C4933c7.f34624H1, remove);
            }
        }
        if (m22769s) {
            jsonObjectInit.put(C4933c7.f34618F1, 1);
        }
        String m22762k = c5164h.m22762k();
        if (m22762k != null) {
            jsonObjectInit.put(f36181C, IronSourceNetworkBridge.jsonObjectInit().put(f36183E, m22762k));
        }
        return jsonObjectInit;
    }

    /* renamed from: a */
    public String m22572a(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(f36196n, str4).replace(f36194l, str6).replace(f36195m, str5).replace(f36198p, str2).replace(f36199q, Integer.toString(i)).replace(f36197o, str3).replace(f36200r, str7);
    }

    /* renamed from: a */
    public String m22571a(String str, int i, C3415H2 c3415h2, String str2, String str3, String str4) {
        String m18514i = c3415h2.m18514i();
        return m22572a(str, c3415h2.m18508c(), i, m22568b().m22577c(c3415h2.m18516k()), m18514i, m22568b().m22567a(m18514i, str2), str3, str4);
    }

    /* renamed from: a */
    public void m22574a(String str, String str2, String str3) {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b(str, str2, str3));
    }

    /* renamed from: a */
    public String m22570a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
                if (jsonObjectInit.has("adMarkup")) {
                    return jsonObjectInit.getString("adMarkup");
                }
            }
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("exception " + e.getMessage());
        }
        return str;
    }

    /* renamed from: a */
    private String m22567a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        double parseDouble = Double.parseDouble(str);
        return Double.parseDouble(str2) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? "" : String.valueOf(Math.round((parseDouble / r7) * 1000.0d) / 1000.0d);
    }

    /* renamed from: a */
    public void m22575a(JSONObject jSONObject, boolean z) {
        if (jSONObject == null || jSONObject.length() <= 0 || TextUtils.isEmpty(jSONObject.optString(C4933c7.f34752z1)) || !this.f36209a.compareAndSet(false, true)) {
            return;
        }
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29143I3, IronSourceUtils.m23031a(z, true, -1)));
    }
}
