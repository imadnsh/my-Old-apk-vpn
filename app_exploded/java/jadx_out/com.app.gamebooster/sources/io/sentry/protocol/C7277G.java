package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.G */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7277G implements InterfaceC6831M0 {

    /* renamed from: a */
    public String[] f48966a;

    /* renamed from: b */
    public ConcurrentHashMap f48967b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7277G.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f48966a, ((C7277G) obj).f48966a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f48966a);
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f48966a != null) {
            interfaceC7263p1.mo30639l("active_profiles").mo30647u(iLogger, this.f48966a);
        }
        ConcurrentHashMap concurrentHashMap = this.f48967b;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48967b, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
