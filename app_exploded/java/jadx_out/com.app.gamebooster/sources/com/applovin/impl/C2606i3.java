package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.i3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2606i3 implements Comparable, AppLovinCommunicatorSubscriber {

    /* renamed from: A */
    private final List f24412A;

    /* renamed from: B */
    private final List f24413B;

    /* renamed from: C */
    private final List f24414C;

    /* renamed from: D */
    private final List f24415D;

    /* renamed from: E */
    private final Map f24416E;

    /* renamed from: F */
    private final boolean f24417F;

    /* renamed from: G */
    private final C2590g7 f24418G;

    /* renamed from: H */
    private final boolean f24419H;

    /* renamed from: I */
    private final String f24420I;

    /* renamed from: J */
    private final Map f24421J;

    /* renamed from: a */
    private final C2782l f24422a;

    /* renamed from: b */
    private final a f24423b;

    /* renamed from: c */
    private int f24424c;

    /* renamed from: d */
    private final boolean f24425d;

    /* renamed from: e */
    private final boolean f24426e;

    /* renamed from: f */
    private final boolean f24427f;

    /* renamed from: g */
    private final boolean f24428g;

    /* renamed from: h */
    private boolean f24429h;

    /* renamed from: i */
    private final boolean f24430i;

    /* renamed from: j */
    private final boolean f24431j;

    /* renamed from: k */
    private final boolean f24432k;

    /* renamed from: l */
    private final boolean f24433l;

    /* renamed from: m */
    private final boolean f24434m;

    /* renamed from: n */
    private final boolean f24435n;

    /* renamed from: o */
    private final boolean f24436o;

    /* renamed from: p */
    private final String f24437p;

    /* renamed from: q */
    private final String f24438q;

    /* renamed from: r */
    private String f24439r;

    /* renamed from: s */
    private String f24440s;

    /* renamed from: t */
    private final String f24441t;

    /* renamed from: u */
    private final String f24442u;

    /* renamed from: v */
    private final String f24443v;

    /* renamed from: w */
    private final String f24444w;

    /* renamed from: x */
    private final int f24445x;

    /* renamed from: y */
    private final List f24446y;

    /* renamed from: z */
    private final List f24447z;

    /* renamed from: com.applovin.impl.i3$a */
    public enum a {
        MISSING("MISSING"),
        INCOMPLETE_INTEGRATION("INCOMPLETE INTEGRATION"),
        INVALID_INTEGRATION("INVALID INTEGRATION"),
        COMPLETE("COMPLETE");


        /* renamed from: a */
        private final String f24453a;

        a(String str) {
            this.f24453a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public String m12612b() {
            return this.f24453a;
        }
    }

    /* renamed from: com.applovin.impl.i3$b */
    public enum b {
        NOT_SUPPORTED("Not Supported", -65536, "This network does not support test mode."),
        INVALID_INTEGRATION("Invalid Integration", -65536, "Please address all the integration issue(s) marked in red above."),
        NOT_INITIALIZED("Not Initialized", -65536, "Please configure this network in your MAX dashboard."),
        DISABLED("Enable", -16776961, "Please re-launch the app to enable test ads."),
        READY("", -16776961, "");


        /* renamed from: a */
        private final String f24460a;

        /* renamed from: b */
        private final int f24461b;

        /* renamed from: c */
        private final String f24462c;

        b(String str, int i, String str2) {
            this.f24460a = str;
            this.f24461b = i;
            this.f24462c = str2;
        }

        /* renamed from: b */
        public String m12614b() {
            return this.f24462c;
        }

        /* renamed from: c */
        public String m12615c() {
            return this.f24460a;
        }

        /* renamed from: d */
        public int m12616d() {
            return this.f24461b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0252 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0274  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2606i3(org.json.JSONObject r20, com.applovin.impl.sdk.C2782l r21) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2606i3.<init>(org.json.JSONObject, com.applovin.impl.sdk.l):void");
    }

    /* renamed from: a */
    private a m12569a() {
        a aVar = this.f24425d ? this.f24426e ? a.COMPLETE : this.f24428g ? a.MISSING : a.INCOMPLETE_INTEGRATION : this.f24426e ? a.INCOMPLETE_INTEGRATION : a.MISSING;
        if (aVar == a.MISSING) {
            return aVar;
        }
        Iterator it = this.f24447z.iterator();
        while (it.hasNext()) {
            if (!((C2824u4) it.next()).m15285c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        Iterator it2 = this.f24412A.iterator();
        while (it2.hasNext()) {
            if (!((C2634l1) it2.next()).m12880c()) {
                return a.INVALID_INTEGRATION;
            }
        }
        return (!this.f24436o || C2782l.m14561H0()) ? m12578E() ? a.INCOMPLETE_INTEGRATION : aVar : a.INVALID_INTEGRATION;
    }

    /* renamed from: A */
    public boolean m12574A() {
        return this.f24427f;
    }

    /* renamed from: B */
    public boolean m12575B() {
        return this.f24429h;
    }

    /* renamed from: C */
    public boolean m12576C() {
        return this.f24419H;
    }

    /* renamed from: D */
    public boolean m12577D() {
        return this.f24436o;
    }

    /* renamed from: E */
    public boolean m12578E() {
        if (!this.f24435n || !StringUtils.isValidString(this.f24440s)) {
            return false;
        }
        return !AbstractC2817t7.m15219d(this.f24440s).equals(AbstractC2817t7.m15155a(this.f24441t, this.f24440s.split("\\.").length));
    }

    /* renamed from: F */
    public boolean m12579F() {
        return this.f24425d;
    }

    /* renamed from: G */
    public boolean m12580G() {
        return this.f24423b == a.MISSING && this.f24432k;
    }

    /* renamed from: H */
    public boolean m12581H() {
        return this.f24417F;
    }

    /* renamed from: I */
    public boolean m12582I() {
        return this.f24433l;
    }

    /* renamed from: J */
    public boolean m12583J() {
        return this.f24434m;
    }

    /* renamed from: b */
    public String m12585b() {
        return this.f24439r;
    }

    /* renamed from: c */
    public String m12586c() {
        return this.f24441t;
    }

    /* renamed from: d */
    public Map m12587d() {
        return this.f24421J;
    }

    /* renamed from: e */
    public String m12588e() {
        return this.f24420I;
    }

    /* renamed from: f */
    public List m12589f() {
        return this.f24412A;
    }

    /* renamed from: g */
    public String m12590g() {
        return this.f24438q;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediatedNetwork";
    }

    /* renamed from: h */
    public int m12591h() {
        return this.f24445x;
    }

    /* renamed from: i */
    public int m12592i() {
        return this.f24424c;
    }

    /* renamed from: j */
    public final String m12593j() {
        StringBuilder sb = new StringBuilder("\n---------- ");
        sb.append(this.f24437p);
        sb.append(" ----------\nStatus  - ");
        sb.append(this.f24423b.m12612b());
        sb.append("\nSDK     - ");
        String str = "UNAVAILABLE";
        sb.append((!this.f24425d || TextUtils.isEmpty(this.f24440s)) ? "UNAVAILABLE" : this.f24440s);
        sb.append("\nAdapter - ");
        if (this.f24426e && !TextUtils.isEmpty(this.f24441t)) {
            str = this.f24441t;
        }
        sb.append(str);
        for (C2824u4 c2824u4 : m12597n()) {
            if (!c2824u4.m15285c()) {
                sb.append("\n* MISSING ");
                sb.append(c2824u4.m15284b());
                sb.append(": ");
                sb.append(c2824u4.m15283a());
            }
        }
        for (C2634l1 c2634l1 : m12589f()) {
            if (!c2634l1.m12880c()) {
                sb.append("\n* MISSING ");
                sb.append(c2634l1.m12879b());
                sb.append(": ");
                sb.append(c2634l1.m12878a());
            }
        }
        return sb.toString();
    }

    /* renamed from: k */
    public String m12594k() {
        return this.f24442u;
    }

    /* renamed from: l */
    public List m12595l() {
        return this.f24414C;
    }

    /* renamed from: m */
    public String m12596m() {
        return this.f24437p;
    }

    /* renamed from: n */
    public List m12597n() {
        return this.f24447z;
    }

    /* renamed from: o */
    public final C2782l m12598o() {
        return this.f24422a;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        String string = appLovinCommunicatorMessage.getMessageData().getString("adapter_class", "");
        if (this.f24439r.equals(string)) {
            this.f24424c = appLovinCommunicatorMessage.getMessageData().getInt("init_status", 0);
            MaxAdapter m11533a = AbstractC2501a4.m11533a(string, this.f24422a);
            if (m11533a != null) {
                String m11536a = AbstractC2501a4.m11536a(m11533a);
                if (this.f24440s.equals(m11536a)) {
                    return;
                }
                this.f24440s = m11536a;
                this.f24422a.m14709u().m14550a(this.f24440s, string);
            }
        }
    }

    /* renamed from: p */
    public String m12599p() {
        return this.f24440s;
    }

    /* renamed from: q */
    public a m12600q() {
        return this.f24423b;
    }

    /* renamed from: r */
    public List m12601r() {
        return this.f24446y;
    }

    /* renamed from: s */
    public List m12602s() {
        return this.f24413B;
    }

    /* renamed from: t */
    public C2590g7 m12603t() {
        return this.f24418G;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MediatedNetwork{name=");
        sb.append(this.f24437p);
        sb.append(", displayName=");
        sb.append(this.f24438q);
        sb.append(", sdkAvailable=");
        sb.append(this.f24425d);
        sb.append(", sdkVersion=");
        sb.append(this.f24440s);
        sb.append(", adapterAvailable=");
        sb.append(this.f24426e);
        sb.append(", adapterVersion=");
        return AbstractC0804Lz.m4595l(this.f24441t, "}", sb);
    }

    /* renamed from: u */
    public List m12604u() {
        return this.f24415D;
    }

    /* renamed from: v */
    public String m12605v() {
        return this.f24443v;
    }

    /* renamed from: w */
    public String m12606w() {
        return this.f24444w;
    }

    /* renamed from: x */
    public Map m12607x() {
        return this.f24416E;
    }

    /* renamed from: y */
    public b m12608y() {
        if (!this.f24430i) {
            return b.NOT_SUPPORTED;
        }
        a aVar = this.f24423b;
        return (aVar == a.COMPLETE || (aVar == a.INCOMPLETE_INTEGRATION && m12579F() && m12609z())) ? !this.f24422a.m14710u0().m12941c() ? b.DISABLED : (this.f24431j && (this.f24424c == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() || this.f24424c == MaxAdapter.InitializationStatus.INITIALIZING.getCode())) ? b.NOT_INITIALIZED : b.READY : b.INVALID_INTEGRATION;
    }

    /* renamed from: z */
    public boolean m12609z() {
        return this.f24426e;
    }

    /* renamed from: a */
    private List m12570a(MaxAdapter maxAdapter, boolean z) {
        ArrayList arrayList = new ArrayList(5);
        if (maxAdapter instanceof MaxInterstitialAdapter) {
            arrayList.add(MaxAdFormat.INTERSTITIAL);
        }
        if (maxAdapter instanceof MaxAppOpenAdapter) {
            arrayList.add(MaxAdFormat.APP_OPEN);
        }
        if (maxAdapter instanceof MaxRewardedAdapter) {
            arrayList.add(MaxAdFormat.REWARDED);
        }
        if (maxAdapter instanceof MaxAdViewAdapter) {
            arrayList.add(MaxAdFormat.BANNER);
            arrayList.add(MaxAdFormat.LEADER);
            if (z) {
                arrayList.add(MaxAdFormat.MREC);
            }
        }
        if (maxAdapter instanceof MaxNativeAdAdapter) {
            arrayList.add(MaxAdFormat.NATIVE);
        }
        return arrayList;
    }

    /* renamed from: a */
    private List m12572a(JSONObject jSONObject, C2782l c2782l) {
        ArrayList arrayList = new ArrayList();
        if (this.f24439r.equals("com.applovin.mediation.adapters.AppLovinMediationAdapter")) {
            C2824u4 c2824u4 = new C2824u4("com.google.android.gms.permission.AD_ID", "Please add\n<uses-permission android:name=\"com.google.android.gms.permission.AD_ID\" />\nto your AndroidManifest.xml", C2782l.m14609p());
            if (c2824u4.m15285c()) {
                arrayList.add(c2824u4);
            }
        }
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "permissions", new JSONObject());
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                arrayList.add(new C2824u4(next, jSONObject2.getString(next), C2782l.m14609p()));
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private List m12571a(JSONObject jSONObject) {
        return JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "supported_regions", null), null);
    }

    /* renamed from: a */
    private List m12573a(JSONObject jSONObject, String str, C2782l c2782l) {
        JSONArray m34595m = AbstractC13186t92.m34595m("dependencies", jSONObject);
        JSONArray m34595m2 = AbstractC13186t92.m34595m("dependencies_v2", jSONObject);
        ArrayList arrayList = new ArrayList(m34595m2.length() + m34595m.length());
        for (int i = 0; i < m34595m.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(m34595m, i, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new C2634l1(jSONObject2, c2782l));
            }
        }
        for (int i2 = 0; i2 < m34595m2.length(); i2++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(m34595m2, i2, (JSONObject) null);
            if (jSONObject3 != null && C2634l1.m12877a(str, JsonUtils.getString(jSONObject3, "min_adapter_version", null), JsonUtils.getString(jSONObject3, "max_adapter_version", null))) {
                arrayList.add(new C2634l1(jSONObject3, c2782l));
            }
        }
        return arrayList;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2606i3 c2606i3) {
        return this.f24438q.compareToIgnoreCase(c2606i3.f24438q);
    }
}
