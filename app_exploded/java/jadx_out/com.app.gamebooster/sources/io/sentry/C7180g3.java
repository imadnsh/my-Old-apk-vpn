package io.sentry;

import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C10502cl2;
import p000.O02;

/* renamed from: io.sentry.g3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7180g3 implements InterfaceC7262p0 {

    /* renamed from: a */
    public final AbstractC7120b2 f48741a;

    /* renamed from: b */
    public AbstractC7120b2 f48742b;

    /* renamed from: c */
    public final C7185h3 f48743c;

    /* renamed from: d */
    public final C7161d3 f48744d;

    /* renamed from: e */
    public Exception f48745e;

    /* renamed from: f */
    public final InterfaceC7182h0 f48746f;

    /* renamed from: i */
    public final C7231k3 f48749i;

    /* renamed from: j */
    public InterfaceC7202i3 f48750j;

    /* renamed from: g */
    public boolean f48747g = false;

    /* renamed from: h */
    public final AtomicBoolean f48748h = new AtomicBoolean(false);

    /* renamed from: k */
    public final ConcurrentHashMap f48751k = new ConcurrentHashMap();

    /* renamed from: l */
    public final ConcurrentHashMap f48752l = new ConcurrentHashMap();

    public C7180g3(C7161d3 c7161d3, C6828L1 c6828l1, C7185h3 c7185h3, C7231k3 c7231k3, C10502cl2 c10502cl2) {
        new ConcurrentHashMap();
        this.f48743c = c7185h3;
        c7185h3.f48767i = c7231k3.f48857d;
        this.f48744d = c7161d3;
        AbstractC7386b.m31279t(c6828l1, "Scopes are required");
        this.f48746f = c6828l1;
        this.f48749i = c7231k3;
        this.f48750j = c10502cl2;
        AbstractC7120b2 abstractC7120b2 = c7231k3.f48854a;
        if (abstractC7120b2 != null) {
            this.f48741a = abstractC7120b2;
        } else {
            this.f48741a = c6828l1.mo30560j().getDateProvider().now();
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: a */
    public final void mo31071a(EnumC7236l3 enumC7236l3) {
        this.f48743c.f48765g = enumC7236l3;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: b */
    public final C6889a3 mo31072b() {
        C7185h3 c7185h3 = this.f48743c;
        C7307w c7307w = c7185h3.f48759a;
        C7226j3 c7226j3 = c7185h3.f48760b;
        O02 o02 = c7185h3.f48762d;
        return new C6889a3(c7307w, c7226j3, o02 == null ? null : (Boolean) o02.f10593a);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: c */
    public final InterfaceC7262p0 mo31073c(String str, AbstractC7120b2 abstractC7120b2, EnumC7415w0 enumC7415w0) {
        return mo31087q("activity.load", str, abstractC7120b2, enumC7415w0, new C7231k3());
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: e */
    public final void mo31075e() {
        mo31082l(this.f48743c.f48765g);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: f */
    public final void mo31076f(String str) {
        this.f48743c.f48764f = str;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: g */
    public final void mo31077g(String str, Boolean bool) {
        this.f48743c.f48772n.mo31118p(str, bool);
    }

    @Override // io.sentry.InterfaceC7262p0
    public final String getDescription() {
        return this.f48743c.f48764f;
    }

    @Override // io.sentry.InterfaceC7262p0
    public final EnumC7236l3 getStatus() {
        return this.f48743c.f48765g;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: h */
    public final void mo31078h(Exception exc) {
        this.f48745e = exc;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: i */
    public final InterfaceC7262p0 mo31079i(String str) {
        return mo31093w(str, null);
    }

    @Override // io.sentry.InterfaceC7262p0
    public final boolean isFinished() {
        return this.f48747g;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: k */
    public final void mo31081k(Number number, String str) {
        if (this.f48747g) {
            this.f48746f.mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f48752l.put(str, new C7295n(number, (String) null));
        C7161d3 c7161d3 = this.f48744d;
        C7180g3 c7180g3 = c7161d3.f48667b;
        if (c7180g3 == this || c7180g3.f48752l.containsKey(str)) {
            return;
        }
        c7161d3.mo31081k(number, str);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: l */
    public final void mo31082l(EnumC7236l3 enumC7236l3) {
        mo31092v(enumC7236l3, this.f48746f.mo30560j().getDateProvider().now());
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: m */
    public final void mo31083m(Object obj, String str) {
        ConcurrentHashMap concurrentHashMap = this.f48751k;
        if (obj == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, obj);
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: q */
    public final InterfaceC7262p0 mo31087q(String str, String str2, AbstractC7120b2 abstractC7120b2, EnumC7415w0 enumC7415w0, C7231k3 c7231k3) {
        if (this.f48747g) {
            return C7224j1.f48828a;
        }
        C7226j3 c7226j3 = this.f48743c.f48760b;
        C7161d3 c7161d3 = this.f48744d;
        C7185h3 c7185h3 = c7161d3.f48667b.f48743c;
        C7185h3 c7185h32 = new C7185h3(c7185h3.f48759a, new C7226j3(), c7226j3, str, null, c7185h3.f48762d, null, "manual");
        c7185h32.f48764f = str2;
        c7185h32.f48770l = enumC7415w0;
        c7231k3.f48854a = abstractC7120b2;
        return c7161d3.m31065A(c7185h32, c7231k3);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: s */
    public final void mo31089s(String str, Long l, InterfaceC6847Q0 interfaceC6847Q0) {
        if (this.f48747g) {
            this.f48746f.mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f48752l.put(str, new C7295n(l, interfaceC6847Q0.apiName()));
        C7161d3 c7161d3 = this.f48744d;
        C7180g3 c7180g3 = c7161d3.f48667b;
        if (c7180g3 == this || c7180g3.f48752l.containsKey(str)) {
            return;
        }
        c7161d3.mo31089s(str, l, interfaceC6847Q0);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: t */
    public final C7185h3 mo31090t() {
        return this.f48743c;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: u */
    public final AbstractC7120b2 mo31091u() {
        return this.f48742b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: v */
    public final void mo31092v(EnumC7236l3 enumC7236l3, AbstractC7120b2 abstractC7120b2) {
        AbstractC7120b2 abstractC7120b22;
        AbstractC7120b2 abstractC7120b23;
        if (this.f48747g || !this.f48748h.compareAndSet(false, true)) {
            return;
        }
        C7185h3 c7185h3 = this.f48743c;
        c7185h3.f48765g = enumC7236l3;
        C7226j3 c7226j3 = c7185h3.f48760b;
        InterfaceC7182h0 interfaceC7182h0 = this.f48746f;
        if (abstractC7120b2 == null) {
            abstractC7120b2 = interfaceC7182h0.mo30560j().getDateProvider().now();
        }
        this.f48742b = abstractC7120b2;
        C7231k3 c7231k3 = this.f48749i;
        c7231k3.getClass();
        boolean z = c7231k3.f48856c;
        C7161d3 c7161d3 = this.f48744d;
        if (z) {
            C7180g3 c7180g3 = c7161d3.f48667b;
            CopyOnWriteArrayList<C7180g3> copyOnWriteArrayList = c7161d3.f48668c;
            if (!c7180g3.f48743c.f48760b.equals(c7226j3)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    C7180g3 c7180g32 = (C7180g3) it.next();
                    C7226j3 c7226j32 = c7180g32.f48743c.f48761c;
                    if (c7226j32 != null && c7226j32.equals(c7226j3)) {
                        arrayList.add(c7180g32);
                    }
                }
                copyOnWriteArrayList = arrayList;
            }
            AbstractC7120b2 abstractC7120b24 = null;
            AbstractC7120b2 abstractC7120b25 = null;
            for (C7180g3 c7180g33 : copyOnWriteArrayList) {
                if (abstractC7120b24 == null || c7180g33.f48741a.mo30440b(abstractC7120b24) < 0) {
                    abstractC7120b24 = c7180g33.f48741a;
                }
                if (abstractC7120b25 == null || ((abstractC7120b23 = c7180g33.f48742b) != null && abstractC7120b23.mo30440b(abstractC7120b25) > 0)) {
                    abstractC7120b25 = c7180g33.f48742b;
                }
            }
            if (c7231k3.f48856c && abstractC7120b25 != null && (((abstractC7120b22 = this.f48742b) == null || abstractC7120b22.mo30440b(abstractC7120b25) > 0) && this.f48742b != null)) {
                this.f48742b = abstractC7120b25;
            }
        }
        Exception exc = this.f48745e;
        if (exc != null) {
            interfaceC7182h0.mo30565o(exc, this, c7161d3.f48670e);
        }
        InterfaceC7202i3 interfaceC7202i3 = this.f48750j;
        if (interfaceC7202i3 != null) {
            interfaceC7202i3.mo8130c(this);
        }
        this.f48747g = true;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: w */
    public final InterfaceC7262p0 mo31093w(String str, String str2) {
        if (this.f48747g) {
            return C7224j1.f48828a;
        }
        C7226j3 c7226j3 = this.f48743c.f48760b;
        C7161d3 c7161d3 = this.f48744d;
        c7161d3.getClass();
        C7231k3 c7231k3 = new C7231k3();
        C7185h3 c7185h3 = c7161d3.f48667b.f48743c;
        C7185h3 c7185h32 = new C7185h3(c7185h3.f48759a, new C7226j3(), c7226j3, str, null, c7185h3.f48762d, null, "manual");
        c7185h32.f48764f = str2;
        c7185h32.f48770l = EnumC7415w0.SENTRY;
        return c7161d3.m31065A(c7185h32, c7231k3);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: x */
    public final AbstractC7120b2 mo31094x() {
        return this.f48741a;
    }

    public C7180g3(C7265p3 c7265p3, C7161d3 c7161d3, C6828L1 c6828l1, C7315q3 c7315q3) {
        new ConcurrentHashMap();
        this.f48743c = c7265p3;
        c7265p3.f48767i = c7315q3.f48857d;
        this.f48744d = c7161d3;
        this.f48746f = c6828l1;
        this.f48750j = null;
        AbstractC7120b2 abstractC7120b2 = c7315q3.f48854a;
        if (abstractC7120b2 != null) {
            this.f48741a = abstractC7120b2;
        } else {
            this.f48741a = c6828l1.mo30560j().getDateProvider().now();
        }
        this.f48749i = c7315q3;
    }
}
