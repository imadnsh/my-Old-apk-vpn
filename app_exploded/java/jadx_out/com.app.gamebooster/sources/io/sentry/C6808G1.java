package io.sentry;

import com.unity3d.ads.BuildConfig;
import io.sentry.config.AbstractC7152a;
import io.sentry.featureflags.C7173b;
import io.sentry.featureflags.C7175d;
import io.sentry.featureflags.InterfaceC7174c;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7282a;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7291j;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7398n;
import io.sentry.util.C7385a;
import io.sentry.util.C7394j;
import io.sentry.util.C7397m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.C8500yQ;

/* renamed from: io.sentry.G1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6808G1 implements InterfaceC7168f0 {

    /* renamed from: a */
    public InterfaceC7317r0 f47372a;

    /* renamed from: b */
    public final WeakReference f47373b;

    /* renamed from: c */
    public C7279I f47374c;

    /* renamed from: d */
    public String f47375d;

    /* renamed from: e */
    public C7302r f47376e;

    /* renamed from: f */
    public ArrayList f47377f;

    /* renamed from: g */
    public volatile Object f47378g;

    /* renamed from: h */
    public final ConcurrentHashMap f47379h;

    /* renamed from: i */
    public final ConcurrentHashMap f47380i;

    /* renamed from: j */
    public final ConcurrentHashMap f47381j;

    /* renamed from: k */
    public final CopyOnWriteArrayList f47382k;

    /* renamed from: l */
    public volatile C6864U2 f47383l;

    /* renamed from: m */
    public volatile C7171f3 f47384m;

    /* renamed from: n */
    public final C7385a f47385n;

    /* renamed from: o */
    public final C7385a f47386o;

    /* renamed from: p */
    public final C7385a f47387p;

    /* renamed from: q */
    public final C7286e f47388q;

    /* renamed from: r */
    public final CopyOnWriteArrayList f47389r;

    /* renamed from: s */
    public C8500yQ f47390s;

    /* renamed from: t */
    public C7307w f47391t;

    /* renamed from: u */
    public InterfaceC7228k0 f47392u;

    /* renamed from: v */
    public final Map f47393v;

    /* renamed from: w */
    public final InterfaceC7174c f47394w;

    public C6808G1(C6864U2 c6864u2) {
        this.f47373b = new WeakReference(null);
        this.f47377f = new ArrayList();
        this.f47379h = new ConcurrentHashMap();
        this.f47380i = new ConcurrentHashMap();
        this.f47381j = new ConcurrentHashMap();
        this.f47382k = new CopyOnWriteArrayList();
        this.f47385n = new C7385a();
        this.f47386o = new C7385a();
        this.f47387p = new C7385a();
        this.f47388q = new C7286e();
        this.f47389r = new CopyOnWriteArrayList();
        this.f47391t = C7307w.f49159b;
        this.f47392u = C7169f1.f48693a;
        this.f47393v = Collections.synchronizedMap(new WeakHashMap());
        AbstractC7386b.m31279t(c6864u2, "SentryOptions is required.");
        this.f47383l = c6864u2;
        this.f47378g = m30453b(this.f47383l.getMaxBreadcrumbs());
        int maxFeatureFlags = c6864u2.getMaxFeatureFlags();
        this.f47394w = maxFeatureFlags > 0 ? new C7173b(maxFeatureFlags, Collections.EMPTY_LIST) : C7175d.f48722a;
        this.f47390s = new C8500yQ(6);
    }

    /* renamed from: b */
    public static Queue m30453b(int i) {
        return i > 0 ? new C7246m3(new C7222j(i)) : new C6786B();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: A */
    public final void mo30454A(InterfaceC7317r0 interfaceC7317r0) {
        C7385a c7385a = this.f47386o;
        c7385a.m31259c();
        try {
            this.f47372a = interfaceC7317r0;
            for (InterfaceC7177g0 interfaceC7177g0 : this.f47383l.getScopeObservers()) {
                if (interfaceC7317r0 != null) {
                    interfaceC7177g0.mo30519l(interfaceC7317r0.getName());
                    interfaceC7177g0.mo30896c(interfaceC7317r0.mo31090t(), this);
                } else {
                    interfaceC7177g0.mo30519l(null);
                    interfaceC7177g0.mo30896c(null, this);
                }
            }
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

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: B */
    public final List mo30455B() {
        return this.f47377f;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: C */
    public final C7279I mo30456C() {
        return this.f47374c;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: D */
    public final String mo30457D() {
        InterfaceC7317r0 interfaceC7317r0 = this.f47372a;
        if (interfaceC7317r0 != null) {
            return interfaceC7317r0.getName();
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: E */
    public final void mo30458E() {
        C7385a c7385a = this.f47386o;
        c7385a.m31259c();
        try {
            this.f47372a = null;
            c7385a.close();
            for (InterfaceC7177g0 interfaceC7177g0 : this.f47383l.getScopeObservers()) {
                interfaceC7177g0.mo30519l(null);
                interfaceC7177g0.mo30896c(null, this);
            }
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: F */
    public final void mo30459F(String str) {
        if (str == null) {
            return;
        }
        this.f47380i.remove(str);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: G */
    public final InterfaceC7174c mo30460G() {
        return this.f47394w;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: H */
    public final void mo30461H(String str) {
        this.f47388q.mo31169n(str);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: I */
    public final C7171f3 mo30462I() {
        return this.f47384m;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: J */
    public final EnumC7361t2 mo30463J() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: K */
    public final void mo30464K(C8500yQ c8500yQ) {
        this.f47390s = c8500yQ;
        C7185h3 c7185h3 = new C7185h3((C7307w) c8500yQ.f61103b, (C7226j3) c8500yQ.f61104c, BuildConfig.FLAVOR, null);
        c7185h3.f48767i = "auto";
        Iterator<InterfaceC7177g0> it = this.f47383l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30896c(c7185h3, this);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: L */
    public final C8500yQ mo30465L() {
        return this.f47390s;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: M */
    public final void mo30466M(String str) {
        this.f47375d = str;
        C7286e c7286e = this.f47388q;
        C7282a mo31160e = c7286e.mo31160e();
        if (mo31160e == null) {
            mo31160e = new C7282a();
            c7286e.mo31170o(mo31160e);
        }
        if (str == null) {
            mo31160e.f48999i = null;
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            mo31160e.f48999i = arrayList;
        }
        Iterator<InterfaceC7177g0> it = this.f47383l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30513d(c7286e);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: N */
    public final InterfaceC7228k0 mo30467N() {
        return this.f47392u;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: O */
    public final void mo30468O(C6871W1 c6871w1) {
        for (C6863U1 c6863u1 : ((ConcurrentHashMap) c6871w1.f47566b).values()) {
            this.f47380i.put(c6863u1.f47556a, c6863u1);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: P */
    public final void mo30469P(Object obj, String str) {
        this.f47388q.mo31167l(obj, str);
        Iterator<InterfaceC7177g0> it = this.f47383l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30513d(this.f47388q);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: Q */
    public final List mo30470Q() {
        return new CopyOnWriteArrayList(this.f47389r);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: R */
    public final void mo30471R(C7230k2 c7230k2) {
        InterfaceC7262p0 interfaceC7262p0;
        if (!this.f47383l.isTracingEnabled() || c7230k2.m30653a() == null) {
            return;
        }
        Map map = this.f47393v;
        Throwable m30653a = c7230k2.m30653a();
        AbstractC7386b.m31279t(m30653a, "throwable cannot be null");
        while (m30653a.getCause() != null && m30653a.getCause() != m30653a) {
            m30653a = m30653a.getCause();
        }
        C7394j c7394j = (C7394j) map.get(m30653a);
        if (c7394j != null) {
            WeakReference weakReference = c7394j.f49423a;
            if (c7230k2.f47584b.mo31165j() == null && (interfaceC7262p0 = (InterfaceC7262p0) weakReference.get()) != null) {
                c7230k2.f47584b.mo31179x(interfaceC7262p0.mo31090t());
            }
            String str = (String) c7394j.f49424b;
            if (c7230k2.f48850v != null || str == null) {
                return;
            }
            c7230k2.f48850v = str;
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: S */
    public final void mo30472S() {
        C7385a c7385a = this.f47385n;
        c7385a.m31259c();
        try {
            this.f47384m = null;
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

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: T */
    public final C8500yQ mo30473T(InterfaceC6796D1 interfaceC6796D1) {
        C7385a c7385a = this.f47387p;
        c7385a.m31259c();
        try {
            interfaceC6796D1.mo30444b(this.f47390s);
            C8500yQ c8500yQ = new C8500yQ(this.f47390s);
            c7385a.close();
            return c8500yQ;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: U */
    public final void mo30474U(InterfaceC6804F1 interfaceC6804F1) {
        C7385a c7385a = this.f47386o;
        c7385a.m31259c();
        try {
            interfaceC6804F1.mo8131f(this.f47372a);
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

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: V */
    public final void mo30475V(C7307w c7307w) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: W */
    public final List mo30476W() {
        return AbstractC7386b.m31285z(this.f47382k);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: a */
    public final C7302r mo30477a() {
        return this.f47376e;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: c */
    public final InterfaceC7262p0 mo30478c() {
        InterfaceC7262p0 mo31086p;
        InterfaceC7262p0 interfaceC7262p0 = (InterfaceC7262p0) this.f47373b.get();
        if (interfaceC7262p0 != null) {
            return interfaceC7262p0;
        }
        InterfaceC7317r0 interfaceC7317r0 = this.f47372a;
        return (interfaceC7317r0 == null || (mo31086p = interfaceC7317r0.mo31086p()) == null) ? interfaceC7317r0 : mo31086p;
    }

    @Override // io.sentry.InterfaceC7168f0
    public final void clear() {
        this.f47374c = null;
        this.f47376e = null;
        this.f47375d = null;
        this.f47377f.clear();
        mo30497x();
        this.f47379h.clear();
        this.f47380i.clear();
        this.f47381j.clear();
        this.f47388q.mo31156a();
        this.f47382k.clear();
        mo30458E();
        this.f47389r.clear();
        Iterator<InterfaceC7177g0> it = this.f47383l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30516h();
        }
        this.f47394w.clear();
        Iterator<InterfaceC7177g0> it2 = this.f47383l.getScopeObservers().iterator();
        while (it2.hasNext()) {
            it2.next().mo30513d(this.f47388q);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: clone */
    public final InterfaceC7168f0 m36878clone() {
        return new C6808G1(this);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: e */
    public final void mo30479e(C7176g c7176g) {
        mo30481h(c7176g, null);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: g */
    public final void mo30480g(String str, Boolean bool) {
        this.f47394w.mo31118p(str, bool);
    }

    @Override // io.sentry.InterfaceC7168f0
    public final Map getAttributes() {
        return AbstractC7386b.m31276q(this.f47380i);
    }

    @Override // io.sentry.InterfaceC7168f0
    public final Map getExtras() {
        return this.f47381j;
    }

    @Override // io.sentry.InterfaceC7168f0
    public final C7291j getFeatureFlags() {
        return this.f47394w.getFeatureFlags();
    }

    @Override // io.sentry.InterfaceC7168f0
    public final String getScreen() {
        return this.f47375d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.Queue] */
    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: h */
    public final void mo30481h(C7176g c7176g, C6826L c6826l) {
        if (c7176g == null || (this.f47378g instanceof C6786B) || AbstractC7398n.m31302b()) {
            return;
        }
        InterfaceC6805F2 beforeBreadcrumb = this.f47383l.getBeforeBreadcrumb();
        if (beforeBreadcrumb != null) {
            if (c6826l == null) {
                c6826l = new C6826L();
            }
            try {
                C7397m m31301a = AbstractC7398n.m31301a();
                try {
                    c7176g = beforeBreadcrumb.mo30452a(c7176g, c6826l);
                    if (m31301a != null) {
                        m31301a.close();
                    }
                } finally {
                }
            } catch (Throwable th) {
                this.f47383l.getLogger().mo30504f(EnumC7361t2.ERROR, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb.", th);
                if (th.getMessage() != null) {
                    c7176g.m31122d(th.getMessage(), "sentry:message");
                }
            }
        }
        if (c7176g == null) {
            this.f47383l.getLogger().mo30505i(EnumC7361t2.INFO, "Breadcrumb was dropped by beforeBreadcrumb", new Object[0]);
            return;
        }
        this.f47378g.add(c7176g);
        for (InterfaceC7177g0 interfaceC7177g0 : this.f47383l.getScopeObservers()) {
            interfaceC7177g0.mo30897e(c7176g);
            interfaceC7177g0.mo30511a(this.f47378g);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: i */
    public final void mo30482i(List list) {
        this.f47377f = new ArrayList(list);
        Iterator<InterfaceC7177g0> it = this.f47383l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30517i(list);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: j */
    public final C6864U2 mo30483j() {
        return this.f47383l;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: k */
    public final void mo30484k(C7279I c7279i) {
        this.f47374c = c7279i;
        Iterator<InterfaceC7177g0> it = this.f47383l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30898k(c7279i);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: l */
    public final InterfaceC7317r0 mo30485l() {
        return this.f47372a;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: m */
    public final void mo30486m(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            this.f47379h.remove(str);
            for (InterfaceC7177g0 interfaceC7177g0 : this.f47383l.getScopeObservers()) {
                interfaceC7177g0.mo30515g(str);
                interfaceC7177g0.mo30518j(this.f47379h);
            }
            return;
        }
        this.f47379h.put(str, str2);
        for (InterfaceC7177g0 interfaceC7177g02 : this.f47383l.getScopeObservers()) {
            interfaceC7177g02.mo30520m(str, str2);
            interfaceC7177g02.mo30518j(this.f47379h);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: n */
    public final C7171f3 mo30487n() {
        C7385a c7385a = this.f47385n;
        c7385a.m31259c();
        try {
            C7171f3 c7171f3 = null;
            if (this.f47384m != null) {
                C7171f3 c7171f32 = this.f47384m;
                c7171f32.getClass();
                c7171f32.m31116b(new Date());
                this.f47383l.getContinuousProfiler().mo30624d();
                C7171f3 clone = this.f47384m.clone();
                this.f47384m = null;
                c7171f3 = clone;
            }
            c7385a.close();
            return c7171f3;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: o */
    public final void mo30488o(Throwable th, C7180g3 c7180g3, String str) {
        AbstractC7386b.m31279t(th, "throwable is required");
        AbstractC7386b.m31279t(str, "transactionName is required");
        while (th.getCause() != null && th.getCause() != th) {
            th = th.getCause();
        }
        Map map = this.f47393v;
        if (map.containsKey(th)) {
            return;
        }
        map.put(th, new C7394j(new WeakReference(c7180g3), str));
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: p */
    public final C7307w mo30489p() {
        return this.f47391t;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: q */
    public final void mo30490q(String str, String str2) {
        if (str2 == null) {
            this.f47381j.remove(str);
            for (InterfaceC7177g0 interfaceC7177g0 : this.f47383l.getScopeObservers()) {
                interfaceC7177g0.mo30512b(str);
                interfaceC7177g0.mo30514f(this.f47381j);
            }
            return;
        }
        this.f47381j.put(str, str2);
        for (InterfaceC7177g0 interfaceC7177g02 : this.f47383l.getScopeObservers()) {
            interfaceC7177g02.mo30521q(str, str2);
            interfaceC7177g02.mo30514f(this.f47381j);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: r */
    public final void mo30491r(C7307w c7307w) {
        this.f47391t = c7307w;
        Iterator<InterfaceC7177g0> it = this.f47383l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30522r(c7307w);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: s */
    public final C7213c mo30492s() {
        C7385a c7385a = this.f47385n;
        c7385a.m31259c();
        try {
            if (this.f47384m != null) {
                C7171f3 c7171f3 = this.f47384m;
                c7171f3.getClass();
                c7171f3.m31116b(new Date());
                this.f47383l.getContinuousProfiler().mo30624d();
            }
            C7171f3 c7171f32 = this.f47384m;
            C7213c c7213c = null;
            if (this.f47383l.getRelease() != null) {
                String distinctId = this.f47383l.getDistinctId();
                C7279I c7279i = this.f47374c;
                this.f47384m = new C7171f3(EnumC7166e3.Ok, new Date(), new Date(), 0, distinctId, AbstractC7152a.m31052v(), Boolean.TRUE, null, null, c7279i != null ? c7279i.f48971d : null, null, this.f47383l.getEnvironment(), this.f47383l.getRelease(), null);
                c7213c = new C7213c(5, this.f47384m.clone(), c7171f32 != null ? c7171f32.clone() : null);
            } else {
                this.f47383l.getLogger().mo30505i(EnumC7361t2.WARNING, "Release is not set on SentryOptions. Session could not be started", new Object[0]);
            }
            c7385a.close();
            return c7213c;
        } catch (Throwable th) {
            try {
                c7385a.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Queue] */
    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: t */
    public final Queue mo30493t() {
        return this.f47378g;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: u */
    public final void mo30494u(Object obj, String str) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            mo30459F(str);
        } else {
            this.f47380i.put(str, new C6863U1(str, obj));
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: v */
    public final C7171f3 mo30495v(InterfaceC6800E1 interfaceC6800E1) {
        C7385a c7385a = this.f47385n;
        c7385a.m31259c();
        try {
            interfaceC6800E1.mo8129b(this.f47384m);
            C7171f3 clone = this.f47384m != null ? this.f47384m.clone() : null;
            c7385a.close();
            return clone;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: w */
    public final Map mo30496w() {
        return AbstractC7386b.m31276q(this.f47379h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Collection] */
    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: x */
    public final void mo30497x() {
        this.f47378g.clear();
        Iterator<InterfaceC7177g0> it = this.f47383l.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30511a(this.f47378g);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: y */
    public final List mo30498y() {
        return this.f47382k;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: z */
    public final C7286e mo30499z() {
        return this.f47388q;
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m36868clone() {
        return new C6808G1(this);
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object, java.util.Collection] */
    public C6808G1(C6808G1 c6808g1) {
        C7279I c7279i;
        C7302r c7302r = null;
        this.f47373b = new WeakReference(null);
        this.f47377f = new ArrayList();
        this.f47379h = new ConcurrentHashMap();
        this.f47380i = new ConcurrentHashMap();
        this.f47381j = new ConcurrentHashMap();
        this.f47382k = new CopyOnWriteArrayList();
        this.f47385n = new C7385a();
        this.f47386o = new C7385a();
        this.f47387p = new C7385a();
        this.f47388q = new C7286e();
        this.f47389r = new CopyOnWriteArrayList();
        this.f47391t = C7307w.f49159b;
        this.f47392u = C7169f1.f48693a;
        this.f47393v = Collections.synchronizedMap(new WeakHashMap());
        this.f47372a = c6808g1.f47372a;
        this.f47373b = c6808g1.f47373b;
        this.f47384m = c6808g1.f47384m;
        this.f47383l = c6808g1.f47383l;
        this.f47392u = c6808g1.f47392u;
        C7279I c7279i2 = c6808g1.f47374c;
        if (c7279i2 != null) {
            c7279i = new C7279I();
            c7279i.f48968a = c7279i2.f48968a;
            c7279i.f48970c = c7279i2.f48970c;
            c7279i.f48969b = c7279i2.f48969b;
            c7279i.f48971d = c7279i2.f48971d;
            c7279i.f48972e = c7279i2.f48972e;
            c7279i.f48973f = c7279i2.f48973f;
            c7279i.f48974g = AbstractC7386b.m31276q(c7279i2.f48974g);
            c7279i.f48975h = AbstractC7386b.m31276q(c7279i2.f48975h);
        } else {
            c7279i = null;
        }
        this.f47374c = c7279i;
        this.f47375d = c6808g1.f47375d;
        this.f47391t = c6808g1.f47391t;
        C7302r c7302r2 = c6808g1.f47376e;
        if (c7302r2 != null) {
            c7302r = new C7302r();
            c7302r.f49124a = c7302r2.f49124a;
            c7302r.f49128e = c7302r2.f49128e;
            c7302r.f49125b = c7302r2.f49125b;
            c7302r.f49126c = c7302r2.f49126c;
            c7302r.f49129f = AbstractC7386b.m31276q(c7302r2.f49129f);
            c7302r.f49130g = AbstractC7386b.m31276q(c7302r2.f49130g);
            c7302r.f49132i = AbstractC7386b.m31276q(c7302r2.f49132i);
            c7302r.f49135l = AbstractC7386b.m31276q(c7302r2.f49135l);
            c7302r.f49127d = c7302r2.f49127d;
            c7302r.f49133j = c7302r2.f49133j;
            c7302r.f49131h = c7302r2.f49131h;
            c7302r.f49134k = c7302r2.f49134k;
        }
        this.f47376e = c7302r;
        this.f47377f = new ArrayList(c6808g1.f47377f);
        this.f47382k = new CopyOnWriteArrayList(c6808g1.f47382k);
        C7176g[] c7176gArr = (C7176g[]) c6808g1.f47378g.toArray(new C7176g[0]);
        Queue m30453b = m30453b(c6808g1.f47383l.getMaxBreadcrumbs());
        for (C7176g c7176g : c7176gArr) {
            m30453b.add(new C7176g(c7176g));
        }
        this.f47378g = m30453b;
        ConcurrentHashMap concurrentHashMap = c6808g1.f47379h;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (entry != null) {
                concurrentHashMap2.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        this.f47379h = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = c6808g1.f47380i;
        ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
        for (Map.Entry entry2 : concurrentHashMap3.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap4.put((String) entry2.getKey(), (C6863U1) entry2.getValue());
            }
        }
        this.f47380i = concurrentHashMap4;
        ConcurrentHashMap concurrentHashMap5 = c6808g1.f47381j;
        ConcurrentHashMap concurrentHashMap6 = new ConcurrentHashMap();
        for (Map.Entry entry3 : concurrentHashMap5.entrySet()) {
            if (entry3 != null) {
                concurrentHashMap6.put((String) entry3.getKey(), entry3.getValue());
            }
        }
        this.f47381j = concurrentHashMap6;
        this.f47388q = new C7286e(c6808g1.f47388q);
        this.f47389r = new CopyOnWriteArrayList(c6808g1.f47389r);
        this.f47394w = c6808g1.f47394w.m36875clone();
        this.f47390s = new C8500yQ(c6808g1.f47390s);
    }
}
