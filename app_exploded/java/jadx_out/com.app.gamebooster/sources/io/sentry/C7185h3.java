package io.sentry;

import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7401q;
import io.sentry.util.thread.InterfaceC7403a;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000.O02;

/* renamed from: io.sentry.h3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C7185h3 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final C7307w f48759a;

    /* renamed from: b */
    public final C7226j3 f48760b;

    /* renamed from: c */
    public final C7226j3 f48761c;

    /* renamed from: d */
    public transient O02 f48762d;

    /* renamed from: e */
    public String f48763e;

    /* renamed from: f */
    public String f48764f;

    /* renamed from: g */
    public EnumC7236l3 f48765g;

    /* renamed from: h */
    public ConcurrentHashMap f48766h;

    /* renamed from: i */
    public String f48767i;

    /* renamed from: j */
    public Map f48768j;

    /* renamed from: k */
    public ConcurrentHashMap f48769k;

    /* renamed from: l */
    public EnumC7415w0 f48770l;

    /* renamed from: m */
    public C7125c f48771m;

    /* renamed from: n */
    public final C7213c f48772n;

    /* renamed from: o */
    public final C7307w f48773o;

    public C7185h3(C7307w c7307w, C7226j3 c7226j3, String str, C7226j3 c7226j32) {
        this(c7307w, c7226j3, c7226j32, str, null, null, null, "manual");
    }

    /* renamed from: a */
    public final void m31125a(O02 o02) {
        this.f48762d = o02;
        C7125c c7125c = this.f48771m;
        if (c7125c == null || o02 == null) {
            return;
        }
        Boolean bool = (Boolean) o02.f10593a;
        Charset charset = AbstractC7401q.f49434a;
        c7125c.m30961d("sentry-sampled", bool == null ? null : bool.toString());
        Double d = (Double) o02.f10595c;
        if (d != null && c7125c.f48591f) {
            c7125c.f48589d = d;
        }
        Double d2 = (Double) o02.f10594b;
        if (d2 != null) {
            c7125c.f48588c = d2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7185h3)) {
            return false;
        }
        C7185h3 c7185h3 = (C7185h3) obj;
        return this.f48759a.equals(c7185h3.f48759a) && this.f48760b.equals(c7185h3.f48760b) && AbstractC7386b.m31268i(this.f48761c, c7185h3.f48761c) && this.f48763e.equals(c7185h3.f48763e) && AbstractC7386b.m31268i(this.f48764f, c7185h3.f48764f) && this.f48765g == c7185h3.f48765g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48759a, this.f48760b, this.f48761c, this.f48763e, this.f48764f, this.f48765g});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("trace_id");
        this.f48759a.serialize(interfaceC7263p1, iLogger);
        interfaceC7263p1.mo30639l("span_id");
        this.f48760b.serialize(interfaceC7263p1, iLogger);
        C7226j3 c7226j3 = this.f48761c;
        if (c7226j3 != null) {
            interfaceC7263p1.mo30639l("parent_span_id");
            c7226j3.serialize(interfaceC7263p1, iLogger);
        }
        interfaceC7263p1.mo30639l("op").mo30640n(this.f48763e);
        if (this.f48764f != null) {
            interfaceC7263p1.mo30639l("description").mo30640n(this.f48764f);
        }
        if (this.f48765g != null) {
            interfaceC7263p1.mo30639l("status").mo30647u(iLogger, this.f48765g);
        }
        if (this.f48767i != null) {
            interfaceC7263p1.mo30639l("origin").mo30647u(iLogger, this.f48767i);
        }
        if (!this.f48766h.isEmpty()) {
            interfaceC7263p1.mo30639l("tags").mo30647u(iLogger, this.f48766h);
        }
        if (!this.f48768j.isEmpty()) {
            interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f48768j);
        }
        ConcurrentHashMap concurrentHashMap = this.f48769k;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f48769k.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }

    public C7185h3(C7307w c7307w, C7226j3 c7226j3, C7226j3 c7226j32, String str, String str2, O02 o02, EnumC7236l3 enumC7236l3, String str3) {
        this.f48766h = new ConcurrentHashMap();
        this.f48767i = "manual";
        this.f48768j = new ConcurrentHashMap();
        this.f48770l = EnumC7415w0.SENTRY;
        this.f48772n = new C7213c(12);
        this.f48773o = C7307w.f49159b;
        AbstractC7386b.m31279t(c7307w, "traceId is required");
        this.f48759a = c7307w;
        AbstractC7386b.m31279t(c7226j3, "spanId is required");
        this.f48760b = c7226j3;
        AbstractC7386b.m31279t(str, "operation is required");
        this.f48763e = str;
        this.f48761c = c7226j32;
        this.f48764f = str2;
        this.f48765g = enumC7236l3;
        this.f48767i = str3;
        m31125a(o02);
        InterfaceC7403a threadChecker = AbstractC6855S1.m30601d().mo30560j().getThreadChecker();
        this.f48768j.put("thread.id", String.valueOf(threadChecker.mo30839c()));
        this.f48768j.put("thread.name", threadChecker.mo30838b());
    }

    public C7185h3(C7185h3 c7185h3) {
        this.f48766h = new ConcurrentHashMap();
        this.f48767i = "manual";
        this.f48768j = new ConcurrentHashMap();
        this.f48770l = EnumC7415w0.SENTRY;
        this.f48772n = new C7213c(12);
        this.f48773o = C7307w.f49159b;
        this.f48759a = c7185h3.f48759a;
        this.f48760b = c7185h3.f48760b;
        this.f48761c = c7185h3.f48761c;
        m31125a(c7185h3.f48762d);
        this.f48763e = c7185h3.f48763e;
        this.f48764f = c7185h3.f48764f;
        this.f48765g = c7185h3.f48765g;
        ConcurrentHashMap m31276q = AbstractC7386b.m31276q(c7185h3.f48766h);
        if (m31276q != null) {
            this.f48766h = m31276q;
        }
        ConcurrentHashMap m31276q2 = AbstractC7386b.m31276q(c7185h3.f48769k);
        if (m31276q2 != null) {
            this.f48769k = m31276q2;
        }
        this.f48771m = c7185h3.f48771m;
        ConcurrentHashMap m31276q3 = AbstractC7386b.m31276q(c7185h3.f48768j);
        if (m31276q3 != null) {
            this.f48768j = m31276q3;
        }
    }
}
