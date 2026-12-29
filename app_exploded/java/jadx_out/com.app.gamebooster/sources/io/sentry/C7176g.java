package io.sentry;

import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7176g implements InterfaceC6831M0, Comparable {

    /* renamed from: k */
    public static final Map f48723k = Collections.EMPTY_MAP;

    /* renamed from: a */
    public final Long f48724a;

    /* renamed from: b */
    public Date f48725b;

    /* renamed from: c */
    public final Long f48726c;

    /* renamed from: d */
    public String f48727d;

    /* renamed from: e */
    public String f48728e;

    /* renamed from: f */
    public volatile Map f48729f;

    /* renamed from: g */
    public String f48730g;

    /* renamed from: h */
    public String f48731h;

    /* renamed from: i */
    public EnumC7361t2 f48732i;

    /* renamed from: j */
    public ConcurrentHashMap f48733j;

    public C7176g(Date date) {
        this.f48729f = f48723k;
        this.f48726c = Long.valueOf(System.nanoTime());
        this.f48725b = date;
        this.f48724a = null;
    }

    /* renamed from: a */
    public static boolean m31119a(C7176g c7176g, C7176g c7176g2) {
        return c7176g.m31121c().getTime() == c7176g2.m31121c().getTime() && AbstractC7386b.m31268i(c7176g.f48727d, c7176g2.f48727d) && AbstractC7386b.m31268i(c7176g.f48728e, c7176g2.f48728e) && AbstractC7386b.m31268i(c7176g.f48730g, c7176g2.f48730g) && AbstractC7386b.m31268i(c7176g.f48731h, c7176g2.f48731h) && c7176g.f48732i == c7176g2.f48732i;
    }

    /* renamed from: b */
    public final Map m31120b() {
        Map map;
        Map map2 = this.f48729f;
        Map map3 = f48723k;
        if (map2 != map3) {
            return map2;
        }
        synchronized (this) {
            try {
                map = this.f48729f;
                if (map == map3) {
                    map = new ConcurrentHashMap();
                    this.f48729f = map;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    /* renamed from: c */
    public final Date m31121c() {
        Date date = this.f48725b;
        if (date != null) {
            return date;
        }
        Long l = this.f48724a;
        if (l == null) {
            throw new IllegalStateException("No timestamp set for breadcrumb");
        }
        Date date2 = new Date(l.longValue());
        this.f48725b = date2;
        return date2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f48726c.compareTo(((C7176g) obj).f48726c);
    }

    /* renamed from: d */
    public final void m31122d(Object obj, String str) {
        if (str == null) {
            return;
        }
        if (obj != null) {
            m31120b().put(str, obj);
            return;
        }
        Map map = this.f48729f;
        if (map != f48723k) {
            map.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7176g.class != obj.getClass()) {
            return false;
        }
        C7176g c7176g = (C7176g) obj;
        return C5614g.f40092e.equals(this.f48728e) ? m31119a(this, c7176g) && AbstractC7386b.m31268i(this.f48729f.get("status_code"), c7176g.f48729f.get("status_code")) && AbstractC7386b.m31268i(this.f48729f.get("url"), c7176g.f48729f.get("url")) && AbstractC7386b.m31268i(this.f48729f.get("method"), c7176g.f48729f.get("method")) && AbstractC7386b.m31268i(this.f48729f.get("http.fragment"), c7176g.f48729f.get("http.fragment")) && AbstractC7386b.m31268i(this.f48729f.get("http.query"), c7176g.f48729f.get("http.query")) : m31119a(this, c7176g);
    }

    public final int hashCode() {
        return C5614g.f40092e.equals(this.f48728e) ? Arrays.hashCode(new Object[]{Long.valueOf(m31121c().getTime()), this.f48727d, this.f48728e, this.f48730g, this.f48731h, this.f48732i, this.f48729f.get("status_code"), this.f48729f.get("url"), this.f48729f.get("method"), this.f48729f.get("http.fragment"), this.f48729f.get("http.query")}) : Arrays.hashCode(new Object[]{Long.valueOf(m31121c().getTime()), this.f48727d, this.f48728e, this.f48730g, this.f48731h, this.f48732i});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        InterfaceC7263p1 mo30639l = interfaceC7263p1.mo30639l("timestamp");
        Long l = this.f48724a;
        mo30639l.mo30640n(l != null ? AbstractC7152a.m31018E(l.longValue()) : AbstractC7152a.m31017D(m31121c()));
        if (this.f48727d != null) {
            interfaceC7263p1.mo30639l("message").mo30640n(this.f48727d);
        }
        if (this.f48728e != null) {
            interfaceC7263p1.mo30639l("type").mo30640n(this.f48728e);
        }
        interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f48729f);
        if (this.f48730g != null) {
            interfaceC7263p1.mo30639l("category").mo30640n(this.f48730g);
        }
        if (this.f48731h != null) {
            interfaceC7263p1.mo30639l("origin").mo30640n(this.f48731h);
        }
        if (this.f48732i != null) {
            interfaceC7263p1.mo30639l("level").mo30647u(iLogger, this.f48732i);
        }
        ConcurrentHashMap concurrentHashMap = this.f48733j;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48733j, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }

    public C7176g(long j) {
        this.f48729f = f48723k;
        this.f48726c = Long.valueOf(System.nanoTime());
        this.f48724a = Long.valueOf(j);
        this.f48725b = null;
    }

    public C7176g(C7176g c7176g) {
        ConcurrentHashMap m31276q;
        this.f48729f = f48723k;
        this.f48726c = Long.valueOf(System.nanoTime());
        this.f48725b = c7176g.f48725b;
        this.f48724a = c7176g.f48724a;
        this.f48727d = c7176g.f48727d;
        this.f48728e = c7176g.f48728e;
        this.f48730g = c7176g.f48730g;
        this.f48731h = c7176g.f48731h;
        if (!c7176g.f48729f.isEmpty() && (m31276q = AbstractC7386b.m31276q(c7176g.f48729f)) != null) {
            this.f48729f = m31276q;
        }
        this.f48733j = AbstractC7386b.m31276q(c7176g.f48733j);
        this.f48732i = c7176g.f48732i;
    }

    public C7176g() {
        this(System.currentTimeMillis());
    }
}
