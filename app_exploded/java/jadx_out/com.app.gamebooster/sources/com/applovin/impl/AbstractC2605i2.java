package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adjust.sdk.Constants;
import com.applovin.impl.C2595h2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.OutputStream;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC8432xM;
import p000.RunnableC12808qs1;
import p000.RunnableC1397V5;

/* renamed from: com.applovin.impl.i2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2605i2 {

    /* renamed from: g */
    private static volatile ExecutorService f24403g;

    /* renamed from: a */
    protected final C2782l f24405a;

    /* renamed from: b */
    protected final C2803p f24406b;

    /* renamed from: c */
    private final C2595h2.b f24407c;

    /* renamed from: d */
    private final Map f24408d = AbstractC8432xM.m35727m();

    /* renamed from: e */
    private final Set f24409e = Collections.synchronizedSet(new HashSet());

    /* renamed from: f */
    private static final int f24402f = (int) TimeUnit.SECONDS.toMillis(30);

    /* renamed from: h */
    private static final Object f24404h = new Object();

    /* renamed from: com.applovin.impl.i2$a */
    public class a implements ThreadFactory {

        /* renamed from: com.applovin.impl.i2$a$a, reason: collision with other inner class name */
        public class C8611a implements Thread.UncaughtExceptionHandler {
            public C8611a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                AbstractC2605i2.this.f24405a.m14635Q();
                if (C2803p.m15039a()) {
                    AbstractC2605i2.this.f24405a.m14635Q().m15051a("HealthEventsReporter", "Caught unhandled exception", th);
                }
            }
        }

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:health_events_reporter");
            thread.setDaemon(true);
            thread.setPriority(((Integer) AbstractC2605i2.this.f24405a.m14652a(C2548c5.f23566S)).intValue());
            thread.setUncaughtExceptionHandler(new C8611a());
            return thread;
        }
    }

    public AbstractC2605i2(C2782l c2782l, C2595h2.b bVar) {
        this.f24405a = c2782l;
        this.f24406b = c2782l.m14635Q();
        this.f24407c = bVar;
        m12549a();
    }

    /* renamed from: c */
    private void m12561c(C2595h2 c2595h2, List list) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        if (c2595h2.m12483a() == C2595h2.b.AD || c2595h2.m12483a() == C2595h2.b.MEDIATED_AD || c2595h2.m12483a() == C2595h2.b.USER_SESSION || !AbstractC2817t7.m15182a(((Integer) this.f24405a.m14652a(C2548c5.f23430B)).intValue())) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            try {
                httpURLConnection = (HttpURLConnection) m12547a(c2595h2, map).openConnection();
                try {
                    int i = f24402f;
                    httpURLConnection.setConnectTimeout(i);
                    httpURLConnection.setReadTimeout(i);
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setAllowUserInteraction(false);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setDoOutput(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("AppLovin-Event-Type", c2595h2.m12484b());
                    int httpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                    if (C2803p.m15039a()) {
                        this.f24406b.m15050a("HealthEventsReporter", c2595h2.m12484b() + " reported with code " + httpUrlConnectionGetResponseCode + " and extra parameters " + map);
                    }
                    this.f24408d.put(c2595h2, Long.valueOf(System.currentTimeMillis()));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (C2803p.m15039a()) {
                            this.f24406b.m15055d("HealthEventsReporter", "Failed to report " + c2595h2.m12484b() + " with extra parameters " + map, th);
                        }
                        AbstractC2817t7.m15181a(httpURLConnection, this.f24405a);
                    } finally {
                        AbstractC2817t7.m15181a(httpURLConnection, this.f24405a);
                    }
                }
            } catch (Throwable th3) {
                httpURLConnection = null;
                th = th3;
            }
        }
    }

    /* renamed from: d */
    public void m12568d(C2595h2 c2595h2, Map map) {
        m12567a(c2595h2, map, 0L);
    }

    /* renamed from: a */
    private void m12549a() {
        if (f24403g != null) {
            return;
        }
        synchronized (f24404h) {
            try {
                if (f24403g != null) {
                    return;
                }
                f24403g = Executors.newFixedThreadPool(1, new a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    private void m12562d(C2595h2 c2595h2, List list) {
        String str = (String) this.f24405a.m14652a(C2548c5.f23438C);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        double m12482a = c2595h2.m12482a(this.f24405a);
        if (AbstractC2817t7.m15182a(m12482a)) {
            if (((Boolean) this.f24405a.m14652a(C2548c5.f23486I)).booleanValue()) {
                m12552a(str, c2595h2, m12548a(c2595h2, m12482a, list));
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f24403g.execute(new RunnableC1397V5(this, str, c2595h2, m12548a(c2595h2, m12482a, Collections.singletonList((Map) it.next())), 29));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m12552a(String str, C2595h2 c2595h2, JSONObject jSONObject) {
        byte[] bytes;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            URL url = new URL(str);
            bytes = jSONObject.toString().getBytes(Constants.ENCODING);
            httpURLConnection = (HttpURLConnection) url.openConnection();
        } catch (Throwable th) {
            th = th;
        }
        try {
            int i = f24402f;
            httpURLConnection.setConnectTimeout(i);
            httpURLConnection.setReadTimeout(i);
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setFixedLengthStreamingMode(bytes.length);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("AppLovin-Event-Type", c2595h2.m12484b());
            OutputStream urlConnectionGetOutputStream = AppLovinNetworkBridge.urlConnectionGetOutputStream(httpURLConnection);
            urlConnectionGetOutputStream.write(bytes);
            urlConnectionGetOutputStream.close();
            int httpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
            if (C2803p.m15039a()) {
                this.f24406b.m15050a("HealthEventsReporter", c2595h2.m12484b() + " reported with code " + httpUrlConnectionGetResponseCode);
            }
            this.f24408d.put(c2595h2, Long.valueOf(System.currentTimeMillis()));
            AbstractC2817t7.m15181a(httpURLConnection, this.f24405a);
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            try {
                if (C2803p.m15039a()) {
                    this.f24406b.m15055d("HealthEventsReporter", "Failed to report " + c2595h2.m12484b(), th);
                }
            } finally {
                AbstractC2817t7.m15181a(httpURLConnection2, this.f24405a);
            }
        }
    }

    /* renamed from: a */
    public void m12563a(C2595h2 c2595h2, String str) {
        m12564a(c2595h2, str, new HashMap());
    }

    /* renamed from: a */
    public void m12564a(C2595h2 c2595h2, String str, Map map) {
        map.put("source", str);
        m12568d(c2595h2, map);
    }

    /* renamed from: a */
    public void m12565a(C2595h2 c2595h2, String str, Map map, String str2) {
        if (!StringUtils.isValidString(str2) || this.f24409e.add(str2)) {
            map.put("source", str);
            m12564a(c2595h2, str, map);
        }
    }

    /* renamed from: a */
    public void m12567a(C2595h2 c2595h2, Map map, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        m12566a(c2595h2, arrayList, j);
    }

    /* renamed from: a */
    public void m12566a(C2595h2 c2595h2, List list, long j) {
        if (m12554a(c2595h2, j)) {
            return;
        }
        try {
            f24403g.execute(new RunnableC12808qs1(this, c2595h2, list, 23));
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f24406b.m15055d("HealthEventsReporter", "Failed to report " + c2595h2.m12484b() + " with extra parameters collection " + list, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m12556b(C2595h2 c2595h2, List list) {
        if (AppLovinSdkUtils.isEmulator()) {
            return;
        }
        if (C2803p.m15039a()) {
            this.f24406b.m15050a("HealthEventsReporter", "Reporting " + c2595h2.m12484b() + " with extra parameters collection " + list);
        }
        if (this.f24407c != c2595h2.m12483a()) {
            AbstractC2644m1.m12970a("Health event " + c2595h2.m12484b() + " category: " + c2595h2.m12483a() + " does not match the reporter category: " + this.f24407c, new Object[0]);
        }
        m12561c(c2595h2, list);
        m12562d(c2595h2, list);
    }

    /* renamed from: c */
    private Map m12560c(C2595h2 c2595h2, Map map) {
        HashMap hashMap = new HashMap(map);
        if (c2595h2 == C2595h2.f24289b1) {
            hashMap.remove(AdaptyInstallationStatusTypeAdapterFactory.DETAILS);
        }
        return hashMap;
    }

    /* renamed from: a */
    private URL m12547a(C2595h2 c2595h2, Map map) {
        StringBuilder sb = new StringBuilder("https://ms.applovin.com/1.0/sdk/error?");
        Iterator it = m12555b(c2595h2, map).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String encode = URLEncoder.encode((String) entry.getKey(), Constants.ENCODING);
            String encode2 = URLEncoder.encode((String) entry.getValue(), Constants.ENCODING);
            sb.append(encode);
            sb.append("=");
            sb.append(encode2);
            if (it.hasNext()) {
                sb.append(C5126m4.j.f36035c);
            }
        }
        return new URL(sb.toString());
    }

    /* renamed from: b */
    private Map m12555b(C2595h2 c2595h2, Map map) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", c2595h2.m12484b());
        if (c2595h2 == C2595h2.f24281X0 || c2595h2 == C2595h2.f24279W0 || c2595h2 == C2595h2.f24325n1 || c2595h2 == C2595h2.f24319l1) {
            if (((Boolean) this.f24405a.m14652a(C2548c5.f23831w4)).booleanValue()) {
                CollectionUtils.putStringIfValid("wvvc", String.valueOf(AbstractC2745r8.m14015d()), hashMap);
                CollectionUtils.putStringIfValid("wvv", AbstractC2745r8.m14014c(), hashMap);
                CollectionUtils.putStringIfValid("wvpn", AbstractC2745r8.m14011b(), hashMap);
            }
            CollectionUtils.putStringIfValid("oglv", this.f24405a.m14612B().m14797L(), hashMap);
        }
        Map m14799O = this.f24405a.m14612B().m14799O();
        hashMap.put("platform", String.valueOf(m14799O.get("platform")));
        hashMap.put("country_code", String.valueOf(m14799O.get("country_code")));
        hashMap.put("cc", this.f24405a.m14713w().getCountryCode());
        hashMap.put("applovin_random_token", this.f24405a.m14690j0());
        hashMap.put("compass_random_token", this.f24405a.m14711v());
        hashMap.put(C4933c7.f34604B, Build.MODEL);
        hashMap.put("brand", Build.MANUFACTURER);
        hashMap.put("brand_name", Build.BRAND);
        hashMap.put("hardware", Build.HARDWARE);
        hashMap.put("revision", Build.DEVICE);
        hashMap.put(C4933c7.f34616F, Build.VERSION.RELEASE);
        hashMap.put("api_level", String.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("sdk_version", String.valueOf(AppLovinSdk.VERSION));
        CollectionUtils.putStringIfValid("ad_review_sdk_version", C2612j.m12675b(), hashMap);
        hashMap.put(C4933c7.f34735u, (String) this.f24405a.m14652a(C2548c5.f23799t));
        m12559b(hashMap);
        m12553a(hashMap);
        if (map != null) {
            hashMap.putAll(m12560c(c2595h2, map));
        }
        return hashMap;
    }

    /* renamed from: a */
    private JSONObject m12548a(C2595h2 c2595h2, double d, List list) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putLong(jSONObject, "ts_ms", System.currentTimeMillis());
        if (c2595h2 == C2595h2.f24281X0 || c2595h2 == C2595h2.f24279W0 || c2595h2 == C2595h2.f24325n1 || c2595h2 == C2595h2.f24319l1) {
            if (((Boolean) this.f24405a.m14652a(C2548c5.f23831w4)).booleanValue()) {
                JsonUtils.putStringIfValid(jSONObject, "wvvc", String.valueOf(AbstractC2745r8.m14015d()));
                JsonUtils.putStringIfValid(jSONObject, "wvv", AbstractC2745r8.m14014c());
                JsonUtils.putStringIfValid(jSONObject, "wvpn", AbstractC2745r8.m14011b());
            }
            JsonUtils.putStringIfValid(jSONObject, "oglv", this.f24405a.m14612B().m14797L());
        }
        JSONObject jSONObject2 = new JSONObject();
        Map m14799O = this.f24405a.m14612B().m14799O();
        JsonUtils.putObject(jSONObject2, "platform", m14799O.get("platform"));
        JsonUtils.putObject(jSONObject2, C4933c7.f34616F, m14799O.get(C4933c7.f34616F));
        JsonUtils.putObject(jSONObject2, "api_level", String.valueOf(m14799O.get("api_level")));
        JsonUtils.putObject(jSONObject2, "brand", m14799O.get("brand"));
        JsonUtils.putObject(jSONObject2, C4933c7.f34604B, m14799O.get(C4933c7.f34604B));
        JsonUtils.putObject(jSONObject2, "brand_name", m14799O.get("brand_name"));
        JsonUtils.putObject(jSONObject2, "hardware", m14799O.get("hardware"));
        JsonUtils.putObject(jSONObject2, "revision", m14799O.get("revision"));
        JsonUtils.putObject(jSONObject2, "country_code", m14799O.get("country_code"));
        JsonUtils.putObject(jSONObject2, "cc", this.f24405a.m14713w().getCountryCode());
        JsonUtils.putObject(jSONObject2, "applovin_random_token", this.f24405a.m14690j0());
        JsonUtils.putObject(jSONObject2, "compass_random_token", this.f24405a.m14711v());
        JsonUtils.putObject(jSONObject2, "art", StringUtils.emptyIfNull(this.f24405a.m14705s()));
        JsonUtils.putObject(jSONObject2, "ad_review_sdk_version", StringUtils.emptyIfNull(C2612j.m12675b()));
        Map m14794H = this.f24405a.m14612B().m14794H();
        JsonUtils.putObject(jSONObject2, "sdk_version", m14794H.get("sdk_version"));
        JsonUtils.putObject(jSONObject2, "plugin_version", this.f24405a.m14652a(C2548c5.f23578T3));
        JsonUtils.putObject(jSONObject2, "app_version", m14794H.get("app_version"));
        JsonUtils.putObject(jSONObject2, C5126m4.i.f35952Y, m14794H.get(C5126m4.i.f35952Y));
        JsonUtils.putObject(jSONObject2, "app_version_code", String.valueOf(m14794H.get("app_version_code")));
        JsonUtils.putObject(jSONObject2, "first_install", Boolean.toString(Boolean.TRUE.equals((Boolean) m14794H.get("first_install_v2"))));
        JsonUtils.putObject(jSONObject2, C4933c7.f34735u, this.f24405a.m14652a(C2548c5.f23799t));
        JsonUtils.putObject(jSONObject2, "mediation_provider", this.f24405a.m14647X());
        SessionTracker m14699o0 = this.f24405a.m14699o0();
        JsonUtils.putObject(jSONObject2, "app_state", m14699o0.getCurrentApplicationState().m14223b());
        JsonUtils.putObject(jSONObject2, "app_state_duration_ms", Long.valueOf(m14699o0.getCurrentApplicationStateDurationMillis()));
        JsonUtils.putObject(jSONObject2, AnalyticsEventTypeAdapter.SESSION_ID, m14699o0.getSessionId());
        JsonUtils.putObject(jSONObject2, "session_duration_ms", Long.valueOf(System.currentTimeMillis() - C2782l.m14608o()));
        JsonUtils.putObject(jSONObject, "shared_fields", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            JSONObject jSONObject3 = new JSONObject();
            JsonUtils.putDouble(jSONObject3, "ts_ms", System.currentTimeMillis());
            JsonUtils.putString(jSONObject3, "type", c2595h2.m12484b());
            JsonUtils.putDouble(jSONObject3, "weight", d);
            JsonUtils.putString(jSONObject3, "level", "DEBUG");
            m12553a(map);
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) map);
            jSONArray.put(jSONObject3);
        }
        JsonUtils.putObject(jSONObject, "events", jSONArray);
        return jSONObject;
    }

    /* renamed from: b */
    private void m12559b(Map map) {
        PackageInfo m15144a = AbstractC2817t7.m15144a(C2782l.m14609p(), 0);
        map.put(C5126m4.i.f35952Y, C2782l.m14609p().getPackageName());
        map.put("app_version", m15144a != null ? m15144a.versionName : "");
        map.put("app_version_code", String.valueOf(m15144a != null ? m15144a.versionCode : 0));
    }

    /* renamed from: a */
    private void m12553a(Map map) {
        if (map == null) {
            return;
        }
        Object m15021a = this.f24405a.m14626J().m15021a();
        Long m15028c = this.f24405a.m14626J().m15028c();
        if (m15021a instanceof AbstractC2770b) {
            map.put("fs_ad_network", "AppLovin");
            map.put("fs_ad_creative_id", Long.toString(((AbstractC2770b) m15021a).getAdIdNumber()));
            map.put("fs_ad_memory_usage", m15028c != null ? m15028c.toString() : "Error");
        } else {
            if (m15021a instanceof AbstractC2546c3) {
                AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) m15021a;
                map.put("fs_ad_network", abstractC2546c3.getNetworkName());
                map.put("fs_ad_creative_id", abstractC2546c3.getCreativeId());
                map.put("fs_ad_memory_usage", m15028c != null ? m15028c.toString() : "Error");
                return;
            }
            map.put("fs_ad_network", "None");
            map.put("fs_ad_creative_id", "None");
            map.put("fs_ad_memory_usage", "None");
        }
    }

    /* renamed from: a */
    private boolean m12554a(C2595h2 c2595h2, long j) {
        Long l = (Long) this.f24408d.get(c2595h2);
        return System.currentTimeMillis() - (l != null ? l.longValue() : -1L) < j;
    }
}
