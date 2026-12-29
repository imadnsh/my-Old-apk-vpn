package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.C2598h5;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC8432xM;
import p000.RunnableC11393iA2;

/* renamed from: com.applovin.impl.u5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2825u5 extends AbstractRunnableC2695n5 {

    /* renamed from: j */
    private static JSONObject f26032j;

    /* renamed from: k */
    private static final Object f26033k = new Object();

    /* renamed from: l */
    private static final Map f26034l = AbstractC8432xM.m35727m();

    /* renamed from: g */
    private final C2566e3 f26035g;

    /* renamed from: h */
    private final Context f26036h;

    /* renamed from: i */
    private final b f26037i;

    /* renamed from: com.applovin.impl.u5$b */
    public interface b {
        /* renamed from: a */
        void mo13289a(JSONArray jSONArray);
    }

    /* renamed from: com.applovin.impl.u5$c */
    public static class c implements C2598h5.a, Runnable {

        /* renamed from: a */
        private final b f26038a;

        /* renamed from: b */
        private final Object f26039b;

        /* renamed from: c */
        private int f26040c;

        /* renamed from: d */
        private final AtomicBoolean f26041d;

        /* renamed from: e */
        private final Collection f26042e;

        /* renamed from: f */
        private final C2782l f26043f;

        /* renamed from: g */
        private final C2803p f26044g;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26041d.compareAndSet(false, true)) {
                m15294a();
            }
        }

        private c(int i, b bVar, C2782l c2782l) {
            this.f26040c = i;
            this.f26038a = bVar;
            this.f26043f = c2782l;
            this.f26044g = c2782l.m14635Q();
            this.f26039b = new Object();
            this.f26042e = new ArrayList(i);
            this.f26041d = new AtomicBoolean();
        }

        @Override // com.applovin.impl.C2598h5.a
        /* renamed from: a */
        public void mo12513a(C2598h5 c2598h5) {
            boolean z;
            synchronized (this.f26039b) {
                this.f26042e.add(c2598h5);
                int i = this.f26040c - 1;
                this.f26040c = i;
                z = i < 1;
            }
            if (z && this.f26041d.compareAndSet(false, true)) {
                if (AbstractC2817t7.m15235i() && ((Boolean) this.f26043f.m14652a(C2548c5.f23542P)).booleanValue()) {
                    this.f26043f.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f26043f, "handleSignalCollectionCompleted", new RunnableC2495D(this, 2)), C2609i6.b.MEDIATION);
                } else {
                    m15294a();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m15294a() {
            ArrayList arrayList;
            synchronized (this.f26039b) {
                arrayList = new ArrayList(this.f26042e);
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2598h5 c2598h5 = (C2598h5) it.next();
                try {
                    JSONObject jSONObject = new JSONObject();
                    C2608i5 m12511f = c2598h5.m12511f();
                    jSONObject.put("name", m12511f.m13572c());
                    jSONObject.put("class", m12511f.m13568b());
                    jSONObject.put("adapter_version", c2598h5.m12506a());
                    jSONObject.put("sdk_version", c2598h5.m12509d());
                    JSONObject jSONObject2 = new JSONObject();
                    MaxError m12508c = c2598h5.m12508c();
                    if (m12508c != null) {
                        jSONObject2.put("error_message", m12508c.getMessage());
                    } else {
                        jSONObject2.put("signal", c2598h5.m12510e());
                    }
                    jSONObject2.put("signal_collection_time_ms", c2598h5.m12507b());
                    jSONObject2.put("is_cached", c2598h5.m12512g());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (C2803p.m15039a()) {
                        this.f26044g.m15050a("TaskCollectSignals", "Collected signal from " + m12511f);
                    }
                } catch (JSONException e) {
                    if (C2803p.m15039a()) {
                        this.f26044g.m15051a("TaskCollectSignals", "Failed to create signal data", e);
                    }
                    this.f26043f.m14617E().m14049a("TaskCollectSignals", "createSignalsData", e);
                }
            }
            m15296a(jSONArray);
        }

        /* renamed from: a */
        private void m15296a(JSONArray jSONArray) {
            b bVar = this.f26038a;
            if (bVar != null) {
                bVar.mo13289a(jSONArray);
            }
        }
    }

    public C2825u5(C2566e3 c2566e3, Context context, C2782l c2782l, b bVar) {
        super("TaskCollectSignals", c2782l);
        this.f26035g = c2566e3;
        this.f26036h = context;
        this.f26037i = bVar;
    }

    /* renamed from: a */
    private void m15288a(JSONArray jSONArray, JSONObject jSONObject) {
        c cVar = new c(jSONArray.length(), this.f26037i, this.f25138a);
        this.f25138a.m14706s0().m12643a(new C2854x6(this.f25138a, "timeoutCollectSignal", cVar), C2609i6.b.TIMEOUT, ((Long) this.f25138a.m14652a(AbstractC2833v3.f26161I7)).longValue());
        for (int i = 0; i < jSONArray.length(); i++) {
            m15286a(new C2608i5(this.f26035g, jSONArray.getJSONObject(i), jSONObject, this.f25138a), cVar);
        }
    }

    /* renamed from: b */
    private void m15292b(JSONArray jSONArray, JSONObject jSONObject) {
        Set set = (Set) f26034l.get(this.f26035g.m12138b());
        if (set == null || set.isEmpty()) {
            m15287a("No signal providers found for ad unit: " + this.f26035g.m12138b(), (Throwable) null);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", null))) {
                jSONArray2.put(jSONObject2);
            }
        }
        m15288a(jSONArray2, jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        try {
            synchronized (f26033k) {
                jSONArray = JsonUtils.getJSONArray(f26032j, "signal_providers", null);
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                if (f26034l.size() > 0) {
                    m15292b(jSONArray, f26032j);
                    return;
                } else {
                    m15288a(jSONArray, f26032j);
                    return;
                }
            }
            if (C2803p.m15039a()) {
                this.f25140c.m15057k(this.f25139b, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");
            }
            JSONObject jSONObject = new JSONObject((String) this.f25138a.m14654a(C2568e5.f23992F, JsonUtils.EMPTY_JSON));
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                if (f26034l.size() > 0) {
                    m15292b(jSONArray2, jSONObject);
                    return;
                } else {
                    m15288a(jSONArray2, jSONObject);
                    return;
                }
            }
            m15287a("No signal providers found", (Throwable) null);
        } catch (InterruptedException e) {
            m15287a("Failed to wait for signals", e);
            this.f25138a.m14617E().m14049a("TaskCollectSignals", "waitForSignals", e);
        } catch (JSONException e2) {
            m15287a("Failed to parse signals JSON", e2);
            this.f25138a.m14617E().m14049a("TaskCollectSignals", "parseSignalsJSON", e2);
        } catch (Throwable th) {
            m15287a("Failed to collect signals", th);
            this.f25138a.m14617E().m14049a("TaskCollectSignals", "collectSignals", th);
        }
    }

    /* renamed from: a */
    private void m15286a(C2608i5 c2608i5, C2598h5.a aVar) {
        if (c2608i5.m13594r()) {
            AppLovinSdkUtils.runOnUiThread(new RunnableC11393iA2(this, c2608i5, aVar, 12));
        } else {
            this.f25138a.m14650Z().collectSignal(c2608i5, this.f26036h, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m15291b(C2608i5 c2608i5, C2598h5.a aVar) {
        this.f25138a.m14650Z().collectSignal(c2608i5, this.f26036h, aVar);
    }

    /* renamed from: a */
    private void m15287a(String str, Throwable th) {
        if (C2803p.m15039a()) {
            this.f25140c.m15051a(this.f25139b, "No signals collected: " + str, th);
        }
        b bVar = this.f26037i;
        if (bVar != null) {
            bVar.mo13289a(new JSONArray());
        }
    }

    /* renamed from: a */
    public static void m15289a(JSONObject jSONObject) {
        synchronized (f26033k) {
            f26032j = jSONObject;
        }
    }

    /* renamed from: a */
    public static void m15290a(JSONObject jSONObject, C2782l c2782l) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    f26034l.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, null)));
                }
            }
        } catch (JSONException e) {
            C2803p.m15043c("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e);
            c2782l.m14617E().m14049a("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e);
        }
    }
}
