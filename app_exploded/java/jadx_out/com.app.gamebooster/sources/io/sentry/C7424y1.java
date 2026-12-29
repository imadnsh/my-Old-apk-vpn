package io.sentry;

import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.y1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7424y1 implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49521a;

    /* renamed from: b */
    public String f49522b;

    /* renamed from: c */
    public String f49523c;

    /* renamed from: d */
    public Long f49524d;

    /* renamed from: e */
    public Long f49525e;

    /* renamed from: f */
    public Long f49526f;

    /* renamed from: g */
    public Long f49527g;

    /* renamed from: h */
    public ConcurrentHashMap f49528h;

    public C7424y1(InterfaceC7317r0 interfaceC7317r0, Long l, Long l2) {
        this.f49521a = interfaceC7317r0.getEventId().m31222a();
        this.f49522b = interfaceC7317r0.mo31090t().f48759a.m31222a();
        this.f49523c = interfaceC7317r0.getName().isEmpty() ? "unknown" : interfaceC7317r0.getName();
        this.f49524d = l;
        this.f49526f = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7424y1.class != obj.getClass()) {
            return false;
        }
        C7424y1 c7424y1 = (C7424y1) obj;
        return this.f49521a.equals(c7424y1.f49521a) && this.f49522b.equals(c7424y1.f49522b) && this.f49523c.equals(c7424y1.f49523c) && this.f49524d.equals(c7424y1.f49524d) && this.f49526f.equals(c7424y1.f49526f) && AbstractC7386b.m31268i(this.f49527g, c7424y1.f49527g) && AbstractC7386b.m31268i(this.f49525e, c7424y1.f49525e) && AbstractC7386b.m31268i(this.f49528h, c7424y1.f49528h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49521a, this.f49522b, this.f49523c, this.f49524d, this.f49525e, this.f49526f, this.f49527g, this.f49528h});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("id").mo30647u(iLogger, this.f49521a);
        interfaceC7263p1.mo30639l("trace_id").mo30647u(iLogger, this.f49522b);
        interfaceC7263p1.mo30639l("name").mo30647u(iLogger, this.f49523c);
        interfaceC7263p1.mo30639l("relative_start_ns").mo30647u(iLogger, this.f49524d);
        interfaceC7263p1.mo30639l("relative_end_ns").mo30647u(iLogger, this.f49525e);
        interfaceC7263p1.mo30639l("relative_cpu_start_ms").mo30647u(iLogger, this.f49526f);
        interfaceC7263p1.mo30639l("relative_cpu_end_ms").mo30647u(iLogger, this.f49527g);
        ConcurrentHashMap concurrentHashMap = this.f49528h;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49528h, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
