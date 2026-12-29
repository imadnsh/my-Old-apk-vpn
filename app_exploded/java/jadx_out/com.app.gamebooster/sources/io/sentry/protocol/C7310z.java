package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.C7180g3;
import io.sentry.C7185h3;
import io.sentry.C7226j3;
import io.sentry.EnumC7236l3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.AbstractC7386b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7310z implements InterfaceC6831M0 {

    /* renamed from: a */
    public final Double f49168a;

    /* renamed from: b */
    public final Double f49169b;

    /* renamed from: c */
    public final C7307w f49170c;

    /* renamed from: d */
    public final C7226j3 f49171d;

    /* renamed from: e */
    public final C7226j3 f49172e;

    /* renamed from: f */
    public final String f49173f;

    /* renamed from: g */
    public final String f49174g;

    /* renamed from: h */
    public final EnumC7236l3 f49175h;

    /* renamed from: i */
    public final String f49176i;

    /* renamed from: j */
    public final Map f49177j;

    /* renamed from: k */
    public Map f49178k;

    /* renamed from: l */
    public final Map f49179l;

    /* renamed from: m */
    public ConcurrentHashMap f49180m;

    public C7310z(Double d, Double d2, C7307w c7307w, C7226j3 c7226j3, C7226j3 c7226j32, String str, String str2, EnumC7236l3 enumC7236l3, String str3, Map map, Map map2, Map map3) {
        this.f49168a = d;
        this.f49169b = d2;
        this.f49170c = c7307w;
        this.f49171d = c7226j3;
        this.f49172e = c7226j32;
        this.f49173f = str;
        this.f49174g = str2;
        this.f49175h = enumC7236l3;
        this.f49176i = str3;
        this.f49177j = map;
        this.f49179l = map2;
        this.f49178k = map3;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("start_timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(this.f49168a.doubleValue()));
        Double d = this.f49169b;
        if (d != null) {
            interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(d.doubleValue()));
        }
        interfaceC7263p1.mo30639l("trace_id").mo30647u(iLogger, this.f49170c);
        interfaceC7263p1.mo30639l("span_id").mo30647u(iLogger, this.f49171d);
        C7226j3 c7226j3 = this.f49172e;
        if (c7226j3 != null) {
            interfaceC7263p1.mo30639l("parent_span_id").mo30647u(iLogger, c7226j3);
        }
        interfaceC7263p1.mo30639l("op").mo30640n(this.f49173f);
        String str = this.f49174g;
        if (str != null) {
            interfaceC7263p1.mo30639l("description").mo30640n(str);
        }
        EnumC7236l3 enumC7236l3 = this.f49175h;
        if (enumC7236l3 != null) {
            interfaceC7263p1.mo30639l("status").mo30647u(iLogger, enumC7236l3);
        }
        String str2 = this.f49176i;
        if (str2 != null) {
            interfaceC7263p1.mo30639l("origin").mo30647u(iLogger, str2);
        }
        Map map = this.f49177j;
        if (!map.isEmpty()) {
            interfaceC7263p1.mo30639l("tags").mo30647u(iLogger, map);
        }
        if (this.f49178k != null) {
            interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f49178k);
        }
        Map map2 = this.f49179l;
        if (!map2.isEmpty()) {
            interfaceC7263p1.mo30639l("measurements").mo30647u(iLogger, map2);
        }
        ConcurrentHashMap concurrentHashMap = this.f49180m;
        if (concurrentHashMap != null) {
            for (String str3 : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49180m, str3, interfaceC7263p1, str3, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }

    public C7310z(C7180g3 c7180g3) {
        ConcurrentHashMap concurrentHashMap = c7180g3.f48751k;
        C7185h3 c7185h3 = c7180g3.f48743c;
        this.f49174g = c7185h3.f48764f;
        this.f49173f = c7185h3.f48763e;
        this.f49171d = c7185h3.f48760b;
        this.f49172e = c7185h3.f48761c;
        this.f49170c = c7185h3.f48759a;
        this.f49175h = c7185h3.f48765g;
        this.f49176i = c7185h3.f48767i;
        ConcurrentHashMap m31276q = AbstractC7386b.m31276q(c7185h3.f48766h);
        this.f49177j = m31276q == null ? new ConcurrentHashMap() : m31276q;
        ConcurrentHashMap m31276q2 = AbstractC7386b.m31276q(c7180g3.f48752l);
        this.f49179l = m31276q2 == null ? new ConcurrentHashMap() : m31276q2;
        this.f49169b = c7180g3.f48742b == null ? null : Double.valueOf(c7180g3.f48741a.mo30441c(r2) / 1.0E9d);
        this.f49168a = Double.valueOf(c7180g3.f48741a.mo30442d() / 1.0E9d);
        this.f49178k = concurrentHashMap;
        C7291j featureFlags = c7185h3.f48772n.getFeatureFlags();
        if (featureFlags != null) {
            if (this.f49178k == null) {
                this.f49178k = new HashMap();
            }
            for (C7290i c7290i : featureFlags.f49063a) {
                this.f49178k.put("flag.evaluation." + c7290i.f49060a, Boolean.valueOf(c7290i.f49061b));
            }
        }
    }
}
