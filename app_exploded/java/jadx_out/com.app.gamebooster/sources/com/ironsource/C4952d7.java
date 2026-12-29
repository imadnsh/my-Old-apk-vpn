package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AI0;

/* renamed from: com.ironsource.d7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4952d7 {

    /* renamed from: a */
    private final InterfaceC3528N7 f34851a;

    /* renamed from: b */
    private final ConcurrentHashMap<String, Object> f34852b;

    /* renamed from: c */
    private final AtomicBoolean f34853c;

    /* renamed from: d */
    private final AtomicBoolean f34854d;

    /* renamed from: com.ironsource.d7$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f34855a;

        public a(Context context) {
            this.f34855a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C4952d7.this.m21424e(this.f34855a);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            C4952d7.this.f34853c.set(false);
        }
    }

    /* renamed from: com.ironsource.d7$b */
    public static class b {

        /* renamed from: a */
        static volatile C4952d7 f34857a = new C4952d7(0);

        private b() {
        }
    }

    public /* synthetic */ C4952d7(int i) {
        this();
    }

    /* renamed from: d */
    private void m21423d(Context context) {
        if (context == null || this.f34854d.getAndSet(true)) {
            return;
        }
        m21419a("auid", this.f34851a.mo19138e(context));
        m21419a(C4933c7.f34604B, this.f34851a.mo19152l());
        m21419a(C4933c7.f34732t, this.f34851a.mo19161q());
        m21419a(C4933c7.f34616F, this.f34851a.mo19139f());
        m21419a(C4933c7.f34720p, this.f34851a.mo19122L(context));
        String adQualitySdkVersion = AdQualityBridge.getAdQualitySdkVersion();
        if (!TextUtils.isEmpty(adQualitySdkVersion)) {
            m21419a(C4933c7.f34651Q1, adQualitySdkVersion);
        }
        String mo19145i = this.f34851a.mo19145i();
        if (mo19145i != null) {
            m21419a(C4933c7.f34619G, mo19145i.replaceAll("[^0-9/.]", ""));
            m21419a(C4933c7.f34628J, mo19145i);
        }
        m21419a(C4933c7.f34675a, String.valueOf(this.f34851a.mo19137e()));
        String mo19170v = this.f34851a.mo19170v(context);
        if (!TextUtils.isEmpty(mo19170v)) {
            m21419a(C4933c7.f34692f1, mo19170v);
        }
        String m19837e = C3647U1.m19837e(context);
        if (!TextUtils.isEmpty(m19837e)) {
            m21419a(C4933c7.f34717o, m19837e);
        }
        String mo19166s = this.f34851a.mo19166s(context);
        if (!TextUtils.isEmpty(mo19166s)) {
            m21419a(C4933c7.f34742w0, mo19166s);
        }
        m21419a(C4933c7.f34690f, context.getPackageName());
        m21419a("mem", String.valueOf(this.f34851a.mo19164r(context)));
        m21419a(C4933c7.f34679b0, C4933c7.f34706k0);
        m21419a(C4933c7.f34682c0, Long.valueOf(C3647U1.m19838f(context)));
        m21419a(C4933c7.f34676a0, Long.valueOf(C3647U1.m19835d(context)));
        m21419a(C4933c7.f34684d, C3647U1.m19831b(context));
        m21419a(C4933c7.f34643O, Integer.valueOf(C5047i4.m21997f(context)));
        m21419a(C4933c7.f34671Y, C5047i4.m21998g(context));
        m21419a("platform", "android");
        m21419a(C4933c7.f34750z, this.f34851a.mo19168t());
        m21419a("mThreshold", this.f34851a.mo19126a(this.f34851a.mo19158o(context)));
        m21419a(C4933c7.f34697h0, AI0.f141e.toString());
        m21426a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m21424e(Context context) {
        if (context == null) {
            return;
        }
        try {
            String mo19119I = this.f34851a.mo19119I(context);
            if (!TextUtils.isEmpty(mo19119I)) {
                m21419a(C4933c7.f34710l1, mo19119I);
            }
            String mo19134c = this.f34851a.mo19134c(context);
            if (TextUtils.isEmpty(mo19134c)) {
                return;
            }
            m21419a(C4933c7.f34729s, Boolean.valueOf(Boolean.parseBoolean(mo19134c)));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: f */
    private void m21425f(Context context) {
        if (context == null) {
            return;
        }
        m21418a(context);
        String mo19174z = this.f34851a.mo19174z(context);
        if (!TextUtils.isEmpty(mo19174z)) {
            m21419a(C4933c7.f34677a1, mo19174z);
        } else if (m21420a(C4933c7.f34677a1)) {
            m21431b(C4933c7.f34677a1);
        }
        m21419a(C4933c7.f34686d1, this.f34851a.mo19147j(context));
        String mo19136d = this.f34851a.mo19136d(context);
        if (!TextUtils.isEmpty(mo19136d)) {
            m21419a("lang", mo19136d.toUpperCase(Locale.getDefault()));
        }
        m21419a(C4933c7.f34726r, this.f34851a.mo19112B(context));
        String mo19135d = this.f34851a.mo19135d();
        if (!TextUtils.isEmpty(mo19135d)) {
            m21419a("tz", mo19135d);
        }
        String m22084b = C5066j4.m22084b(context);
        if (!TextUtils.isEmpty(m22084b) && !m22084b.equals("none")) {
            m21419a(C4933c7.f34702j, m22084b);
        }
        String m22087d = C5066j4.m22087d(context);
        if (!TextUtils.isEmpty(m22087d)) {
            m21419a(C4933c7.f34705k, m22087d);
        }
        m21419a("vpn", Boolean.valueOf(C5066j4.m22088e(context)));
        String mo19118H = this.f34851a.mo19118H(context);
        if (!TextUtils.isEmpty(mo19118H)) {
            m21419a("icc", mo19118H);
        }
        int mo19167t = this.f34851a.mo19167t(context);
        if (mo19167t >= 0) {
            m21419a(C4933c7.f34749y1, Integer.valueOf(mo19167t));
        }
        m21419a(C4933c7.f34752z1, this.f34851a.mo19171w(context));
        m21419a(C4933c7.f34603A1, this.f34851a.mo19117G(context));
        m21419a(C4933c7.f34700i0, Float.valueOf(this.f34851a.mo19116F(context)));
        m21419a(C4933c7.f34711m, String.valueOf(this.f34851a.mo19143h()));
        m21419a(C4933c7.f34652R, Integer.valueOf(this.f34851a.mo19149k()));
        m21419a(C4933c7.f34649Q, Integer.valueOf(this.f34851a.mo19132c()));
        m21419a(C4933c7.f34716n1, String.valueOf(this.f34851a.mo19124a()));
        m21419a(C4933c7.f34740v1, String.valueOf(this.f34851a.mo19153m()));
        m21419a("mcc", Integer.valueOf(C5047i4.m21993b(context)));
        m21419a("mnc", Integer.valueOf(C5047i4.m21994c(context)));
        m21419a(C4933c7.f34658T, Boolean.valueOf(this.f34851a.mo19148j()));
        m21419a(C4933c7.f34693g, Boolean.valueOf(this.f34851a.mo19114D(context)));
        m21419a(C4933c7.f34696h, Integer.valueOf(this.f34851a.mo19115E(context)));
        m21419a(C4933c7.f34678b, Boolean.valueOf(this.f34851a.mo19140f(context)));
        m21419a(C4933c7.f34631K, Boolean.valueOf(this.f34851a.mo19146i(context)));
        m21419a("rt", Boolean.valueOf(this.f34851a.mo19160p()));
        m21419a(C4933c7.f34673Z, String.valueOf(this.f34851a.mo19163r()));
        m21419a(C4933c7.f34687e, Integer.valueOf(this.f34851a.mo19151l(context)));
        m21419a(C4933c7.f34719o1, Boolean.valueOf(this.f34851a.mo19120J(context)));
        m21419a(C4933c7.f34681c, this.f34851a.mo19155n(context));
        m21419a(C4933c7.f34685d0, this.f34851a.mo19165s());
        C5448z c5448z = new C5448z(C4957dc.m21521o0().mo20265s());
        HashMap hashMap = new HashMap();
        c5448z.mo24683a(hashMap);
        m21419a(C4933c7.f34659T0, hashMap);
        m21419a(C4933c7.f34634L, ConfigFile.getConfigFile().getPluginType());
        m21419a(C4933c7.f34637M, ConfigFile.getConfigFile().getPluginVersion());
        m21419a(C4933c7.f34640N, ConfigFile.getConfigFile().getPluginFrameworkVersion());
    }

    /* renamed from: c */
    public void m21433c(Context context) {
        try {
            m21423d(context);
            m21425f(context);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    private C4952d7() {
        this.f34853c = new AtomicBoolean(false);
        this.f34854d = new AtomicBoolean(false);
        this.f34851a = C4957dc.m21521o0().mo20255a();
        this.f34852b = new ConcurrentHashMap<>();
    }

    /* renamed from: b */
    public static C4952d7 m21421b() {
        return b.f34857a;
    }

    /* renamed from: a */
    public void m21429a(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                if (map.containsKey(str)) {
                    m21419a(str, map.get(str));
                }
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: b */
    public void m21432b(String str, Object obj) {
        m21419a(str, obj);
    }

    /* renamed from: b */
    public void m21431b(String str) {
        if (str == null) {
            return;
        }
        try {
            this.f34852b.remove(str);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: b */
    public JSONObject m21430b(Context context) throws JSONException {
        m21425f(context);
        return new JSONObject(C4993f7.m21710a(this.f34852b));
    }

    /* renamed from: a */
    public void m21427a(String str, JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        try {
            Object obj = this.f34852b.get(str);
            if (!(obj instanceof JSONArray)) {
                m21419a(str, (Object) jSONArray);
                return;
            }
            JSONArray jSONArray2 = (JSONArray) obj;
            for (int i = 0; i < jSONArray.length(); i++) {
                jSONArray2.put(jSONArray.get(i));
            }
            m21419a(str, (Object) jSONArray2);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    public void m21428a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Object obj = this.f34852b.get(str);
            if (!(obj instanceof JSONObject)) {
                m21419a(str, (Object) jSONObject);
                return;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
            }
            m21419a(str, (Object) jSONObject2);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    private void m21419a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof Boolean) {
                obj = Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
            }
            this.f34852b.put(str, obj);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    private boolean m21420a(String str) {
        return str != null && this.f34852b.containsKey(str);
    }

    /* renamed from: a */
    private void m21418a(Context context) {
        if (this.f34853c.get()) {
            return;
        }
        try {
            this.f34853c.set(true);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(context));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            this.f34853c.set(false);
        }
    }

    /* renamed from: a */
    public void m21426a() {
        HashMap hashMap = new HashMap(C5189n1.m23087a());
        String mo18551a = C3465Jg.f28785a.mo18551a();
        if (mo18551a != null) {
            HashMap hashMap2 = new HashMap();
            Map map = (Map) hashMap.get(C4933c7.f34666V1);
            if (map != null) {
                hashMap2.putAll(map);
            }
            hashMap2.put("sdk", mo18551a);
            hashMap.put(C4933c7.f34666V1, hashMap2);
        }
        if (hashMap.isEmpty()) {
            return;
        }
        m21432b(C4933c7.f34657S1, hashMap);
    }
}
