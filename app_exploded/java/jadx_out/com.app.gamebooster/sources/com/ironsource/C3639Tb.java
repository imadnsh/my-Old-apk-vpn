package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3621Sb;
import com.ironsource.InterfaceC3697Wf;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C12400oN0;
import p000.C12994s00;
import p000.C1624YX;
import p000.C1691ZX;
import p000.EnumC6439dY;
import p000.RunnableC10740eA1;
import p000.Uv2;
import p000.Y51;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Tb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3639Tb {

    /* renamed from: a */
    private final C3603Rb f29927a;

    /* renamed from: b */
    private final List<AbstractC3286A> f29928b;

    /* renamed from: c */
    private final a f29929c;

    /* renamed from: d */
    private final InterfaceC3697Wf f29930d;

    /* renamed from: e */
    private final InterfaceC3363E4 f29931e;

    /* renamed from: f */
    private b f29932f;

    /* renamed from: g */
    private final List<AbstractC3286A> f29933g;

    @InterfaceC3460Jb
    /* renamed from: com.ironsource.Tb$a */
    public interface a {
        /* renamed from: a */
        void mo19787a(AbstractC3286A abstractC3286A, C3621Sb c3621Sb);
    }

    /* renamed from: com.ironsource.Tb$b */
    public interface b {

        /* renamed from: com.ironsource.Tb$b$a */
        public static final class a implements b {

            /* renamed from: a */
            public static final a f29934a = new a();

            private a() {
            }
        }

        /* renamed from: com.ironsource.Tb$b$b, reason: collision with other inner class name */
        public static final class C8628b implements b {

            /* renamed from: a */
            private final AbstractC3286A f29935a;

            /* renamed from: b */
            private final List<AbstractC3286A> f29936b;

            /* renamed from: c */
            private final long f29937c;

            /* renamed from: d */
            private final InterfaceC3697Wf.a f29938d;

            /* JADX WARN: Multi-variable type inference failed */
            public C8628b(AbstractC3286A abstractC3286A, List<? extends AbstractC3286A> list, long j, InterfaceC3697Wf.a aVar) {
                AbstractC10379bz0.m10865q(abstractC3286A, "firstLoaded");
                AbstractC10379bz0.m10865q(list, "awaited");
                AbstractC10379bz0.m10865q(aVar, "timer");
                this.f29935a = abstractC3286A;
                this.f29936b = list;
                this.f29937c = j;
                this.f29938d = aVar;
            }

            /* renamed from: a */
            public final List<AbstractC3286A> m19788a() {
                return this.f29936b;
            }

            /* renamed from: b */
            public final AbstractC3286A m19789b() {
                return this.f29935a;
            }

            /* renamed from: c */
            public final long m19790c() {
                return this.f29937c;
            }

            /* renamed from: d */
            public final InterfaceC3697Wf.a m19791d() {
                return this.f29938d;
            }
        }

        /* renamed from: com.ironsource.Tb$b$c */
        public static final class c implements b {

            /* renamed from: a */
            public static final c f29939a = new c();

            private c() {
            }
        }

        /* renamed from: com.ironsource.Tb$b$d */
        public static final class d implements b {

            /* renamed from: a */
            public static final d f29940a = new d();

            private d() {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3639Tb(C3603Rb c3603Rb, List<? extends AbstractC3286A> list, a aVar, InterfaceC3697Wf interfaceC3697Wf, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(c3603Rb, "config");
        AbstractC10379bz0.m10865q(list, "initialBatch");
        AbstractC10379bz0.m10865q(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        AbstractC10379bz0.m10865q(interfaceC3697Wf, "taskScheduler");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f29927a = c3603Rb;
        this.f29928b = list;
        this.f29929c = aVar;
        this.f29930d = interfaceC3697Wf;
        this.f29931e = interfaceC3363E4;
        this.f29932f = b.c.f29939a;
        this.f29933g = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19779a(C3639Tb c3639Tb) {
        c3639Tb.m19782c();
    }

    /* renamed from: e */
    private final void m19783e(AbstractC3286A abstractC3286A) {
        List<AbstractC3286A> list = this.f29928b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC3286A abstractC3286A2 = (AbstractC3286A) obj;
            if (m19781b(abstractC3286A2) && m19773a(abstractC3286A2) < m19773a(abstractC3286A)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            m19777a(abstractC3286A, m19774a(), C3621Sb.b.f29808b, (b.C8628b) null);
            return;
        }
        long mo18200a = this.f29931e.mo18200a();
        InterfaceC3697Wf interfaceC3697Wf = this.f29930d;
        RunnableC10740eA1 runnableC10740eA1 = new RunnableC10740eA1(this, 22);
        C1624YX c1624yx = C1691ZX.f19391b;
        this.f29932f = new b.C8628b(abstractC3286A, arrayList, mo18200a, interfaceC3697Wf.mo19993b(runnableC10740eA1, Y51.m8414U(this.f29927a.m19496b(), EnumC6439dY.f43421d)));
    }

    /* renamed from: c */
    public final void m19785c(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        b bVar = this.f29932f;
        b.C8628b c8628b = bVar instanceof b.C8628b ? (b.C8628b) bVar : null;
        if (c8628b == null) {
            return;
        }
        m19778a(c8628b);
    }

    /* renamed from: d */
    public final void m19786d(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        b bVar = this.f29932f;
        if (AbstractC10379bz0.m10859k(bVar, b.c.f29939a)) {
            this.f29933g.add(abstractC3286A);
            m19783e(abstractC3286A);
        } else {
            if (bVar instanceof b.C8628b) {
                this.f29933g.add(abstractC3286A);
                m19778a((b.C8628b) bVar);
                return;
            }
            IronLog.INTERNAL.verbose("load success of " + abstractC3286A.m17556q() + " ignored");
        }
    }

    /* renamed from: a */
    private final void m19778a(b.C8628b c8628b) {
        AbstractC3286A m19774a = m19774a();
        List<AbstractC3286A> m19788a = c8628b.m19788a();
        if (!(m19788a instanceof Collection) || !m19788a.isEmpty()) {
            for (AbstractC3286A abstractC3286A : m19788a) {
                if (m19781b(abstractC3286A) && m19773a(abstractC3286A) < m19773a(m19774a)) {
                    return;
                }
            }
        }
        Iterator<T> it = c8628b.m19788a().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            int m19773a = m19773a((AbstractC3286A) next);
            do {
                Object next2 = it.next();
                int m19773a2 = m19773a((AbstractC3286A) next2);
                if (m19773a > m19773a2) {
                    next = next2;
                    m19773a = m19773a2;
                }
            } while (it.hasNext());
        }
        m19777a(c8628b.m19789b(), m19774a, m19774a == c8628b.m19789b() ? C3621Sb.b.f29813g : m19773a(m19774a) <= m19773a((AbstractC3286A) next) ? C3621Sb.b.f29809c : C3621Sb.b.f29811e, c8628b);
    }

    /* renamed from: b */
    public final void m19784b() {
        InterfaceC3697Wf.a m19791d;
        b bVar = this.f29932f;
        if (AbstractC10379bz0.m10859k(bVar, b.d.f29940a)) {
            IronLog.INTERNAL.verbose("cancel ignored, grace already resolved");
            return;
        }
        b.C8628b c8628b = bVar instanceof b.C8628b ? (b.C8628b) bVar : null;
        if (c8628b != null && (m19791d = c8628b.m19791d()) != null) {
            m19791d.m20147a();
        }
        this.f29932f = b.a.f29934a;
    }

    /* renamed from: c */
    private final void m19782c() {
        b bVar = this.f29932f;
        b.C8628b c8628b = bVar instanceof b.C8628b ? (b.C8628b) bVar : null;
        if (c8628b == null) {
            return;
        }
        AbstractC3286A m19774a = m19774a();
        m19777a(c8628b.m19789b(), m19774a, m19774a == c8628b.m19789b() ? C3621Sb.b.f29812f : C3621Sb.b.f29810d, c8628b);
    }

    /* renamed from: b */
    private final boolean m19781b(AbstractC3286A abstractC3286A) {
        List<AbstractC3286A> list = this.f29933g;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((AbstractC3286A) it.next()) == abstractC3286A) {
                    return false;
                }
            }
        }
        return !abstractC3286A.m17562w();
    }

    /* renamed from: a */
    private final AbstractC3286A m19774a() {
        Iterator<T> it = this.f29933g.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int m19773a = m19773a((AbstractC3286A) next);
                do {
                    Object next2 = it.next();
                    int m19773a2 = m19773a((AbstractC3286A) next2);
                    if (m19773a > m19773a2) {
                        next = next2;
                        m19773a = m19773a2;
                    }
                } while (it.hasNext());
            }
            return (AbstractC3286A) next;
        }
        throw new NoSuchElementException();
    }

    /* renamed from: a */
    private final void m19777a(AbstractC3286A abstractC3286A, AbstractC3286A abstractC3286A2, C3621Sb.b bVar, b.C8628b c8628b) {
        InterfaceC3697Wf.a m19791d;
        if (c8628b != null && (m19791d = c8628b.m19791d()) != null) {
            m19791d.m20147a();
        }
        this.f29932f = b.d.f29940a;
        this.f29929c.mo19787a(abstractC3286A2, m19776a(bVar, abstractC3286A, c8628b, abstractC3286A2));
    }

    /* renamed from: a */
    private final C3621Sb m19776a(C3621Sb.b bVar, AbstractC3286A abstractC3286A, b.C8628b c8628b, AbstractC3286A abstractC3286A2) {
        long mo18200a = c8628b != null ? this.f29931e.mo18200a() - c8628b.m19790c() : 0L;
        List m7483R = Uv2.m7483R(abstractC3286A);
        List<AbstractC3286A> m19788a = c8628b != null ? c8628b.m19788a() : null;
        if (m19788a == null) {
            m19788a = C12994s00.f56619a;
        }
        ArrayList<AbstractC3286A> m34810f1 = AbstractC8207tz.m34810f1(m19788a, m7483R);
        if (!m34810f1.isEmpty()) {
            Iterator it = m34810f1.iterator();
            while (it.hasNext()) {
                if (((AbstractC3286A) it.next()) == abstractC3286A2) {
                    break;
                }
            }
        }
        m34810f1 = AbstractC8207tz.m34811g1(m34810f1, abstractC3286A2);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m34810f1, 10));
        for (AbstractC3286A abstractC3286A3 : m34810f1) {
            arrayList.add(m19775a(abstractC3286A3, abstractC3286A3 == abstractC3286A2));
        }
        return new C3621Sb(this.f29927a.m19496b(), bVar, mo18200a, arrayList);
    }

    /* renamed from: a */
    private final C3621Sb.c m19775a(AbstractC3286A abstractC3286A, boolean z) {
        C3621Sb.d dVar;
        C12400oN0 mo17545e = abstractC3286A.mo17545e();
        String m32976l = mo17545e.m32976l();
        String m32967c = mo17545e.m32967c();
        int m18517l = abstractC3286A.m17548h().m18517l();
        int m18510e = abstractC3286A.m17548h().m18510e();
        double m32979o = mo17545e.m32979o();
        String m32978n = mo17545e.m32978n();
        if (abstractC3286A.m17563x()) {
            dVar = C3621Sb.d.f29826c;
        } else {
            dVar = abstractC3286A.m17562w() ? C3621Sb.d.f29827d : C3621Sb.d.f29825b;
        }
        return new C3621Sb.c(m32976l, m32967c, m18517l, m18510e, m32979o, m32978n, dVar, z);
    }

    /* renamed from: a */
    private final int m19773a(AbstractC3286A abstractC3286A) {
        return abstractC3286A.m17548h().m18517l();
    }
}
