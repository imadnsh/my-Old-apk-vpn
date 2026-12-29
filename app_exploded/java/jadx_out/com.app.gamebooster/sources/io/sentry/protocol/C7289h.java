package io.sentry.protocol;

import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC8560zI;

/* renamed from: io.sentry.protocol.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7289h implements InterfaceC6831M0 {

    /* renamed from: A */
    public String f49025A;

    /* renamed from: B */
    public String f49026B;

    /* renamed from: C */
    public String f49027C;

    /* renamed from: D */
    public Float f49028D;

    /* renamed from: E */
    public Integer f49029E;

    /* renamed from: F */
    public Double f49030F;

    /* renamed from: G */
    public String f49031G;

    /* renamed from: H */
    public String f49032H;

    /* renamed from: I */
    public ConcurrentHashMap f49033I;

    /* renamed from: a */
    public String f49034a;

    /* renamed from: b */
    public String f49035b;

    /* renamed from: c */
    public String f49036c;

    /* renamed from: d */
    public String f49037d;

    /* renamed from: e */
    public String f49038e;

    /* renamed from: f */
    public String f49039f;

    /* renamed from: g */
    public String[] f49040g;

    /* renamed from: h */
    public Float f49041h;

    /* renamed from: i */
    public Boolean f49042i;

    /* renamed from: j */
    public Boolean f49043j;

    /* renamed from: k */
    public EnumC7288g f49044k;

    /* renamed from: l */
    public Boolean f49045l;

    /* renamed from: m */
    public Long f49046m;

    /* renamed from: n */
    public Long f49047n;

    /* renamed from: o */
    public Long f49048o;

    /* renamed from: p */
    public Boolean f49049p;

    /* renamed from: q */
    public Long f49050q;

    /* renamed from: r */
    public Long f49051r;

    /* renamed from: s */
    public Long f49052s;

    /* renamed from: t */
    public Long f49053t;

    /* renamed from: u */
    public Integer f49054u;

    /* renamed from: v */
    public Integer f49055v;

    /* renamed from: w */
    public Float f49056w;

    /* renamed from: x */
    public Integer f49057x;

    /* renamed from: y */
    public Date f49058y;

    /* renamed from: z */
    public TimeZone f49059z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7289h.class == obj.getClass()) {
            C7289h c7289h = (C7289h) obj;
            if (AbstractC7386b.m31268i(this.f49034a, c7289h.f49034a) && AbstractC7386b.m31268i(this.f49035b, c7289h.f49035b) && AbstractC7386b.m31268i(this.f49036c, c7289h.f49036c) && AbstractC7386b.m31268i(this.f49037d, c7289h.f49037d) && AbstractC7386b.m31268i(this.f49038e, c7289h.f49038e) && AbstractC7386b.m31268i(this.f49039f, c7289h.f49039f) && Arrays.equals(this.f49040g, c7289h.f49040g) && AbstractC7386b.m31268i(this.f49041h, c7289h.f49041h) && AbstractC7386b.m31268i(this.f49042i, c7289h.f49042i) && AbstractC7386b.m31268i(this.f49043j, c7289h.f49043j) && this.f49044k == c7289h.f49044k && AbstractC7386b.m31268i(this.f49045l, c7289h.f49045l) && AbstractC7386b.m31268i(this.f49046m, c7289h.f49046m) && AbstractC7386b.m31268i(this.f49047n, c7289h.f49047n) && AbstractC7386b.m31268i(this.f49048o, c7289h.f49048o) && AbstractC7386b.m31268i(this.f49049p, c7289h.f49049p) && AbstractC7386b.m31268i(this.f49050q, c7289h.f49050q) && AbstractC7386b.m31268i(this.f49051r, c7289h.f49051r) && AbstractC7386b.m31268i(this.f49052s, c7289h.f49052s) && AbstractC7386b.m31268i(this.f49053t, c7289h.f49053t) && AbstractC7386b.m31268i(this.f49054u, c7289h.f49054u) && AbstractC7386b.m31268i(this.f49055v, c7289h.f49055v) && AbstractC7386b.m31268i(this.f49056w, c7289h.f49056w) && AbstractC7386b.m31268i(this.f49057x, c7289h.f49057x) && AbstractC7386b.m31268i(this.f49058y, c7289h.f49058y) && AbstractC7386b.m31268i(this.f49025A, c7289h.f49025A) && AbstractC7386b.m31268i(this.f49026B, c7289h.f49026B) && AbstractC7386b.m31268i(this.f49027C, c7289h.f49027C) && AbstractC7386b.m31268i(this.f49028D, c7289h.f49028D) && AbstractC7386b.m31268i(this.f49029E, c7289h.f49029E) && AbstractC7386b.m31268i(this.f49030F, c7289h.f49030F) && AbstractC7386b.m31268i(this.f49031G, c7289h.f49031G) && AbstractC7386b.m31268i(this.f49032H, c7289h.f49032H)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(new Object[]{this.f49034a, this.f49035b, this.f49036c, this.f49037d, this.f49038e, this.f49039f, this.f49041h, this.f49042i, this.f49043j, this.f49044k, this.f49045l, this.f49046m, this.f49047n, this.f49048o, this.f49049p, this.f49050q, this.f49051r, this.f49052s, this.f49053t, this.f49054u, this.f49055v, this.f49056w, this.f49057x, this.f49058y, this.f49059z, this.f49025A, this.f49026B, this.f49027C, this.f49028D, this.f49029E, this.f49030F, this.f49031G, this.f49032H}) * 31) + Arrays.hashCode(this.f49040g);
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49034a != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(this.f49034a);
        }
        if (this.f49035b != null) {
            interfaceC7263p1.mo30639l("manufacturer").mo30640n(this.f49035b);
        }
        if (this.f49036c != null) {
            interfaceC7263p1.mo30639l("brand").mo30640n(this.f49036c);
        }
        if (this.f49037d != null) {
            interfaceC7263p1.mo30639l("family").mo30640n(this.f49037d);
        }
        if (this.f49038e != null) {
            interfaceC7263p1.mo30639l(C4933c7.f34604B).mo30640n(this.f49038e);
        }
        if (this.f49039f != null) {
            interfaceC7263p1.mo30639l("model_id").mo30640n(this.f49039f);
        }
        if (this.f49040g != null) {
            interfaceC7263p1.mo30639l("archs").mo30647u(iLogger, this.f49040g);
        }
        if (this.f49041h != null) {
            interfaceC7263p1.mo30639l("battery_level").mo30645s(this.f49041h);
        }
        if (this.f49042i != null) {
            interfaceC7263p1.mo30639l("charging").mo30648v(this.f49042i);
        }
        if (this.f49043j != null) {
            interfaceC7263p1.mo30639l(AbstractC8560zI.ONLINE_EXTRAS_KEY).mo30648v(this.f49043j);
        }
        if (this.f49044k != null) {
            interfaceC7263p1.mo30639l(C5126m4.i.f35979n).mo30647u(iLogger, this.f49044k);
        }
        if (this.f49045l != null) {
            interfaceC7263p1.mo30639l("simulator").mo30648v(this.f49045l);
        }
        if (this.f49046m != null) {
            interfaceC7263p1.mo30639l("memory_size").mo30645s(this.f49046m);
        }
        if (this.f49047n != null) {
            interfaceC7263p1.mo30639l("free_memory").mo30645s(this.f49047n);
        }
        if (this.f49048o != null) {
            interfaceC7263p1.mo30639l("usable_memory").mo30645s(this.f49048o);
        }
        if (this.f49049p != null) {
            interfaceC7263p1.mo30639l("low_memory").mo30648v(this.f49049p);
        }
        if (this.f49050q != null) {
            interfaceC7263p1.mo30639l("storage_size").mo30645s(this.f49050q);
        }
        if (this.f49051r != null) {
            interfaceC7263p1.mo30639l("free_storage").mo30645s(this.f49051r);
        }
        if (this.f49052s != null) {
            interfaceC7263p1.mo30639l("external_storage_size").mo30645s(this.f49052s);
        }
        if (this.f49053t != null) {
            interfaceC7263p1.mo30639l("external_free_storage").mo30645s(this.f49053t);
        }
        if (this.f49054u != null) {
            interfaceC7263p1.mo30639l("screen_width_pixels").mo30645s(this.f49054u);
        }
        if (this.f49055v != null) {
            interfaceC7263p1.mo30639l("screen_height_pixels").mo30645s(this.f49055v);
        }
        if (this.f49056w != null) {
            interfaceC7263p1.mo30639l("screen_density").mo30645s(this.f49056w);
        }
        if (this.f49057x != null) {
            interfaceC7263p1.mo30639l("screen_dpi").mo30645s(this.f49057x);
        }
        if (this.f49058y != null) {
            interfaceC7263p1.mo30639l("boot_time").mo30647u(iLogger, this.f49058y);
        }
        if (this.f49059z != null) {
            interfaceC7263p1.mo30639l("timezone").mo30647u(iLogger, this.f49059z);
        }
        if (this.f49025A != null) {
            interfaceC7263p1.mo30639l("id").mo30640n(this.f49025A);
        }
        if (this.f49027C != null) {
            interfaceC7263p1.mo30639l("connection_type").mo30640n(this.f49027C);
        }
        if (this.f49028D != null) {
            interfaceC7263p1.mo30639l("battery_temperature").mo30645s(this.f49028D);
        }
        if (this.f49026B != null) {
            interfaceC7263p1.mo30639l("locale").mo30640n(this.f49026B);
        }
        if (this.f49029E != null) {
            interfaceC7263p1.mo30639l("processor_count").mo30645s(this.f49029E);
        }
        if (this.f49030F != null) {
            interfaceC7263p1.mo30639l("processor_frequency").mo30645s(this.f49030F);
        }
        if (this.f49031G != null) {
            interfaceC7263p1.mo30639l("cpu_description").mo30640n(this.f49031G);
        }
        if (this.f49032H != null) {
            interfaceC7263p1.mo30639l("chipset").mo30640n(this.f49032H);
        }
        ConcurrentHashMap concurrentHashMap = this.f49033I;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49033I.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
