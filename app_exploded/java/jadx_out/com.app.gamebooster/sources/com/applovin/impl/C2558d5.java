package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.facebook.fbreact.specs.NativeSettingsManagerSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.d5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2558d5 {

    /* renamed from: a */
    protected final C2782l f23952a;

    /* renamed from: b */
    protected final Context f23953b;

    /* renamed from: c */
    protected final SharedPreferences f23954c;

    /* renamed from: d */
    private final Map f23955d = new HashMap();

    /* renamed from: e */
    private final Object f23956e = new Object();

    public C2558d5(C2782l c2782l) {
        this.f23952a = c2782l;
        Context m14609p = C2782l.m14609p();
        this.f23953b = m14609p;
        this.f23954c = m14609p.getSharedPreferences("com.applovin.sdk.1", 0);
        try {
            Class.forName(C2548c5.class.getName());
            Class.forName(AbstractC2833v3.class.getName());
        } catch (Throwable unused) {
        }
        m12104d();
    }

    /* renamed from: d */
    private void m12104d() {
        String m12103b = ((Boolean) C2578f5.m12269a(C2568e5.f24016j, Boolean.FALSE, C2782l.m14609p())).booleanValue() ? "" : m12103b();
        synchronized (this.f23956e) {
            try {
                for (C2548c5 c2548c5 : C2548c5.m11995c()) {
                    try {
                        Object m14655a = this.f23952a.m14655a(m12103b + c2548c5.m11998b(), null, c2548c5.m11996a().getClass(), this.f23954c);
                        if (m14655a != null) {
                            this.f23955d.put(c2548c5.m11998b(), m14655a);
                        }
                    } catch (Throwable th) {
                        C2803p.m15043c(NativeSettingsManagerSpec.NAME, "Unable to load \"" + c2548c5.m11998b() + "\"", th);
                        this.f23952a.m14617E().m14049a(NativeSettingsManagerSpec.NAME, "initSettings", th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public Object m12105a(C2548c5 c2548c5) {
        if (c2548c5 == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        synchronized (this.f23956e) {
            try {
                Object obj = this.f23955d.get(c2548c5.m11998b());
                if (obj == null) {
                    return c2548c5.m11996a();
                }
                return c2548c5.m11997a(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public List m12109b(C2548c5 c2548c5) {
        ArrayList arrayList = new ArrayList(6);
        Iterator it = m12110c(c2548c5).iterator();
        while (it.hasNext()) {
            arrayList.add(MaxAdFormat.formatFromString((String) it.next()));
        }
        return arrayList;
    }

    /* renamed from: c */
    public List m12110c(C2548c5 c2548c5) {
        return CollectionUtils.explode((String) m12105a(c2548c5));
    }

    /* renamed from: e */
    public void m12112e() {
        Boolean bool = (Boolean) C2578f5.m12269a(C2568e5.f24016j, Boolean.FALSE, C2782l.m14609p());
        String m12103b = m12103b();
        synchronized (this.f23956e) {
            try {
                SharedPreferences.Editor edit = this.f23954c.edit();
                for (C2548c5 c2548c5 : C2548c5.m11995c()) {
                    Object obj = this.f23955d.get(c2548c5.m11998b());
                    if (obj != null) {
                        String m11998b = c2548c5.m11998b();
                        this.f23952a.m14662a(m12103b + c2548c5.m11998b(), obj, edit);
                        if (bool.booleanValue()) {
                            this.f23952a.m14662a(m11998b, obj, edit);
                        }
                    }
                }
                if (((Boolean) this.f23952a.m14652a(C2548c5.f23525M6)).booleanValue()) {
                    C2578f5.m12273a(edit);
                } else {
                    edit.apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public boolean m12111c() {
        return this.f23952a.m14700p0().isVerboseLoggingEnabled() || ((Boolean) m12105a(C2548c5.f23718k)).booleanValue();
    }

    /* renamed from: b */
    private String m12103b() {
        return "com.applovin.sdk." + AbstractC2817t7.m15228f(this.f23952a.m14692k0()) + ".";
    }

    /* renamed from: a */
    public void m12107a(C2548c5 c2548c5, Object obj) {
        if (c2548c5 == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        if (obj != null) {
            synchronized (this.f23956e) {
                this.f23955d.put(c2548c5.m11998b(), obj);
            }
            return;
        }
        throw new IllegalArgumentException("No new value specified");
    }

    /* renamed from: a */
    public void m12108a(JSONObject jSONObject) {
        synchronized (this.f23956e) {
            try {
                boolean booleanValue = JsonUtils.getBoolean(jSONObject, C2548c5.f23808u.m11998b(), Boolean.FALSE).booleanValue();
                HashMap hashMap = booleanValue ? new HashMap() : null;
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (next != null && next.length() > 0) {
                        try {
                            C2548c5 m11993a = C2548c5.m11993a(next);
                            if (m11993a != null) {
                                Object m12105a = booleanValue ? m12105a(m11993a) : null;
                                Object m12102a = m12102a(next, jSONObject, m11993a.m11996a());
                                this.f23955d.put(m11993a.m11998b(), m12102a);
                                if (m11993a == C2548c5.f23564R5) {
                                    this.f23955d.put(C2548c5.f23572S5.m11998b(), Long.valueOf(System.currentTimeMillis()));
                                }
                                if (booleanValue && !m12102a.equals(m12105a)) {
                                    hashMap.put(m11993a, m12105a);
                                }
                            }
                        } catch (JSONException e) {
                            C2803p.m15043c(NativeSettingsManagerSpec.NAME, "Unable to parse JSON settingsValues array", e);
                            this.f23952a.m14617E().m14049a(NativeSettingsManagerSpec.NAME, "loadSettingsException", e);
                        } catch (Throwable th) {
                            C2803p.m15043c(NativeSettingsManagerSpec.NAME, "Unable to convert setting object ", th);
                            this.f23952a.m14617E().m14049a(NativeSettingsManagerSpec.NAME, "loadSettingsThrowable", th);
                        }
                    }
                }
                if (booleanValue && hashMap.size() > 0) {
                    C2868z2 c2868z2 = new C2868z2();
                    c2868z2.m15844a("========== UPDATED SETTINGS ==========");
                    for (C2548c5 c2548c5 : hashMap.keySet()) {
                        c2868z2.m15845a(c2548c5.m11998b(), m12105a(c2548c5) + " (" + hashMap.get(c2548c5) + ")");
                    }
                    c2868z2.m15844a("========== END ==========");
                    this.f23952a.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f23952a.m14635Q().m15050a(NativeSettingsManagerSpec.NAME, c2868z2.toString());
                    }
                }
                C2578f5.m12275b(C2568e5.f24016j, (Boolean) m12105a(C2548c5.f23629Z6), C2782l.m14609p());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m12106a() {
        synchronized (this.f23956e) {
            this.f23955d.clear();
        }
        this.f23952a.m14657a(this.f23954c);
    }

    /* renamed from: a */
    private static Object m12102a(String str, JSONObject jSONObject, Object obj) {
        if (obj instanceof Boolean) {
            return Boolean.valueOf(jSONObject.getBoolean(str));
        }
        if (obj instanceof Float) {
            return Float.valueOf((float) jSONObject.getDouble(str));
        }
        if (obj instanceof Double) {
            return Double.valueOf(jSONObject.getDouble(str));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(jSONObject.getInt(str));
        }
        if (obj instanceof Long) {
            return Long.valueOf(jSONObject.getLong(str));
        }
        if (obj instanceof String) {
            return jSONObject.getString(str);
        }
        throw new RuntimeException("SDK Error: unknown value type: " + obj.getClass());
    }
}
