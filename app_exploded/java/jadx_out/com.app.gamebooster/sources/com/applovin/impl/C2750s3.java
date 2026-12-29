package com.applovin.impl;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.C2533b0;
import com.applovin.impl.C2590g7;
import com.applovin.impl.C2606i3;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;
import com.ironsource.C5266r2;
import io.sentry.android.core.RunnableC7022t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

/* renamed from: com.applovin.impl.s3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2750s3 extends AbstractViewOnClickListenerC2841w2 implements AppLovinCommunicatorSubscriber, C2533b0.a {

    /* renamed from: A */
    private List f25418A;

    /* renamed from: B */
    private List f25419B;

    /* renamed from: C */
    private List f25420C;

    /* renamed from: D */
    private List f25421D;

    /* renamed from: e */
    private C2782l f25422e;

    /* renamed from: f */
    private List f25423f;

    /* renamed from: g */
    private List f25424g;

    /* renamed from: h */
    private List f25425h;

    /* renamed from: i */
    private List f25426i;

    /* renamed from: j */
    private String f25427j;

    /* renamed from: k */
    private String f25428k;

    /* renamed from: l */
    private String f25429l;

    /* renamed from: m */
    private boolean f25430m;

    /* renamed from: n */
    private final StringBuilder f25431n;

    /* renamed from: o */
    private final AtomicBoolean f25432o;

    /* renamed from: p */
    private boolean f25433p;

    /* renamed from: q */
    private List f25434q;

    /* renamed from: r */
    private List f25435r;

    /* renamed from: s */
    private List f25436s;

    /* renamed from: t */
    private List f25437t;

    /* renamed from: u */
    private List f25438u;

    /* renamed from: v */
    private List f25439v;

    /* renamed from: w */
    private List f25440w;

    /* renamed from: x */
    private List f25441x;

    /* renamed from: y */
    private List f25442y;

    /* renamed from: z */
    private List f25443z;

    /* renamed from: com.applovin.impl.s3$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f25444a;

        static {
            int[] iArr = new int[C2533b0.b.values().length];
            f25444a = iArr;
            try {
                iArr[C2533b0.b.APP_DETAILS_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25444a[C2533b0.b.INVALID_DEVELOPER_URI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25444a[C2533b0.b.APPADSTXT_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25444a[C2533b0.b.MISSING_APPLOVIN_ENTRIES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25444a[C2533b0.b.MISSING_NON_APPLOVIN_ENTRIES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.applovin.impl.s3$b */
    public enum b {
        AD_UNITS,
        SELECT_LIVE_NETWORKS,
        SELECT_TEST_MODE_NETWORKS,
        INITIALIZATION_AD_UNITS,
        COUNT
    }

    /* renamed from: com.applovin.impl.s3$c */
    public enum c {
        SUCCESS,
        WARNING,
        ERROR
    }

    /* renamed from: com.applovin.impl.s3$d */
    public enum d {
        CMP,
        NETWORK_CONSENT_STATUSES,
        DO_NOT_SELL,
        COUNT
    }

    /* renamed from: com.applovin.impl.s3$e */
    public enum e {
        APP_INFO,
        MAX,
        PRIVACY,
        ADS,
        EVENTS,
        INCOMPLETE_NETWORKS,
        COMPLETED_NETWORKS,
        MISSING_NETWORKS,
        COUNT
    }

    public C2750s3(Context context) {
        super(context);
        this.f25431n = new StringBuilder("");
        this.f25432o = new AtomicBoolean();
        this.f25434q = new ArrayList();
        this.f25435r = new ArrayList();
        this.f25436s = new ArrayList();
        this.f25437t = new ArrayList();
        this.f25438u = new ArrayList();
        this.f25439v = new ArrayList();
        this.f25440w = new ArrayList();
        this.f25441x = new ArrayList();
        this.f25442y = new ArrayList();
        this.f25443z = new ArrayList();
        this.f25418A = new ArrayList();
        this.f25419B = new ArrayList();
        this.f25420C = new ArrayList();
        this.f25421D = new ArrayList();
    }

    /* renamed from: A */
    private void m14062A() {
        StringBuilder sb = new StringBuilder("\n========== MEDIATION DEBUGGER ==========");
        sb.append("\n========== APP INFO ==========");
        sb.append("\nDev Build - " + AbstractC2817t7.m15214c(this.f25422e));
        sb.append("\nTest Mode - ".concat(this.f25422e.m14710u0().m12941c() ? "enabled" : C5266r2.f37147e));
        sb.append("\nTarget SDK - " + this.f25422e.m14612B().m14794H().get("target_sdk"));
        sb.append("\n========== MAX ==========");
        String str = AppLovinSdk.VERSION;
        String str2 = (String) this.f25422e.m14652a(C2548c5.f23578T3);
        String m12675b = C2612j.m12675b();
        sb.append("\nSDK Version - " + str);
        StringBuilder sb2 = new StringBuilder("\nPlugin Version - ");
        if (!StringUtils.isValidString(str2)) {
            str2 = "None";
        }
        sb2.append(str2);
        sb.append(sb2.toString());
        StringBuilder sb3 = new StringBuilder("\nAd Review Version - ");
        if (!StringUtils.isValidString(m12675b)) {
            m12675b = "Disabled";
        }
        sb3.append(m12675b);
        sb.append(sb3.toString());
        if (this.f25422e.m14627J0()) {
            String m15153a = AbstractC2817t7.m15153a(this.f25422e.m14700p0());
            StringBuilder sb4 = new StringBuilder("\nUnity Version - ");
            sb4.append(StringUtils.isValidString(m15153a) ? m15153a : "None");
            sb.append(sb4.toString());
        }
        sb.append("\n========== PRIVACY ==========");
        sb.append(AbstractC2727q0.m13765a(this.f26248a));
        sb.append(this.f25422e.m14717y().m15411e());
        sb.append("\n========== CMP (CONSENT MANAGEMENT PLATFORM) ==========");
        sb.append(this.f25422e.m14708t0().m12300i());
        sb.append("\n========== NETWORK CONSENT STATUSES ==========");
        Iterator it = m14091d().iterator();
        while (it.hasNext()) {
            sb.append(((C2590g7) it.next()).m12434e());
        }
        sb.append("\n========== NETWORKS ==========");
        Iterator it2 = this.f25435r.iterator();
        while (it2.hasNext()) {
            m14071a(sb, ((C2606i3) it2.next()).m12593j());
        }
        Iterator it3 = this.f25434q.iterator();
        while (it3.hasNext()) {
            m14071a(sb, ((C2606i3) it3.next()).m12593j());
        }
        sb.append("\n========== AD UNITS ==========");
        Iterator it4 = this.f25424g.iterator();
        while (it4.hasNext()) {
            m14071a(sb, ((C2689n) it4.next()).m13498e());
        }
        sb.append("\n========== END ==========");
        C2803p.m15045g("MediationDebuggerListAdapter", sb.toString());
        this.f25431n.append(sb.toString());
    }

    /* renamed from: g */
    private List m14078g() {
        boolean m12941c = this.f25422e.m14710u0().m12941c();
        List m12940b = this.f25422e.m14710u0().m12940b();
        return m12941c ? m14069a((String) null, m14068a(m12940b, false)) : m14069a(m14068a(m12940b, true), (String) null);
    }

    /* renamed from: j */
    private List m14079j() {
        ArrayList arrayList = new ArrayList(7);
        PackageInfo m15144a = AbstractC2817t7.m15144a(this.f26248a, 0);
        String str = m15144a != null ? m15144a.versionName : null;
        arrayList.add(C2832v2.m15430a().m15454d("Package Name").m15452c(this.f26248a.getPackageName()).m15446a());
        C2832v2.b m15454d = C2832v2.m15430a().m15454d("App Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(m15454d.m15452c(str).m15446a());
        arrayList.add(C2832v2.m15430a().m15454d("OS").m15452c(AbstractC2817t7.m15218d()).m15446a());
        arrayList.add(C2832v2.m15430a().m15454d("Account").m15452c(StringUtils.isValidString(this.f25429l) ? this.f25429l : "None").m15446a());
        arrayList.add(C2832v2.m15430a().m15454d("Mediation Provider").m15452c(StringUtils.isValidString(this.f25422e.m14647X()) ? this.f25422e.m14647X() : "None").m15446a());
        arrayList.add(C2832v2.m15430a().m15454d("OM SDK Version").m15452c(this.f25422e.m14684g0().m13604c()).m15446a());
        arrayList.add(m14066a(C2782l.m14561H0()));
        return arrayList;
    }

    /* renamed from: l */
    private C2832v2 m14080l() {
        String m12296d = this.f25422e.m14708t0().m12296d();
        boolean isValidString = StringUtils.isValidString(m12296d);
        boolean isValidString2 = StringUtils.isValidString(this.f25422e.m14708t0().m12301j());
        C2832v2.b m15454d = C2832v2.m15431a(C2832v2.c.DETAIL).m15454d("CMP (Consent Management Platform)");
        if (!isValidString) {
            m12296d = isValidString2 ? "Unknown" : "None";
        }
        C2832v2.b m15452c = m15454d.m15452c(m12296d);
        if (this.f25430m) {
            m15452c.m15445a(true);
            if (isValidString2) {
                m15452c.m15442a(this.f26248a);
            } else {
                m15452c.m15449b("TC Data Not Found");
                m15452c.m15444a("By January 16, 2024, if you use Google AdMob or Google Ad Manager, you must also use a Google-certified CMP. Test your app in EEA and UK regions to ensure that this warning doesn't appear in those regions.\n\nFor more details, see:\nhttps://support.google.com/admob/answer/13554116");
                boolean z = this.f25422e.m14713w().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
                m15452c.m15441a(z ? C2912R.drawable.applovin_ic_x_mark : C2912R.drawable.applovin_ic_warning);
                m15452c.m15447b(this.f26248a.getColor(z ? C2912R.color.applovin_sdk_xmarkColor : C2912R.color.applovin_sdk_warningColor));
            }
        }
        return m15452c.m15446a();
    }

    /* renamed from: m */
    private C2832v2 m14081m() {
        return C2832v2.m15430a().m15454d("MAX Terms and Privacy Policy Flow").m15442a(this.f26248a).m15445a(true).m15446a();
    }

    /* renamed from: n */
    private List m14082n() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(C2832v2.m15430a().m15454d("View Axon Events").m15442a(this.f26248a).m15445a(true).m15446a());
        return arrayList;
    }

    /* renamed from: o */
    private C2832v2 m14083o() {
        boolean hasSupportedCmp = this.f25422e.m14707t().hasSupportedCmp();
        return C2832v2.m15430a().m15454d("Google UMP SDK").m15441a(hasSupportedCmp ? C2912R.drawable.applovin_ic_check_mark_bordered : C2912R.drawable.applovin_ic_x_mark).m15447b(this.f26248a.getColor(hasSupportedCmp ? C2912R.color.applovin_sdk_checkmarkColor : C2912R.color.applovin_sdk_xmarkColor)).m15449b("Google UMP SDK").m15444a("In order to use MAX Terms and Privacy Policy Flow, you must add the Google User Messaging Platform SDK as a dependency.\n\nFor more details, see:\nhttps://support.axon.ai/en/max/android/overview/terms-and-privacy-policy-flow").m15445a(!hasSupportedCmp).m15446a();
    }

    /* renamed from: r */
    private List m14084r() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(C2832v2.m15430a().m15454d("SDK Version").m15452c(AppLovinSdk.VERSION).m15446a());
        String str = (String) this.f25422e.m14652a(C2548c5.f23578T3);
        C2832v2.b m15454d = C2832v2.m15430a().m15454d("Plugin Version");
        if (!StringUtils.isValidString(str)) {
            str = "None";
        }
        arrayList.add(m15454d.m15452c(str).m15446a());
        arrayList.add(m14077e());
        if (this.f25422e.m14627J0()) {
            String m15153a = AbstractC2817t7.m15153a(this.f25422e.m14700p0());
            arrayList.add(m14073b("Unity Version", StringUtils.isValidString(m15153a) ? m15153a : "None"));
        }
        if (this.f25422e.m14717y().m15416j()) {
            arrayList.add(m14081m());
            arrayList.add(m14083o());
            return arrayList;
        }
        if (this.f25422e.m14717y().m15418l()) {
            arrayList.add(m14087v());
        }
        return arrayList;
    }

    /* renamed from: s */
    private C2832v2 m14085s() {
        return C2832v2.m15430a().m15454d("Network Consent Statuses").m15442a(this.f26248a).m15445a(true).m15446a();
    }

    /* renamed from: t */
    private List m14086t() {
        ArrayList arrayList = new ArrayList(d.COUNT.ordinal());
        arrayList.add(m14080l());
        if (StringUtils.isValidString(this.f25422e.m14708t0().m12301j())) {
            arrayList.add(m14085s());
        } else {
            arrayList.add(new C2843w4(AbstractC2727q0.m13769b(), false, this.f26248a));
        }
        arrayList.add(new C2843w4(AbstractC2727q0.m13764a(), true, this.f26248a));
        return arrayList;
    }

    /* renamed from: v */
    private C2832v2 m14087v() {
        return C2832v2.m15430a().m15454d("Terms Flow").m15441a(C2912R.drawable.applovin_ic_x_mark).m15447b(this.f26248a.getColor(C2912R.color.applovin_sdk_xmarkColor)).m15449b("Terms Flow has been replaced").m15444a(this.f25422e.m14717y().m15413g()).m15445a(true).m15446a();
    }

    /* renamed from: a */
    public boolean m14089a(C2832v2 c2832v2) {
        if (c2832v2.mo12746k() == null) {
            return false;
        }
        return "MAX Terms and Privacy Policy Flow".equals(c2832v2.mo12746k().toString());
    }

    /* renamed from: b */
    public void m14090b(boolean z) {
        this.f25433p = z;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: c */
    public List mo12002c(int i) {
        return i == e.APP_INFO.ordinal() ? this.f25440w : i == e.MAX.ordinal() ? this.f25441x : i == e.PRIVACY.ordinal() ? this.f25442y : i == e.ADS.ordinal() ? this.f25443z : i == e.EVENTS.ordinal() ? this.f25418A : i == e.INCOMPLETE_NETWORKS.ordinal() ? this.f25419B : i == e.COMPLETED_NETWORKS.ordinal() ? this.f25420C : this.f25421D;
    }

    /* renamed from: d */
    public List m14091d() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f25423f.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2606i3) it.next()).m12603t());
        }
        String m12302k = this.f25422e.m14708t0().m12302k();
        if (m12302k != null) {
            String m12294c = this.f25422e.m14708t0().m12294c();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C2590g7 c2590g7 = (C2590g7) it2.next();
                if (c2590g7.m12435f() == C2590g7.a.TCF_VENDOR && c2590g7.m12433d() != null) {
                    c2590g7.m12430a(Boolean.valueOf(AbstractC2610i7.m12659a(m12302k, c2590g7.m12433d().intValue() - 1)));
                } else if (c2590g7.m12435f() == C2590g7.a.ATP_NETWORK && c2590g7.m12433d() != null) {
                    c2590g7.m12430a(AbstractC2610i7.m12657a(c2590g7.m12433d().intValue(), m12294c));
                }
            }
        } else {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((C2590g7) it3.next()).m12430a(null);
            }
        }
        return arrayList;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: e */
    public C2832v2 mo12004e(int i) {
        return i == e.APP_INFO.ordinal() ? new C2502a5("APP INFO") : i == e.MAX.ordinal() ? new C2502a5("MAX") : i == e.PRIVACY.ordinal() ? new C2502a5("PRIVACY") : i == e.ADS.ordinal() ? new C2502a5("ADS") : i == e.EVENTS.ordinal() ? new C2502a5("EVENTS") : i == e.INCOMPLETE_NETWORKS.ordinal() ? new C2502a5("INCOMPLETE SDK INTEGRATIONS") : i == e.COMPLETED_NETWORKS.ordinal() ? new C2502a5("COMPLETED SDK INTEGRATIONS") : new C2502a5("MISSING SDK INTEGRATIONS");
    }

    /* renamed from: f */
    public List m14092f() {
        return this.f25424g;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "MediationDebuggerListAdapter";
    }

    /* renamed from: h */
    public String m14093h() {
        return this.f25428k;
    }

    /* renamed from: i */
    public String m14094i() {
        return this.f25427j;
    }

    /* renamed from: k */
    public List m14095k() {
        return this.f25437t;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("privacy_setting_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f25442y = m14086t();
            m15492c();
            return;
        }
        if ("network_sdk_version_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f25419B = m14070a(this.f25434q);
            this.f25420C = m14070a(this.f25435r);
            m15492c();
        } else if ("live_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f25443z = m14069a(m14068a((List) appLovinCommunicatorMessage.getMessageData().getStringArrayList("live_networks"), true), (String) null);
            m15492c();
        } else if ("test_mode_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.f25443z = m14069a((String) null, m14068a((List) appLovinCommunicatorMessage.getMessageData().getStringArrayList("test_mode_networks"), false));
            m15492c();
        }
    }

    /* renamed from: p */
    public List m14096p() {
        return this.f25425h;
    }

    /* renamed from: q */
    public String m14097q() {
        return this.f25431n.toString();
    }

    public String toString() {
        return "MediationDebuggerListAdapter{isInitialized=" + this.f25432o.get() + "}";
    }

    /* renamed from: u */
    public C2782l m14098u() {
        return this.f25422e;
    }

    /* renamed from: w */
    public List m14099w() {
        return this.f25439v;
    }

    /* renamed from: x */
    public List m14100x() {
        return this.f25438u;
    }

    /* renamed from: y */
    public boolean m14101y() {
        return this.f25433p;
    }

    /* renamed from: z */
    public boolean m14102z() {
        return this.f25432o.get();
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: b */
    public int mo12001b() {
        return e.COUNT.ordinal();
    }

    /* renamed from: b */
    private void m14074b(List list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2699o m13499f = ((C2689n) it.next()).m13499f();
            Iterator it2 = m13499f.m13536a().iterator();
            while (it2.hasNext()) {
                hashSet.add(((C2698n8) it2.next()).m13531b());
            }
            Iterator it3 = m13499f.m13540e().iterator();
            while (it3.hasNext()) {
                hashSet2.add(((C2698n8) it3.next()).m13531b());
            }
        }
        this.f25437t = new ArrayList(hashSet);
        this.f25438u = new ArrayList(hashSet2);
        Collections.sort(this.f25437t);
        Collections.sort(this.f25438u);
    }

    /* renamed from: a */
    public void m14088a(List list, List list2, List list3, List list4, String str, String str2, String str3, boolean z, C2782l c2782l) {
        this.f25422e = c2782l;
        this.f25423f = list;
        this.f25424g = list2;
        this.f25425h = list3;
        this.f25426i = list4;
        this.f25427j = str;
        this.f25428k = str2;
        this.f25429l = str3;
        this.f25430m = z;
        if (list != null && this.f25432o.compareAndSet(false, true)) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15050a("MediationDebuggerListAdapter", "Populating networks...");
            }
            m14075c(list);
            m14074b(list2);
            m14076d(this.f25435r);
            this.f25440w.addAll(m14079j());
            this.f25441x.addAll(m14084r());
            this.f25442y.addAll(m14086t());
            this.f25443z.addAll(m14078g());
            this.f25418A.addAll(m14082n());
            this.f25419B = m14070a(this.f25434q);
            this.f25420C = m14070a(this.f25435r);
            this.f25421D = m14070a(this.f25436s);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add("privacy_setting_updated");
            arrayList.add("network_sdk_version_updated");
            arrayList.add("live_networks_updated");
            arrayList.add("test_mode_networks_updated");
            AppLovinCommunicator.getInstance(this.f26248a).subscribe(this, arrayList);
            m14062A();
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC7022t(this, 24));
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2
    /* renamed from: d */
    public int mo12003d(int i) {
        if (i == e.APP_INFO.ordinal()) {
            return this.f25440w.size();
        }
        if (i == e.MAX.ordinal()) {
            return this.f25441x.size();
        }
        if (i == e.PRIVACY.ordinal()) {
            return this.f25442y.size();
        }
        if (i == e.ADS.ordinal()) {
            return this.f25443z.size();
        }
        if (i == e.EVENTS.ordinal()) {
            if (this.f25422e.m14621G().isAxonEventTracked()) {
                return this.f25418A.size();
            }
            return 0;
        }
        if (i == e.INCOMPLETE_NETWORKS.ordinal()) {
            return this.f25419B.size();
        }
        if (i == e.COMPLETED_NETWORKS.ordinal()) {
            return this.f25420C.size();
        }
        return this.f25421D.size();
    }

    /* renamed from: b */
    private C2832v2 m14073b(String str, String str2) {
        C2832v2.b m15454d = C2832v2.m15430a().m15454d(str);
        if (StringUtils.isValidString(str2)) {
            m15454d.m15452c(str2);
        } else {
            m15454d.m15441a(C2912R.drawable.applovin_ic_x_mark);
            m15454d.m15447b(this.f26248a.getColor(C2912R.color.applovin_sdk_xmarkColor));
        }
        return m15454d.m15446a();
    }

    /* renamed from: c */
    private void m14075c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2606i3 c2606i3 = (C2606i3) it.next();
            if (!c2606i3.m12580G()) {
                if (c2606i3.m12600q() != C2606i3.a.INCOMPLETE_INTEGRATION && c2606i3.m12600q() != C2606i3.a.INVALID_INTEGRATION) {
                    if (c2606i3.m12600q() == C2606i3.a.COMPLETE) {
                        this.f25435r.add(c2606i3);
                    } else if (c2606i3.m12600q() == C2606i3.a.MISSING) {
                        this.f25436s.add(c2606i3);
                    }
                } else {
                    this.f25434q.add(c2606i3);
                }
            }
        }
    }

    /* renamed from: e */
    private C2832v2 m14077e() {
        String str;
        C2832v2.b m15454d = C2832v2.m15430a().m15454d("Ad Review Version");
        String m12675b = C2612j.m12675b();
        if (StringUtils.isValidString(m12675b)) {
            String m12672a = C2612j.m12672a();
            if (!StringUtils.isValidString(m12672a) || m12672a.equals(this.f25422e.m14692k0())) {
                str = null;
            } else {
                str = AbstractC0804Lz.m4595l(this.f25422e.m14627J0() ? "SDK key is downloaded" : "Gradle plugin snippet is integrated", " from the correct account.", new StringBuilder("MAX Ad Review integrated with wrong SDK key. Please check that your "));
            }
        } else {
            str = "Integrating MAX Ad review is OPTIONAL. This feature gives developers unprecedented transparency into the creatives the users see in their apps.";
        }
        if (str != null) {
            m15454d.m15449b("MAX Ad Review").m15444a(str).m15441a(C2912R.drawable.applovin_ic_x_mark).m15447b(this.f26248a.getColor(C2912R.color.applovin_sdk_xmarkColor)).m15445a(true);
        } else {
            m15454d.m15452c(m12675b);
        }
        return m15454d.m15446a();
    }

    /* renamed from: b */
    private C2832v2 m14072b(String str) {
        C2832v2.b m15430a = C2832v2.m15430a();
        if (this.f25422e.m14710u0().m12941c()) {
            m15430a.m15442a(this.f26248a);
        }
        C2832v2.b m15454d = m15430a.m15454d((StringUtils.isValidString(str) ? "" : "Select ").concat("Test Mode Network"));
        if (!this.f25422e.m14710u0().m12941c()) {
            str = "Enable";
        }
        return m15454d.m15452c(str).m15451c(-16776961).m15444a("Please re-launch the app to enable test mode. This will allow the selection of test mode networks.").m15445a(true).m15446a();
    }

    /* renamed from: d */
    private void m14076d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2606i3 c2606i3 = (C2606i3) it.next();
            if (c2606i3.m12608y() == C2606i3.b.READY) {
                this.f25439v.add(c2606i3);
            }
        }
    }

    @Override // com.applovin.impl.C2533b0.a
    /* renamed from: a */
    public void mo11804a(C2865z c2865z, String str) {
        String m14067a;
        c m14063a;
        c cVar;
        String str2;
        List<C2497a0> m11797a = C2533b0.m11797a(c2865z, this.f25426i);
        if (m11797a.isEmpty()) {
            str2 = AbstractC8323vk.m35203n("All required entries found at ", str, ".");
            cVar = c.SUCCESS;
        } else {
            C2497a0 c2497a0 = null;
            for (C2497a0 c2497a02 : m11797a) {
                this.f25422e.m14635Q();
                if (C2803p.m15039a()) {
                    C2803p m14635Q = this.f25422e.m14635Q();
                    StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " is missing a required entry: ");
                    m4816w.append(c2497a02.m11470d());
                    m14635Q.m15053b("MediationDebuggerListAdapter", m4816w.toString());
                }
                if (c2497a02.m11473g()) {
                    c2497a0 = c2497a02;
                }
            }
            if (c2497a0 != null) {
                C2533b0.b bVar = C2533b0.b.MISSING_APPLOVIN_ENTRIES;
                m14067a = m14067a(bVar, str, c2497a0.m11470d());
                m14063a = m14063a(bVar);
            } else {
                C2533b0.b bVar2 = C2533b0.b.MISSING_NON_APPLOVIN_ENTRIES;
                m14067a = m14067a(bVar2, str, null);
                m14063a = m14063a(bVar2);
            }
            String str3 = m14067a;
            cVar = m14063a;
            str2 = str3;
        }
        this.f25441x.add(m14065a(str2, cVar));
        m15492c();
    }

    @Override // com.applovin.impl.C2533b0.a
    /* renamed from: a */
    public void mo11803a(C2533b0.b bVar, String str) {
        if (bVar == C2533b0.b.APP_DETAILS_NOT_FOUND) {
            this.f25422e.m14635Q();
            if (C2803p.m15039a()) {
                this.f25422e.m14635Q().m15050a("MediationDebuggerListAdapter", "Could not retrieve app details for this package name; app-ads.txt row will not show on the mediation debugger.");
                return;
            }
            return;
        }
        this.f25441x.add(m14065a(m14067a(bVar, str, null), m14063a(bVar)));
        m15492c();
    }

    /* renamed from: a */
    private void m14071a(StringBuilder sb, String str) {
        String sb2 = sb.toString();
        if (str.length() + sb2.length() >= ((Integer) this.f25422e.m14652a(C2548c5.f23781r)).intValue()) {
            C2803p.m15045g("MediationDebuggerListAdapter", sb2);
            this.f25431n.append(sb2);
            sb.setLength(1);
        }
        sb.append(str);
    }

    /* renamed from: a */
    private List m14069a(String str, String str2) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(C2832v2.m15430a().m15454d("View Ad Units (" + this.f25424g.size() + ")").m15442a(this.f26248a).m15445a(true).m15446a());
        arrayList.add(m14064a(str));
        arrayList.add(m14072b(str2));
        if (!this.f25425h.isEmpty()) {
            arrayList.add(C2832v2.m15430a().m15454d("Selective Init Ad Units (" + this.f25425h.size() + ")").m15442a(this.f26248a).m15445a(true).m15446a());
        }
        arrayList.add(C2832v2.m15430a().m15454d("Test Mode Enabled").m15452c(String.valueOf(this.f25422e.m14710u0().m12941c())).m15446a());
        return arrayList;
    }

    /* renamed from: a */
    private List m14070a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C2567e4((C2606i3) it.next(), this.f26248a));
        }
        return arrayList;
    }

    /* renamed from: a */
    private C2832v2 m14064a(String str) {
        C2832v2.b m15430a = C2832v2.m15430a();
        if (!this.f25422e.m14710u0().m12941c()) {
            m15430a.m15442a(this.f26248a);
        }
        C2832v2.b m15454d = m15430a.m15454d((StringUtils.isValidString(str) ? "" : "Select ").concat("Live Network"));
        if (this.f25422e.m14710u0().m12941c()) {
            str = "Enable";
        }
        return m15454d.m15452c(str).m15451c(-16776961).m15444a("Ad loads are not supported while Test Mode is enabled. Please restart the app and make sure your GAID has not been enabled for test mode and that you are not on an emulator.").m15445a(true).m15446a();
    }

    /* renamed from: a */
    private C2832v2 m14066a(boolean z) {
        return C2832v2.m15430a().m15454d("Java 8").m15441a(z ? C2912R.drawable.applovin_ic_check_mark_bordered : C2912R.drawable.applovin_ic_x_mark).m15447b(this.f26248a.getColor(z ? C2912R.color.applovin_sdk_checkmarkColor : C2912R.color.applovin_sdk_xmarkColor)).m15449b("Upgrade to Java 8").m15444a("For optimal performance, please enable Java 8 support. This will be required in a future SDK release. See: https://support.axon.ai/en/max/android/overview/integration").m15445a(!z).m15446a();
    }

    /* renamed from: a */
    private C2832v2 m14065a(String str, c cVar) {
        int i;
        int color;
        if (cVar == c.SUCCESS) {
            i = C2912R.drawable.applovin_ic_check_mark_bordered;
            color = this.f26248a.getColor(C2912R.color.applovin_sdk_checkmarkColor);
        } else if (cVar == c.WARNING) {
            i = C2912R.drawable.applovin_ic_warning;
            color = this.f26248a.getColor(C2912R.color.applovin_sdk_warningColor);
        } else {
            i = C2912R.drawable.applovin_ic_x_mark;
            color = this.f26248a.getColor(C2912R.color.applovin_sdk_xmarkColor);
        }
        return C2832v2.m15430a().m15454d("app-ads.txt").m15441a(i).m15447b(color).m15449b("app-ads.txt").m15444a(str).m15445a(true).m15446a();
    }

    /* renamed from: a */
    private String m14067a(C2533b0.b bVar, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "app-ads.txt URL";
        }
        int i = a.f25444a[bVar.ordinal()];
        if (i == 1) {
            return "Could not retrieve app details from the Play Store for this package name. Check back once this app has been published on the Play Store.";
        }
        if (i == 2) {
            return "Unable to find a valid developer URL from the Play Store listing.";
        }
        if (i == 3) {
            return AbstractC8323vk.m35203n("Unable to find app-ads.txt file or parse entries of the file at ", str, ".\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
        }
        if (i == 4) {
            return AbstractC0804Lz.m4594k("Text file at ", str, " is missing the required AppLovin line:\n\n", str2, "\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
        }
        if (i != 5) {
            return "";
        }
        return AbstractC8323vk.m35203n("Text file at ", str, " is missing some of the suggested lines.\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
    }

    /* renamed from: a */
    private c m14063a(C2533b0.b bVar) {
        int i = a.f25444a[bVar.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return c.ERROR;
        }
        if (i != 5) {
            return c.ERROR;
        }
        return c.WARNING;
    }

    /* renamed from: a */
    private String m14068a(List list, boolean z) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (z) {
            for (C2859y2 c2859y2 : this.f25437t) {
                if (list.equals(c2859y2.m15773b())) {
                    return c2859y2.m15772a();
                }
            }
            for (C2859y2 c2859y22 : this.f25438u) {
                if (list.equals(c2859y22.m15773b())) {
                    return c2859y22.m15772a();
                }
            }
        } else {
            for (C2606i3 c2606i3 : this.f25439v) {
                if (list.equals(c2606i3.m12604u())) {
                    return c2606i3.m12590g();
                }
            }
        }
        return String.join(",", list);
    }
}
