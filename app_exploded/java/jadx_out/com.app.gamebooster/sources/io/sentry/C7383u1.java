package io.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import io.sentry.protocol.profiling.C7298a;
import java.io.File;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.u1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7383u1 implements InterfaceC6831M0 {

    /* renamed from: b */
    public C7307w f49392b;

    /* renamed from: c */
    public C7307w f49393c;

    /* renamed from: d */
    public C7305u f49394d;

    /* renamed from: e */
    public final Map f49395e;

    /* renamed from: f */
    public String f49396f;

    /* renamed from: g */
    public String f49397g;

    /* renamed from: h */
    public String f49398h;

    /* renamed from: i */
    public String f49399i;

    /* renamed from: j */
    public double f49400j;

    /* renamed from: k */
    public String f49401k;

    /* renamed from: l */
    public final File f49402l;

    /* renamed from: n */
    public C7298a f49404n;

    /* renamed from: o */
    public ConcurrentHashMap f49405o;

    /* renamed from: m */
    public String f49403m = null;

    /* renamed from: a */
    public C7287f f49391a = null;

    public C7383u1(C7307w c7307w, C7307w c7307w2, File file, AbstractMap abstractMap, Double d, String str, C6864U2 c6864u2) {
        this.f49392b = c7307w;
        this.f49393c = c7307w2;
        this.f49402l = file;
        this.f49395e = abstractMap;
        this.f49394d = c6864u2.getSdkVersion();
        this.f49397g = c6864u2.getRelease() != null ? c6864u2.getRelease() : "";
        this.f49398h = c6864u2.getEnvironment();
        this.f49396f = str;
        this.f49399i = CommonGetHeaderBiddingToken.HB_TOKEN_VERSION;
        this.f49400j = d.doubleValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7383u1)) {
            return false;
        }
        C7383u1 c7383u1 = (C7383u1) obj;
        return Objects.equals(this.f49391a, c7383u1.f49391a) && Objects.equals(this.f49392b, c7383u1.f49392b) && Objects.equals(this.f49393c, c7383u1.f49393c) && Objects.equals(this.f49394d, c7383u1.f49394d) && Objects.equals(this.f49395e, c7383u1.f49395e) && Objects.equals(this.f49396f, c7383u1.f49396f) && Objects.equals(this.f49397g, c7383u1.f49397g) && Objects.equals(this.f49398h, c7383u1.f49398h) && Objects.equals(this.f49399i, c7383u1.f49399i) && Objects.equals(this.f49403m, c7383u1.f49403m) && Objects.equals(this.f49405o, c7383u1.f49405o) && Objects.equals(this.f49404n, c7383u1.f49404n);
    }

    public final int hashCode() {
        return Objects.hash(this.f49391a, this.f49392b, this.f49393c, this.f49394d, this.f49395e, this.f49396f, this.f49397g, this.f49398h, this.f49399i, this.f49403m, this.f49404n, this.f49405o);
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49391a != null) {
            interfaceC7263p1.mo30639l("debug_meta").mo30647u(iLogger, this.f49391a);
        }
        interfaceC7263p1.mo30639l("profiler_id").mo30647u(iLogger, this.f49392b);
        interfaceC7263p1.mo30639l("chunk_id").mo30647u(iLogger, this.f49393c);
        if (this.f49394d != null) {
            interfaceC7263p1.mo30639l("client_sdk").mo30647u(iLogger, this.f49394d);
        }
        Map map = this.f49395e;
        if (!map.isEmpty()) {
            String mo30641o = interfaceC7263p1.mo30641o();
            interfaceC7263p1.mo30643q("");
            interfaceC7263p1.mo30639l("measurements").mo30647u(iLogger, map);
            interfaceC7263p1.mo30643q(mo30641o);
        }
        interfaceC7263p1.mo30639l("platform").mo30647u(iLogger, this.f49396f);
        interfaceC7263p1.mo30639l("release").mo30647u(iLogger, this.f49397g);
        if (this.f49398h != null) {
            interfaceC7263p1.mo30639l("environment").mo30647u(iLogger, this.f49398h);
        }
        interfaceC7263p1.mo30639l("version").mo30647u(iLogger, this.f49399i);
        if (this.f49401k != null) {
            interfaceC7263p1.mo30639l(FirebaseAnalytics.Param.CONTENT_TYPE).mo30647u(iLogger, this.f49401k);
        }
        if (this.f49403m != null) {
            interfaceC7263p1.mo30639l("sampled_profile").mo30647u(iLogger, this.f49403m);
        }
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(this.f49400j));
        if (this.f49404n != null) {
            interfaceC7263p1.mo30639l("profile").mo30647u(iLogger, this.f49404n);
        }
        ConcurrentHashMap concurrentHashMap = this.f49405o;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49405o.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
