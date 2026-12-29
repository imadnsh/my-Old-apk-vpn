package com.ironsource;

import com.ironsource.AbstractC5452z3;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.Uv2;

/* renamed from: com.ironsource.kh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5098kh<Smash extends AbstractC5452z3<?>> {

    /* renamed from: a */
    private final C3663V f35420a;

    /* renamed from: com.ironsource.kh$a */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return AbstractC0492HP.m3133q(Integer.valueOf(((AbstractC5452z3) t).m24909i().m18517l()), Integer.valueOf(((AbstractC5452z3) t2).m24909i().m18517l()));
        }
    }

    public C5098kh(C3663V c3663v) {
        AbstractC10379bz0.m10865q(c3663v, "managerData");
        this.f35420a = c3663v;
    }

    /* renamed from: a */
    public final boolean m22216a(AbstractC5452z3<?> abstractC5452z3, List<? extends Smash> list) {
        Object obj;
        AbstractC10379bz0.m10865q(abstractC5452z3, "smash");
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        Iterator<T> it = m22218b(list).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!((AbstractC5452z3) obj).m24921x()) {
                break;
            }
        }
        return AbstractC10379bz0.m10859k(obj, abstractC5452z3);
    }

    /* renamed from: b */
    public final List<Smash> m22218b(List<? extends Smash> list) {
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        return AbstractC8207tz.m34819o1(new a(), list);
    }

    /* renamed from: c */
    public final Smash m22219c(List<? extends Smash> list) {
        Object obj;
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        Iterator<T> it = m22218b(list).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC5452z3) obj).m24895B()) {
                break;
            }
        }
        return (Smash) obj;
    }

    /* renamed from: d */
    public final C5117lh<Smash> m22220d(List<? extends Smash> list) {
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        IronLog.INTERNAL.verbose(this.f35420a.m19878b().name() + " waterfall size: " + list.size());
        AbstractC5262qh m23496a = AbstractC5262qh.f37117g.m23496a(this.f35420a.m19880c() ? EnumC5041hh.f35194b : EnumC5041hh.f35193a, this.f35420a.m19886i(), this.f35420a.m19890m(), list);
        Iterator<? extends Smash> it = list.iterator();
        while (it.hasNext()) {
            m23496a.m23495d(it.next());
            if (m23496a.mo18291e()) {
                return new C5117lh<>(m23496a);
            }
        }
        return new C5117lh<>(m23496a);
    }

    /* renamed from: a */
    public final boolean m22217a(List<? extends Smash> list) {
        int i;
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((AbstractC5452z3) it.next()).m24922y() && (i = i + 1) < 0) {
                    Uv2.m7521o0();
                    throw null;
                }
            }
        }
        return i >= this.f35420a.m19886i();
    }
}
