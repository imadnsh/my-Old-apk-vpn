package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7309y implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49164a;

    /* renamed from: b */
    public String f49165b;

    /* renamed from: c */
    public String f49166c;

    /* renamed from: d */
    public ConcurrentHashMap f49167d;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49164a != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(this.f49164a);
        }
        if (this.f49165b != null) {
            interfaceC7263p1.mo30639l("version").mo30640n(this.f49165b);
        }
        if (this.f49166c != null) {
            interfaceC7263p1.mo30639l("raw_description").mo30640n(this.f49166c);
        }
        ConcurrentHashMap concurrentHashMap = this.f49167d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49167d, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
