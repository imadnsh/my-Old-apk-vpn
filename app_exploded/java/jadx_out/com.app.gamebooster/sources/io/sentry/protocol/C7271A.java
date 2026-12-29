package io.sentry.protocol;

import io.sentry.AbstractC7162e;
import io.sentry.C7384u2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.A */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7271A implements InterfaceC6831M0 {

    /* renamed from: a */
    public List f48920a;

    /* renamed from: b */
    public List f48921b;

    /* renamed from: c */
    public Map f48922c;

    /* renamed from: d */
    public String f48923d;

    /* renamed from: e */
    public String f48924e;

    /* renamed from: f */
    public String f48925f;

    /* renamed from: g */
    public Integer f48926g;

    /* renamed from: h */
    public Integer f48927h;

    /* renamed from: i */
    public String f48928i;

    /* renamed from: j */
    public String f48929j;

    /* renamed from: k */
    public Boolean f48930k;

    /* renamed from: l */
    public String f48931l;

    /* renamed from: m */
    public Boolean f48932m;

    /* renamed from: n */
    public String f48933n;

    /* renamed from: o */
    public String f48934o;

    /* renamed from: p */
    public String f48935p;

    /* renamed from: q */
    public String f48936q;

    /* renamed from: r */
    public String f48937r;

    /* renamed from: s */
    public String f48938s;

    /* renamed from: t */
    public ConcurrentHashMap f48939t;

    /* renamed from: u */
    public String f48940u;

    /* renamed from: v */
    public C7384u2 f48941v;

    public final boolean equals(Object obj) {
        if (obj == null || C7271A.class != obj.getClass()) {
            return false;
        }
        C7271A c7271a = (C7271A) obj;
        return Objects.equals(this.f48920a, c7271a.f48920a) && Objects.equals(this.f48921b, c7271a.f48921b) && Objects.equals(this.f48922c, c7271a.f48922c) && Objects.equals(this.f48923d, c7271a.f48923d) && Objects.equals(this.f48924e, c7271a.f48924e) && Objects.equals(this.f48925f, c7271a.f48925f) && Objects.equals(this.f48926g, c7271a.f48926g) && Objects.equals(this.f48927h, c7271a.f48927h) && Objects.equals(this.f48928i, c7271a.f48928i) && Objects.equals(this.f48929j, c7271a.f48929j) && Objects.equals(this.f48930k, c7271a.f48930k) && Objects.equals(this.f48931l, c7271a.f48931l) && Objects.equals(this.f48932m, c7271a.f48932m) && Objects.equals(this.f48933n, c7271a.f48933n) && Objects.equals(this.f48934o, c7271a.f48934o) && Objects.equals(this.f48935p, c7271a.f48935p) && Objects.equals(this.f48936q, c7271a.f48936q) && Objects.equals(this.f48937r, c7271a.f48937r) && Objects.equals(this.f48938s, c7271a.f48938s) && Objects.equals(this.f48939t, c7271a.f48939t) && Objects.equals(this.f48940u, c7271a.f48940u) && Objects.equals(this.f48941v, c7271a.f48941v);
    }

    public final int hashCode() {
        return Objects.hash(this.f48920a, this.f48921b, this.f48922c, null, this.f48923d, this.f48924e, this.f48925f, this.f48926g, this.f48927h, this.f48928i, this.f48929j, this.f48930k, this.f48931l, this.f48932m, this.f48933n, this.f48934o, this.f48935p, this.f48936q, this.f48937r, this.f48938s, this.f48939t, this.f48940u, this.f48941v);
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f48923d != null) {
            interfaceC7263p1.mo30639l("filename").mo30640n(this.f48923d);
        }
        if (this.f48924e != null) {
            interfaceC7263p1.mo30639l("function").mo30640n(this.f48924e);
        }
        if (this.f48925f != null) {
            interfaceC7263p1.mo30639l("module").mo30640n(this.f48925f);
        }
        if (this.f48926g != null) {
            interfaceC7263p1.mo30639l("lineno").mo30645s(this.f48926g);
        }
        if (this.f48927h != null) {
            interfaceC7263p1.mo30639l("colno").mo30645s(this.f48927h);
        }
        if (this.f48928i != null) {
            interfaceC7263p1.mo30639l("abs_path").mo30640n(this.f48928i);
        }
        if (this.f48929j != null) {
            interfaceC7263p1.mo30639l("context_line").mo30640n(this.f48929j);
        }
        if (this.f48930k != null) {
            interfaceC7263p1.mo30639l("in_app").mo30648v(this.f48930k);
        }
        if (this.f48931l != null) {
            interfaceC7263p1.mo30639l("package").mo30640n(this.f48931l);
        }
        if (this.f48932m != null) {
            interfaceC7263p1.mo30639l("native").mo30648v(this.f48932m);
        }
        if (this.f48933n != null) {
            interfaceC7263p1.mo30639l("platform").mo30640n(this.f48933n);
        }
        if (this.f48934o != null) {
            interfaceC7263p1.mo30639l("image_addr").mo30640n(this.f48934o);
        }
        if (this.f48935p != null) {
            interfaceC7263p1.mo30639l("symbol_addr").mo30640n(this.f48935p);
        }
        if (this.f48936q != null) {
            interfaceC7263p1.mo30639l("instruction_addr").mo30640n(this.f48936q);
        }
        if (this.f48937r != null) {
            interfaceC7263p1.mo30639l("addr_mode").mo30640n(this.f48937r);
        }
        if (this.f48940u != null) {
            interfaceC7263p1.mo30639l("raw_function").mo30640n(this.f48940u);
        }
        if (this.f48938s != null) {
            interfaceC7263p1.mo30639l("symbol").mo30640n(this.f48938s);
        }
        if (this.f48941v != null) {
            interfaceC7263p1.mo30639l("lock").mo30647u(iLogger, this.f48941v);
        }
        List list = this.f48920a;
        if (list != null && !list.isEmpty()) {
            interfaceC7263p1.mo30639l("pre_context").mo30647u(iLogger, this.f48920a);
        }
        List list2 = this.f48921b;
        if (list2 != null && !list2.isEmpty()) {
            interfaceC7263p1.mo30639l("post_context").mo30647u(iLogger, this.f48921b);
        }
        Map map = this.f48922c;
        if (map != null && !map.isEmpty()) {
            interfaceC7263p1.mo30639l("vars").mo30647u(iLogger, this.f48922c);
        }
        ConcurrentHashMap concurrentHashMap = this.f48939t;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48939t, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
