package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import io.sentry.util.C7391g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p000.ExecutorC0308Eh;
import p000.FA2;
import p000.RunnableC11393iA2;

/* renamed from: com.applovin.impl.x4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2852x4 {

    /* renamed from: i */
    public static final Executor f26291i = new ExecutorC0308Eh(4);

    /* renamed from: j */
    public static final Executor f26292j = new ExecutorC0308Eh(2);

    /* renamed from: b */
    private final String f26294b;

    /* renamed from: g */
    private volatile Object f26299g;

    /* renamed from: h */
    private volatile Object f26300h;

    /* renamed from: a */
    private final Object f26293a = new Object();

    /* renamed from: c */
    private final List f26295c = new ArrayList();

    /* renamed from: d */
    private volatile boolean f26296d = false;

    /* renamed from: e */
    private volatile boolean f26297e = false;

    /* renamed from: f */
    private volatile boolean f26298f = false;

    /* renamed from: com.applovin.impl.x4$a */
    public interface a {
        /* renamed from: a */
        void mo8128a(Object obj);
    }

    /* renamed from: com.applovin.impl.x4$b */
    public interface b {
        /* renamed from: a */
        void mo5650a(boolean z, Object obj, Object obj2);
    }

    public C2852x4(String str) {
        this.f26294b = str;
    }

    /* renamed from: a */
    public static C2852x4 m15659a(String str, Object obj) {
        return new C2852x4(str).m15676b(obj);
    }

    public String toString() {
        String str;
        if (!this.f26296d) {
            str = "Waiting";
        } else if (this.f26297e) {
            str = "Success -> " + this.f26299g;
        } else {
            str = "Failed -> " + this.f26300h;
        }
        return "Promise(" + m15679c() + ": " + str + ")";
    }

    /* renamed from: a */
    public C2852x4 m15671a(Object obj) {
        m15664a(false, (Object) null, obj, false);
        return this;
    }

    /* renamed from: b */
    public C2852x4 m15676b(Object obj) {
        m15664a(true, obj, (Object) null, false);
        return this;
    }

    /* renamed from: c */
    public C2852x4 m15678c(Object obj) {
        m15664a(false, (Object) null, obj, true);
        return this;
    }

    /* renamed from: d */
    public boolean m15680d() {
        return this.f26296d;
    }

    /* renamed from: e */
    public boolean m15681e() {
        return this.f26296d && !this.f26297e;
    }

    /* renamed from: a */
    public void m15674a(Executor executor, Runnable runnable) {
        m15673a(executor, new C7391g(runnable, 6));
    }

    /* renamed from: b */
    public Object m15677b() {
        AbstractC2644m1.m12975a(m15681e());
        return this.f26300h;
    }

    /* renamed from: c */
    public String m15679c() {
        String str = this.f26294b;
        return str != null ? str : super.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15662a(Runnable runnable, boolean z, Object obj, Object obj2) {
        if (z) {
            runnable.run();
        }
    }

    /* renamed from: c */
    private Runnable m15667c(Executor executor, b bVar) {
        return new RunnableC11393iA2(this, executor, bVar, 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m15666b(Executor executor, b bVar) {
        try {
            executor.execute(new FA2(29, this, bVar));
        } catch (Throwable th) {
            m15663a(th);
        }
    }

    /* renamed from: a */
    public void m15672a(Executor executor, a aVar) {
        m15673a(executor, new C7391g(aVar, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m15660a(a aVar, boolean z, Object obj, Object obj2) {
        if (z) {
            return;
        }
        aVar.mo8128a(obj2);
    }

    /* renamed from: a */
    public void m15673a(Executor executor, b bVar) {
        Runnable m15667c = m15667c(executor, bVar);
        synchronized (this.f26293a) {
            try {
                if (!this.f26296d) {
                    this.f26295c.add(m15667c);
                } else {
                    m15667c.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public boolean m15675a() {
        return this.f26296d && this.f26298f;
    }

    /* renamed from: a */
    private void m15664a(boolean z, Object obj, Object obj2, boolean z2) {
        synchronized (this.f26293a) {
            try {
                if (this.f26296d) {
                    return;
                }
                this.f26299g = obj;
                this.f26300h = obj2;
                this.f26297e = z;
                this.f26298f = z2;
                this.f26296d = true;
                Iterator it = this.f26295c.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                this.f26295c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15661a(b bVar) {
        try {
            bVar.mo5650a(this.f26297e, this.f26299g, this.f26300h);
        } catch (Throwable th) {
            m15663a(th);
        }
    }

    /* renamed from: a */
    private void m15663a(Throwable th) {
        AbstractC2644m1.m12971a(th);
        C2782l c2782l = C2782l.f25691E0;
        if (c2782l != null) {
            c2782l.m14617E().m14049a("Promise", "PromiseCallback: " + m15679c(), th);
        }
    }
}
