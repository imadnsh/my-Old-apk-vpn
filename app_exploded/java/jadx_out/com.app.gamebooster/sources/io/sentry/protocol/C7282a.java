package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7282a implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f48991a;

    /* renamed from: b */
    public Date f48992b;

    /* renamed from: c */
    public String f48993c;

    /* renamed from: d */
    public String f48994d;

    /* renamed from: e */
    public String f48995e;

    /* renamed from: f */
    public String f48996f;

    /* renamed from: g */
    public String f48997g;

    /* renamed from: h */
    public AbstractMap f48998h;

    /* renamed from: i */
    public List f48999i;

    /* renamed from: j */
    public String f49000j;

    /* renamed from: k */
    public Boolean f49001k;

    /* renamed from: l */
    public Boolean f49002l;

    /* renamed from: m */
    public List f49003m;

    /* renamed from: n */
    public ConcurrentHashMap f49004n;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7282a.class != obj.getClass()) {
            return false;
        }
        C7282a c7282a = (C7282a) obj;
        return AbstractC7386b.m31268i(this.f48991a, c7282a.f48991a) && AbstractC7386b.m31268i(this.f48992b, c7282a.f48992b) && AbstractC7386b.m31268i(this.f48993c, c7282a.f48993c) && AbstractC7386b.m31268i(this.f48994d, c7282a.f48994d) && AbstractC7386b.m31268i(this.f48995e, c7282a.f48995e) && AbstractC7386b.m31268i(this.f48996f, c7282a.f48996f) && AbstractC7386b.m31268i(this.f48997g, c7282a.f48997g) && AbstractC7386b.m31268i(this.f48998h, c7282a.f48998h) && AbstractC7386b.m31268i(this.f49001k, c7282a.f49001k) && AbstractC7386b.m31268i(this.f48999i, c7282a.f48999i) && AbstractC7386b.m31268i(this.f49000j, c7282a.f49000j) && AbstractC7386b.m31268i(this.f49002l, c7282a.f49002l) && AbstractC7386b.m31268i(this.f49003m, c7282a.f49003m);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48991a, this.f48992b, this.f48993c, this.f48994d, this.f48995e, this.f48996f, this.f48997g, this.f48998h, this.f49001k, this.f48999i, this.f49000j, this.f49002l, this.f49003m});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f48991a != null) {
            interfaceC7263p1.mo30639l("app_identifier").mo30640n(this.f48991a);
        }
        if (this.f48992b != null) {
            interfaceC7263p1.mo30639l("app_start_time").mo30647u(iLogger, this.f48992b);
        }
        if (this.f48993c != null) {
            interfaceC7263p1.mo30639l("device_app_hash").mo30640n(this.f48993c);
        }
        if (this.f48994d != null) {
            interfaceC7263p1.mo30639l("build_type").mo30640n(this.f48994d);
        }
        if (this.f48995e != null) {
            interfaceC7263p1.mo30639l("app_name").mo30640n(this.f48995e);
        }
        if (this.f48996f != null) {
            interfaceC7263p1.mo30639l("app_version").mo30640n(this.f48996f);
        }
        if (this.f48997g != null) {
            interfaceC7263p1.mo30639l("app_build").mo30640n(this.f48997g);
        }
        AbstractMap abstractMap = this.f48998h;
        if (abstractMap != null && !abstractMap.isEmpty()) {
            interfaceC7263p1.mo30639l("permissions").mo30647u(iLogger, this.f48998h);
        }
        if (this.f49001k != null) {
            interfaceC7263p1.mo30639l("in_foreground").mo30648v(this.f49001k);
        }
        if (this.f48999i != null) {
            interfaceC7263p1.mo30639l("view_names").mo30647u(iLogger, this.f48999i);
        }
        if (this.f49000j != null) {
            interfaceC7263p1.mo30639l("start_type").mo30640n(this.f49000j);
        }
        if (this.f49002l != null) {
            interfaceC7263p1.mo30639l("is_split_apks").mo30648v(this.f49002l);
        }
        List list = this.f49003m;
        if (list != null && !list.isEmpty()) {
            interfaceC7263p1.mo30639l("split_names").mo30647u(iLogger, this.f49003m);
        }
        ConcurrentHashMap concurrentHashMap = this.f49004n;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49004n.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
