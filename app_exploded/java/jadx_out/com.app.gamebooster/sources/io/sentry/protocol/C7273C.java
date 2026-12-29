package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.AbstractMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.C */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7273C implements InterfaceC6831M0 {

    /* renamed from: a */
    public List f48942a;

    /* renamed from: b */
    public AbstractMap f48943b;

    /* renamed from: c */
    public Boolean f48944c;

    /* renamed from: d */
    public EnumC7272B f48945d;

    /* renamed from: e */
    public ConcurrentHashMap f48946e;

    public C7273C(List list) {
        this.f48942a = list;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f48942a != null) {
            interfaceC7263p1.mo30639l("frames").mo30647u(iLogger, this.f48942a);
        }
        if (this.f48943b != null) {
            interfaceC7263p1.mo30639l("registers").mo30647u(iLogger, this.f48943b);
        }
        if (this.f48944c != null) {
            interfaceC7263p1.mo30639l("snapshot").mo30648v(this.f48944c);
        }
        if (this.f48945d != null) {
            interfaceC7263p1.mo30639l("instruction_addr_adjustment").mo30647u(iLogger, this.f48945d);
        }
        ConcurrentHashMap concurrentHashMap = this.f48946e;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48946e, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
