package com.applovin.impl;

import android.os.Handler;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;

/* renamed from: com.applovin.impl.c1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C2544c1 {

    /* renamed from: a */
    private final C2803p f23376a;

    /* renamed from: b */
    private final Handler f23377b;

    /* renamed from: c */
    private final Set f23378c = new HashSet();

    /* renamed from: d */
    private final AtomicInteger f23379d = new AtomicInteger();

    /* renamed from: com.applovin.impl.c1$b */
    public interface b {
        /* renamed from: a */
        void mo11835a();

        /* renamed from: b */
        boolean mo11836b();
    }

    /* renamed from: com.applovin.impl.c1$c */
    public static class c {

        /* renamed from: a */
        private final String f23380a;

        /* renamed from: b */
        private final b f23381b;

        /* renamed from: c */
        private final long f23382c;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            String str = this.f23380a;
            String str2 = ((c) obj).f23380a;
            return str != null ? str.equalsIgnoreCase(str2) : str2 == null;
        }

        public int hashCode() {
            String str = this.f23380a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CountdownProxy{identifier='");
            sb.append(this.f23380a);
            sb.append("', countdownStepMillis=");
            return AbstractC8432xM.m35721g(sb, this.f23382c, '}');
        }

        private c(String str, long j, b bVar) {
            this.f23380a = str;
            this.f23382c = j;
            this.f23381b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public b m11875a() {
            return this.f23381b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public long m11877b() {
            return this.f23382c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public String m11880c() {
            return this.f23380a;
        }
    }

    public C2544c1(Handler handler, C2782l c2782l) {
        if (handler == null) {
            throw new IllegalArgumentException("No handler specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        this.f23377b = handler;
        this.f23376a = c2782l.m14635Q();
    }

    /* renamed from: b */
    public void m11873b() {
        HashSet hashSet = new HashSet(this.f23378c);
        if (C2803p.m15039a()) {
            this.f23376a.m15050a("CountdownManager", "Starting " + hashSet.size() + " countdowns...");
        }
        int incrementAndGet = this.f23379d.incrementAndGet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (C2803p.m15039a()) {
                this.f23376a.m15050a("CountdownManager", "Starting countdown: " + cVar.m11880c() + " for generation " + incrementAndGet + "...");
            }
            m11868a(cVar, incrementAndGet);
        }
    }

    /* renamed from: c */
    public void m11874c() {
        if (C2803p.m15039a()) {
            this.f23376a.m15050a("CountdownManager", "Stopping countdowns...");
        }
        this.f23379d.incrementAndGet();
        this.f23377b.removeCallbacksAndMessages(null);
    }

    /* renamed from: a */
    public void m11871a() {
        if (C2803p.m15039a()) {
            this.f23376a.m15050a("CountdownManager", "Removing all countdowns...");
        }
        m11874c();
        this.f23378c.clear();
    }

    /* renamed from: a */
    public void m11872a(String str, long j, b bVar) {
        if (j > 0) {
            if (this.f23377b != null) {
                if (C2803p.m15039a()) {
                    AbstractC13186t92.m34600r("Adding countdown: ", str, this.f23376a, "CountdownManager");
                }
                this.f23378c.add(new c(str, j, bVar));
                return;
            }
            throw new IllegalArgumentException("No handler specified.");
        }
        throw new IllegalArgumentException("Invalid step specified.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m11870b(c cVar, int i) {
        b m11875a = cVar.m11875a();
        if (m11875a.mo11836b()) {
            if (this.f23379d.get() == i) {
                try {
                    m11875a.mo11835a();
                    m11868a(cVar, i);
                    return;
                } catch (Throwable th) {
                    if (C2803p.m15039a()) {
                        this.f23376a.m15051a("CountdownManager", "Encountered error on countdown step for: " + cVar.m11880c(), th);
                    }
                    m11871a();
                    return;
                }
            }
            if (C2803p.m15039a()) {
                this.f23376a.m15057k("CountdownManager", "Killing duplicate countdown from previous generation: " + cVar.m11880c());
                return;
            }
            return;
        }
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34601s(new StringBuilder("Ending countdown for "), cVar.m11880c(), this.f23376a, "CountdownManager");
        }
    }

    /* renamed from: a */
    private void m11868a(final c cVar, final int i) {
        this.f23377b.postDelayed(new Runnable() { // from class: com.applovin.impl.A
            @Override // java.lang.Runnable
            public final void run() {
                C2544c1.this.m11870b(cVar, i);
            }
        }, cVar.m11877b());
    }
}
