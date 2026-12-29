package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7284c implements InterfaceC6831M0 {

    /* renamed from: a */
    public Long f49005a;

    /* renamed from: b */
    public Double f49006b;

    /* renamed from: c */
    public Long f49007c;

    /* renamed from: d */
    public Double f49008d;

    /* renamed from: e */
    public Long f49009e;

    /* renamed from: f */
    public Double f49010f;

    /* renamed from: g */
    public Long f49011g;

    /* renamed from: h */
    public Long f49012h;

    /* renamed from: i */
    public Long f49013i;

    /* renamed from: j */
    public Long f49014j;

    /* renamed from: k */
    public Long f49015k;

    /* renamed from: l */
    public ConcurrentHashMap f49016l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7284c.class == obj.getClass()) {
            C7284c c7284c = (C7284c) obj;
            if (AbstractC7386b.m31268i(this.f49005a, c7284c.f49005a) && AbstractC7386b.m31268i(this.f49006b, c7284c.f49006b) && AbstractC7386b.m31268i(this.f49007c, c7284c.f49007c) && AbstractC7386b.m31268i(this.f49008d, c7284c.f49008d) && AbstractC7386b.m31268i(this.f49009e, c7284c.f49009e) && AbstractC7386b.m31268i(this.f49010f, c7284c.f49010f) && AbstractC7386b.m31268i(this.f49011g, c7284c.f49011g) && AbstractC7386b.m31268i(this.f49012h, c7284c.f49012h) && AbstractC7386b.m31268i(this.f49013i, c7284c.f49013i) && AbstractC7386b.m31268i(this.f49014j, c7284c.f49014j) && AbstractC7386b.m31268i(this.f49015k, c7284c.f49015k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49005a, this.f49006b, this.f49007c, this.f49008d, this.f49009e, this.f49010f, this.f49011g, this.f49012h, this.f49013i, this.f49014j, this.f49015k});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49005a != null) {
            interfaceC7263p1.mo30639l("gc.total_count").mo30645s(this.f49005a);
        }
        if (this.f49006b != null) {
            interfaceC7263p1.mo30639l("gc.total_time").mo30645s(this.f49006b);
        }
        if (this.f49007c != null) {
            interfaceC7263p1.mo30639l("gc.blocking_count").mo30645s(this.f49007c);
        }
        if (this.f49008d != null) {
            interfaceC7263p1.mo30639l("gc.blocking_time").mo30645s(this.f49008d);
        }
        if (this.f49009e != null) {
            interfaceC7263p1.mo30639l("gc.pre_oome_count").mo30645s(this.f49009e);
        }
        if (this.f49010f != null) {
            interfaceC7263p1.mo30639l("gc.waiting_time").mo30645s(this.f49010f);
        }
        if (this.f49011g != null) {
            interfaceC7263p1.mo30639l("memory.free").mo30645s(this.f49011g);
        }
        if (this.f49012h != null) {
            interfaceC7263p1.mo30639l("memory.free_until_gc").mo30645s(this.f49012h);
        }
        if (this.f49013i != null) {
            interfaceC7263p1.mo30639l("memory.free_until_oome").mo30645s(this.f49013i);
        }
        if (this.f49014j != null) {
            interfaceC7263p1.mo30639l("memory.total").mo30645s(this.f49014j);
        }
        if (this.f49015k != null) {
            interfaceC7263p1.mo30639l("memory.max").mo30645s(this.f49015k);
        }
        ConcurrentHashMap concurrentHashMap = this.f49016l;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49016l, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
