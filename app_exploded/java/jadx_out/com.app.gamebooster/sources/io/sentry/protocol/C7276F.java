package io.sentry.protocol;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.sentry.AbstractC6879Y1;
import io.sentry.AbstractC7162e;
import io.sentry.C7161d3;
import io.sentry.C7180g3;
import io.sentry.C7185h3;
import io.sentry.C7417w2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.config.AbstractC7152a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000.O02;

/* renamed from: io.sentry.protocol.F */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7276F extends AbstractC6879Y1 implements InterfaceC6831M0 {

    /* renamed from: p */
    public String f48959p;

    /* renamed from: q */
    public Double f48960q;

    /* renamed from: r */
    public Double f48961r;

    /* renamed from: s */
    public final ArrayList f48962s;

    /* renamed from: t */
    public final HashMap f48963t;

    /* renamed from: u */
    public C7417w2 f48964u;

    /* renamed from: v */
    public ConcurrentHashMap f48965v;

    public C7276F(ArrayList arrayList, HashMap hashMap, C7417w2 c7417w2) {
        Double valueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        ArrayList arrayList2 = new ArrayList();
        this.f48962s = arrayList2;
        HashMap hashMap2 = new HashMap();
        this.f48963t = hashMap2;
        this.f48959p = "";
        this.f48960q = valueOf;
        this.f48961r = null;
        arrayList2.addAll(arrayList);
        hashMap2.putAll(hashMap);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f48963t.putAll(((C7310z) it.next()).f49179l);
        }
        this.f48964u = c7417w2;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f48959p != null) {
            interfaceC7263p1.mo30639l("transaction").mo30640n(this.f48959p);
        }
        interfaceC7263p1.mo30639l("start_timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(this.f48960q.doubleValue()));
        if (this.f48961r != null) {
            interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(this.f48961r.doubleValue()));
        }
        ArrayList arrayList = this.f48962s;
        if (!arrayList.isEmpty()) {
            interfaceC7263p1.mo30639l("spans").mo30647u(iLogger, arrayList);
        }
        interfaceC7263p1.mo30639l("type").mo30640n("transaction");
        HashMap hashMap = this.f48963t;
        if (!hashMap.isEmpty()) {
            interfaceC7263p1.mo30639l("measurements").mo30647u(iLogger, hashMap);
        }
        interfaceC7263p1.mo30639l("transaction_info").mo30647u(iLogger, this.f48964u);
        AbstractC7152a.m31027O(this, interfaceC7263p1, iLogger);
        ConcurrentHashMap concurrentHashMap = this.f48965v;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48965v, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }

    public C7276F(C7161d3 c7161d3) {
        super(c7161d3.f48666a);
        this.f48962s = new ArrayList();
        this.f48963t = new HashMap();
        C7180g3 c7180g3 = c7161d3.f48667b;
        this.f48960q = Double.valueOf(c7180g3.f48741a.mo30442d() / 1.0E9d);
        this.f48961r = Double.valueOf(c7180g3.f48741a.mo30441c(c7180g3.f48742b) / 1.0E9d);
        this.f48959p = c7161d3.f48670e;
        Iterator it = c7161d3.f48668c.iterator();
        while (it.hasNext()) {
            C7180g3 c7180g32 = (C7180g3) it.next();
            Boolean bool = Boolean.TRUE;
            O02 o02 = c7180g32.f48743c.f48762d;
            if (bool.equals(o02 == null ? null : (Boolean) o02.f10593a)) {
                this.f48962s.add(new C7310z(c7180g32));
            }
        }
        C7286e c7286e = this.f47584b;
        c7286e.mo31168m(c7161d3.f48681p);
        C7185h3 c7185h3 = c7180g3.f48743c;
        ConcurrentHashMap concurrentHashMap = c7180g3.f48751k;
        C7185h3 c7185h32 = new C7185h3(c7185h3.f48759a, c7185h3.f48760b, c7185h3.f48761c, c7185h3.f48763e, c7185h3.f48764f, c7185h3.f48762d, c7185h3.f48765g, c7185h3.f48767i);
        for (Map.Entry entry : c7185h3.f48766h.entrySet()) {
            m30654b((String) entry.getKey(), (String) entry.getValue());
        }
        if (concurrentHashMap != null) {
            for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (str != null) {
                    if (value == null) {
                        c7185h32.f48768j.remove(str);
                    } else {
                        c7185h32.f48768j.put(str, value);
                    }
                }
            }
        }
        C7291j featureFlags = c7185h3.f48772n.getFeatureFlags();
        if (featureFlags != null) {
            for (C7290i c7290i : featureFlags.f49063a) {
                String str2 = "flag.evaluation." + c7290i.f49060a;
                Boolean valueOf = Boolean.valueOf(c7290i.f49061b);
                if (str2 != null) {
                    c7185h32.f48768j.put(str2, valueOf);
                }
            }
        }
        c7286e.mo31179x(c7185h32);
        this.f48964u = new C7417w2(c7161d3.f48679n.apiName(), 1);
    }
}
