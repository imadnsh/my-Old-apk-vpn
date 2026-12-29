package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7294m implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49076a;

    /* renamed from: b */
    public Integer f49077b;

    /* renamed from: c */
    public String f49078c;

    /* renamed from: d */
    public String f49079d;

    /* renamed from: e */
    public Integer f49080e;

    /* renamed from: f */
    public String f49081f;

    /* renamed from: g */
    public Boolean f49082g;

    /* renamed from: h */
    public String f49083h;

    /* renamed from: i */
    public String f49084i;

    /* renamed from: j */
    public ConcurrentHashMap f49085j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7294m.class == obj.getClass()) {
            C7294m c7294m = (C7294m) obj;
            if (AbstractC7386b.m31268i(this.f49076a, c7294m.f49076a) && AbstractC7386b.m31268i(this.f49077b, c7294m.f49077b) && AbstractC7386b.m31268i(this.f49078c, c7294m.f49078c) && AbstractC7386b.m31268i(this.f49079d, c7294m.f49079d) && AbstractC7386b.m31268i(this.f49080e, c7294m.f49080e) && AbstractC7386b.m31268i(this.f49081f, c7294m.f49081f) && AbstractC7386b.m31268i(this.f49082g, c7294m.f49082g) && AbstractC7386b.m31268i(this.f49083h, c7294m.f49083h) && AbstractC7386b.m31268i(this.f49084i, c7294m.f49084i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49076a, this.f49077b, this.f49078c, this.f49079d, this.f49080e, this.f49081f, this.f49082g, this.f49083h, this.f49084i});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49076a != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(this.f49076a);
        }
        if (this.f49077b != null) {
            interfaceC7263p1.mo30639l("id").mo30645s(this.f49077b);
        }
        if (this.f49078c != null) {
            interfaceC7263p1.mo30639l("vendor_id").mo30640n(this.f49078c);
        }
        if (this.f49079d != null) {
            interfaceC7263p1.mo30639l("vendor_name").mo30640n(this.f49079d);
        }
        if (this.f49080e != null) {
            interfaceC7263p1.mo30639l("memory_size").mo30645s(this.f49080e);
        }
        if (this.f49081f != null) {
            interfaceC7263p1.mo30639l("api_type").mo30640n(this.f49081f);
        }
        if (this.f49082g != null) {
            interfaceC7263p1.mo30639l("multi_threaded_rendering").mo30648v(this.f49082g);
        }
        if (this.f49083h != null) {
            interfaceC7263p1.mo30639l("version").mo30640n(this.f49083h);
        }
        if (this.f49084i != null) {
            interfaceC7263p1.mo30639l("npot_support").mo30640n(this.f49084i);
        }
        ConcurrentHashMap concurrentHashMap = this.f49085j;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49085j, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
