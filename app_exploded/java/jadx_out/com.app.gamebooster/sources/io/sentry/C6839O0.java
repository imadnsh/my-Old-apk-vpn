package io.sentry;

import io.sentry.hints.InterfaceC7186a;
import io.sentry.hints.InterfaceC7189d;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7306v;
import io.sentry.util.AbstractC7386b;
import java.io.Closeable;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.sentry.O0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6839O0 implements InterfaceC6802F, Closeable {

    /* renamed from: a */
    public final C6864U2 f47508a;

    /* renamed from: b */
    public final C7235l2 f47509b;

    /* renamed from: c */
    public final C7235l2 f47510c;

    /* renamed from: d */
    public volatile C6838O f47511d = null;

    public C6839O0(C6864U2 c6864u2) {
        this.f47508a = c6864u2;
        C6871W1 c6871w1 = new C6871W1(c6864u2, 1);
        this.f47510c = new C7235l2(c6871w1);
        this.f47509b = new C7235l2(c6871w1);
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: c */
    public final C6872W2 mo30448c(C6872W2 c6872w2, C6826L c6826l) {
        if (c6872w2.f47590h == null) {
            c6872w2.f47590h = "java";
        }
        if (m30589p(c6872w2, c6826l)) {
            m30588i(c6872w2);
            C7305u c7305u = this.f47508a.getSessionReplay().f47608n;
            if (c7305u != null) {
                c6872w2.f47585c = c7305u;
            }
        }
        return c6872w2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f47511d != null) {
            this.f47511d.f47507f.shutdown();
        }
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: e */
    public final C7409v2 mo30449e(C7409v2 c7409v2) {
        return c7409v2;
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: g */
    public final C7230k2 mo30450g(C7230k2 c7230k2, C6826L c6826l) {
        ArrayList arrayList;
        if (c7230k2.f47590h == null) {
            c7230k2.f47590h = "java";
        }
        Throwable th = c7230k2.f47592j;
        if (th != null) {
            AtomicInteger atomicInteger = new AtomicInteger(-1);
            HashSet hashSet = new HashSet();
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f47510c.m31182a(th, atomicInteger, hashSet, arrayDeque, null);
            c7230k2.f48848t = new C6819J0(new ArrayList(arrayDeque));
        }
        C7287f c7287f = c7230k2.f47596n;
        C6864U2 c6864u2 = this.f47508a;
        C7287f m31218a = C7287f.m31218a(c7287f, c6864u2);
        if (m31218a != null) {
            c7230k2.f47596n = m31218a;
        }
        Map mo31144a = c6864u2.getModulesLoader().mo31144a();
        if (mo31144a != null) {
            AbstractMap abstractMap = c7230k2.f48853y;
            if (abstractMap == null) {
                c7230k2.f48853y = new HashMap(mo31144a);
            } else {
                abstractMap.putAll(mo31144a);
            }
        }
        if (m30589p(c7230k2, c6826l)) {
            m30588i(c7230k2);
            if (c7230k2.m31152e() == null) {
                ArrayList m31151d = c7230k2.m31151d();
                if (m31151d == null || m31151d.isEmpty()) {
                    arrayList = null;
                } else {
                    Iterator it = m31151d.iterator();
                    arrayList = null;
                    while (it.hasNext()) {
                        C7306v c7306v = (C7306v) it.next();
                        if (c7306v.f49157f != null && c7306v.f49155d != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(c7306v.f49155d);
                        }
                    }
                }
                boolean isAttachThreads = c6864u2.isAttachThreads();
                boolean z = false;
                C7235l2 c7235l2 = this.f47509b;
                if (isAttachThreads || InterfaceC7186a.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"))) {
                    Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
                    boolean isAttachStacktrace = c6864u2.isAttachStacktrace();
                    if (m30524b instanceof InterfaceC7186a) {
                        z = ((InterfaceC7186a) m30524b).mo30699c();
                        isAttachStacktrace = true;
                    }
                    c7230k2.f48847s = new C6819J0(c7235l2.m31183b(Thread.getAllStackTraces(), arrayList, z, isAttachStacktrace));
                } else if (c6864u2.isAttachStacktrace() && ((m31151d == null || m31151d.isEmpty()) && !InterfaceC7189d.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")))) {
                    boolean isAttachStacktrace2 = c6864u2.isAttachStacktrace();
                    HashMap hashMap = new HashMap();
                    Thread currentThread = Thread.currentThread();
                    hashMap.put(currentThread, currentThread.getStackTrace());
                    c7230k2.f48847s = new C6819J0(c7235l2.m31183b(hashMap, null, false, isAttachStacktrace2));
                    return c7230k2;
                }
            }
        }
        return c7230k2;
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: h */
    public final C7276F mo30451h(C7276F c7276f, C6826L c6826l) {
        if (c7276f.f47590h == null) {
            c7276f.f47590h = "java";
        }
        C7287f m31218a = C7287f.m31218a(c7276f.f47596n, this.f47508a);
        if (m31218a != null) {
            c7276f.f47596n = m31218a;
        }
        if (m30589p(c7276f, c6826l)) {
            m30588i(c7276f);
        }
        return c7276f;
    }

    /* renamed from: i */
    public final void m30588i(AbstractC6879Y1 abstractC6879Y1) {
        if (abstractC6879Y1.f47588f == null) {
            abstractC6879Y1.f47588f = this.f47508a.getRelease();
        }
        if (abstractC6879Y1.f47589g == null) {
            abstractC6879Y1.f47589g = this.f47508a.getEnvironment();
        }
        if (abstractC6879Y1.f47593k == null) {
            abstractC6879Y1.f47593k = this.f47508a.getServerName();
        }
        if (this.f47508a.isAttachServerName() && abstractC6879Y1.f47593k == null) {
            if (this.f47511d == null) {
                this.f47511d = C6838O.m30586a();
            }
            if (this.f47511d != null) {
                C6838O c6838o = this.f47511d;
                if (c6838o.f47504c < System.currentTimeMillis() && c6838o.f47505d.compareAndSet(false, true)) {
                    c6838o.m30587b();
                }
                abstractC6879Y1.f47593k = c6838o.f47503b;
            }
        }
        if (abstractC6879Y1.f47594l == null) {
            abstractC6879Y1.f47594l = this.f47508a.getDist();
        }
        if (abstractC6879Y1.f47585c == null) {
            abstractC6879Y1.f47585c = this.f47508a.getSdkVersion();
        }
        C6864U2 c6864u2 = this.f47508a;
        if (abstractC6879Y1.f47587e == null) {
            abstractC6879Y1.m30655c(c6864u2.getTags());
        } else {
            for (Map.Entry<String, String> entry : c6864u2.getTags().entrySet()) {
                if (!abstractC6879Y1.f47587e.containsKey(entry.getKey())) {
                    abstractC6879Y1.m30654b(entry.getKey(), entry.getValue());
                }
            }
        }
        C7279I c7279i = abstractC6879Y1.f47591i;
        if (c7279i == null) {
            c7279i = new C7279I();
            abstractC6879Y1.f47591i = c7279i;
        }
        if (c7279i.f48971d == null && this.f47508a.isSendDefaultPii()) {
            c7279i.f48971d = "{{auto}}";
        }
    }

    /* renamed from: p */
    public final boolean m30589p(AbstractC6879Y1 abstractC6879Y1, C6826L c6826l) {
        if (AbstractC7386b.m31281v(c6826l)) {
            return true;
        }
        this.f47508a.getLogger().mo30505i(EnumC7361t2.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", abstractC6879Y1.f47583a);
        return false;
    }
}
