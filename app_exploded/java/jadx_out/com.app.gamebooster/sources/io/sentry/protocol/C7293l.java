package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7293l implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49072a;

    /* renamed from: b */
    public String f49073b;

    /* renamed from: c */
    public String f49074c;

    /* renamed from: d */
    public ConcurrentHashMap f49075d;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49072a != null) {
            interfaceC7263p1.mo30639l("city").mo30640n(this.f49072a);
        }
        if (this.f49073b != null) {
            interfaceC7263p1.mo30639l("country_code").mo30640n(this.f49073b);
        }
        if (this.f49074c != null) {
            interfaceC7263p1.mo30639l("region").mo30640n(this.f49074c);
        }
        ConcurrentHashMap concurrentHashMap = this.f49075d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49075d, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
