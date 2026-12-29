package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7297p implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49101a;

    /* renamed from: b */
    public String f49102b;

    /* renamed from: c */
    public List f49103c;

    /* renamed from: d */
    public ConcurrentHashMap f49104d;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49101a != null) {
            interfaceC7263p1.mo30639l("formatted").mo30640n(this.f49101a);
        }
        if (this.f49102b != null) {
            interfaceC7263p1.mo30639l("message").mo30640n(this.f49102b);
        }
        List list = this.f49103c;
        if (list != null && !list.isEmpty()) {
            interfaceC7263p1.mo30639l("params").mo30647u(iLogger, this.f49103c);
        }
        ConcurrentHashMap concurrentHashMap = this.f49104d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49104d, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
