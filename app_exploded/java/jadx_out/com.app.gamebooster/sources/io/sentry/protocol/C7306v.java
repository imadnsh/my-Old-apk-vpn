package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;

/* renamed from: io.sentry.protocol.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7306v implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49152a;

    /* renamed from: b */
    public String f49153b;

    /* renamed from: c */
    public String f49154c;

    /* renamed from: d */
    public Long f49155d;

    /* renamed from: e */
    public C7273C f49156e;

    /* renamed from: f */
    public C7296o f49157f;

    /* renamed from: g */
    public HashMap f49158g;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49152a != null) {
            interfaceC7263p1.mo30639l("type").mo30640n(this.f49152a);
        }
        if (this.f49153b != null) {
            interfaceC7263p1.mo30639l("value").mo30640n(this.f49153b);
        }
        if (this.f49154c != null) {
            interfaceC7263p1.mo30639l("module").mo30640n(this.f49154c);
        }
        if (this.f49155d != null) {
            interfaceC7263p1.mo30639l("thread_id").mo30645s(this.f49155d);
        }
        if (this.f49156e != null) {
            interfaceC7263p1.mo30639l("stacktrace").mo30647u(iLogger, this.f49156e);
        }
        if (this.f49157f != null) {
            interfaceC7263p1.mo30639l("mechanism").mo30647u(iLogger, this.f49157f);
        }
        HashMap hashMap = this.f49158g;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49158g.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
