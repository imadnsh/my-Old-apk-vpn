package io.sentry.protocol;

import com.ironsource.C4933c7;
import com.ironsource.C5115lf;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.C7185h3;
import io.sentry.C7408v1;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C7286e implements InterfaceC6831M0 {

    /* renamed from: a */
    public final ConcurrentHashMap f49020a = new ConcurrentHashMap();

    /* renamed from: b */
    public final C7385a f49021b = new C7385a();

    public C7286e() {
    }

    /* renamed from: a */
    public void mo31156a() {
        this.f49020a.clear();
    }

    /* renamed from: b */
    public boolean mo31157b(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.f49020a.containsKey(obj);
    }

    /* renamed from: c */
    public Set mo31158c() {
        return this.f49020a.entrySet();
    }

    /* renamed from: d */
    public Object mo31159d(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f49020a.get(obj);
    }

    /* renamed from: e */
    public C7282a mo31160e() {
        return (C7282a) m31217y(C7282a.class, PangleCreativeInfo.f40277a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7286e) {
            return this.f49020a.equals(((C7286e) obj).f49020a);
        }
        return false;
    }

    /* renamed from: f */
    public C7289h mo31161f() {
        return (C7289h) m31217y(C7289h.class, C5126m4.i.f35930J);
    }

    /* renamed from: g */
    public C7291j mo31162g() {
        return (C7291j) m31217y(C7291j.class, HandleInvocationsFromAdViewer.KEY_FLAGS);
    }

    /* renamed from: h */
    public C7301q mo31163h() {
        return (C7301q) m31217y(C7301q.class, C4933c7.f34616F);
    }

    public final int hashCode() {
        return this.f49020a.hashCode();
    }

    /* renamed from: i */
    public C7309y mo31164i() {
        return (C7309y) m31217y(C7309y.class, "runtime");
    }

    /* renamed from: j */
    public C7185h3 mo31165j() {
        return (C7185h3) m31217y(C7185h3.class, "trace");
    }

    /* renamed from: k */
    public Enumeration mo31166k() {
        return this.f49020a.keys();
    }

    /* renamed from: l */
    public Object mo31167l(Object obj, String str) {
        if (str == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f49020a;
        return obj == null ? concurrentHashMap.remove(str) : concurrentHashMap.put(str, obj);
    }

    /* renamed from: m */
    public void mo31168m(C7286e c7286e) {
        if (c7286e == null) {
            return;
        }
        this.f49020a.putAll(c7286e.f49020a);
    }

    /* renamed from: n */
    public Object mo31169n(String str) {
        return this.f49020a.remove(str);
    }

    /* renamed from: o */
    public void mo31170o(C7282a c7282a) {
        mo31167l(c7282a, PangleCreativeInfo.f40277a);
    }

    /* renamed from: p */
    public void mo31171p(C7285d c7285d) {
        mo31167l(c7285d, "browser");
    }

    /* renamed from: q */
    public void mo31172q(C7289h c7289h) {
        mo31167l(c7289h, C5126m4.i.f35930J);
    }

    /* renamed from: r */
    public void mo31173r(C7291j c7291j) {
        mo31167l(c7291j, HandleInvocationsFromAdViewer.KEY_FLAGS);
    }

    /* renamed from: s */
    public void mo31174s(C7294m c7294m) {
        mo31167l(c7294m, "gpu");
    }

    @Override // io.sentry.InterfaceC6831M0
    public void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        Enumeration mo31166k = mo31166k();
        int size = this.f49020a.size();
        String[] strArr = size == 0 ? AbstractC7386b.f49414a : new String[size];
        int i = 0;
        while (mo31166k.hasMoreElements()) {
            if (i == strArr.length) {
                strArr = (String[]) Arrays.copyOf(strArr, strArr.length + 1);
            }
            strArr[i] = (String) mo31166k.nextElement();
            i++;
        }
        if (i != strArr.length) {
            strArr = (String[]) Arrays.copyOf(strArr, i);
        }
        Arrays.sort(strArr);
        for (String str : strArr) {
            Object mo31159d = mo31159d(str);
            if (mo31159d != null) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, mo31159d);
            }
        }
        interfaceC7263p1.endObject();
    }

    /* renamed from: t */
    public void mo31175t(C7301q c7301q) {
        mo31167l(c7301q, C4933c7.f34616F);
    }

    /* renamed from: u */
    public void mo31176u(C7303s c7303s) {
        C7385a c7385a = this.f49021b;
        c7385a.m31259c();
        try {
            mo31167l(c7303s, C5115lf.f35640n);
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: v */
    public void mo31177v(C7309y c7309y) {
        mo31167l(c7309y, "runtime");
    }

    /* renamed from: w */
    public void mo31178w(C7277G c7277g) {
        mo31167l(c7277g, "spring");
    }

    /* renamed from: x */
    public void mo31179x(C7185h3 c7185h3) {
        AbstractC7386b.m31279t(c7185h3, "traceContext is required");
        mo31167l(c7185h3, "trace");
    }

    /* renamed from: y */
    public final Object m31217y(Class cls, String str) {
        Object mo31159d = mo31159d(str);
        if (cls.isInstance(mo31159d)) {
            return cls.cast(mo31159d);
        }
        return null;
    }

    public C7286e(C7286e c7286e) {
        for (Map.Entry entry : c7286e.mo31158c()) {
            if (entry != null) {
                Object value = entry.getValue();
                if (PangleCreativeInfo.f40277a.equals(entry.getKey()) && (value instanceof C7282a)) {
                    C7282a c7282a = (C7282a) value;
                    C7282a c7282a2 = new C7282a();
                    c7282a2.f48997g = c7282a.f48997g;
                    c7282a2.f48991a = c7282a.f48991a;
                    c7282a2.f48995e = c7282a.f48995e;
                    c7282a2.f48992b = c7282a.f48992b;
                    c7282a2.f48996f = c7282a.f48996f;
                    c7282a2.f48994d = c7282a.f48994d;
                    c7282a2.f48993c = c7282a.f48993c;
                    c7282a2.f48998h = AbstractC7386b.m31276q(c7282a.f48998h);
                    c7282a2.f49001k = c7282a.f49001k;
                    List list = c7282a.f48999i;
                    c7282a2.f48999i = list != null ? new ArrayList(list) : null;
                    c7282a2.f49000j = c7282a.f49000j;
                    c7282a2.f49002l = c7282a.f49002l;
                    c7282a2.f49003m = c7282a.f49003m;
                    c7282a2.f49004n = AbstractC7386b.m31276q(c7282a.f49004n);
                    mo31170o(c7282a2);
                } else if ("browser".equals(entry.getKey()) && (value instanceof C7285d)) {
                    C7285d c7285d = (C7285d) value;
                    C7285d c7285d2 = new C7285d();
                    c7285d2.f49017a = c7285d.f49017a;
                    c7285d2.f49018b = c7285d.f49018b;
                    c7285d2.f49019c = AbstractC7386b.m31276q(c7285d.f49019c);
                    mo31171p(c7285d2);
                } else if (C5126m4.i.f35930J.equals(entry.getKey()) && (value instanceof C7289h)) {
                    C7289h c7289h = (C7289h) value;
                    C7289h c7289h2 = new C7289h();
                    c7289h2.f49034a = c7289h.f49034a;
                    c7289h2.f49035b = c7289h.f49035b;
                    c7289h2.f49036c = c7289h.f49036c;
                    c7289h2.f49037d = c7289h.f49037d;
                    c7289h2.f49038e = c7289h.f49038e;
                    c7289h2.f49039f = c7289h.f49039f;
                    c7289h2.f49042i = c7289h.f49042i;
                    c7289h2.f49043j = c7289h.f49043j;
                    c7289h2.f49044k = c7289h.f49044k;
                    c7289h2.f49045l = c7289h.f49045l;
                    c7289h2.f49046m = c7289h.f49046m;
                    c7289h2.f49047n = c7289h.f49047n;
                    c7289h2.f49048o = c7289h.f49048o;
                    c7289h2.f49049p = c7289h.f49049p;
                    c7289h2.f49050q = c7289h.f49050q;
                    c7289h2.f49051r = c7289h.f49051r;
                    c7289h2.f49052s = c7289h.f49052s;
                    c7289h2.f49053t = c7289h.f49053t;
                    c7289h2.f49054u = c7289h.f49054u;
                    c7289h2.f49055v = c7289h.f49055v;
                    c7289h2.f49056w = c7289h.f49056w;
                    c7289h2.f49057x = c7289h.f49057x;
                    c7289h2.f49058y = c7289h.f49058y;
                    c7289h2.f49025A = c7289h.f49025A;
                    c7289h2.f49027C = c7289h.f49027C;
                    c7289h2.f49028D = c7289h.f49028D;
                    c7289h2.f49041h = c7289h.f49041h;
                    String[] strArr = c7289h.f49040g;
                    c7289h2.f49040g = strArr != null ? (String[]) strArr.clone() : null;
                    c7289h2.f49026B = c7289h.f49026B;
                    TimeZone timeZone = c7289h.f49059z;
                    c7289h2.f49059z = timeZone != null ? (TimeZone) timeZone.clone() : null;
                    c7289h2.f49029E = c7289h.f49029E;
                    c7289h2.f49030F = c7289h.f49030F;
                    c7289h2.f49031G = c7289h.f49031G;
                    c7289h2.f49032H = c7289h.f49032H;
                    c7289h2.f49033I = AbstractC7386b.m31276q(c7289h.f49033I);
                    mo31172q(c7289h2);
                } else if (C4933c7.f34616F.equals(entry.getKey()) && (value instanceof C7301q)) {
                    C7301q c7301q = (C7301q) value;
                    C7301q c7301q2 = new C7301q();
                    c7301q2.f49117a = c7301q.f49117a;
                    c7301q2.f49118b = c7301q.f49118b;
                    c7301q2.f49119c = c7301q.f49119c;
                    c7301q2.f49120d = c7301q.f49120d;
                    c7301q2.f49121e = c7301q.f49121e;
                    c7301q2.f49122f = c7301q.f49122f;
                    c7301q2.f49123g = AbstractC7386b.m31276q(c7301q.f49123g);
                    mo31175t(c7301q2);
                } else if ("runtime".equals(entry.getKey()) && (value instanceof C7309y)) {
                    C7309y c7309y = (C7309y) value;
                    C7309y c7309y2 = new C7309y();
                    c7309y2.f49164a = c7309y.f49164a;
                    c7309y2.f49165b = c7309y.f49165b;
                    c7309y2.f49166c = c7309y.f49166c;
                    c7309y2.f49167d = AbstractC7386b.m31276q(c7309y.f49167d);
                    mo31177v(c7309y2);
                } else if ("feedback".equals(entry.getKey()) && (value instanceof C7292k)) {
                    C7292k c7292k = (C7292k) value;
                    C7292k c7292k2 = new C7292k();
                    c7292k2.f49065a = c7292k.f49065a;
                    c7292k2.f49066b = c7292k.f49066b;
                    c7292k2.f49067c = c7292k.f49067c;
                    c7292k2.f49068d = c7292k.f49068d;
                    c7292k2.f49069e = c7292k.f49069e;
                    c7292k2.f49070f = c7292k.f49070f;
                    c7292k2.f49071g = AbstractC7386b.m31276q(c7292k.f49071g);
                    mo31167l(c7292k2, "feedback");
                } else if ("gpu".equals(entry.getKey()) && (value instanceof C7294m)) {
                    C7294m c7294m = (C7294m) value;
                    C7294m c7294m2 = new C7294m();
                    c7294m2.f49076a = c7294m.f49076a;
                    c7294m2.f49077b = c7294m.f49077b;
                    c7294m2.f49078c = c7294m.f49078c;
                    c7294m2.f49079d = c7294m.f49079d;
                    c7294m2.f49080e = c7294m.f49080e;
                    c7294m2.f49081f = c7294m.f49081f;
                    c7294m2.f49082g = c7294m.f49082g;
                    c7294m2.f49083h = c7294m.f49083h;
                    c7294m2.f49084i = c7294m.f49084i;
                    c7294m2.f49085j = AbstractC7386b.m31276q(c7294m.f49085j);
                    mo31174s(c7294m2);
                } else if ("trace".equals(entry.getKey()) && (value instanceof C7185h3)) {
                    mo31179x(new C7185h3((C7185h3) value));
                } else if ("profile".equals(entry.getKey()) && (value instanceof C7408v1)) {
                    C7408v1 c7408v1 = (C7408v1) value;
                    C7408v1 c7408v12 = new C7408v1();
                    c7408v12.f49441a = c7408v1.f49441a;
                    ConcurrentHashMap m31276q = AbstractC7386b.m31276q(c7408v1.f49442b);
                    if (m31276q != null) {
                        c7408v12.f49442b = m31276q;
                    }
                    mo31167l(c7408v12, "profile");
                } else if (C5115lf.f35640n.equals(entry.getKey()) && (value instanceof C7303s)) {
                    C7303s c7303s = (C7303s) value;
                    C7303s c7303s2 = new C7303s();
                    c7303s2.f49136a = c7303s.f49136a;
                    c7303s2.f49137b = AbstractC7386b.m31276q(c7303s.f49137b);
                    c7303s2.f49141f = AbstractC7386b.m31276q(c7303s.f49141f);
                    c7303s2.f49138c = c7303s.f49138c;
                    c7303s2.f49139d = c7303s.f49139d;
                    c7303s2.f49140e = c7303s.f49140e;
                    mo31176u(c7303s2);
                } else if ("spring".equals(entry.getKey()) && (value instanceof C7277G)) {
                    C7277G c7277g = (C7277G) value;
                    C7277G c7277g2 = new C7277G();
                    c7277g2.f48966a = c7277g.f48966a;
                    c7277g2.f48967b = AbstractC7386b.m31276q(c7277g.f48967b);
                    mo31178w(c7277g2);
                } else if ("art".equals(entry.getKey()) && (value instanceof C7284c)) {
                    C7284c c7284c = (C7284c) value;
                    C7284c c7284c2 = new C7284c();
                    c7284c2.f49005a = c7284c.f49005a;
                    c7284c2.f49006b = c7284c.f49006b;
                    c7284c2.f49007c = c7284c.f49007c;
                    c7284c2.f49008d = c7284c.f49008d;
                    c7284c2.f49009e = c7284c.f49009e;
                    c7284c2.f49010f = c7284c.f49010f;
                    c7284c2.f49011g = c7284c.f49011g;
                    c7284c2.f49012h = c7284c.f49012h;
                    c7284c2.f49013i = c7284c.f49013i;
                    c7284c2.f49014j = c7284c.f49014j;
                    c7284c2.f49015k = c7284c.f49015k;
                    c7284c2.f49016l = AbstractC7386b.m31276q(c7284c.f49016l);
                    mo31167l(c7284c2, "art");
                } else {
                    mo31167l(value, (String) entry.getKey());
                }
            }
        }
    }
}
