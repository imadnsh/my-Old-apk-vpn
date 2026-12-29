package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.Uv2;

/* renamed from: com.ironsource.G */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC3394G {

    /* renamed from: c */
    public static final a f28453c = new a(null);

    /* renamed from: a */
    private final AbstractC3377F0 f28454a;

    /* renamed from: b */
    private final C4962dh f28455b;

    /* renamed from: com.ironsource.G$a */
    public static final class a {

        /* renamed from: com.ironsource.G$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C8627a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f28456a;

            static {
                int[] iArr = new int[EnumC5041hh.values().length];
                try {
                    iArr[EnumC5041hh.f35194b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC5041hh.f35193a.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f28456a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC3394G m18393a(AbstractC3377F0 abstractC3377F0, C4962dh c4962dh) {
            AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
            AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
            int i = C8627a.f28456a[(abstractC3377F0.m18256d() ? EnumC5041hh.f35194b : EnumC5041hh.f35193a).ordinal()];
            if (i == 1) {
                return new C3362E3(abstractC3377F0, c4962dh);
            }
            if (i == 2) {
                return abstractC3377F0.m18269r() ? new C3554Of(abstractC3377F0, c4962dh) : new C3668V4(abstractC3377F0, c4962dh);
            }
            throw new NoWhenBranchMatchedException();
        }

        private a() {
        }
    }

    /* renamed from: com.ironsource.G$b */
    public static final class b {

        /* renamed from: a */
        private final List<AbstractC3286A> f28457a = new ArrayList();

        /* renamed from: b */
        private final List<AbstractC3286A> f28458b = new ArrayList();

        /* renamed from: c */
        private final List<AbstractC3286A> f28459c = new ArrayList();

        /* renamed from: d */
        private boolean f28460d;

        /* renamed from: a */
        public final List<AbstractC3286A> m18394a() {
            return this.f28457a;
        }

        /* renamed from: b */
        public final List<AbstractC3286A> m18396b() {
            return this.f28458b;
        }

        /* renamed from: c */
        public final List<AbstractC3286A> m18397c() {
            return this.f28459c;
        }

        /* renamed from: d */
        public final boolean m18398d() {
            return this.f28460d;
        }

        /* renamed from: e */
        public final boolean m18399e() {
            return m18401g() == 0;
        }

        /* renamed from: f */
        public final boolean m18400f() {
            return this.f28457a.isEmpty() && this.f28459c.isEmpty();
        }

        /* renamed from: g */
        public final int m18401g() {
            return this.f28459c.size() + this.f28458b.size() + this.f28457a.size();
        }

        /* renamed from: a */
        public final void m18395a(boolean z) {
            this.f28460d = z;
        }
    }

    /* renamed from: com.ironsource.G$c */
    public static final class c {

        /* renamed from: a */
        private final AbstractC3286A f28461a;

        /* renamed from: b */
        private final List<AbstractC3286A> f28462b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC3286A abstractC3286A, List<? extends AbstractC3286A> list) {
            AbstractC10379bz0.m10865q(list, "orderedInstances");
            this.f28461a = abstractC3286A;
            this.f28462b = list;
        }

        /* renamed from: a */
        public final AbstractC3286A m18403a() {
            return this.f28461a;
        }

        /* renamed from: b */
        public final List<AbstractC3286A> m18405b() {
            return this.f28462b;
        }

        /* renamed from: c */
        public final AbstractC3286A m18406c() {
            return this.f28461a;
        }

        /* renamed from: d */
        public final List<AbstractC3286A> m18407d() {
            return this.f28462b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return AbstractC10379bz0.m10859k(this.f28461a, cVar.f28461a) && AbstractC10379bz0.m10859k(this.f28462b, cVar.f28462b);
        }

        public int hashCode() {
            AbstractC3286A abstractC3286A = this.f28461a;
            return this.f28462b.hashCode() + ((abstractC3286A == null ? 0 : abstractC3286A.hashCode()) * 31);
        }

        public String toString() {
            return "ShowSelection(instanceToShow=" + this.f28461a + ", orderedInstances=" + this.f28462b + ")";
        }

        /* renamed from: a */
        public final c m18404a(AbstractC3286A abstractC3286A, List<? extends AbstractC3286A> list) {
            AbstractC10379bz0.m10865q(list, "orderedInstances");
            return new c(abstractC3286A, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ c m18402a(c cVar, AbstractC3286A abstractC3286A, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                abstractC3286A = cVar.f28461a;
            }
            if ((i & 2) != 0) {
                list = cVar.f28462b;
            }
            return cVar.m18404a(abstractC3286A, list);
        }
    }

    /* renamed from: com.ironsource.G$d */
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return AbstractC0492HP.m3133q(Integer.valueOf(((AbstractC3286A) t).m17548h().m18517l()), Integer.valueOf(((AbstractC3286A) t2).m17548h().m18517l()));
        }
    }

    public AbstractC3394G(AbstractC3377F0 abstractC3377F0, C4962dh c4962dh) {
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
        this.f28454a = abstractC3377F0;
        this.f28455b = c4962dh;
    }

    /* renamed from: b */
    private final List<AbstractC3286A> m18387b() {
        return AbstractC8207tz.m34819o1(new d(), this.f28455b.m21551b());
    }

    /* renamed from: a */
    public abstract void mo18198a(AbstractC3286A abstractC3286A, b bVar);

    /* renamed from: a */
    public boolean mo18390a(AbstractC3286A abstractC3286A, C4962dh c4962dh) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
        return false;
    }

    /* renamed from: c */
    public final c m18391c() {
        Object obj;
        List<AbstractC3286A> m18387b = m18387b();
        Iterator<T> it = m18387b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC3286A) obj).m17563x()) {
                break;
            }
        }
        return new c((AbstractC3286A) obj, m18387b);
    }

    /* renamed from: d */
    public final b m18392d() {
        IronLog.INTERNAL.verbose(this.f28454a.mo17624b().m21756a().name() + " waterfall size: " + this.f28455b.m21551b().size());
        b bVar = new b();
        boolean mo18092n = C4957dc.f34873x.m21537d().mo20259h().mo18092n();
        Iterator<AbstractC3286A> it = this.f28455b.m21551b().iterator();
        while (it.hasNext() && !m18386a(it.next(), bVar, mo18092n)) {
        }
        return bVar;
    }

    /* renamed from: a */
    public final boolean m18389a(AbstractC3286A abstractC3286A) {
        Object obj;
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        Iterator<T> it = m18387b().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!((AbstractC3286A) obj).m17562w()) {
                break;
            }
        }
        return AbstractC10379bz0.m10859k(obj, abstractC3286A);
    }

    /* renamed from: a */
    public final boolean m18388a() {
        int i;
        List<AbstractC3286A> m21551b = this.f28455b.m21551b();
        if ((m21551b instanceof Collection) && m21551b.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = m21551b.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((AbstractC3286A) it.next()).m17563x() && (i = i + 1) < 0) {
                    Uv2.m7521o0();
                    throw null;
                }
            }
        }
        return i >= this.f28454a.m18263l();
    }

    /* renamed from: a */
    public boolean mo18199a(b bVar) {
        AbstractC10379bz0.m10865q(bVar, "loadSelection");
        return bVar.m18401g() >= this.f28454a.m18263l();
    }

    /* renamed from: a */
    private final boolean m18386a(AbstractC3286A abstractC3286A, b bVar, boolean z) {
        if (abstractC3286A.m17562w()) {
            IronLog.INTERNAL.verbose(abstractC3286A.m17544d().name() + " - Instance " + abstractC3286A.m17556q() + " is failed to load");
        } else if (abstractC3286A.m17563x() && !abstractC3286A.m17527A()) {
            IronLog.INTERNAL.verbose(abstractC3286A.m17544d().name() + " - Instance " + abstractC3286A.m17556q() + " is already loaded");
            bVar.m18396b().add(abstractC3286A);
        } else if (abstractC3286A.m17564y()) {
            IronLog.INTERNAL.verbose(abstractC3286A.m17544d().name() + " - Instance " + abstractC3286A.m17556q() + " still loading");
            bVar.m18397c().add(abstractC3286A);
        } else if (mo18390a(abstractC3286A, this.f28455b) && !z) {
            IronLog.INTERNAL.verbose(abstractC3286A.m17544d().name() + " - Instance " + abstractC3286A.m17556q() + " is not better than already loaded instances");
        } else {
            mo18198a(abstractC3286A, bVar);
        }
        return mo18199a(bVar);
    }
}
