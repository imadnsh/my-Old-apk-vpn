package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7301q implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49117a;

    /* renamed from: b */
    public String f49118b;

    /* renamed from: c */
    public String f49119c;

    /* renamed from: d */
    public String f49120d;

    /* renamed from: e */
    public String f49121e;

    /* renamed from: f */
    public Boolean f49122f;

    /* renamed from: g */
    public ConcurrentHashMap f49123g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7301q.class == obj.getClass()) {
            C7301q c7301q = (C7301q) obj;
            if (AbstractC7386b.m31268i(this.f49117a, c7301q.f49117a) && AbstractC7386b.m31268i(this.f49118b, c7301q.f49118b) && AbstractC7386b.m31268i(this.f49119c, c7301q.f49119c) && AbstractC7386b.m31268i(this.f49120d, c7301q.f49120d) && AbstractC7386b.m31268i(this.f49121e, c7301q.f49121e) && AbstractC7386b.m31268i(this.f49122f, c7301q.f49122f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49117a, this.f49118b, this.f49119c, this.f49120d, this.f49121e, this.f49122f});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49117a != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(this.f49117a);
        }
        if (this.f49118b != null) {
            interfaceC7263p1.mo30639l("version").mo30640n(this.f49118b);
        }
        if (this.f49119c != null) {
            interfaceC7263p1.mo30639l("raw_description").mo30640n(this.f49119c);
        }
        if (this.f49120d != null) {
            interfaceC7263p1.mo30639l("build").mo30640n(this.f49120d);
        }
        if (this.f49121e != null) {
            interfaceC7263p1.mo30639l("kernel_version").mo30640n(this.f49121e);
        }
        if (this.f49122f != null) {
            interfaceC7263p1.mo30639l("rooted").mo30648v(this.f49122f);
        }
        ConcurrentHashMap concurrentHashMap = this.f49123g;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49123g, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
