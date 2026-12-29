package io.sentry;

import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7291j;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.C8500yQ;

/* renamed from: io.sentry.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7250n implements InterfaceC7168f0 {

    /* renamed from: a */
    public final InterfaceC7168f0 f48882a;

    /* renamed from: b */
    public final InterfaceC7168f0 f48883b;

    /* renamed from: c */
    public final InterfaceC7168f0 f48884c;

    public C7250n(InterfaceC7168f0 interfaceC7168f0, InterfaceC7168f0 interfaceC7168f02, InterfaceC7168f0 interfaceC7168f03) {
        this.f48882a = interfaceC7168f0;
        this.f48883b = interfaceC7168f02;
        this.f48884c = interfaceC7168f03;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: A */
    public final void mo30454A(InterfaceC7317r0 interfaceC7317r0) {
        m31189d(null).mo30454A(interfaceC7317r0);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: B */
    public final List mo30455B() {
        List mo30455B = this.f48884c.mo30455B();
        if (!mo30455B.isEmpty()) {
            return mo30455B;
        }
        List mo30455B2 = this.f48883b.mo30455B();
        return !mo30455B2.isEmpty() ? mo30455B2 : this.f48882a.mo30455B();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: C */
    public final C7279I mo30456C() {
        C7279I mo30456C = this.f48884c.mo30456C();
        if (mo30456C != null) {
            return mo30456C;
        }
        C7279I mo30456C2 = this.f48883b.mo30456C();
        return mo30456C2 != null ? mo30456C2 : this.f48882a.mo30456C();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: D */
    public final String mo30457D() {
        String mo30457D = this.f48884c.mo30457D();
        if (mo30457D != null) {
            return mo30457D;
        }
        String mo30457D2 = this.f48883b.mo30457D();
        return mo30457D2 != null ? mo30457D2 : this.f48882a.mo30457D();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: E */
    public final void mo30458E() {
        m31189d(null).mo30458E();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: F */
    public final void mo30459F(String str) {
        m31189d(null).mo30459F(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c1, code lost:
    
        if (r10.f48718c >= r14.f48718c) goto L71;
     */
    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.featureflags.InterfaceC7174c mo30460G() {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C7250n.mo30460G():io.sentry.featureflags.c");
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: H */
    public final void mo30461H(String str) {
        m31189d(null).mo30461H(str);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: I */
    public final C7171f3 mo30462I() {
        C7171f3 mo30462I = this.f48884c.mo30462I();
        if (mo30462I != null) {
            return mo30462I;
        }
        C7171f3 mo30462I2 = this.f48883b.mo30462I();
        return mo30462I2 != null ? mo30462I2 : this.f48882a.mo30462I();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: J */
    public final EnumC7361t2 mo30463J() {
        EnumC7361t2 mo30463J = this.f48884c.mo30463J();
        if (mo30463J != null) {
            return mo30463J;
        }
        EnumC7361t2 mo30463J2 = this.f48883b.mo30463J();
        return mo30463J2 != null ? mo30463J2 : this.f48882a.mo30463J();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: K */
    public final void mo30464K(C8500yQ c8500yQ) {
        m31189d(null).mo30464K(c8500yQ);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: L */
    public final C8500yQ mo30465L() {
        return m31189d(null).mo30465L();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: M */
    public final void mo30466M(String str) {
        m31189d(null).mo30466M(str);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: N */
    public final InterfaceC7228k0 mo30467N() {
        InterfaceC7228k0 mo30467N = this.f48884c.mo30467N();
        if (!(mo30467N instanceof C7169f1)) {
            return mo30467N;
        }
        InterfaceC7228k0 mo30467N2 = this.f48883b.mo30467N();
        return !(mo30467N2 instanceof C7169f1) ? mo30467N2 : this.f48882a.mo30467N();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: O */
    public final void mo30468O(C6871W1 c6871w1) {
        m31189d(null).mo30468O(c6871w1);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: P */
    public final void mo30469P(Object obj, String str) {
        m31189d(null).mo30469P(obj, str);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: Q */
    public final List mo30470Q() {
        List mo30470Q = this.f48882a.mo30470Q();
        List mo30470Q2 = this.f48883b.mo30470Q();
        List mo30470Q3 = this.f48884c.mo30470Q();
        boolean isEmpty = mo30470Q.isEmpty();
        boolean isEmpty2 = mo30470Q2.isEmpty();
        boolean isEmpty3 = mo30470Q3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (List) m31188b(mo30470Q, mo30470Q2, mo30470Q3);
        }
        if (isEmpty2 && isEmpty3) {
            return mo30470Q;
        }
        if (isEmpty && isEmpty3) {
            return mo30470Q2;
        }
        if (isEmpty && isEmpty2) {
            return mo30470Q3;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(mo30470Q);
        copyOnWriteArrayList.addAll(mo30470Q2);
        copyOnWriteArrayList.addAll(mo30470Q3);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: R */
    public final void mo30471R(C7230k2 c7230k2) {
        this.f48882a.mo30471R(c7230k2);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: S */
    public final void mo30472S() {
        m31189d(null).mo30472S();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: T */
    public final C8500yQ mo30473T(InterfaceC6796D1 interfaceC6796D1) {
        return m31189d(null).mo30473T(interfaceC6796D1);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: U */
    public final void mo30474U(InterfaceC6804F1 interfaceC6804F1) {
        m31189d(null).mo30474U(interfaceC6804F1);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: V */
    public final void mo30475V(C7307w c7307w) {
        this.f48882a.mo30475V(c7307w);
        this.f48883b.mo30475V(c7307w);
        this.f48884c.mo30475V(c7307w);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: W */
    public final List mo30476W() {
        return AbstractC7386b.m31285z((CopyOnWriteArrayList) mo30498y());
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: a */
    public final C7302r mo30477a() {
        C7302r mo30477a = this.f48884c.mo30477a();
        if (mo30477a != null) {
            return mo30477a;
        }
        C7302r mo30477a2 = this.f48883b.mo30477a();
        return mo30477a2 != null ? mo30477a2 : this.f48882a.mo30477a();
    }

    /* renamed from: b */
    public final Object m31188b(Object obj, Object obj2, Object obj3) {
        int i = AbstractC7242m.f48874a[this.f48882a.mo30483j().getDefaultScopeType().ordinal()];
        return i != 2 ? i != 3 ? obj3 : obj : obj2;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: c */
    public final InterfaceC7262p0 mo30478c() {
        InterfaceC7262p0 mo30478c = this.f48884c.mo30478c();
        if (mo30478c != null) {
            return mo30478c;
        }
        InterfaceC7262p0 mo30478c2 = this.f48883b.mo30478c();
        return mo30478c2 != null ? mo30478c2 : this.f48882a.mo30478c();
    }

    @Override // io.sentry.InterfaceC7168f0
    public final void clear() {
        m31189d(null).clear();
    }

    /* renamed from: d */
    public final InterfaceC7168f0 m31189d(EnumC6824K1 enumC6824K1) {
        InterfaceC7168f0 interfaceC7168f0 = this.f48883b;
        InterfaceC7168f0 interfaceC7168f02 = this.f48884c;
        InterfaceC7168f0 interfaceC7168f03 = this.f48882a;
        if (enumC6824K1 != null) {
            int i = AbstractC7242m.f48874a[enumC6824K1.ordinal()];
            if (i == 1) {
                return interfaceC7168f02;
            }
            if (i == 2) {
                return interfaceC7168f0;
            }
            if (i == 3) {
                return interfaceC7168f03;
            }
            if (i == 4) {
                return this;
            }
        }
        int i2 = AbstractC7242m.f48874a[interfaceC7168f03.mo30483j().getDefaultScopeType().ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? interfaceC7168f02 : interfaceC7168f03 : interfaceC7168f0 : interfaceC7168f02;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: e */
    public final void mo30479e(C7176g c7176g) {
        m31189d(null).mo30479e(c7176g);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: g */
    public final void mo30480g(String str, Boolean bool) {
        m31189d(null).mo30480g(str, bool);
        InterfaceC7262p0 mo30478c = mo30478c();
        if (mo30478c != null) {
            mo30478c.mo31077g(str, bool);
        }
    }

    @Override // io.sentry.InterfaceC7168f0
    public final Map getAttributes() {
        Map attributes = this.f48882a.getAttributes();
        Map attributes2 = this.f48883b.getAttributes();
        Map attributes3 = this.f48884c.getAttributes();
        boolean isEmpty = attributes.isEmpty();
        boolean isEmpty2 = attributes2.isEmpty();
        boolean isEmpty3 = attributes3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) m31188b(attributes, attributes2, attributes3);
        }
        if (isEmpty2 && isEmpty3) {
            return attributes;
        }
        if (isEmpty && isEmpty3) {
            return attributes2;
        }
        if (isEmpty && isEmpty2) {
            return attributes3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(attributes);
        concurrentHashMap.putAll(attributes2);
        concurrentHashMap.putAll(attributes3);
        return concurrentHashMap;
    }

    @Override // io.sentry.InterfaceC7168f0
    public final Map getExtras() {
        Map extras = this.f48882a.getExtras();
        Map extras2 = this.f48883b.getExtras();
        Map extras3 = this.f48884c.getExtras();
        boolean isEmpty = extras.isEmpty();
        boolean isEmpty2 = extras2.isEmpty();
        boolean isEmpty3 = extras3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) m31188b(extras, extras2, extras3);
        }
        if (isEmpty2 && isEmpty3) {
            return extras;
        }
        if (isEmpty && isEmpty3) {
            return extras2;
        }
        if (isEmpty && isEmpty2) {
            return extras3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(extras);
        concurrentHashMap.putAll(extras2);
        concurrentHashMap.putAll(extras3);
        return concurrentHashMap;
    }

    @Override // io.sentry.InterfaceC7168f0
    public final C7291j getFeatureFlags() {
        return mo30460G().getFeatureFlags();
    }

    @Override // io.sentry.InterfaceC7168f0
    public final String getScreen() {
        String screen = this.f48884c.getScreen();
        if (screen != null) {
            return screen;
        }
        String screen2 = this.f48883b.getScreen();
        return screen2 != null ? screen2 : this.f48882a.getScreen();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: h */
    public final void mo30481h(C7176g c7176g, C6826L c6826l) {
        m31189d(null).mo30481h(c7176g, c6826l);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: i */
    public final void mo30482i(List list) {
        m31189d(null).mo30482i(list);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: j */
    public final C6864U2 mo30483j() {
        return this.f48882a.mo30483j();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: k */
    public final void mo30484k(C7279I c7279i) {
        m31189d(null).mo30484k(c7279i);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: l */
    public final InterfaceC7317r0 mo30485l() {
        InterfaceC7317r0 mo30485l = this.f48884c.mo30485l();
        if (mo30485l != null) {
            return mo30485l;
        }
        InterfaceC7317r0 mo30485l2 = this.f48883b.mo30485l();
        return mo30485l2 != null ? mo30485l2 : this.f48882a.mo30485l();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: m */
    public final void mo30486m(String str, String str2) {
        m31189d(null).mo30486m(str, str2);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: n */
    public final C7171f3 mo30487n() {
        return m31189d(null).mo30487n();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: o */
    public final void mo30488o(Throwable th, C7180g3 c7180g3, String str) {
        this.f48882a.mo30488o(th, c7180g3, str);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: p */
    public final C7307w mo30489p() {
        C7307w mo30489p = this.f48884c.mo30489p();
        C7307w c7307w = C7307w.f49159b;
        if (!c7307w.equals(mo30489p)) {
            return mo30489p;
        }
        C7307w mo30489p2 = this.f48883b.mo30489p();
        return !c7307w.equals(mo30489p2) ? mo30489p2 : this.f48882a.mo30489p();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: q */
    public final void mo30490q(String str, String str2) {
        m31189d(null).mo30490q(str, str2);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: r */
    public final void mo30491r(C7307w c7307w) {
        m31189d(null).mo30491r(c7307w);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: s */
    public final C7213c mo30492s() {
        return m31189d(null).mo30492s();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: t */
    public final Queue mo30493t() {
        Queue mo30493t = this.f48882a.mo30493t();
        Queue mo30493t2 = this.f48883b.mo30493t();
        InterfaceC7168f0 interfaceC7168f0 = this.f48884c;
        Queue mo30493t3 = interfaceC7168f0.mo30493t();
        boolean isEmpty = mo30493t.isEmpty();
        boolean isEmpty2 = mo30493t2.isEmpty();
        boolean isEmpty3 = mo30493t3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Queue) m31188b(mo30493t, mo30493t2, mo30493t3);
        }
        if (isEmpty2 && isEmpty3) {
            return mo30493t;
        }
        if (isEmpty && isEmpty3) {
            return mo30493t2;
        }
        if (isEmpty && isEmpty2) {
            return mo30493t3;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(mo30493t);
        arrayList.addAll(mo30493t2);
        arrayList.addAll(mo30493t3);
        Collections.sort(arrayList);
        Queue m30453b = C6808G1.m30453b(interfaceC7168f0.mo30483j().getMaxBreadcrumbs());
        m30453b.addAll(arrayList);
        return m30453b;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: u */
    public final void mo30494u(Object obj, String str) {
        m31189d(null).mo30494u(obj, str);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: v */
    public final C7171f3 mo30495v(InterfaceC6800E1 interfaceC6800E1) {
        return m31189d(null).mo30495v(interfaceC6800E1);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: w */
    public final Map mo30496w() {
        Map mo30496w = this.f48882a.mo30496w();
        Map mo30496w2 = this.f48883b.mo30496w();
        Map mo30496w3 = this.f48884c.mo30496w();
        boolean isEmpty = mo30496w.isEmpty();
        boolean isEmpty2 = mo30496w2.isEmpty();
        boolean isEmpty3 = mo30496w3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) m31188b(mo30496w, mo30496w2, mo30496w3);
        }
        if (isEmpty2 && isEmpty3) {
            return mo30496w;
        }
        if (isEmpty && isEmpty3) {
            return mo30496w2;
        }
        if (isEmpty && isEmpty2) {
            return mo30496w3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(mo30496w);
        concurrentHashMap.putAll(mo30496w2);
        concurrentHashMap.putAll(mo30496w3);
        return concurrentHashMap;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: x */
    public final void mo30497x() {
        m31189d(null).mo30497x();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: y */
    public final List mo30498y() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(this.f48882a.mo30498y());
        copyOnWriteArrayList.addAll(this.f48883b.mo30498y());
        copyOnWriteArrayList.addAll(this.f48884c.mo30498y());
        Collections.sort(copyOnWriteArrayList);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: z */
    public final C7286e mo30499z() {
        InterfaceC7168f0 interfaceC7168f0 = this.f48882a;
        return new C7232l(interfaceC7168f0.mo30499z(), this.f48883b.mo30499z(), this.f48884c.mo30499z(), interfaceC7168f0.mo30483j().getDefaultScopeType());
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final InterfaceC7168f0 m36878clone() {
        return new C7250n(this.f48882a, this.f48883b.m36878clone(), this.f48884c.m36878clone());
    }
}
