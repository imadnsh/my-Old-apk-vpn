package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7303s implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49136a;

    /* renamed from: b */
    public ConcurrentHashMap f49137b;

    /* renamed from: c */
    public Integer f49138c;

    /* renamed from: d */
    public Long f49139d;

    /* renamed from: e */
    public Object f49140e;

    /* renamed from: f */
    public ConcurrentHashMap f49141f;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49136a != null) {
            interfaceC7263p1.mo30639l("cookies").mo30640n(this.f49136a);
        }
        if (this.f49137b != null) {
            interfaceC7263p1.mo30639l("headers").mo30647u(iLogger, this.f49137b);
        }
        if (this.f49138c != null) {
            interfaceC7263p1.mo30639l("status_code").mo30647u(iLogger, this.f49138c);
        }
        if (this.f49139d != null) {
            interfaceC7263p1.mo30639l("body_size").mo30647u(iLogger, this.f49139d);
        }
        if (this.f49140e != null) {
            interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f49140e);
        }
        ConcurrentHashMap concurrentHashMap = this.f49141f;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49141f, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
