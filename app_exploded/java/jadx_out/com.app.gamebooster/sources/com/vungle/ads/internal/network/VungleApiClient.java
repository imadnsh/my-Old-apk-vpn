package com.vungle.ads.internal.network;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.Keep;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C3597R5;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.C5847a0;
import com.vungle.ads.internal.C6143n2;
import com.vungle.ads.internal.C6384z;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.ilrd.C5957a;
import com.vungle.ads.internal.model.C6012b1;
import com.vungle.ads.internal.model.C6030e1;
import com.vungle.ads.internal.model.C6047h1;
import com.vungle.ads.internal.model.C6067l1;
import com.vungle.ads.internal.model.C6076n0;
import com.vungle.ads.internal.model.C6082o1;
import com.vungle.ads.internal.model.C6084o3;
import com.vungle.ads.internal.model.C6089p3;
import com.vungle.ads.internal.model.C6091q0;
import com.vungle.ads.internal.model.C6097r1;
import com.vungle.ads.internal.model.C6112u1;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.model.C6127x1;
import com.vungle.ads.internal.model.C6131y0;
import com.vungle.ads.internal.model.C6132y1;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.platform.AbstractC6197a;
import com.vungle.ads.internal.platform.C6199c;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.privacy.COPPA;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.util.AbstractC6357p;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.InterfaceC6356o;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Metadata;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.AbstractC12586pY0;
import p000.AbstractC13019s81;
import p000.AbstractC13190tB0;
import p000.AbstractC6490eM;
import p000.C14084yj1;
import p000.E12;
import p000.GF0;
import p000.IF1;
import p000.OM0;
import p000.Uv2;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/vungle/ads/internal/network/VungleApiClient;", "", "com/vungle/ads/internal/network/t", "com/vungle/ads/internal/network/v", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VungleApiClient {

    @Keep
    private static final String BASE_URL = "https://config.ads.vungle.com/";

    @Keep
    private static final boolean interceptorEnabled = false;

    /* renamed from: a */
    public final Context f42257a;

    /* renamed from: b */
    public final InterfaceC6202f f42258b;

    /* renamed from: c */
    public final FilePreferences f42259c;

    /* renamed from: d */
    public C6161g0 f42260d;

    /* renamed from: e */
    public C6161g0 f42261e;

    /* renamed from: f */
    public C6089p3 f42262f;

    /* renamed from: g */
    public C6076n0 f42263g;

    /* renamed from: h */
    public C6091q0 f42264h;

    /* renamed from: i */
    public String f42265i;

    /* renamed from: j */
    public Boolean f42266j;

    /* renamed from: k */
    public final Lazy f42267k;

    /* renamed from: l */
    public ConcurrentHashMap f42268l;

    /* renamed from: m */
    public Interceptor f42269m;

    @Keep
    private static final Set<Interceptor> networkInterceptors = new HashSet();

    @Keep
    private static final Set<Interceptor> logInterceptors = new HashSet();

    /* renamed from: n */
    public static final AbstractC13190tB0 f42256n = AbstractC12586pY0.m33275c(C6174s.f42334a);

    public VungleApiClient(Context context, InterfaceC6202f interfaceC6202f, FilePreferences filePreferences) {
        AbstractC10379bz0.m10865q(context, "applicationContext");
        AbstractC10379bz0.m10865q(interfaceC6202f, "platform");
        AbstractC10379bz0.m10865q(filePreferences, "filePreferences");
        this.f42257a = context;
        this.f42258b = interfaceC6202f;
        this.f42259c = filePreferences;
        this.f42265i = System.getProperty("http.agent");
        this.f42267k = AbstractC13019s81.m34079V(OM0.f10861a, new C6149c0(context));
        this.f42268l = new ConcurrentHashMap();
        this.f42269m = new Interceptor() { // from class: Qq2
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return VungleApiClient.m28079a(VungleApiClient.this, chain);
            }
        };
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder proxySelector = builder.readTimeout(60L, timeUnit).connectTimeout(60L, timeUnit).addInterceptor(this.f42269m).proxySelector(new C6178w());
        if (interceptorEnabled) {
            Iterator<Interceptor> it = logInterceptors.iterator();
            while (it.hasNext()) {
                proxySelector.addInterceptor(it.next());
            }
            Iterator<Interceptor> it2 = networkInterceptors.iterator();
            while (it2.hasNext()) {
                proxySelector.addNetworkInterceptor(it2.next());
            }
        }
        OkHttpClient build = proxySelector.build();
        OkHttpClient build2 = proxySelector.addInterceptor(new C6177v()).build();
        this.f42261e = new C6161g0(build);
        this.f42260d = new C6161g0(build2);
    }

    /* renamed from: a */
    public static final Response m28079a(VungleApiClient vungleApiClient, Interceptor.Chain chain) {
        AbstractC10379bz0.m10865q(vungleApiClient, "this$0");
        AbstractC10379bz0.m10865q(chain, "chain");
        Request request = chain.request();
        try {
            try {
                Response proceed = chain.proceed(request);
                String str = proceed.headers().get(CommonGatewayClient.HEADER_RETRY_AFTER);
                if (str == null || str.length() == 0) {
                    return proceed;
                }
                try {
                    long parseLong = Long.parseLong(str);
                    if (parseLong <= 0) {
                        return proceed;
                    }
                    String encodedPath = request.url().encodedPath();
                    long currentTimeMillis = (parseLong * 1000) + System.currentTimeMillis();
                    if (!E12.m1724k0(encodedPath, "ads", false)) {
                        return proceed;
                    }
                    String m28078a = m28078a(request.body());
                    if (m28078a.length() <= 0) {
                        return proceed;
                    }
                    vungleApiClient.f42268l.put(m28078a, Long.valueOf(currentTimeMillis));
                    return proceed;
                } catch (Exception unused) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("VungleApiClient", "Retry-After value is not an valid value");
                    return proceed;
                }
            } catch (OutOfMemoryError e) {
                boolean z2 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("OOM for ");
                m17298a.append(request.url());
                AbstractC6363v.m28588b("VungleApiClient", m17298a.toString());
                return new Response.Builder().request(request.newBuilder().tag(Throwable.class, e).build()).code(500).protocol(Protocol.HTTP_1_1).message("OOM").body(ResponseBody.INSTANCE.create(new byte[0], (MediaType) null)).build();
            }
        } catch (Exception e2) {
            boolean z3 = AbstractC6364w.f42790a;
            StringBuilder m17298a2 = AbstractC3251l.m17298a("Exception: ");
            m17298a2.append(e2.getMessage());
            m17298a2.append(" for ");
            m17298a2.append(request.url());
            AbstractC6363v.m28588b("VungleApiClient", m17298a2.toString());
            String m28584a = AbstractC6363v.m28584a(e2.toString());
            Response.Builder message = new Response.Builder().request(request.newBuilder().tag(Throwable.class, e2).build()).code(500).protocol(Protocol.HTTP_1_1).message(m28584a);
            ResponseBody.Companion companion = ResponseBody.INSTANCE;
            AbstractC13190tB0 abstractC13190tB0 = f42256n;
            Map m4599p = AbstractC0804Lz.m4599p("Error", m28584a);
            C14084yj1 c14084yj1 = abstractC13190tB0.f57602b;
            GF0 gf0 = GF0.f4863c;
            return message.body(companion.create(abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(c14084yj1, IF1.m3438c(AbstractC11188gw2.m29876I(IF1.m3439d(String.class)), AbstractC11188gw2.m29876I(IF1.m3439d(String.class)))), m4599p), MediaType.INSTANCE.parse(C3597R5.f29669M))).build();
        }
    }

    /* renamed from: b */
    public final long m28093b(String str) {
        AbstractC10379bz0.m10865q(str, "placementID");
        Long l = (Long) this.f42268l.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    /* renamed from: c */
    public final synchronized void m28097c(String str) {
        PackageInfo packageInfo;
        PackageManager.PackageInfoFlags of;
        try {
            AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
            AbstractC6163h0.m28118a(str);
            String str2 = "1.0";
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    PackageManager packageManager = this.f42257a.getPackageManager();
                    String packageName = this.f42257a.getPackageName();
                    of = PackageManager.PackageInfoFlags.of(0L);
                    packageInfo = packageManager.getPackageInfo(packageName, of);
                    AbstractC10379bz0.m10864p(packageInfo, "{\n                    ap…      )\n                }");
                } else {
                    packageInfo = this.f42257a.getPackageManager().getPackageInfo(this.f42257a.getPackageName(), 0);
                    AbstractC10379bz0.m10864p(packageInfo, "{\n                    ap…      )\n                }");
                }
                String str3 = packageInfo.versionName;
                AbstractC10379bz0.m10864p(str3, "packageInfo.versionName");
                str2 = str3;
            } catch (Exception unused) {
            }
            AbstractC6163h0.m28120b(str2);
            this.f42262f = m28081a(this.f42257a);
            String packageName2 = this.f42257a.getPackageName();
            AbstractC10379bz0.m10864p(packageName2, "applicationContext.packageName");
            this.f42264h = new C6091q0(packageName2, str2, str);
            this.f42266j = m28098d();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public final void m28099d(String str) {
        AbstractC10379bz0.m10865q(str, "adMarkup");
        this.f42261e.m28111a(RequestBody.INSTANCE.create(str, MediaType.INSTANCE.parse(C3597R5.f29669M))).m28129a(new C6147b0());
    }

    /* renamed from: b */
    public final C6097r1 m28094b(boolean z) {
        String m28345a;
        String configExtension = ConfigManager.INSTANCE.getConfigExtension();
        if (configExtension != null && configExtension.length() == 0) {
            configExtension = this.f42259c.getString("config_extension");
        }
        if (z) {
            try {
                m28345a = ((C6269j) this.f42267k.getValue()).m28345a();
            } catch (Exception e) {
                boolean z2 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Couldn't convert signals for sending. Error: ");
                m17298a.append(e.getMessage());
                AbstractC6363v.m28588b("VungleApiClient", m17298a.toString());
            }
            if ((configExtension != null || configExtension.length() == 0) && (m28345a == null || m28345a.length() == 0)) {
                return null;
            }
            ConfigManager.INSTANCE.getClass();
            return new C6097r1(configExtension, m28345a, Long.valueOf(ConfigManager.m27576a()));
        }
        m28345a = null;
        if (configExtension != null) {
        }
        return null;
    }

    /* renamed from: d */
    public final Boolean m28098d() {
        Boolean bool;
        boolean z;
        try {
            try {
                GoogleApiAvailabilityLight googleApiAvailabilityLight = GoogleApiAvailabilityLight.getInstance();
                AbstractC10379bz0.m10864p(googleApiAvailabilityLight, "getInstance()");
                z = googleApiAvailabilityLight.isGooglePlayServicesAvailable(this.f42257a) == 0;
                bool = Boolean.valueOf(z);
            } catch (NoClassDefFoundError unused) {
                boolean z2 = AbstractC6364w.f42790a;
                AbstractC6363v.m28589c("VungleApiClient", "Play services Not available");
                bool = Boolean.FALSE;
                try {
                    this.f42259c.m28188a(false, "isPlaySvcAvailable").m28192b();
                } catch (Exception unused2) {
                    boolean z3 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28589c("VungleApiClient", "Failure to write GPS availability to DB");
                }
                return bool;
            }
            try {
                this.f42259c.m28188a(z, "isPlaySvcAvailable").m28192b();
                return bool;
            } catch (Exception unused3) {
                boolean z4 = AbstractC6364w.f42790a;
                AbstractC6363v.m28589c("VungleApiClient", "Unexpected exception from Play services lib.");
                return bool;
            }
        } catch (Exception unused4) {
            bool = null;
        }
    }

    /* renamed from: b */
    public final String m28095b() {
        if (AbstractC6490eM.m29076n(this.f42257a, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.f42257a.getSystemService("connectivity");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                return "MOBILE";
            }
            if (type == 1 || type == 6) {
                return "WIFI";
            }
            if (type == 7) {
                return "BLUETOOTH";
            }
            if (type != 9) {
                return "UNKNOWN";
            }
            return "ETHERNET";
        }
        return "NONE";
    }

    /* renamed from: c */
    public static C6127x1 m28080c(boolean z) {
        String value;
        C6127x1 c6127x1 = new C6127x1(null, null, null, null, null);
        PrivacyManager.INSTANCE.getClass();
        String m28285b = PrivacyManager.m28285b();
        String str = PrivacyManager.f42476e;
        if (str == null) {
            str = "no_interaction";
        }
        String str2 = str;
        String str3 = PrivacyManager.f42477f;
        String str4 = str3 == null ? "" : str3;
        Long l = PrivacyManager.f42478g;
        c6127x1.f42224a = new C6067l1(l != null ? l.longValue() : 0L, m28285b, str2, str4);
        PrivacyConsent privacyConsent = PrivacyManager.f42479h;
        if (privacyConsent == null || (value = privacyConsent.getValue()) == null) {
            value = PrivacyConsent.UNKNOWN.getValue();
        }
        c6127x1.f42225b = new C6012b1(value);
        if (PrivacyManager.m28286c() != COPPA.COPPA_NOTSET) {
            c6127x1.f42226c = new C6030e1(PrivacyManager.m28286c().getValue());
        }
        if (PrivacyManager.m28289f()) {
            SharedPreferences sharedPreferences = PrivacyManager.f42481j;
            String string = sharedPreferences != null ? sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "") : null;
            c6127x1.f42228e = new C6082o1(string != null ? string : "");
        }
        if (z) {
            c6127x1.f42227d = VungleAds.firstPartyData;
        }
        return c6127x1;
    }

    /* renamed from: c */
    public final String m28096c() {
        if (AbstractC6490eM.m29076n(this.f42257a, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.f42257a.getSystemService("connectivity");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        int subtype = activeNetworkInfo.getSubtype();
        if (subtype == 1) {
            return "gprs";
        }
        if (subtype == 2) {
            return "edge";
        }
        if (subtype == 20) {
            return "5g";
        }
        switch (subtype) {
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            default:
                switch (subtype) {
                }
        }
        return "unknown";
    }

    /* renamed from: a */
    public static String m28078a(RequestBody requestBody) {
        String str;
        C6112u1 m28064c;
        List m28042a;
        Buffer buffer;
        try {
            AbstractC13190tB0 abstractC13190tB0 = f42256n;
            try {
                buffer = new Buffer();
            } catch (Exception unused) {
            }
            if (requestBody != null) {
                requestBody.writeTo(buffer);
                str = buffer.readUtf8();
                m28064c = ((C6132y1) abstractC13190tB0.m34608b(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6132y1.class)), str)).m28064c();
                if (m28064c == null && (m28042a = m28064c.m28042a()) != null) {
                    String str2 = (String) m28042a.get(0);
                    return str2 == null ? "" : str2;
                }
            }
            str = "";
            m28064c = ((C6132y1) abstractC13190tB0.m34608b(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6132y1.class)), str)).m28064c();
            return m28064c == null ? "" : "";
        } catch (Exception unused2) {
            return "";
        }
    }

    /* renamed from: a */
    public final boolean m28092a(String str) {
        AbstractC10379bz0.m10865q(str, "placementID");
        Long l = (Long) this.f42268l.get(str);
        if ((l != null ? l.longValue() : 0L) > System.currentTimeMillis()) {
            return true;
        }
        this.f42268l.remove(str);
        return false;
    }

    /* renamed from: a */
    public final C6168m m28085a() {
        C6091q0 c6091q0 = this.f42264h;
        if (c6091q0 == null) {
            return null;
        }
        C6132y1 c6132y1 = new C6132y1(m28082a(true), c6091q0, m28080c(false));
        C6097r1 m28094b = m28094b(false);
        if (m28094b != null) {
            c6132y1.m28061a(m28094b);
        }
        InterfaceC6356o interfaceC6356o = AbstractC6357p.f42772a;
        String str = BASE_URL;
        if (!AbstractC6357p.m28547a(str)) {
            str = BASE_URL;
        }
        if (!E12.m1724k0(str, "/", false)) {
            str = str.concat("/");
        }
        return this.f42261e.m28112b(AbstractC6163h0.m28123d(), str + "config", c6132y1);
    }

    /* renamed from: a */
    public final C6168m m28088a(String str, VungleAdSize vungleAdSize, String str2) {
        AbstractC10379bz0.m10865q(str, "placement");
        String adsEndpoint = ConfigManager.INSTANCE.getAdsEndpoint();
        C6132y1 m28084a = m28084a(!ConfigManager.m27610v(), ConfigManager.m27592d());
        C6112u1 c6112u1 = new C6112u1(Uv2.m7483R(str), str2, (Long) null, (String) null, (String) null, (String) null, (C6047h1) null, 250);
        if (vungleAdSize != null) {
            c6112u1.m28043a(new C6131y0(vungleAdSize.getWidth(), vungleAdSize.getHeight()));
        }
        m28084a.m28062a(c6112u1);
        return this.f42260d.m28108a(AbstractC6163h0.m28123d(), adsEndpoint, m28084a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.vungle.ads.internal.network.C6168m m28087a(java.lang.String r17, com.vungle.ads.VungleAdSize r18, com.vungle.ads.VungleCSBData r19, java.lang.String r20) {
        /*
            r16 = this;
            r0 = r16
            java.lang.String r1 = "placement"
            r2 = r17
            p000.AbstractC10379bz0.m10865q(r2, r1)
            com.vungle.ads.internal.ConfigManager r1 = com.vungle.ads.internal.ConfigManager.INSTANCE
            r1.getClass()
            java.lang.String r1 = com.vungle.ads.internal.ConfigManager.m27593e()
            boolean r3 = com.vungle.ads.internal.ConfigManager.m27610v()
            r3 = r3 ^ 1
            boolean r4 = com.vungle.ads.internal.ConfigManager.m27592d()
            com.vungle.ads.internal.model.y1 r3 = r0.m28084a(r3, r4)
            r4 = 0
            if (r19 == 0) goto L9a
            java.util.Map r5 = r19.getExtras()
            if (r5 == 0) goto L73
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L30
            goto L31
        L30:
            r5 = r4
        L31:
            if (r5 == 0) goto L73
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L40:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r5.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            kC0 r7 = p000.QB0.m5934b(r7)
            java.lang.String r9 = "key"
            p000.AbstractC10379bz0.m10865q(r8, r9)
            java.lang.String r9 = "element"
            p000.AbstractC10379bz0.m10865q(r7, r9)
            java.lang.Object r7 = r6.put(r8, r7)
            OB0 r7 = (p000.OB0) r7
            goto L40
        L6d:
            fC0 r5 = new fC0
            r5.<init>(r6)
            goto L74
        L73:
            r5 = r4
        L74:
            com.vungle.ads.internal.model.h1 r6 = new com.vungle.ads.internal.model.h1
            double r7 = r19.getBidFloor()
            int r9 = r19.getPhase()
            boolean r10 = r19.getIsVXWinner()
            java.lang.String r11 = r19.getAuctionId()
            java.lang.String r12 = r19.getCreativeId()
            java.lang.String r13 = r19.getAdUnitId()
            if (r5 == 0) goto L94
            java.lang.String r4 = r5.toString()
        L94:
            r14 = r4
            r6.<init>(r7, r9, r10, r11, r12, r13, r14)
            r14 = r6
            goto L9b
        L9a:
            r14 = r4
        L9b:
            java.util.List r8 = p000.Uv2.m7483R(r2)
            com.vungle.ads.internal.model.u1 r7 = new com.vungle.ads.internal.model.u1
            r13 = 0
            r15 = 122(0x7a, float:1.71E-43)
            r10 = 0
            r11 = 0
            r12 = 0
            r9 = r20
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            if (r18 == 0) goto Lbe
            com.vungle.ads.internal.model.y0 r2 = new com.vungle.ads.internal.model.y0
            int r4 = r18.getWidth()
            int r5 = r18.getHeight()
            r2.<init>(r4, r5)
            r7.m28043a(r2)
        Lbe:
            r3.m28062a(r7)
            com.vungle.ads.internal.network.g0 r2 = r0.f42260d
            java.lang.String r4 = com.vungle.ads.internal.network.AbstractC6163h0.m28123d()
            com.vungle.ads.internal.network.m r1 = r2.m28108a(r4, r1, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.VungleApiClient.m28087a(java.lang.String, com.vungle.ads.VungleAdSize, com.vungle.ads.VungleCSBData, java.lang.String):com.vungle.ads.internal.network.m");
    }

    /* renamed from: a */
    public final C6168m m28086a(C6112u1 c6112u1) {
        C6091q0 c6091q0;
        AbstractC10379bz0.m10865q(c6112u1, "request");
        ConfigManager.INSTANCE.getClass();
        String m27604p = ConfigManager.m27604p();
        if (m27604p == null || m27604p.length() == 0 || (c6091q0 = this.f42264h) == null) {
            return null;
        }
        C6132y1 c6132y1 = new C6132y1(m28082a(false), c6091q0, m28080c(false));
        c6132y1.m28062a(c6112u1);
        C6097r1 m28094b = m28094b(false);
        if (m28094b != null) {
            c6132y1.m28061a(m28094b);
        }
        return this.f42261e.m28114c(AbstractC6163h0.m28123d(), m27604p, c6132y1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
    
        r1 = r0.m28136e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (r1 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0080, code lost:
    
        r1 = java.lang.Integer.valueOf(r1.code());
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.vungle.ads.internal.model.C6094q3 m28083a(java.lang.String r13, java.util.Map r14, java.lang.String r15, com.vungle.ads.internal.network.EnumC6160g r16, com.vungle.ads.internal.util.C6362u r17) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.VungleApiClient.m28083a(java.lang.String, java.util.Map, java.lang.String, com.vungle.ads.internal.network.g, com.vungle.ads.internal.util.u):com.vungle.ads.internal.model.q3");
    }

    /* renamed from: a */
    public final void m28089a(LinkedBlockingQueue linkedBlockingQueue, C5847a0 c5847a0) {
        AbstractC10379bz0.m10865q(linkedBlockingQueue, "metrics");
        AbstractC10379bz0.m10865q(c5847a0, "requestListener");
        ConfigManager.INSTANCE.getClass();
        String m27603o = ConfigManager.m27603o();
        if (m27603o.length() == 0) {
            c5847a0.mo27620a();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            Sdk.SDKMetric.Builder builder = (Sdk.SDKMetric.Builder) it.next();
            builder.setSessionId(((C6269j) this.f42267k.getValue()).m28352d());
            ConfigManager configManager = ConfigManager.INSTANCE;
            String placementReferenceId = builder.getPlacementReferenceId();
            configManager.getClass();
            C6124w3 m27587b = ConfigManager.m27587b(placementReferenceId);
            if (m27587b != null) {
                String m28048c = m27587b.m28048c();
                if (m28048c == null) {
                    m28048c = "";
                }
                builder.setPlacementType(m28048c);
            }
            String m28095b = m28095b();
            if (m28095b != null) {
                builder.setConnectionType(m28095b);
            }
            String m28096c = m28096c();
            if (m28096c != null) {
                builder.setConnectionTypeDetail(m28096c);
            }
            Sdk.SDKMetric sDKMetric = (Sdk.SDKMetric) builder.build();
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Sending Metric: ");
            m17298a.append(sDKMetric.getType());
            AbstractC6363v.m28588b("VungleApiClient", m17298a.toString());
            linkedBlockingQueue2.add(sDKMetric);
        }
        Sdk.MetricBatch metricBatch = (Sdk.MetricBatch) Sdk.MetricBatch.newBuilder().addAllMetrics(linkedBlockingQueue2).build();
        RequestBody.Companion companion = RequestBody.INSTANCE;
        MediaType parse = MediaType.INSTANCE.parse(CommonGatewayClient.HEADER_PROTOBUF);
        byte[] byteArray = metricBatch.toByteArray();
        AbstractC10379bz0.m10864p(byteArray, "batch.toByteArray()");
        this.f42261e.m28115c(AbstractC6163h0.m28123d(), m27603o, RequestBody.Companion.create$default(companion, parse, byteArray, 0, 0, 12, (Object) null)).m28129a(new C6145a0(c5847a0));
    }

    /* renamed from: a */
    public final void m28091a(byte[] bArr, C5957a c5957a) {
        AbstractC10379bz0.m10865q(bArr, "body");
        AbstractC10379bz0.m10865q(c5957a, "onResult");
        ConfigManager.INSTANCE.getClass();
        String m27602n = ConfigManager.m27602n();
        if (m27602n.length() == 0) {
            c5957a.invoke(null);
            return;
        }
        try {
            this.f42261e.m28113b(AbstractC6163h0.m28123d(), m27602n, RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.parse(CommonGatewayClient.HEADER_PROTOBUF), bArr, 0, 0, 12, (Object) null)).m28129a(new C6181z(c5957a));
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleApiClient", "Cannot send ILRD batch", e);
            c5957a.invoke(null);
        }
    }

    /* renamed from: a */
    public final void m28090a(LinkedBlockingQueue linkedBlockingQueue, C6384z c6384z) {
        AbstractC10379bz0.m10865q(linkedBlockingQueue, BackendInternalErrorDeserializer.ERRORS);
        AbstractC10379bz0.m10865q(c6384z, "requestListener");
        ConfigManager.INSTANCE.getClass();
        String m27596h = ConfigManager.m27596h();
        if (m27596h.length() == 0) {
            c6384z.mo27620a();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            Sdk.SDKError.Builder builder = (Sdk.SDKError.Builder) it.next();
            builder.setSessionId(((C6269j) this.f42267k.getValue()).m28352d());
            ConfigManager configManager = ConfigManager.INSTANCE;
            String placementReferenceId = builder.getPlacementReferenceId();
            configManager.getClass();
            C6124w3 m27587b = ConfigManager.m27587b(placementReferenceId);
            if (m27587b != null) {
                String m28048c = m27587b.m28048c();
                if (m28048c == null) {
                    m28048c = "";
                }
                builder.setPlacementType(m28048c);
            }
            String m28095b = m28095b();
            if (m28095b != null) {
                builder.setConnectionType(m28095b);
            }
            String m28096c = m28096c();
            if (m28096c != null) {
                builder.setConnectionTypeDetail(m28096c);
            }
            Sdk.SDKError sDKError = (Sdk.SDKError) builder.build();
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Sending Error: ");
            m17298a.append(sDKError.getReason());
            AbstractC6363v.m28588b("VungleApiClient", m17298a.toString());
            linkedBlockingQueue2.add(sDKError);
        }
        Sdk.SDKErrorBatch sDKErrorBatch = (Sdk.SDKErrorBatch) Sdk.SDKErrorBatch.newBuilder().addAllErrors(linkedBlockingQueue2).build();
        RequestBody.Companion companion = RequestBody.INSTANCE;
        byte[] byteArray = sDKErrorBatch.toByteArray();
        AbstractC10379bz0.m10864p(byteArray, "batch.toByteArray()");
        this.f42261e.m28110a(AbstractC6163h0.m28123d(), m27596h, companion.create(byteArray, MediaType.INSTANCE.parse(CommonGatewayClient.HEADER_PROTOBUF), 0, sDKErrorBatch.toByteArray().length)).m28129a(new C6180y(c6384z));
    }

    /* renamed from: a */
    public final C6089p3 m28081a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        String str = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str, "MANUFACTURER");
        String str2 = Build.MODEL;
        AbstractC10379bz0.m10864p(str2, "MODEL");
        String str3 = Build.VERSION.RELEASE;
        AbstractC10379bz0.m10864p(str3, "RELEASE");
        C6089p3 c6089p3 = new C6089p3(str, str2, str3, AbstractC6197a.m28195a(context), "Amazon".equals(str) ? "amazon" : "android", displayMetrics.widthPixels, displayMetrics.heightPixels, this.f42265i);
        try {
            String m28208j = ((C6199c) this.f42258b).m28208j();
            this.f42265i = m28208j;
            c6089p3.m28020b(m28208j);
            C6143n2 c6143n2 = new C6143n2(Sdk.SDKMetric.SDKMetricType.USER_AGENT_LOAD_DURATION_MS);
            c6143n2.mo28077e();
            ((C6199c) this.f42258b).m28199a(new C6179x(this, c6143n2));
            C6076n0 c6076n0 = this.f42263g;
            if (c6076n0 == null) {
                c6076n0 = ((C6199c) this.f42258b).m28198a();
            }
            this.f42263g = c6076n0;
            return c6089p3;
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Cannot Get UserAgent. Setting Default Device UserAgent.");
            m17298a.append(e.getLocalizedMessage());
            AbstractC6363v.m28588b("VungleApiClient", m17298a.toString());
            return c6089p3;
        }
    }

    /* renamed from: a */
    public final C6132y1 m28084a(boolean z, boolean z2) {
        C6132y1 c6132y1 = new C6132y1(m28082a(false), this.f42264h, m28080c(z2), null, null);
        C6097r1 m28094b = m28094b(z);
        if (m28094b != null) {
            c6132y1.f42238d = m28094b;
        }
        return c6132y1;
    }

    /* renamed from: a */
    public final synchronized C6089p3 m28082a(boolean z) {
        C6089p3 m28011a;
        String str;
        try {
            C6089p3 c6089p3 = this.f42262f;
            if (c6089p3 == null) {
                c6089p3 = m28081a(this.f42257a);
                this.f42262f = c6089p3;
            }
            m28011a = C6089p3.m28011a(c6089p3);
            C6084o3 c6084o3 = new C6084o3();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = this.f42257a.getSystemService("window");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            m28011a.m28014a(displayMetrics.heightPixels);
            m28011a.m28019b(displayMetrics.widthPixels);
            C6076n0 c6076n0 = this.f42263g;
            if (c6076n0 == null) {
                c6076n0 = ((C6199c) this.f42258b).m28198a();
            }
            this.f42263g = c6076n0;
            String m27975a = c6076n0.m27975a();
            C6076n0 c6076n02 = this.f42263g;
            Boolean valueOf = c6076n02 != null ? Boolean.valueOf(c6076n02.m27978b()) : null;
            PrivacyManager.INSTANCE.getClass();
            if (PrivacyManager.m28288e()) {
                if (m27975a != null) {
                    if ("Amazon".equals(Build.MANUFACTURER)) {
                        c6084o3.m27989a(m27975a);
                    } else {
                        c6084o3.m28005f(m27975a);
                    }
                    m28011a.m28017a(m27975a);
                } else {
                    m28011a.m28017a("");
                }
            }
            if (z || !PrivacyManager.m28288e()) {
                m28011a.m28017a((String) null);
                c6084o3.m28005f(null);
                c6084o3.m27989a((String) null);
            }
            boolean z2 = false;
            m28011a.m28016a(AbstractC10379bz0.m10859k(valueOf, Boolean.TRUE) ? 1 : 0);
            if (this.f42266j == null) {
                this.f42266j = this.f42259c.m28189a("isPlaySvcAvailable");
            }
            if (this.f42266j == null) {
                this.f42266j = m28098d();
            }
            Boolean bool = this.f42266j;
            c6084o3.m27990a(bool != null ? bool.booleanValue() : false);
            if (PrivacyManager.m28282a() != 2) {
                String m28200b = ((C6199c) this.f42258b).m28200b();
                if (m28200b != null) {
                    c6084o3.m27995b(m28200b);
                }
                Integer m28201c = ((C6199c) this.f42258b).m28201c();
                if (m28201c != null) {
                    c6084o3.m27987a(Integer.valueOf(m28201c.intValue()));
                }
            }
            Intent registerReceiver = this.f42257a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                int intExtra = registerReceiver.getIntExtra("level", -1);
                int intExtra2 = registerReceiver.getIntExtra("scale", -1);
                if (intExtra > 0 && intExtra2 > 0) {
                    c6084o3.m27985a(intExtra / intExtra2);
                }
                int intExtra3 = registerReceiver.getIntExtra("status", -1);
                if (intExtra3 == -1) {
                    str = "UNKNOWN";
                } else if (intExtra3 != 2 && intExtra3 != 5) {
                    str = "NOT_CHARGING";
                } else {
                    int intExtra4 = registerReceiver.getIntExtra("plugged", -1);
                    if (intExtra4 == 1) {
                        str = "BATTERY_PLUGGED_AC";
                    } else if (intExtra4 == 2) {
                        str = "BATTERY_PLUGGED_USB";
                    } else if (intExtra4 != 4) {
                        str = "BATTERY_PLUGGED_OTHERS";
                    } else {
                        str = "BATTERY_PLUGGED_WIRELESS";
                    }
                }
            } else {
                str = "UNKNOWN";
            }
            c6084o3.m28000c(str);
            c6084o3.m27986a(((C6199c) this.f42258b).m28210l() ? 1 : 0);
            String m28095b = m28095b();
            if (m28095b != null) {
                c6084o3.m28003d(m28095b);
            }
            String m28096c = m28096c();
            if (m28096c != null) {
                c6084o3.m28004e(m28096c);
            }
            c6084o3.m28008i(Locale.getDefault().toString());
            c6084o3.m28007h(Locale.getDefault().getLanguage());
            c6084o3.m28009j(TimeZone.getDefault().getID());
            c6084o3.m27992b(((C6199c) this.f42258b).m28209k());
            c6084o3.m27998c(((C6199c) this.f42258b).m28213o() ? 1 : 0);
            if ("Amazon".equals(Build.MANUFACTURER)) {
                z2 = this.f42257a.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
            } else {
                Object systemService2 = this.f42257a.getSystemService("uimode");
                AbstractC10379bz0.m10863o(systemService2, "null cannot be cast to non-null type android.app.UiModeManager");
                if (((UiModeManager) systemService2).getCurrentModeType() == 4) {
                    z2 = true;
                }
            }
            c6084o3.m27996b(z2);
            this.f42258b.getClass();
            c6084o3.m28001d();
            c6084o3.m27993b(((C6199c) this.f42258b).m28211m() ? 1 : 0);
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.m27608t()) {
                c6084o3.m28002d(Long.valueOf(((C6199c) this.f42258b).m28207i()));
                c6084o3.m27994b(Long.valueOf(((C6199c) this.f42258b).m28206h()));
                c6084o3.m27999c(Long.valueOf(((C6199c) this.f42258b).m28205g()));
                c6084o3.m27988a(Long.valueOf(((C6199c) this.f42258b).m28202d()));
            }
            c6084o3.m28006g(((C6199c) this.f42258b).m28204f());
            m28011a.m28020b(this.f42265i);
            m28011a.m28015a(c6084o3);
        } catch (Throwable th) {
            throw th;
        }
        return m28011a;
    }
}
