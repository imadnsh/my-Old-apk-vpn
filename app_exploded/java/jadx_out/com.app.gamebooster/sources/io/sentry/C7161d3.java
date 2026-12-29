package io.sentry;

import com.adjust.sdk.Constants;
import io.sentry.profiling.EnumC7270c;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7307w;
import io.sentry.protocol.EnumC7278H;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7400p;
import io.sentry.util.AbstractC7401q;
import io.sentry.util.C7385a;
import io.sentry.util.thread.InterfaceC7403a;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000.C10502cl2;
import p000.O02;

/* renamed from: io.sentry.d3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7161d3 implements InterfaceC7317r0 {

    /* renamed from: b */
    public final C7180g3 f48667b;

    /* renamed from: d */
    public final C6828L1 f48669d;

    /* renamed from: e */
    public final String f48670e;

    /* renamed from: g */
    public volatile Future f48672g;

    /* renamed from: h */
    public volatile Future f48673h;

    /* renamed from: i */
    public volatile boolean f48674i;

    /* renamed from: j */
    public final C7385a f48675j;

    /* renamed from: k */
    public final C7385a f48676k;

    /* renamed from: l */
    public final AtomicBoolean f48677l;

    /* renamed from: m */
    public final AtomicBoolean f48678m;

    /* renamed from: n */
    public final EnumC7278H f48679n;

    /* renamed from: o */
    public final EnumC7415w0 f48680o;

    /* renamed from: p */
    public final C7286e f48681p;

    /* renamed from: q */
    public final InterfaceC7256o f48682q;

    /* renamed from: r */
    public final C7315q3 f48683r;

    /* renamed from: a */
    public final C7307w f48666a = new C7307w();

    /* renamed from: c */
    public final CopyOnWriteArrayList f48668c = new CopyOnWriteArrayList();

    /* renamed from: f */
    public C7129c3 f48671f = C7129c3.f48596c;

    public C7161d3(C7265p3 c7265p3, C6828L1 c6828l1, C7315q3 c7315q3, InterfaceC7256o interfaceC7256o) {
        this.f48674i = false;
        C7385a c7385a = new C7385a();
        this.f48675j = c7385a;
        this.f48676k = new C7385a();
        this.f48677l = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f48678m = atomicBoolean;
        C7286e c7286e = new C7286e();
        this.f48681p = c7286e;
        C7180g3 c7180g3 = new C7180g3(c7265p3, this, c6828l1, c7315q3);
        this.f48667b = c7180g3;
        this.f48670e = c7265p3.f48910p;
        this.f48680o = c7265p3.f48770l;
        this.f48669d = c6828l1;
        Boolean bool = Boolean.TRUE;
        interfaceC7256o = bool.equals(m31068E()) ? interfaceC7256o : null;
        this.f48682q = interfaceC7256o;
        this.f48679n = c7265p3.f48911q;
        this.f48683r = c7315q3;
        m31069F(c7180g3);
        C7307w m31067C = m31067C();
        if (!m31067C.equals(C7307w.f49159b) && bool.equals(m31068E())) {
            c7286e.mo31167l(new C7408v1(m31067C), "profile");
        }
        if (interfaceC7256o != null) {
            interfaceC7256o.mo30613d(this);
        }
        if (c7315q3.f49192g == null && c7315q3.f49193h == null) {
            return;
        }
        boolean z = true;
        this.f48674i = true;
        Long l = c7315q3.f49193h;
        if (l != null) {
            c7385a.m31259c();
            try {
                if (this.f48674i) {
                    m31095y();
                    atomicBoolean.set(true);
                    try {
                        this.f48673h = c6828l1.mo30560j().getTimerExecutorService().mo31123a(l.longValue(), new RunnableC7121b3(this, 1));
                    } catch (Throwable th) {
                        this.f48669d.mo30560j().getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to schedule finish timer", th);
                        EnumC7236l3 status = getStatus();
                        if (status == null) {
                            status = EnumC7236l3.DEADLINE_EXCEEDED;
                        }
                        if (this.f48683r.f49192g == null) {
                            z = false;
                        }
                        mo31074d(status, z, null);
                        this.f48678m.set(false);
                    }
                }
                c7385a.close();
            } catch (Throwable th2) {
                try {
                    c7385a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        mo31088r();
    }

    /* renamed from: D */
    public static boolean m31064D(InterfaceC6865V interfaceC6865V, C7180g3 c7180g3, AbstractC7120b2 abstractC7120b2) {
        Object obj = c7180g3.f48751k.get("profiler_id");
        if (!(obj instanceof String)) {
            return false;
        }
        try {
            C7307w c7307w = new C7307w((String) obj);
            AbstractC7120b2 abstractC7120b22 = c7180g3.f48742b;
            AbstractC7120b2 abstractC7120b23 = c7180g3.f48741a;
            if (abstractC7120b22 != null) {
                abstractC7120b2 = abstractC7120b22;
            }
            return interfaceC6865V.mo30625e(c7307w, abstractC7120b23, abstractC7120b2) == EnumC7270c.NOT_RECORDED;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* renamed from: A */
    public final InterfaceC7262p0 m31065A(C7185h3 c7185h3, C7231k3 c7231k3) {
        boolean z = this.f48667b.f48747g;
        C7224j1 c7224j1 = C7224j1.f48828a;
        if (!z && this.f48680o.equals(c7185h3.f48770l)) {
            C6828L1 c6828l1 = this.f48669d;
            if (!AbstractC7400p.m31304a(c7231k3.f48857d, c6828l1.mo30560j().getIgnoredSpanOrigins())) {
                C7226j3 c7226j3 = c7185h3.f48761c;
                String str = c7185h3.f48763e;
                String str2 = c7185h3.f48764f;
                CopyOnWriteArrayList copyOnWriteArrayList = this.f48668c;
                if (copyOnWriteArrayList.size() >= c6828l1.mo30560j().getMaxSpans()) {
                    c6828l1.mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
                    return c7224j1;
                }
                AbstractC7386b.m31279t(c7226j3, "parentSpanId is required");
                AbstractC7386b.m31279t(str, "operation is required");
                m31096z();
                C7180g3 c7180g3 = new C7180g3(this, this.f48669d, c7185h3, c7231k3, new C10502cl2(this, 13));
                m31069F(c7180g3);
                copyOnWriteArrayList.add(c7180g3);
                InterfaceC7256o interfaceC7256o = this.f48682q;
                if (interfaceC7256o != null) {
                    interfaceC7256o.mo30612c(c7180g3);
                }
                return c7180g3;
            }
        }
        return c7224j1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31066B(io.sentry.EnumC7236l3 r9, io.sentry.AbstractC7120b2 r10, boolean r11, io.sentry.C6826L r12) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C7161d3.m31066B(io.sentry.l3, io.sentry.b2, boolean, io.sentry.L):void");
    }

    /* renamed from: C */
    public final C7307w m31067C() {
        C7180g3 c7180g3 = this.f48667b;
        return !c7180g3.f48743c.f48773o.equals(C7307w.f49159b) ? c7180g3.f48743c.f48773o : this.f48669d.mo30560j().getContinuousProfiler().mo30627g();
    }

    /* renamed from: E */
    public final Boolean m31068E() {
        O02 o02 = this.f48667b.f48743c.f48762d;
        if (o02 == null) {
            return null;
        }
        return (Boolean) o02.f10593a;
    }

    /* renamed from: F */
    public final void m31069F(C7180g3 c7180g3) {
        InterfaceC7403a threadChecker = this.f48669d.mo30560j().getThreadChecker();
        C7307w m31067C = m31067C();
        if (!m31067C.equals(C7307w.f49159b)) {
            Boolean bool = Boolean.TRUE;
            O02 o02 = c7180g3.f48743c.f48762d;
            if (bool.equals(o02 == null ? null : (Boolean) o02.f10593a)) {
                c7180g3.mo31083m(m31067C.m31222a(), "profiler_id");
            }
        }
        c7180g3.mo31083m(String.valueOf(threadChecker.mo30839c()), "thread.id");
        c7180g3.mo31083m(threadChecker.mo30838b(), "thread.name");
    }

    /* renamed from: G */
    public final void m31070G(C7125c c7125c) {
        C7180g3 c7180g3 = this.f48667b;
        C6828L1 c6828l1 = this.f48669d;
        C7385a c7385a = this.f48676k;
        c7385a.m31259c();
        try {
            if (c7125c.f48591f) {
                AtomicReference atomicReference = new AtomicReference();
                if (c6828l1.isEnabled()) {
                    try {
                        atomicReference.set(c6828l1.f47479f.m31189d(null).mo30489p());
                    } catch (Throwable th) {
                        c6828l1.mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'configureScope' callback.", th);
                    }
                } else {
                    c6828l1.mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                }
                c7125c.m30962e(c7180g3.f48743c.f48759a, (C7307w) atomicReference.get(), c6828l1.mo30560j(), c7180g3.f48743c.f48762d, this.f48670e, this.f48679n);
                c7125c.f48591f = false;
            }
            c7385a.close();
        } finally {
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: a */
    public final void mo31071a(EnumC7236l3 enumC7236l3) {
        C7180g3 c7180g3 = this.f48667b;
        if (c7180g3.f48747g) {
            this.f48669d.mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "The transaction is already finished. Status %s cannot be set", enumC7236l3 == null ? "null" : enumC7236l3.name());
        } else {
            c7180g3.f48743c.f48765g = enumC7236l3;
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: b */
    public final C6889a3 mo31072b() {
        return this.f48667b.mo31072b();
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: c */
    public final InterfaceC7262p0 mo31073c(String str, AbstractC7120b2 abstractC7120b2, EnumC7415w0 enumC7415w0) {
        return mo31087q("activity.load", str, abstractC7120b2, enumC7415w0, new C7231k3());
    }

    @Override // io.sentry.InterfaceC7317r0
    /* renamed from: d */
    public final void mo31074d(EnumC7236l3 enumC7236l3, boolean z, C6826L c6826l) {
        if (this.f48667b.f48747g) {
            return;
        }
        AbstractC7120b2 now = this.f48669d.mo30560j().getDateProvider().now();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f48668c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            C7180g3 c7180g3 = (C7180g3) listIterator.previous();
            c7180g3.f48750j = null;
            c7180g3.mo31092v(enumC7236l3, now);
        }
        m31066B(enumC7236l3, now, z, c6826l);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: e */
    public final void mo31075e() {
        mo31092v(getStatus(), null);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: f */
    public final void mo31076f(String str) {
        C7180g3 c7180g3 = this.f48667b;
        if (c7180g3.f48747g) {
            this.f48669d.mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
        } else {
            c7180g3.f48743c.f48764f = str;
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: g */
    public final void mo31077g(String str, Boolean bool) {
        this.f48667b.mo31077g(str, bool);
    }

    @Override // io.sentry.InterfaceC7262p0
    public final String getDescription() {
        return this.f48667b.f48743c.f48764f;
    }

    @Override // io.sentry.InterfaceC7317r0
    public final C7307w getEventId() {
        return this.f48666a;
    }

    @Override // io.sentry.InterfaceC7317r0
    public final String getName() {
        return this.f48670e;
    }

    @Override // io.sentry.InterfaceC7262p0
    public final EnumC7236l3 getStatus() {
        return this.f48667b.f48743c.f48765g;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: h */
    public final void mo31078h(Exception exc) {
        C7180g3 c7180g3 = this.f48667b;
        if (c7180g3.f48747g) {
            this.f48669d.mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "The transaction is already finished. Throwable cannot be set", new Object[0]);
        } else {
            c7180g3.f48745e = exc;
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: i */
    public final InterfaceC7262p0 mo31079i(String str) {
        return mo31093w(str, null);
    }

    @Override // io.sentry.InterfaceC7262p0
    public final boolean isFinished() {
        return this.f48667b.f48747g;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: j */
    public final C7254n3 mo31080j() {
        C7125c c7125c;
        if (!this.f48669d.mo30560j().isTraceSampling() || (c7125c = this.f48667b.f48743c.f48771m) == null) {
            return null;
        }
        m31070G(c7125c);
        return c7125c.m30963f();
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: k */
    public final void mo31081k(Number number, String str) {
        this.f48667b.mo31081k(number, str);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: l */
    public final void mo31082l(EnumC7236l3 enumC7236l3) {
        mo31092v(enumC7236l3, null);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: m */
    public final void mo31083m(Object obj, String str) {
        C7180g3 c7180g3 = this.f48667b;
        if (c7180g3.f48747g) {
            this.f48669d.mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
        } else {
            c7180g3.mo31083m(obj, str);
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: n */
    public final C7157d mo31084n() {
        C7125c c7125c;
        String str;
        String str2;
        C7125c c7125c2;
        String str3 = "%20";
        C7157d c7157d = null;
        if (!this.f48669d.mo30560j().isTraceSampling() || (c7125c = this.f48667b.f48743c.f48771m) == null) {
            return null;
        }
        ILogger iLogger = c7125c.f48593h;
        m31070G(c7125c);
        String str4 = C7125c.m30958a(iLogger, null, true).f48590e;
        ConcurrentHashMap concurrentHashMap = c7125c.f48586a;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (str4 == null || str4.isEmpty()) {
            str = "";
        } else {
            sb.append(str4);
            Charset charset = AbstractC7401q.f49434a;
            int i2 = 0;
            while (i < str4.length()) {
                if (str4.charAt(i) == ',') {
                    i2++;
                }
                i++;
            }
            i = i2 + 1;
            str = ",";
        }
        C7385a c7385a = c7125c.f48587b;
        c7385a.m31259c();
        try {
            TreeSet treeSet = new TreeSet(Collections.list(concurrentHashMap.keys()));
            c7385a.close();
            treeSet.add("sentry-sample_rate");
            treeSet.add("sentry-sample_rand");
            Iterator it = treeSet.iterator();
            int i3 = i;
            String str5 = str;
            while (it.hasNext()) {
                C7157d c7157d2 = c7157d;
                String str6 = (String) it.next();
                String m30959c = "sentry-sample_rate".equals(str6) ? C7125c.m30959c(c7125c.f48588c) : "sentry-sample_rand".equals(str6) ? C7125c.m30959c(c7125c.f48589d) : (String) concurrentHashMap.get(str6);
                if (m30959c != null) {
                    if (i3 >= 64) {
                        iLogger.mo30505i(EnumC7361t2.ERROR, "Not adding baggage value %s as the total number of list members would exceed the maximum of %s.", str6, 64);
                    } else {
                        try {
                            c7125c2 = c7125c;
                            try {
                                str2 = str3;
                                try {
                                    String str7 = str5 + URLEncoder.encode(str6, Constants.ENCODING).replaceAll("\\+", str3) + "=" + URLEncoder.encode(m30959c, Constants.ENCODING).replaceAll("\\+", str3);
                                    if (sb.length() + str7.length() > 8192) {
                                        iLogger.mo30505i(EnumC7361t2.ERROR, "Not adding baggage value %s as the total header value length would exceed the maximum of %s.", str6, 8192);
                                    } else {
                                        i3++;
                                        sb.append(str7);
                                        str5 = ",";
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    iLogger.mo30503d(EnumC7361t2.ERROR, th, "Unable to encode baggage key value pair (key=%s,value=%s).", str6, m30959c);
                                    c7157d = c7157d2;
                                    c7125c = c7125c2;
                                    str3 = str2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                str2 = str3;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str2 = str3;
                            c7125c2 = c7125c;
                        }
                        c7157d = c7157d2;
                        c7125c = c7125c2;
                        str3 = str2;
                    }
                }
                str2 = str3;
                c7125c2 = c7125c;
                c7157d = c7157d2;
                c7125c = c7125c2;
                str3 = str2;
            }
            C7157d c7157d3 = c7157d;
            String sb2 = sb.toString();
            if (sb2.isEmpty()) {
                return c7157d3;
            }
            C7157d c7157d4 = new C7157d();
            c7157d4.f48659a = sb2;
            return c7157d4;
        } finally {
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: o */
    public final void mo31085o() {
        C6828L1 c6828l1 = this.f48669d;
        if (!c6828l1.isEnabled()) {
            c6828l1.mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            c6828l1.f47479f.m31189d(null).mo30454A(this);
        } catch (Throwable th) {
            c6828l1.mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // io.sentry.InterfaceC7317r0
    /* renamed from: p */
    public final InterfaceC7262p0 mo31086p() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f48668c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            C7180g3 c7180g3 = (C7180g3) listIterator.previous();
            if (!c7180g3.f48747g) {
                return c7180g3;
            }
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: q */
    public final InterfaceC7262p0 mo31087q(String str, String str2, AbstractC7120b2 abstractC7120b2, EnumC7415w0 enumC7415w0, C7231k3 c7231k3) {
        boolean z = this.f48667b.f48747g;
        C7224j1 c7224j1 = C7224j1.f48828a;
        if (z || !this.f48680o.equals(enumC7415w0)) {
            return c7224j1;
        }
        int size = this.f48668c.size();
        C6828L1 c6828l1 = this.f48669d;
        if (size < c6828l1.mo30560j().getMaxSpans()) {
            return this.f48667b.mo31087q(str, str2, abstractC7120b2, enumC7415w0, c7231k3);
        }
        c6828l1.mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return c7224j1;
    }

    @Override // io.sentry.InterfaceC7317r0
    /* renamed from: r */
    public final void mo31088r() {
        Long l;
        C7385a c7385a = this.f48675j;
        c7385a.m31259c();
        try {
            if (this.f48674i && (l = this.f48683r.f49192g) != null) {
                m31096z();
                this.f48677l.set(true);
                try {
                    this.f48672g = this.f48669d.mo30560j().getTimerExecutorService().mo31123a(l.longValue(), new RunnableC7121b3(this, 0));
                } catch (Throwable th) {
                    this.f48669d.mo30560j().getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to schedule finish timer", th);
                    EnumC7236l3 status = getStatus();
                    if (status == null) {
                        status = EnumC7236l3.OK;
                    }
                    mo31092v(status, null);
                    this.f48677l.set(false);
                }
            }
            c7385a.close();
        } catch (Throwable th2) {
            try {
                c7385a.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: s */
    public final void mo31089s(String str, Long l, InterfaceC6847Q0 interfaceC6847Q0) {
        this.f48667b.mo31089s(str, l, interfaceC6847Q0);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: t */
    public final C7185h3 mo31090t() {
        return this.f48667b.f48743c;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: u */
    public final AbstractC7120b2 mo31091u() {
        return this.f48667b.f48742b;
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: v */
    public final void mo31092v(EnumC7236l3 enumC7236l3, AbstractC7120b2 abstractC7120b2) {
        m31066B(enumC7236l3, abstractC7120b2, true, null);
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: w */
    public final InterfaceC7262p0 mo31093w(String str, String str2) {
        return mo31087q(str, str2, null, EnumC7415w0.SENTRY, new C7231k3());
    }

    @Override // io.sentry.InterfaceC7262p0
    /* renamed from: x */
    public final AbstractC7120b2 mo31094x() {
        return this.f48667b.f48741a;
    }

    /* renamed from: y */
    public final void m31095y() {
        C7385a c7385a = this.f48675j;
        c7385a.m31259c();
        try {
            if (this.f48673h != null) {
                this.f48673h.cancel(false);
                this.f48678m.set(false);
                this.f48673h = null;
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

    /* renamed from: z */
    public final void m31096z() {
        C7385a c7385a = this.f48675j;
        c7385a.m31259c();
        try {
            if (this.f48672g != null) {
                this.f48672g.cancel(false);
                this.f48677l.set(false);
                this.f48672g = null;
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
}
