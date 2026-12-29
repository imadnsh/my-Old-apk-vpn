package io.sentry;

import io.sentry.android.core.C6919O0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC8323vk;
import p000.C10831em1;

/* renamed from: io.sentry.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7358t implements InterfaceC7256o {

    /* renamed from: f */
    public final boolean f49340f;

    /* renamed from: g */
    public final SentryAndroidOptions f49341g;

    /* renamed from: a */
    public final C7385a f49335a = new C7385a();

    /* renamed from: b */
    public volatile Timer f49336b = null;

    /* renamed from: c */
    public final ConcurrentHashMap f49337c = new ConcurrentHashMap();

    /* renamed from: h */
    public final AtomicBoolean f49342h = new AtomicBoolean(false);

    /* renamed from: d */
    public final ArrayList f49338d = new ArrayList();

    /* renamed from: e */
    public final ArrayList f49339e = new ArrayList();

    public C7358t(SentryAndroidOptions sentryAndroidOptions) {
        boolean z = false;
        this.f49341g = sentryAndroidOptions;
        for (InterfaceC7118b0 interfaceC7118b0 : sentryAndroidOptions.getPerformanceCollectors()) {
            if (interfaceC7118b0 instanceof InterfaceC7158d0) {
                this.f49338d.add((InterfaceC7158d0) interfaceC7118b0);
            }
            if (interfaceC7118b0 instanceof InterfaceC7126c0) {
                this.f49339e.add((InterfaceC7126c0) interfaceC7118b0);
            }
        }
        if (this.f49338d.isEmpty() && this.f49339e.isEmpty()) {
            z = true;
        }
        this.f49340f = z;
    }

    @Override // io.sentry.InterfaceC7256o
    /* renamed from: a */
    public final void mo30610a(C7180g3 c7180g3) {
        Iterator it = this.f49339e.iterator();
        while (it.hasNext()) {
            ((C6919O0) ((InterfaceC7126c0) it.next())).m30734e(c7180g3);
        }
    }

    @Override // io.sentry.InterfaceC7256o
    /* renamed from: b */
    public final List mo30611b(String str) {
        ConcurrentHashMap concurrentHashMap = this.f49337c;
        C7353s c7353s = (C7353s) concurrentHashMap.remove(str);
        this.f49341g.getLogger().mo30505i(EnumC7361t2.DEBUG, AbstractC8323vk.m35202m("stop collecting performance info for ", str), new Object[0]);
        if (concurrentHashMap.isEmpty()) {
            close();
        }
        if (c7353s != null) {
            return c7353s.f49325a;
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7256o
    /* renamed from: c */
    public final void mo30612c(C7180g3 c7180g3) {
        Iterator it = this.f49339e.iterator();
        while (it.hasNext()) {
            ((C6919O0) ((InterfaceC7126c0) it.next())).m30735f(c7180g3);
        }
    }

    @Override // io.sentry.InterfaceC7256o
    public final void close() {
        this.f49341g.getLogger().mo30505i(EnumC7361t2.DEBUG, "stop collecting all performance info for transactions", new Object[0]);
        this.f49337c.clear();
        Iterator it = this.f49339e.iterator();
        while (it.hasNext()) {
            ((C6919O0) ((InterfaceC7126c0) it.next())).m30733d();
        }
        if (this.f49342h.getAndSet(false)) {
            C7385a c7385a = this.f49335a;
            c7385a.m31259c();
            try {
                if (this.f49336b != null) {
                    this.f49336b.cancel();
                    this.f49336b = null;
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

    @Override // io.sentry.InterfaceC7256o
    /* renamed from: d */
    public final void mo30613d(C7161d3 c7161d3) {
        if (this.f49340f) {
            this.f49341g.getLogger().mo30505i(EnumC7361t2.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        Iterator it = this.f49339e.iterator();
        while (it.hasNext()) {
            ((C6919O0) ((InterfaceC7126c0) it.next())).m30735f(c7161d3);
        }
        String m31222a = c7161d3.f48666a.m31222a();
        ConcurrentHashMap concurrentHashMap = this.f49337c;
        if (!concurrentHashMap.containsKey(m31222a)) {
            concurrentHashMap.put(m31222a, new C7353s(this, c7161d3));
        }
        mo30615f(m31222a);
    }

    @Override // io.sentry.InterfaceC7256o
    /* renamed from: e */
    public final List mo30614e(InterfaceC7317r0 interfaceC7317r0) {
        this.f49341g.getLogger().mo30505i(EnumC7361t2.DEBUG, "stop collecting performance info for transactions %s (%s)", interfaceC7317r0.getName(), interfaceC7317r0.mo31090t().f48759a.m31222a());
        Iterator it = this.f49339e.iterator();
        while (it.hasNext()) {
            ((C6919O0) ((InterfaceC7126c0) it.next())).m30734e(interfaceC7317r0);
        }
        return mo30611b(interfaceC7317r0.getEventId().m31222a());
    }

    @Override // io.sentry.InterfaceC7256o
    /* renamed from: f */
    public final void mo30615f(String str) {
        if (this.f49340f) {
            this.f49341g.getLogger().mo30505i(EnumC7361t2.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        if (!this.f49337c.containsKey(str)) {
            this.f49337c.put(str, new C7353s(this, null));
        }
        if (this.f49342h.getAndSet(true)) {
            return;
        }
        C7385a c7385a = this.f49335a;
        c7385a.m31259c();
        try {
            if (this.f49336b == null) {
                this.f49336b = new Timer(true);
            }
            this.f49336b.schedule(new C10831em1(this, 1), 0L);
            this.f49336b.schedule(new C7316r(this, new ArrayList()), 100L, 100L);
            c7385a.close();
        } finally {
        }
    }
}
