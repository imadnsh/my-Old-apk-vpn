package io.sentry.transport;

import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.C7385a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: io.sentry.transport.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7377p implements Closeable {

    /* renamed from: b */
    public final SentryAndroidOptions f49382b;

    /* renamed from: c */
    public final ConcurrentHashMap f49383c = new ConcurrentHashMap();

    /* renamed from: d */
    public final CopyOnWriteArrayList f49384d = new CopyOnWriteArrayList();

    /* renamed from: e */
    public final ArrayList f49385e = new ArrayList();

    /* renamed from: f */
    public final C7385a f49386f = new C7385a();

    /* renamed from: a */
    public final C7365d f49381a = C7365d.f49364a;

    public C7377p(SentryAndroidOptions sentryAndroidOptions) {
        this.f49382b = sentryAndroidOptions;
    }

    /* renamed from: c */
    public final void m31255c(EnumC7261p enumC7261p, Date date, long j) {
        SentryAndroidOptions sentryAndroidOptions = this.f49382b;
        ArrayList arrayList = this.f49385e;
        ConcurrentHashMap concurrentHashMap = this.f49383c;
        Date date2 = (Date) concurrentHashMap.get(enumC7261p);
        if (date2 == null || date.after(date2)) {
            concurrentHashMap.put(enumC7261p, date);
            Iterator it = this.f49384d.iterator();
            while (it.hasNext()) {
                ((InterfaceC7376o) it.next()).mo30812i(this);
            }
            C7385a c7385a = this.f49386f;
            c7385a.m31259c();
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((Future) it2.next()).isDone()) {
                        it2.remove();
                    }
                }
                try {
                    arrayList.add(sentryAndroidOptions.getTimerExecutorService().mo31123a(j, new RunnableC7022t(this, 18)));
                } catch (RejectedExecutionException e) {
                    sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to schedule rate limit lifted notification.", e);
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.f49385e;
        C7385a c7385a = this.f49386f;
        c7385a.m31259c();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(false);
            }
            arrayList.clear();
            c7385a.close();
            this.f49384d.clear();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: e */
    public final boolean m31256e(EnumC7261p enumC7261p) {
        Date date;
        this.f49381a.getClass();
        Date date2 = new Date(System.currentTimeMillis());
        EnumC7261p enumC7261p2 = EnumC7261p.All;
        ConcurrentHashMap concurrentHashMap = this.f49383c;
        Date date3 = (Date) concurrentHashMap.get(enumC7261p2);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (EnumC7261p.Unknown.equals(enumC7261p) || (date = (Date) concurrentHashMap.get(enumC7261p)) == null) {
            return false;
        }
        return !date2.after(date);
    }
}
