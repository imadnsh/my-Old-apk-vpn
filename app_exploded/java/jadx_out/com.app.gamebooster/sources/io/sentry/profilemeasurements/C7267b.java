package io.sentry.profilemeasurements;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.profilemeasurements.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7267b implements InterfaceC6831M0 {

    /* renamed from: a */
    public ConcurrentHashMap f48916a;

    /* renamed from: b */
    public double f48917b;

    /* renamed from: c */
    public String f48918c;

    /* renamed from: d */
    public double f48919d;

    public C7267b(Long l, Number number, long j) {
        this.f48918c = l.toString();
        this.f48919d = number.doubleValue();
        this.f48917b = j / 1.0E9d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7267b.class != obj.getClass()) {
            return false;
        }
        C7267b c7267b = (C7267b) obj;
        return AbstractC7386b.m31268i(this.f48916a, c7267b.f48916a) && this.f48918c.equals(c7267b.f48918c) && this.f48919d == c7267b.f48919d && this.f48917b == c7267b.f48917b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48916a, this.f48918c, Double.valueOf(this.f48919d)});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("value").mo30647u(iLogger, Double.valueOf(this.f48919d));
        interfaceC7263p1.mo30639l("elapsed_since_start_ns").mo30647u(iLogger, this.f48918c);
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(this.f48917b));
        ConcurrentHashMap concurrentHashMap = this.f48916a;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48916a, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
