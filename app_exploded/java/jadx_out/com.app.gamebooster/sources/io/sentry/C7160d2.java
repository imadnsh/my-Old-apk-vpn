package io.sentry;

import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import java.util.Date;
import java.util.HashMap;

/* renamed from: io.sentry.d2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7160d2 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final C7307w f48661a;

    /* renamed from: b */
    public final C7305u f48662b;

    /* renamed from: c */
    public final C7254n3 f48663c;

    /* renamed from: d */
    public Date f48664d;

    /* renamed from: e */
    public HashMap f48665e;

    public C7160d2(C7307w c7307w, C7305u c7305u, C7254n3 c7254n3) {
        this.f48661a = c7307w;
        this.f48662b = c7305u;
        this.f48663c = c7254n3;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        C7307w c7307w = this.f48661a;
        if (c7307w != null) {
            interfaceC7263p1.mo30639l("event_id").mo30647u(iLogger, c7307w);
        }
        C7305u c7305u = this.f48662b;
        if (c7305u != null) {
            interfaceC7263p1.mo30639l("sdk").mo30647u(iLogger, c7305u);
        }
        C7254n3 c7254n3 = this.f48663c;
        if (c7254n3 != null) {
            interfaceC7263p1.mo30639l("trace").mo30647u(iLogger, c7254n3);
        }
        if (this.f48664d != null) {
            interfaceC7263p1.mo30639l("sent_at").mo30647u(iLogger, AbstractC7152a.m31017D(this.f48664d));
        }
        HashMap hashMap = this.f48665e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f48665e.get(str);
                interfaceC7263p1.mo30639l(str);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
    }
}
