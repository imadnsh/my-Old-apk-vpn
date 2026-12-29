package io.sentry;

import io.sentry.protocol.C7307w;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.v1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7408v1 implements InterfaceC6831M0 {

    /* renamed from: a */
    public C7307w f49441a;

    /* renamed from: b */
    public ConcurrentHashMap f49442b;

    public C7408v1(C7307w c7307w) {
        this.f49441a = c7307w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7408v1) {
            return this.f49441a.equals(((C7408v1) obj).f49441a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49441a});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("profiler_id").mo30647u(iLogger, this.f49441a);
        ConcurrentHashMap concurrentHashMap = this.f49442b;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49442b.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
