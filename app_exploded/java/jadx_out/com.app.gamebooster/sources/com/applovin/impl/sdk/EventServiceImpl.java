package com.applovin.impl.sdk;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.impl.AbstractC2614j1;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2573f0;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2811t1;
import com.applovin.impl.C2854x6;
import com.applovin.impl.sdk.network.C2800d;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.G20;
import p000.RunnableC1397V5;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class EventServiceImpl implements AppLovinEventService {
    public static final List<String> ALLOW_PRE_INIT_EVENT_TYPES = Arrays.asList("landing", "paused", "resumed", "cf_start", "tos_ok", "gdpr_ok");

    /* renamed from: a */
    private final C2782l f25538a;

    /* renamed from: b */
    private final AtomicBoolean f25539b = new AtomicBoolean();

    /* renamed from: c */
    private final Deque f25540c = new ArrayDeque();

    /* renamed from: d */
    private final Object f25541d = new Object();

    /* renamed from: e */
    private volatile boolean f25542e;

    public EventServiceImpl(C2782l c2782l) {
        this.f25538a = c2782l;
    }

    /* renamed from: c */
    private void m14209c(String str, Map map, Map map2) {
        if (map.containsKey("items")) {
            Object obj = map.get("items");
            if (!(obj instanceof List)) {
                m14203a(str, map, map2, "Invalid 'items' value: expected a list.");
                m14201a("Invalid 'items' value: expected a list.");
                return;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof Map)) {
                    m14203a(str, map, map2, "Invalid element in 'items': expected a map.");
                    m14201a("Invalid element in 'items': expected a map.");
                    return;
                }
            }
        }
        m14203a(str, map, map2, "");
        this.f25538a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25538a, false, AbstractC8323vk.m35202m("track_event:", str), new RunnableC1397V5(this, str, map, map2, 5)), C2609i6.b.OTHER);
    }

    /* renamed from: d */
    private String m14210d() {
        return AbstractC0804Lz.m4595l((String) this.f25538a.m14652a(C2548c5.f23764p0), "4.0/pix", new StringBuilder());
    }

    public void clearTrackedAxonEvents() {
        synchronized (this.f25541d) {
            this.f25540c.clear();
        }
    }

    public List<C2573f0> getTrackedAxonEvents() {
        ArrayList arrayList;
        synchronized (this.f25541d) {
            arrayList = new ArrayList(this.f25540c);
        }
        return arrayList;
    }

    public boolean isAxonEventTracked() {
        return this.f25542e;
    }

    public void maybeTrackAppOpenEvent() {
        if (this.f25539b.compareAndSet(false, true)) {
            this.f25538a.m14621G().trackEvent("landing");
        }
    }

    public String toString() {
        return "EventService{}";
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackCheckout(String str, Map<String, String> map) {
        Map<String, ?> map2 = CollectionUtils.map(map);
        map2.put("transaction_id", str);
        trackEvent(AppLovinEventTypes.USER_COMPLETED_CHECKOUT, map2);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str) {
        trackEvent(str, new HashMap());
    }

    public void trackEventSynchronously(String str) {
        this.f25538a.m14635Q();
        if (C2803p.m15039a()) {
            this.f25538a.m14635Q().m15050a("AppLovinEventService", "Tracking event: \"" + str + "\" synchronously");
        }
        C2811t1 c2811t1 = new C2811t1(str, new HashMap());
        boolean contains = this.f25538a.m14674c(C2548c5.f23853z0).contains(c2811t1.m15093c());
        Map m14198a = m14198a(c2811t1, true, contains);
        HashMap hashMap = new HashMap(c2811t1.m15094d());
        if (((Boolean) this.f25538a.m14652a(C2548c5.f23540O5)).booleanValue() || ((Boolean) this.f25538a.m14652a(C2548c5.f23500J5)).booleanValue()) {
            hashMap.putAll(m14198a);
            m14198a = null;
        }
        this.f25538a.m14686h0().m14950e(C2800d.m14953b().m14993d(m14210d()).m14983a(m14208c()).m14988b(m14198a).m14991c(hashMap).m14984a(m14197a(c2811t1, contains)).m14992c(((Boolean) this.f25538a.m14652a(C2548c5.f23628Z5)).booleanValue()).m14985a(((Boolean) this.f25538a.m14652a(C2548c5.f23814u5)).booleanValue()).m14986a());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        Map<String, ?> map2 = CollectionUtils.map(map);
        try {
            map2.put(AppLovinEventParameters.IN_APP_PURCHASE_DATA, intent.getStringExtra("INAPP_PURCHASE_DATA"));
            map2.put(AppLovinEventParameters.IN_APP_DATA_SIGNATURE, intent.getStringExtra("INAPP_DATA_SIGNATURE"));
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", th);
            this.f25538a.m14617E().m14049a("AppLovinEventService", "trackIAP", th);
        }
        trackEvent("iap", map2);
    }

    /* renamed from: a */
    private void m14202a(String str, Map map) {
        boolean contains = ALLOW_PRE_INIT_EVENT_TYPES.contains(str);
        this.f25538a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25538a, contains, "submitTrackEventPostback", new G20(this, str, map, contains, 0)), C2609i6.b.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14207b(String str, Map map, Map map2) {
        Map map3 = CollectionUtils.map("AppLovin-Event", str);
        map3.put("AppLovin-SDK-Name", "AppLovin-MAX");
        C2800d.b m14994d = C2800d.m14953b().m14993d(m14205b()).m14983a(m14196a()).m14984a(map3).m14991c(m14199a(str, map, map2)).m14985a(((Boolean) this.f25538a.m14652a(C2548c5.f23814u5)).booleanValue()).m14982a(AbstractC2870z4.a.m15871a(((Integer) this.f25538a.m14652a(C2548c5.f23468F5)).intValue())).m14994d(false);
        if (this.f25538a.m14710u0().m12941c()) {
            m14994d.m14988b(CollectionUtils.map("axon_test_code", "1"));
        }
        this.f25538a.m14686h0().m14950e(m14994d.m14986a());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str, Map<String, ?> map) {
        trackEvent(str, map, new HashMap());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str, Map<String, ?> map, Map<String, Object> map2) {
        if (TextUtils.isEmpty(str)) {
            m14201a("Unable to track empty event");
        } else if (this.f25538a.m14674c(C2548c5.f23423A0).contains(str)) {
            m14209c(str, map, map2);
        } else {
            m14202a(str, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14204a(String str, Map map, boolean z) {
        C2811t1 c2811t1 = new C2811t1(str, map);
        boolean contains = this.f25538a.m14674c(C2548c5.f23853z0).contains(c2811t1.m15093c());
        Map m14198a = m14198a(c2811t1, false, contains);
        HashMap hashMap = new HashMap(c2811t1.m15094d());
        if (((Boolean) this.f25538a.m14652a(C2548c5.f23540O5)).booleanValue() || ((Boolean) this.f25538a.m14652a(C2548c5.f23500J5)).booleanValue()) {
            hashMap.putAll(m14198a);
            m14198a = null;
        }
        this.f25538a.m14686h0().m14950e(C2800d.m14953b().m14993d(m14210d()).m14983a(m14208c()).m14984a(m14197a(c2811t1, contains)).m14988b(m14198a).m14991c(hashMap).m14992c(((Boolean) this.f25538a.m14652a(C2548c5.f23628Z5)).booleanValue()).m14985a(((Boolean) this.f25538a.m14652a(C2548c5.f23814u5)).booleanValue()).m14994d(z).m14982a(AbstractC2870z4.a.m15871a(((Integer) this.f25538a.m14652a(C2548c5.f23460E5)).intValue())).m14986a());
    }

    /* renamed from: b */
    private String m14205b() {
        return AbstractC0804Lz.m4595l((String) this.f25538a.m14652a(C2548c5.f23782r0), "v1/app", new StringBuilder());
    }

    /* renamed from: c */
    private String m14208c() {
        return AbstractC0804Lz.m4595l((String) this.f25538a.m14652a(C2548c5.f23773q0), "4.0/pix", new StringBuilder());
    }

    /* renamed from: a */
    private void m14201a(String str) {
        C2803p.m15046h("AppLovinEventService", str);
        if (AbstractC2817t7.m15214c(this.f25538a)) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    private Map m14198a(C2811t1 c2811t1, boolean z, boolean z2) {
        Map m14801a = this.f25538a.m14612B().m14801a((Map) null, z, false);
        m14801a.put("event_id", c2811t1.m15092b());
        m14801a.put("ts", Long.toString(c2811t1.m15091a()));
        if (z2) {
            m14801a.put("event", c2811t1.m15093c());
        } else {
            m14801a.put("event", "postinstall");
            m14801a.put("sub_event", c2811t1.m15093c());
        }
        return AbstractC2817t7.m15163a(m14801a);
    }

    /* renamed from: a */
    private Map m14197a(C2811t1 c2811t1, boolean z) {
        HashMap hashMap = new HashMap();
        if (z) {
            hashMap.put("AppLovin-Event", c2811t1.m15093c());
            return hashMap;
        }
        hashMap.put("AppLovin-Event", "postinstall");
        hashMap.put("AppLovin-Sub-Event", c2811t1.m15093c());
        return hashMap;
    }

    /* renamed from: a */
    private Map m14199a(String str, Map map, Map map2) {
        HashMap hashMap = new HashMap();
        C2811t1 c2811t1 = new C2811t1(str, map);
        hashMap.put("id", c2811t1.m15092b());
        hashMap.put("name", c2811t1.m15093c());
        hashMap.put("data", c2811t1.m15094d());
        hashMap.put("timestamp", AbstractC2614j1.m12715a(c2811t1.m15091a()));
        Map m14794H = this.f25538a.m14612B().m14794H();
        hashMap.put("app_info", m14794H);
        hashMap.put("device_info", this.f25538a.m14612B().m14808p());
        CollectionUtils.putObjectToStringIfValid("dedupe_id", map2.get("dedupe_id"), hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("connectEventKey", this.f25538a.m14703r());
        CollectionUtils.putStringIfValid("eventId", this.f25538a.m14619F(), hashMap2);
        hashMap2.put("version", AppLovinSdk.VERSION);
        hashMap2.put("sdk_key", this.f25538a.m14692k0());
        hashMap2.put("platform", this.f25538a.m14612B().m14793A());
        if (((Boolean) this.f25538a.m14652a(C2548c5.f23562R3)).booleanValue()) {
            CollectionUtils.putStringIfValid("art", this.f25538a.m14705s(), hashMap2);
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("firstVisitTs", m14794H.get("ia_v2"));
        hashMap3.put("lastVisitTs", m14794H.get("last_launch_ms"));
        hashMap3.put("visitCount", m14794H.get("app_launch_count"));
        hashMap3.put("currentVisitStartTs", m14794H.get("alts_ms"));
        hashMap2.put("visitInfo", hashMap3);
        hashMap.put("axon", hashMap2);
        return hashMap;
    }

    /* renamed from: a */
    private void m14203a(String str, Map map, Map map2, String str2) {
        C2573f0 c2573f0 = new C2573f0(str, map, map2, str2);
        synchronized (this.f25541d) {
            try {
                if (this.f25540c.size() == ((Integer) this.f25538a.m14652a(C2548c5.f23431B0)).intValue()) {
                    this.f25540c.pollLast();
                }
                this.f25540c.addFirst(c2573f0);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25542e = true;
    }

    /* renamed from: a */
    private String m14196a() {
        return AbstractC0804Lz.m4595l((String) this.f25538a.m14652a(C2548c5.f23791s0), "v1/app", new StringBuilder());
    }
}
