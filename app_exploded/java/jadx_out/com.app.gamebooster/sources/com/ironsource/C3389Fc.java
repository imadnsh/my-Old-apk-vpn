package com.ironsource;

import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.C5180t;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Fc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3389Fc {

    /* renamed from: a */
    private final ConcurrentHashMap<String, JSONObject> f28442a;

    /* JADX WARN: Multi-variable type inference failed */
    public C3389Fc() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    private final ConcurrentHashMap<String, JSONObject> m18365a() {
        return this.f28442a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3389Fc) && AbstractC10379bz0.m10859k(this.f28442a, ((C3389Fc) obj).f28442a);
    }

    public int hashCode() {
        return this.f28442a.hashCode();
    }

    public String toString() {
        return "NetworkDataStore(networkDataMap=" + this.f28442a + ")";
    }

    public C3389Fc(ConcurrentHashMap<String, JSONObject> concurrentHashMap) {
        AbstractC10379bz0.m10865q(concurrentHashMap, "networkDataMap");
        this.f28442a = concurrentHashMap;
    }

    /* renamed from: a */
    public final C3389Fc m18366a(ConcurrentHashMap<String, JSONObject> concurrentHashMap) {
        AbstractC10379bz0.m10865q(concurrentHashMap, "networkDataMap");
        return new C3389Fc(concurrentHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C3389Fc m18364a(C3389Fc c3389Fc, ConcurrentHashMap concurrentHashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            concurrentHashMap = c3389Fc.f28442a;
        }
        return c3389Fc.m18366a((ConcurrentHashMap<String, JSONObject>) concurrentHashMap);
    }

    public /* synthetic */ C3389Fc(ConcurrentHashMap concurrentHashMap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ConcurrentHashMap() : concurrentHashMap);
    }

    /* renamed from: a */
    public final void m18369a(C5180t c5180t) {
        AbstractC10379bz0.m10865q(c5180t, "networkData");
        if (!this.f28442a.containsKey(c5180t.m22982a())) {
            this.f28442a.put(c5180t.m22982a(), c5180t.allData());
            return;
        }
        try {
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = this.f28442a;
            String m22982a = c5180t.m22982a();
            JSONObject jSONObject = this.f28442a.get(c5180t.m22982a());
            if (jSONObject == null) {
                jSONObject = IronSourceNetworkBridge.jsonObjectInit();
            }
            concurrentHashMap.put(m22982a, IronSourceUtils.m23029a(jSONObject, c5180t.allData()));
        } catch (Exception e) {
            IronLog.INTERNAL.error("error while merging network data: " + e.getMessage());
        }
    }

    /* renamed from: a */
    public final void m18367a(AbstractAdapter abstractAdapter) {
        AbstractC10379bz0.m10865q(abstractAdapter, C4933c7.f34663U1);
        Set<Map.Entry<String, JSONObject>> entrySet = this.f28442a.entrySet();
        AbstractC10379bz0.m10864p(entrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if (C5141c.m22526a((String) ((Map.Entry) obj).getKey(), abstractAdapter)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            AbstractC10379bz0.m10864p(key, "<get-key>(...)");
            Object value = entry.getValue();
            AbstractC10379bz0.m10864p(value, "<get-value>(...)");
            abstractAdapter.setNetworkData(new C5180t((String) key, (JSONObject) value));
        }
    }

    /* renamed from: a */
    public final void m18368a(AdapterBaseWrapper adapterBaseWrapper) {
        Set<Map.Entry<String, JSONObject>> entrySet = this.f28442a.entrySet();
        AbstractC10379bz0.m10864p(entrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if (C5141c.m22527a((String) ((Map.Entry) obj).getKey(), adapterBaseWrapper)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AdapterBaseInterface adapterBaseInterface = adapterBaseWrapper != null ? adapterBaseWrapper.getAdapterBaseInterface() : null;
            AbstractC10379bz0.m10863o(adapterBaseInterface, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNetworkDataInterface");
            Object key = entry.getKey();
            AbstractC10379bz0.m10864p(key, "<get-key>(...)");
            Object value = entry.getValue();
            AbstractC10379bz0.m10864p(value, "<get-value>(...)");
            ((AdapterNetworkDataInterface) adapterBaseInterface).setNetworkData(new C5180t((String) key, (JSONObject) value));
        }
    }
}
