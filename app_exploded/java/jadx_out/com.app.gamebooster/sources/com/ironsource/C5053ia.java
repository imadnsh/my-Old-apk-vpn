package com.ironsource;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3385F8;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3556P;
import com.ironsource.InterfaceC4954d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.C5311e;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.ia */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5053ia implements InterfaceC3355De, InterfaceC3453J4, InterfaceC3435I4, InterfaceC3399G4, InterfaceC3417H4, InterfaceC5217oa, InterfaceC5075jd {

    /* renamed from: m */
    private static final String f35252m = "IronSourceAdsPublisherAgent";

    /* renamed from: n */
    private static C5053ia f35253n;

    /* renamed from: a */
    private C5311e f35254a;

    /* renamed from: b */
    private String f35255b;

    /* renamed from: c */
    private String f35256c;

    /* renamed from: d */
    private C5067j5 f35257d;

    /* renamed from: e */
    private C3461Jc f35258e;

    /* renamed from: g */
    private C5230p4 f35260g;

    /* renamed from: f */
    private boolean f35259f = false;

    /* renamed from: h */
    private FeaturesManager f35261h = FeaturesManager.getInstance();

    /* renamed from: i */
    private InterfaceC4954d9.a f35262i = C4957dc.m21509f0().mo20167j();

    /* renamed from: j */
    private InterfaceC3556P.a f35263j = C4957dc.m21509f0().mo20162K();

    /* renamed from: k */
    private InterfaceC3556P f35264k = C4957dc.m21521o0().mo20254M();

    /* renamed from: l */
    private InterfaceC3349D8 f35265l = C4957dc.m21521o0().mo20266t();

    /* renamed from: com.ironsource.ia$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f35266a;

        /* renamed from: b */
        final /* synthetic */ String f35267b;

        /* renamed from: c */
        final /* synthetic */ C5048i5 f35268c;

        public a(String str, String str2, C5048i5 c5048i5) {
            this.f35266a = str;
            this.f35267b = str2;
            this.f35268c = c5048i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5053ia c5053ia = C5053ia.this;
            c5053ia.f35254a.mo23837a(this.f35266a, this.f35267b, this.f35268c, (InterfaceC3453J4) c5053ia);
        }
    }

    /* renamed from: com.ironsource.ia$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f35270a;

        public b(JSONObject jSONObject) {
            this.f35270a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5053ia c5053ia = C5053ia.this;
            c5053ia.f35254a.mo23841a(this.f35270a, (InterfaceC3453J4) c5053ia);
        }
    }

    /* renamed from: com.ironsource.ia$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f35272a;

        /* renamed from: b */
        final /* synthetic */ String f35273b;

        /* renamed from: c */
        final /* synthetic */ C5048i5 f35274c;

        public c(String str, String str2, C5048i5 c5048i5) {
            this.f35272a = str;
            this.f35273b = str2;
            this.f35274c = c5048i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5053ia c5053ia = C5053ia.this;
            c5053ia.f35254a.mo23836a(this.f35272a, this.f35273b, this.f35274c, (InterfaceC3435I4) c5053ia);
        }
    }

    /* renamed from: com.ironsource.ia$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f35276a;

        public d(String str) {
            this.f35276a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5053ia c5053ia = C5053ia.this;
            c5053ia.f35254a.mo23833a(this.f35276a, c5053ia);
        }
    }

    /* renamed from: com.ironsource.ia$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f35278a;

        public e(JSONObject jSONObject) {
            this.f35278a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5053ia c5053ia = C5053ia.this;
            c5053ia.f35254a.mo23840a(this.f35278a, (InterfaceC3435I4) c5053ia);
        }
    }

    /* renamed from: com.ironsource.ia$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C4955da f35280a;

        /* renamed from: b */
        final /* synthetic */ Map f35281b;

        public f(C4955da c4955da, Map map) {
            this.f35280a = c4955da;
            this.f35281b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3385F8.e eVar = this.f35280a.m21453i() ? C3385F8.e.Banner : C3385F8.e.Interstitial;
            C5048i5 m22091a = C5053ia.this.f35257d.m22091a(eVar, this.f35280a);
            C3421H8 c3421h8 = new C3421H8();
            c3421h8.m18526a(C3597R5.f29702x, Boolean.valueOf(this.f35280a.m21454j())).m18526a(C3597R5.f29663G, Boolean.valueOf(this.f35280a.m21457m())).m18526a(C3597R5.f29700v, this.f35280a.m21451g()).m18526a("producttype", C5236pa.m23407a(this.f35280a)).m18526a(C3597R5.f29665I, Long.valueOf(C3502M.f28907a.m18979b(this.f35280a.m21449e())));
            C3511M8.m19033a(C3319Be.f28164h, c3421h8.m18527a());
            if (eVar == C3385F8.e.Banner) {
                C5053ia c5053ia = C5053ia.this;
                c5053ia.f35254a.mo23835a(c5053ia.f35255b, c5053ia.f35256c, m22091a, (InterfaceC3417H4) c5053ia);
                C5053ia c5053ia2 = C5053ia.this;
                c5053ia2.f35254a.mo23829a(m22091a, this.f35281b, (InterfaceC3417H4) c5053ia2);
                return;
            }
            C5053ia c5053ia3 = C5053ia.this;
            c5053ia3.f35254a.mo23836a(c5053ia3.f35255b, c5053ia3.f35256c, m22091a, (InterfaceC3435I4) c5053ia3);
            C5053ia c5053ia4 = C5053ia.this;
            c5053ia4.f35254a.mo23846b(m22091a, this.f35281b, c5053ia4);
        }
    }

    /* renamed from: com.ironsource.ia$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C5048i5 f35283a;

        /* renamed from: b */
        final /* synthetic */ Map f35284b;

        public g(C5048i5 c5048i5, Map map) {
            this.f35283a = c5048i5;
            this.f35284b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5053ia c5053ia = C5053ia.this;
            c5053ia.f35254a.mo23830a(this.f35283a, this.f35284b, (InterfaceC3435I4) c5053ia);
        }
    }

    /* renamed from: com.ironsource.ia$h */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C4955da f35286a;

        public h(C4955da c4955da) {
            this.f35286a = c4955da;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3385F8.e eVar = this.f35286a.m21453i() ? C3385F8.e.Banner : C3385F8.e.Interstitial;
            C5048i5 m22091a = C5053ia.this.f35257d.m22091a(eVar, this.f35286a);
            C3421H8 c3421h8 = new C3421H8();
            c3421h8.m18526a(C3597R5.f29702x, Boolean.valueOf(this.f35286a.m21454j())).m18526a(C3597R5.f29700v, this.f35286a.m21451g()).m18526a("producttype", C5236pa.m23407a(this.f35286a)).m18526a("isMultipleAdObjects", Boolean.valueOf(this.f35286a.m21456l()));
            C3511M8.m19033a(C3319Be.f28169m, c3421h8.m18527a());
            if (eVar == C3385F8.e.Banner) {
                C5053ia.this.f35254a.mo23828a(m22091a);
            } else {
                m22091a.m22003a(false);
                C5053ia.this.f35254a.mo23845b(m22091a);
            }
        }
    }

    private C5053ia(Context context, int i) {
        m22036c(context);
    }

    @Override // com.ironsource.InterfaceC5075jd
    /* renamed from: e */
    public void mo22049e(Activity activity) {
        this.f35260g.m23392a(activity);
        this.f35254a.mo23850g();
        this.f35254a.mo23844b(activity);
    }

    @Override // com.ironsource.InterfaceC3435I4
    public void onInterstitialAdRewarded(String str, int i) {
        C5048i5 m22038d = m22038d(C3385F8.e.Interstitial, str);
        InterfaceC5018gd m22030b = m22030b(m22038d);
        if (m22038d == null || m22030b == null) {
            return;
        }
        m22030b.onInterstitialAdRewarded(str, i);
    }

    /* renamed from: a */
    public static InterfaceC5217oa m22026a(Context context, String str, String str2) {
        return m22027a(str, str2, context);
    }

    /* renamed from: b */
    public static synchronized C5053ia m22031b(Context context) throws Exception {
        C5053ia m22025a;
        synchronized (C5053ia.class) {
            m22025a = m22025a(context, 0);
        }
        return m22025a;
    }

    /* renamed from: c */
    private void m22036c(Context context) {
        try {
            SDKUtils.getNetworkConfiguration();
            C5404wa.m24575a(context);
            IronSourceStorageUtils.initializeCacheDirectory(context, new C3625Sf(SDKUtils.getNetworkConfiguration().optJSONObject(C5126m4.a.f35770k)));
            C5404wa.m24577e().m24586d(SDKUtils.getSDKVersion());
            this.f35257d = new C5067j5();
            C5230p4 c5230p4 = new C5230p4();
            this.f35260g = c5230p4;
            if (context instanceof Activity) {
                c5230p4.m23392a((Activity) context);
            }
            int debugMode = this.f35261h.getDebugMode();
            this.f35258e = new C3461Jc();
            this.f35254a = new C5311e(context, this.f35260g, this.f35257d, C5032h8.f35160a, debugMode, this.f35261h.getDataManagerConfig(), this.f35255b, this.f35256c, this.f35258e);
            Logger.enableLogging(debugMode);
            Logger.m24169i(f35252m, "C'tor");
            m22042a(context);
            this.f35258e.m18719d();
            this.f35258e.m18720e();
            this.f35258e.m18711a(context);
            this.f35258e.m18717b();
            this.f35258e.m18710a();
            this.f35258e.m18718c();
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3435I4
    /* renamed from: d */
    public void mo18590d(String str, String str2) {
        C5048i5 m22038d = m22038d(C3385F8.e.Interstitial, str);
        if (m22038d != null) {
            C4955da m22007c = m22038d.m22007c();
            this.f35263j.mo19268a(EnumC5394w0.f38114d, m22007c.m21449e());
            if (m22047c(m22007c)) {
                this.f35262i.mo21442a(new C3302Af(this.f35264k.mo19265a(m22007c.m21449e())));
            }
            InterfaceC5018gd m22030b = m22030b(m22038d);
            if (m22030b != null) {
                m22030b.onInterstitialShowFailed(str2);
            }
        }
    }

    /* renamed from: a */
    public static synchronized InterfaceC5217oa m22027a(String str, String str2, Context context) {
        C5053ia c5053ia;
        synchronized (C5053ia.class) {
            try {
                if (f35253n == null) {
                    C3511M8.m19032a(C3319Be.f28157a);
                    f35253n = new C5053ia(str, str2, context);
                }
                c5053ia = f35253n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5053ia;
    }

    /* renamed from: b */
    private InterfaceC5018gd m22030b(C5048i5 c5048i5) {
        if (c5048i5 == null) {
            return null;
        }
        return (InterfaceC5018gd) c5048i5.m22014i();
    }

    @Override // com.ironsource.InterfaceC3355De
    /* renamed from: b */
    public void mo18157b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("demandSourceName");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        this.f35254a.m23832a(new d(optString));
    }

    /* renamed from: a */
    public static synchronized C5053ia m22025a(Context context, int i) throws Exception {
        C5053ia c5053ia;
        synchronized (C5053ia.class) {
            try {
                Logger.m24169i(f35252m, "getInstance()");
                if (f35253n == null) {
                    f35253n = new C5053ia(context, i);
                }
                c5053ia = f35253n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5053ia;
    }

    @Override // com.ironsource.InterfaceC3355De, com.ironsource.InterfaceC5217oa
    /* renamed from: b */
    public void mo18156b(Activity activity) {
        if (this.f35259f) {
            return;
        }
        mo22048d(activity);
    }

    public C5053ia(String str, String str2, Context context) {
        this.f35255b = str;
        this.f35256c = str2;
        m22036c(context);
    }

    @Override // com.ironsource.InterfaceC3399G4
    /* renamed from: b */
    public void mo18421b(C3385F8.e eVar, String str) {
        InterfaceC5018gd m22030b;
        C5048i5 m22038d = m22038d(eVar, str);
        if (m22038d != null) {
            if (eVar == C3385F8.e.RewardedVideo) {
                InterfaceC5113ld m22034c = m22034c(m22038d);
                if (m22034c != null) {
                    m22034c.m22302d();
                    return;
                }
                return;
            }
            if (eVar != C3385F8.e.Interstitial || (m22030b = m22030b(m22038d)) == null) {
                return;
            }
            m22030b.onInterstitialClose();
        }
    }

    @Override // com.ironsource.InterfaceC5217oa
    /* renamed from: a */
    public C5311e mo22040a() {
        return this.f35254a;
    }

    /* renamed from: a */
    private InterfaceC4977ed m22024a(C5048i5 c5048i5) {
        if (c5048i5 == null) {
            return null;
        }
        return (InterfaceC4977ed) c5048i5.m22014i();
    }

    /* renamed from: d */
    private C5048i5 m22038d(C3385F8.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f35257d.m22092a(eVar, str);
    }

    @Override // com.ironsource.InterfaceC3355De
    /* renamed from: a */
    public void mo18153a(String str, String str2, String str3, Map<String, String> map, InterfaceC5113ld interfaceC5113ld) {
        this.f35255b = str;
        this.f35256c = str2;
        this.f35254a.m23832a(new a(str, str2, this.f35257d.m22093a(C3385F8.e.RewardedVideo, str3, map, interfaceC5113ld)));
    }

    @Override // com.ironsource.InterfaceC5075jd
    /* renamed from: d */
    public void mo22048d(Activity activity) {
        try {
            this.f35254a.mo23848e();
            this.f35254a.mo23827a((Context) activity);
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3453J4
    /* renamed from: b */
    public void mo18691b(String str, String str2) {
        InterfaceC5113ld m22034c;
        C5048i5 m22038d = m22038d(C3385F8.e.RewardedVideo, str);
        if (m22038d == null || (m22034c = m22034c(m22038d)) == null) {
            return;
        }
        m22034c.m22297a(str2);
    }

    @Override // com.ironsource.InterfaceC3355De
    /* renamed from: a */
    public void mo18154a(JSONObject jSONObject) {
        this.f35254a.m23832a(new b(jSONObject));
    }

    @Override // com.ironsource.InterfaceC3355De
    /* renamed from: a */
    public void mo18152a(String str, String str2, String str3, Map<String, String> map, InterfaceC5018gd interfaceC5018gd) {
        this.f35255b = str;
        this.f35256c = str2;
        this.f35254a.m23832a(new c(str, str2, this.f35257d.m22093a(C3385F8.e.Interstitial, str3, map, interfaceC5018gd)));
    }

    @Override // com.ironsource.InterfaceC3435I4
    /* renamed from: b */
    public void mo18589b(String str) {
        C5048i5 m22038d = m22038d(C3385F8.e.Interstitial, str);
        if (m22038d != null) {
            C4955da m22007c = m22038d.m22007c();
            this.f35263j.mo19268a(EnumC5394w0.f38113c, m22007c.m21449e());
            if (m22047c(m22007c)) {
                this.f35262i.mo21442a(new C3320Bf(this.f35264k.mo19265a(m22007c.m21449e())));
            }
            InterfaceC5018gd m22030b = m22030b(m22038d);
            if (m22030b != null) {
                m22030b.onInterstitialShowSuccess();
            }
        }
    }

    @Override // com.ironsource.InterfaceC3355De
    /* renamed from: a */
    public boolean mo18155a(String str) {
        return this.f35254a.mo23842a(str);
    }

    @Override // com.ironsource.InterfaceC3355De, com.ironsource.InterfaceC5217oa
    /* renamed from: a */
    public void mo18150a(Activity activity) {
        if (this.f35259f) {
            return;
        }
        mo22049e(activity);
    }

    @Override // com.ironsource.InterfaceC3399G4
    /* renamed from: a */
    public void mo18418a(C3385F8.e eVar, String str, C5025h1 c5025h1) {
        InterfaceC4977ed m22024a;
        C5048i5 m22038d = m22038d(eVar, str);
        if (m22038d != null) {
            m22038d.m22006b(2);
            if (eVar == C3385F8.e.RewardedVideo) {
                InterfaceC5113ld m22034c = m22034c(m22038d);
                if (m22034c != null) {
                    m22034c.m22296a(c5025h1);
                    return;
                }
                return;
            }
            if (eVar == C3385F8.e.Interstitial) {
                InterfaceC5018gd m22030b = m22030b(m22038d);
                if (m22030b != null) {
                    m22030b.onInterstitialInitSuccess();
                    return;
                }
                return;
            }
            if (eVar != C3385F8.e.Banner || (m22024a = m22024a(m22038d)) == null) {
                return;
            }
            m22024a.onBannerInitSuccess();
        }
    }

    /* renamed from: c */
    private InterfaceC5113ld m22034c(C5048i5 c5048i5) {
        if (c5048i5 == null) {
            return null;
        }
        return (InterfaceC5113ld) c5048i5.m22014i();
    }

    @Override // com.ironsource.InterfaceC3355De
    /* renamed from: c */
    public void mo18159c(JSONObject jSONObject) {
        this.f35254a.m23832a(new e(jSONObject));
    }

    @Override // com.ironsource.InterfaceC5255qa
    /* renamed from: b */
    public void mo22045b(Activity activity, C4955da c4955da, Map<String, String> map) {
        if (C4957dc.m21521o0().mo20259h().mo18089k()) {
            this.f35260g.m23392a(activity);
        }
        mo22043a(c4955da, map);
    }

    @Override // com.ironsource.InterfaceC3355De, com.ironsource.InterfaceC5217oa
    /* renamed from: c */
    public void mo18158c(Activity activity) {
        try {
            Logger.m24169i(f35252m, "release()");
            C5193n5.m23106g();
            this.f35260g.m23393b();
            this.f35254a.mo23827a((Context) activity);
            this.f35254a.mo23825a();
            this.f35254a = null;
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
        }
        f35253n = null;
    }

    /* renamed from: b */
    private void m22033b(C4955da c4955da, Map<String, String> map) {
        Logger.m24165d(f35252m, "loadOnNewInstance " + c4955da.m21449e());
        this.f35254a.m23832a(new f(c4955da, map));
    }

    @Override // com.ironsource.InterfaceC5255qa
    /* renamed from: b */
    public void mo22046b(C4955da c4955da) {
        Logger.m24165d(f35252m, "destroyInstance " + c4955da.m21449e());
        if (m22047c(c4955da)) {
            this.f35263j.mo19268a(EnumC5394w0.f38115e, c4955da.m21449e());
            this.f35262i.mo21442a(new C5428xf(this.f35264k.mo19265a(c4955da.m21449e())));
        }
        this.f35254a.m23832a(new h(c4955da));
    }

    @Override // com.ironsource.InterfaceC3399G4
    /* renamed from: a */
    public void mo18419a(C3385F8.e eVar, String str, String str2) {
        InterfaceC4977ed m22024a;
        C5048i5 m22038d = m22038d(eVar, str);
        C3421H8 m18526a = new C3421H8().m18526a(C3597R5.f29700v, str).m18526a("producttype", eVar).m18526a(C3597R5.f29657A, str2);
        if (m22038d != null) {
            C3502M c3502m = C3502M.f28907a;
            m18526a.m18526a(C3597R5.f29665I, Long.valueOf(c3502m.m18979b(m22038d.m22013h())));
            m18526a.m18526a(C3597R5.f29702x, Boolean.valueOf(C3529N8.m19180a(m22038d)));
            c3502m.m18977a(m22038d.m22013h());
            m22038d.m22006b(3);
            if (eVar == C3385F8.e.RewardedVideo) {
                InterfaceC5113ld m22034c = m22034c(m22038d);
                if (m22034c != null) {
                    m22034c.m22300b(str2);
                }
            } else if (eVar == C3385F8.e.Interstitial) {
                InterfaceC5018gd m22030b = m22030b(m22038d);
                if (m22030b != null) {
                    m22030b.onInterstitialInitFailed(str2);
                }
            } else if (eVar == C3385F8.e.Banner && (m22024a = m22024a(m22038d)) != null) {
                m22024a.onBannerLoadFail(str2);
            }
        }
        C3511M8.m19033a(C3319Be.f28165i, m18526a.m18527a());
    }

    @Override // com.ironsource.InterfaceC3453J4
    /* renamed from: c */
    public void mo18692c(String str) {
        InterfaceC5113ld m22034c;
        C5048i5 m22038d = m22038d(C3385F8.e.RewardedVideo, str);
        if (m22038d == null || (m22034c = m22034c(m22038d)) == null) {
            return;
        }
        m22034c.m22301c();
    }

    @Override // com.ironsource.InterfaceC3399G4
    /* renamed from: c */
    public void mo18422c(C3385F8.e eVar, String str) {
        InterfaceC5113ld m22034c;
        C5048i5 m22038d = m22038d(eVar, str);
        if (m22038d != null) {
            if (eVar == C3385F8.e.Interstitial) {
                InterfaceC5018gd m22030b = m22030b(m22038d);
                if (m22030b != null) {
                    m22030b.onInterstitialOpen();
                    return;
                }
                return;
            }
            if (eVar != C3385F8.e.RewardedVideo || (m22034c = m22034c(m22038d)) == null) {
                return;
            }
            m22034c.m22299b();
        }
    }

    @Override // com.ironsource.InterfaceC3417H4
    /* renamed from: c */
    public void mo18523c(String str, String str2) {
        InterfaceC4977ed m22024a;
        C5048i5 m22038d = m22038d(C3385F8.e.Banner, str);
        if (m22038d == null || (m22024a = m22024a(m22038d)) == null) {
            return;
        }
        m22024a.onBannerLoadFail(str2);
    }

    /* renamed from: c */
    private void m22037c(C4955da c4955da, Map<String, String> map) {
        try {
            map = m22029a(map);
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            C3421H8 m18526a = new C3421H8().m18526a(C3597R5.f29657A, e2.getMessage()).m18526a(C3597R5.f29702x, Boolean.valueOf(c4955da.m21454j())).m18526a(C3597R5.f29663G, Boolean.valueOf(c4955da.m21457m())).m18526a(C3597R5.f29700v, c4955da.m21451g()).m18526a("producttype", C5236pa.m23407a(c4955da)).m18526a(C3597R5.f29665I, Long.valueOf(C3502M.f28907a.m18979b(c4955da.m21449e())));
            C3502M.f28907a.m18977a(c4955da.m21449e());
            C3511M8.m19033a(C3319Be.f28167k, m18526a.m18527a());
            IronLog.INTERNAL.error(e2.toString());
            Logger.m24165d(f35252m, "loadInAppBiddingAd failed decoding  ADM " + e2.getMessage());
        }
        m22033b(c4955da, map);
    }

    @Override // com.ironsource.InterfaceC3453J4
    /* renamed from: a */
    public void mo18690a(String str, int i) {
        InterfaceC5113ld m22034c;
        C5048i5 m22038d = m22038d(C3385F8.e.RewardedVideo, str);
        if (m22038d == null || (m22034c = m22034c(m22038d)) == null) {
            return;
        }
        m22034c.m22295a(i);
    }

    @Override // com.ironsource.InterfaceC3399G4
    /* renamed from: a */
    public void mo18417a(C3385F8.e eVar, String str) {
        InterfaceC4977ed m22024a;
        C5048i5 m22038d = m22038d(eVar, str);
        if (m22038d != null) {
            if (eVar == C3385F8.e.RewardedVideo) {
                InterfaceC5113ld m22034c = m22034c(m22038d);
                if (m22034c != null) {
                    m22034c.m22294a();
                    return;
                }
                return;
            }
            if (eVar == C3385F8.e.Interstitial) {
                InterfaceC5018gd m22030b = m22030b(m22038d);
                if (m22030b != null) {
                    m22030b.onInterstitialClick();
                    return;
                }
                return;
            }
            if (eVar != C3385F8.e.Banner || (m22024a = m22024a(m22038d)) == null) {
                return;
            }
            m22024a.onBannerClick();
        }
    }

    /* renamed from: c */
    public boolean m22047c(C4955da c4955da) {
        return c4955da.m21456l() && !c4955da.m21453i() && mo22044a(c4955da);
    }

    @Override // com.ironsource.InterfaceC3399G4
    /* renamed from: a */
    public void mo18420a(C3385F8.e eVar, String str, String str2, JSONObject jSONObject) {
        InterfaceC4977ed m22024a;
        C5048i5 m22038d = m22038d(eVar, str);
        if (m22038d == null || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            Logger.m24169i(f35252m, "Received Event Notification: " + str2 + " for demand source: " + m22038d.m22011f());
            if (eVar == C3385F8.e.Interstitial) {
                InterfaceC5018gd m22030b = m22030b(m22038d);
                if (m22030b != null) {
                    jSONObject.put("demandSourceName", str);
                    m22030b.onInterstitialEventNotificationReceived(str2, jSONObject);
                    return;
                }
                return;
            }
            if (eVar == C3385F8.e.RewardedVideo) {
                InterfaceC5113ld m22034c = m22034c(m22038d);
                if (m22034c != null) {
                    jSONObject.put("demandSourceName", str);
                    m22034c.m22298a(str2, jSONObject);
                    return;
                }
                return;
            }
            if (eVar != C3385F8.e.Banner || (m22024a = m22024a(m22038d)) == null) {
                return;
            }
            jSONObject.put("demandSourceName", str);
            if (str2.equalsIgnoreCase("impressions")) {
                m22024a.onBannerShowSuccess();
            }
        } catch (JSONException e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    @Override // com.ironsource.InterfaceC3435I4
    /* renamed from: a */
    public void mo18588a(String str, JSONObject jSONObject) {
        C3385F8.e eVar = C3385F8.e.Interstitial;
        C5048i5 m22038d = m22038d(eVar, str);
        C3421H8 m18526a = new C3421H8().m18526a(C3597R5.f29700v, str);
        if (m22038d != null) {
            C4955da m22007c = m22038d.m22007c();
            this.f35263j.mo19269a(jSONObject, EnumC5394w0.f38112b, m22007c.m21449e());
            if (m22047c(m22007c)) {
                this.f35262i.mo21442a(new C5464zf(this.f35264k.mo19265a(m22007c.m21449e())));
            }
            C3421H8 m18526a2 = m18526a.m18526a("producttype", C3529N8.m19176a(m22038d, eVar)).m18526a(C3597R5.f29702x, Boolean.valueOf(C3529N8.m19180a(m22038d)));
            C3502M c3502m = C3502M.f28907a;
            m18526a2.m18526a(C3597R5.f29665I, Long.valueOf(c3502m.m18979b(m22038d.m22013h())));
            c3502m.m18977a(m22038d.m22013h());
            InterfaceC5018gd m22030b = m22030b(m22038d);
            if (m22030b != null) {
                m22030b.onInterstitialLoadSuccess(m22038d.m22007c());
            }
        }
        C3511M8.m19033a(C3319Be.f28168l, m18526a.m18527a());
    }

    @Override // com.ironsource.InterfaceC3435I4
    /* renamed from: a */
    public void mo18587a(String str, String str2) {
        Object obj;
        C3385F8.e eVar = C3385F8.e.Interstitial;
        C5048i5 m22038d = m22038d(eVar, str);
        C3421H8 c3421h8 = new C3421H8();
        c3421h8.m18526a(C3597R5.f29657A, str2).m18526a(C3597R5.f29700v, str);
        if (m22038d != null) {
            C3421H8 m18526a = c3421h8.m18526a("producttype", C3529N8.m19176a(m22038d, eVar));
            if (m22038d.m22010e() == 2) {
                obj = C3597R5.f29661E;
            } else {
                obj = C3597R5.f29662F;
            }
            C3421H8 m18526a2 = m18526a.m18526a(C3597R5.f29703y, obj).m18526a(C3597R5.f29702x, Boolean.valueOf(C3529N8.m19180a(m22038d)));
            C3502M c3502m = C3502M.f28907a;
            m18526a2.m18526a(C3597R5.f29665I, Long.valueOf(c3502m.m18979b(m22038d.m22013h())));
            c3502m.m18977a(m22038d.m22013h());
            InterfaceC5018gd m22030b = m22030b(m22038d);
            if (m22030b != null) {
                m22030b.onInterstitialLoadFailed(str2);
            }
        }
        C3511M8.m19033a(C3319Be.f28163g, c3421h8.m18527a());
    }

    @Override // com.ironsource.InterfaceC3355De
    /* renamed from: a */
    public void mo18151a(String str, String str2, int i) {
        C3385F8.e productType;
        C5048i5 m22092a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (productType = SDKUtils.getProductType(str)) == null || (m22092a = this.f35257d.m22092a(productType, str2)) == null) {
            return;
        }
        m22092a.m22008c(i);
    }

    @Override // com.ironsource.InterfaceC3417H4
    /* renamed from: a */
    public void mo18522a(String str, C5402w8 c5402w8) {
        InterfaceC4977ed m22024a;
        C5048i5 m22038d = m22038d(C3385F8.e.Banner, str);
        if (m22038d == null || (m22024a = m22024a(m22038d)) == null) {
            return;
        }
        m22024a.onBannerLoadSuccess(m22038d.m22007c(), c5402w8);
    }

    @Override // com.ironsource.InterfaceC5255qa
    /* renamed from: a */
    public void mo22043a(C4955da c4955da, Map<String, String> map) {
        long currentTimeMillis = System.currentTimeMillis();
        map.put(C5126m4.i.f35915B0, String.valueOf(currentTimeMillis));
        C3502M.f28907a.m18978a(c4955da.m21449e(), currentTimeMillis);
        C3421H8 c3421h8 = new C3421H8();
        c3421h8.m18526a(C3597R5.f29702x, Boolean.valueOf(c4955da.m21454j())).m18526a(C3597R5.f29663G, Boolean.valueOf(c4955da.m21457m())).m18526a(C3597R5.f29700v, c4955da.m21451g()).m18526a("producttype", C5236pa.m23407a(c4955da)).m18526a(C3597R5.f29665I, Long.valueOf(currentTimeMillis));
        C3511M8.m19033a(C3319Be.f28162f, c3421h8.m18527a());
        Logger.m24165d(f35252m, "loadAd " + c4955da.m21449e());
        C3538O c3538o = new C3538O(c4955da);
        this.f35263j.mo19267a(c3538o);
        this.f35263j.mo19269a(new JSONObject(map), EnumC5394w0.f38111a, c3538o.m19213c());
        if (m22047c(c4955da)) {
            this.f35262i.mo21442a(new C5446yf(c3538o));
        }
        if (c4955da.m21455k()) {
            m22037c(c4955da, map);
        } else {
            m22033b(c4955da, map);
        }
    }

    /* renamed from: a */
    private Map<String, String> m22029a(Map<String, String> map) {
        map.put("adm", SDKUtils.decodeString(map.get("adm")));
        return map;
    }

    @Override // com.ironsource.InterfaceC5255qa
    /* renamed from: a */
    public void mo22041a(Activity activity, C4955da c4955da, Map<String, String> map) {
        this.f35260g.m23392a(activity);
        Logger.m24169i(f35252m, "showAd " + c4955da.m21449e());
        C5048i5 m22092a = this.f35257d.m22092a(C3385F8.e.Interstitial, c4955da.m21449e());
        if (m22092a == null) {
            return;
        }
        this.f35254a.m23832a(new g(m22092a, map));
    }

    @Override // com.ironsource.InterfaceC5255qa
    /* renamed from: a */
    public boolean mo22044a(C4955da c4955da) {
        Logger.m24165d(f35252m, "isAdAvailable " + c4955da.m21449e());
        C5048i5 m22092a = this.f35257d.m22092a(C3385F8.e.Interstitial, c4955da.m21449e());
        if (m22092a == null) {
            return false;
        }
        return m22092a.m22009d();
    }

    /* renamed from: a */
    public void m22042a(Context context) {
        this.f35259f = false;
        Boolean mo18114c = this.f35265l.mo18114c(C5126m4.a.f35766g);
        if (mo18114c == null) {
            mo18114c = Boolean.FALSE;
        }
        boolean booleanValue = mo18114c.booleanValue();
        this.f35259f = booleanValue;
        if (booleanValue) {
            try {
                ((Application) context).registerActivityLifecycleCallbacks(new C5042i(this));
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                C3421H8 c3421h8 = new C3421H8();
                c3421h8.m18526a(C3597R5.f29703y, th.getMessage());
                C3511M8.m19033a(C3319Be.f28177u, c3421h8.m18527a());
            }
        }
    }
}
