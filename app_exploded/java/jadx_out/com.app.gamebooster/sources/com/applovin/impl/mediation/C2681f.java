package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2644m1;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2703o3;
import com.applovin.impl.C2706o6;
import com.applovin.impl.C2715p5;
import com.applovin.impl.C2852x4;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.C10502cl2;

/* renamed from: com.applovin.impl.mediation.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2681f {

    /* renamed from: a */
    private final C2782l f25038a;

    /* renamed from: b */
    private final C2803p f25039b;

    /* renamed from: c */
    private final AtomicBoolean f25040c = new AtomicBoolean();

    /* renamed from: d */
    private final Set f25041d = new HashSet();

    /* renamed from: e */
    private final Object f25042e = new Object();

    /* renamed from: f */
    private final JSONArray f25043f = new JSONArray();

    /* renamed from: g */
    private final LinkedHashMap f25044g = new LinkedHashMap();

    /* renamed from: h */
    private final Object f25045h = new Object();

    /* renamed from: i */
    private final Map f25046i = new HashMap();

    /* renamed from: j */
    private final Map f25047j = new HashMap();

    /* renamed from: k */
    private final Object f25048k = new Object();

    /* renamed from: l */
    private List f25049l;

    public C2681f(C2782l c2782l) {
        this.f25038a = c2782l;
        this.f25039b = c2782l.m14635Q();
    }

    /* renamed from: a */
    public void m13363a(Activity activity) {
        if (this.f25040c.compareAndSet(false, true)) {
            String str = (String) this.f25038a.m14653a(C2568e5.f23993G);
            if (StringUtils.isValidString(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    List<C2703o3> m13356a = m13356a(JsonUtils.getJSONArray(jSONObject, this.f25038a.m14710u0().m12941c() ? "test_mode_auto_init_adapters" : "auto_init_adapters", new JSONArray()), jSONObject);
                    this.f25049l = m13356a;
                    for (C2703o3 c2703o3 : m13356a) {
                        this.f25046i.put(c2703o3.m13568b(), c2703o3);
                    }
                    long parseLong = StringUtils.parseLong(this.f25038a.m14700p0().getExtraParameters().get("adapter_initialization_delay_ms"), -1L);
                    C2715p5 c2715p5 = new C2715p5(m13356a, activity, this.f25038a);
                    if (parseLong > 0) {
                        this.f25038a.m14706s0().m12643a(c2715p5, C2609i6.b.MEDIATION, parseLong);
                    } else {
                        this.f25038a.m14706s0().m12641a(c2715p5);
                    }
                } catch (JSONException e) {
                    if (C2803p.m15039a()) {
                        this.f25039b.m15051a("MediationAdapterInitializationManager", "Failed to parse auto-init adapters JSON", e);
                    }
                    AbstractC2644m1.m12971a((Throwable) e);
                }
            }
        }
    }

    /* renamed from: c */
    public boolean m13368c() {
        return this.f25040c.get();
    }

    /* renamed from: c */
    private void m13359c(C2703o3 c2703o3) {
        String m13568b = c2703o3.m13568b();
        synchronized (this.f25042e) {
            try {
                if (this.f25041d.contains(m13568b)) {
                    return;
                }
                this.f25041d.add(m13568b);
                this.f25038a.m14637R().m12568d(C2595h2.f24303g0, AbstractC2615j2.m12718a(c2703o3));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public JSONArray m13366b() {
        JSONArray shallowCopy;
        synchronized (this.f25045h) {
            shallowCopy = JsonUtils.shallowCopy(this.f25043f);
        }
        return shallowCopy;
    }

    /* renamed from: b */
    public boolean m13367b(C2703o3 c2703o3) {
        boolean containsKey;
        synchronized (this.f25045h) {
            containsKey = this.f25044g.containsKey(c2703o3.m13568b());
        }
        return containsKey;
    }

    /* renamed from: a */
    public C2852x4 m13360a(C2703o3 c2703o3, Activity activity) {
        C2703o3 m13355a = m13355a(c2703o3);
        if (m13355a == null) {
            return C2852x4.m15659a("AdapterInitialization:" + c2703o3.m13572c(), MaxAdapter.InitializationStatus.DOES_NOT_APPLY);
        }
        String m13568b = c2703o3.m13568b();
        synchronized (this.f25048k) {
            try {
                C2852x4 c2852x4 = (C2852x4) this.f25047j.get(m13568b);
                if (c2852x4 != null) {
                    boolean z = m13355a.m13593q() && c2852x4.m15681e();
                    boolean m15675a = c2852x4.m15675a();
                    if (!z && !m15675a) {
                        return c2852x4;
                    }
                }
                C2852x4 c2852x42 = new C2852x4("AdapterInitialization:" + c2703o3.m13572c());
                this.f25047j.put(m13568b, c2852x42);
                C2683h m13371a = this.f25038a.m14643V().m13371a(m13355a);
                if (m13371a == null) {
                    c2852x42.m15671a("Adapter implementation not found");
                    return c2852x42;
                }
                if (C2803p.m15039a()) {
                    this.f25039b.m15054d("MediationAdapterInitializationManager", "Initializing adapter " + m13355a);
                }
                m13359c(m13355a);
                m13371a.m13433a(MaxAdapterParametersImpl.m13062a(m13355a), activity, new C10502cl2(c2852x42, 11));
                C2706o6.m13614a(m13355a.m13589m(), c2852x42, "The adapter (" + c2703o3.m13572c() + ") timed out initializing", "MediationAdapterInitializationManager", this.f25038a);
                return c2852x42;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m13357a(C2852x4 c2852x4, MaxAdapter.InitializationStatus initializationStatus, String str) {
        if (initializationStatus != null && initializationStatus != MaxAdapter.InitializationStatus.INITIALIZING) {
            if (initializationStatus == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE) {
                c2852x4.m15671a(str);
                return;
            } else {
                c2852x4.m15676b(initializationStatus);
                return;
            }
        }
        AbstractC2644m1.m12970a("Adapters should never report a null or INITIALIZING status.", new Object[0]);
        c2852x4.m15671a("Adapter reported INITIALIZING");
    }

    /* renamed from: a */
    private C2703o3 m13355a(C2703o3 c2703o3) {
        List<C2703o3> list;
        if (((Boolean) this.f25038a.m14652a(AbstractC2833v3.f26160H8)).booleanValue()) {
            C2703o3 c2703o32 = (C2703o3) this.f25046i.get(c2703o3.m13568b());
            return c2703o32 != null ? c2703o32 : c2703o3;
        }
        if (!this.f25038a.m14710u0().m12941c() || (list = this.f25049l) == null) {
            return c2703o3;
        }
        for (C2703o3 c2703o33 : list) {
            if (c2703o33.m13568b().equals(c2703o3.m13568b())) {
                return c2703o33;
            }
        }
        return null;
    }

    /* renamed from: a */
    public Integer m13361a(String str) {
        Integer num;
        synchronized (this.f25045h) {
            num = (Integer) this.f25044g.get(str);
        }
        return num;
    }

    /* renamed from: a */
    public Set m13362a() {
        HashSet hashSet;
        synchronized (this.f25045h) {
            hashSet = new HashSet(this.f25044g.keySet());
        }
        return hashSet;
    }

    /* renamed from: a */
    public void m13364a(C2703o3 c2703o3, long j, MaxAdapter.InitializationStatus initializationStatus, String str) {
        boolean m13367b;
        if (initializationStatus == null || initializationStatus == MaxAdapter.InitializationStatus.INITIALIZING) {
            return;
        }
        synchronized (this.f25045h) {
            try {
                m13367b = m13367b(c2703o3);
                if (!m13367b) {
                    this.f25044g.put(c2703o3.m13568b(), Integer.valueOf(initializationStatus.getCode()));
                    JSONObject jSONObject = new JSONObject();
                    JsonUtils.putString(jSONObject, "class", c2703o3.m13568b());
                    JsonUtils.putString(jSONObject, "init_status", String.valueOf(initializationStatus.getCode()));
                    JsonUtils.putLong(jSONObject, "init_time_ms", j);
                    JsonUtils.putString(jSONObject, "error_message", JSONObject.quote(str));
                    this.f25043f.put(jSONObject);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m13367b) {
            return;
        }
        this.f25038a.m14659a(c2703o3);
        this.f25038a.m14650Z().processAdapterInitializationPostback(c2703o3, j, initializationStatus, str);
        this.f25038a.m14709u().m14549a(initializationStatus, c2703o3.m13568b());
    }

    /* renamed from: a */
    private List m13356a(JSONArray jSONArray, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(new C2703o3(Collections.EMPTY_MAP, JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null), jSONObject, this.f25038a));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m13365a(MaxAdapter.InitializationStatus initializationStatus) {
        synchronized (this.f25045h) {
            this.f25044g.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", Integer.valueOf(initializationStatus.getCode()));
        }
        this.f25038a.m14709u().m14549a(initializationStatus, "com.applovin.mediation.adapters.AppLovinMediationAdapter");
    }
}
