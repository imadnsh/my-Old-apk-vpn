package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7285d implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49017a;

    /* renamed from: b */
    public String f49018b;

    /* renamed from: c */
    public ConcurrentHashMap f49019c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7285d.class == obj.getClass()) {
            C7285d c7285d = (C7285d) obj;
            if (AbstractC7386b.m31268i(this.f49017a, c7285d.f49017a) && AbstractC7386b.m31268i(this.f49018b, c7285d.f49018b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49017a, this.f49018b});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49017a != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(this.f49017a);
        }
        if (this.f49018b != null) {
            interfaceC7263p1.mo30639l("version").mo30640n(this.f49018b);
        }
        ConcurrentHashMap concurrentHashMap = this.f49019c;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49019c, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
