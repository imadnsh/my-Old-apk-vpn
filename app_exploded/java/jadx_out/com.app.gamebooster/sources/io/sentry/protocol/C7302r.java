package io.sentry.protocol;

import com.ironsource.C3597R5;
import com.ironsource.C5266r2;
import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7302r implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49124a;

    /* renamed from: b */
    public String f49125b;

    /* renamed from: c */
    public String f49126c;

    /* renamed from: d */
    public Object f49127d;

    /* renamed from: e */
    public String f49128e;

    /* renamed from: f */
    public ConcurrentHashMap f49129f;

    /* renamed from: g */
    public ConcurrentHashMap f49130g;

    /* renamed from: h */
    public Long f49131h;

    /* renamed from: i */
    public ConcurrentHashMap f49132i;

    /* renamed from: j */
    public String f49133j;

    /* renamed from: k */
    public String f49134k;

    /* renamed from: l */
    public ConcurrentHashMap f49135l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7302r.class != obj.getClass()) {
            return false;
        }
        C7302r c7302r = (C7302r) obj;
        return AbstractC7386b.m31268i(this.f49124a, c7302r.f49124a) && AbstractC7386b.m31268i(this.f49125b, c7302r.f49125b) && AbstractC7386b.m31268i(this.f49126c, c7302r.f49126c) && AbstractC7386b.m31268i(this.f49128e, c7302r.f49128e) && AbstractC7386b.m31268i(this.f49129f, c7302r.f49129f) && AbstractC7386b.m31268i(this.f49130g, c7302r.f49130g) && AbstractC7386b.m31268i(this.f49131h, c7302r.f49131h) && AbstractC7386b.m31268i(this.f49133j, c7302r.f49133j) && AbstractC7386b.m31268i(this.f49134k, c7302r.f49134k);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49124a, this.f49125b, this.f49126c, this.f49128e, this.f49129f, this.f49130g, this.f49131h, this.f49133j, this.f49134k});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49124a != null) {
            interfaceC7263p1.mo30639l("url").mo30640n(this.f49124a);
        }
        if (this.f49125b != null) {
            interfaceC7263p1.mo30639l("method").mo30640n(this.f49125b);
        }
        if (this.f49126c != null) {
            interfaceC7263p1.mo30639l("query_string").mo30640n(this.f49126c);
        }
        if (this.f49127d != null) {
            interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f49127d);
        }
        if (this.f49128e != null) {
            interfaceC7263p1.mo30639l("cookies").mo30640n(this.f49128e);
        }
        if (this.f49129f != null) {
            interfaceC7263p1.mo30639l("headers").mo30647u(iLogger, this.f49129f);
        }
        if (this.f49130g != null) {
            interfaceC7263p1.mo30639l(C3597R5.f29693o).mo30647u(iLogger, this.f49130g);
        }
        if (this.f49132i != null) {
            interfaceC7263p1.mo30639l(C5266r2.f37146d).mo30647u(iLogger, this.f49132i);
        }
        if (this.f49133j != null) {
            interfaceC7263p1.mo30639l("fragment").mo30647u(iLogger, this.f49133j);
        }
        if (this.f49131h != null) {
            interfaceC7263p1.mo30639l("body_size").mo30647u(iLogger, this.f49131h);
        }
        if (this.f49134k != null) {
            interfaceC7263p1.mo30639l("api_target").mo30647u(iLogger, this.f49134k);
        }
        ConcurrentHashMap concurrentHashMap = this.f49135l;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49135l, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
