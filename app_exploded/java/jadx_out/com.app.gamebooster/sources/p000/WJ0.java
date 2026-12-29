package p000;

import android.R;
import android.content.Context;
import android.os.Build;
import android.widget.RemoteViews;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class WJ0 {

    /* renamed from: a */
    public static final Object f16843a = AbstractC10949fW0.m29437j0(new Pair(EnumC10435cK0.f22392d, 2131558972), new Pair(EnumC10435cK0.f22393e, 2131558907), new Pair(EnumC10435cK0.f22394f, 2131558768), new Pair(EnumC10435cK0.f22395g, 2131558769), new Pair(EnumC10435cK0.f22396h, 2131558756), new Pair(EnumC10435cK0.f22406r, 2131558948), new Pair(EnumC10435cK0.f22407s, 2131558949), new Pair(EnumC10435cK0.f22397i, 2131558810), new Pair(EnumC10435cK0.f22408t, 2131558822), new Pair(EnumC10435cK0.f22411w, 2131558826), new Pair(EnumC10435cK0.f22409u, 2131558870), new Pair(EnumC10435cK0.f22412x, 2131558874), new Pair(EnumC10435cK0.f22410v, 2131558846), new Pair(EnumC10435cK0.f22413y, 2131558850), new Pair(EnumC10435cK0.f22398j, 2131558895), new Pair(EnumC10435cK0.f22399k, 2131558795), new Pair(EnumC10435cK0.f22400l, 2131559020), new Pair(EnumC10435cK0.f22401m, 2131559044), new Pair(EnumC10435cK0.f22402n, 2131559032), new Pair(EnumC10435cK0.f22403o, 2131559008), new Pair(EnumC10435cK0.f22404p, 2131558996), new Pair(EnumC10435cK0.f22405q, 2131558984), new Pair(EnumC10435cK0.f22414z, 2131558919), new Pair(EnumC10435cK0.f22385A, 2131558920));

    /* renamed from: b */
    public static final int f16844b;

    /* renamed from: c */
    public static final int f16845c;

    /* JADX WARN: Type inference failed for: r0v50, types: [java.lang.Object, java.util.Map] */
    static {
        int size = AbstractC8772Cf0.f2123f.size();
        f16844b = size;
        f16845c = Build.VERSION.SDK_INT >= 31 ? AbstractC8772Cf0.f2125h : AbstractC8772Cf0.f2125h / size;
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static final JG1 m7896a(C12604pe2 c12604pe2, InterfaceC10978fh0 interfaceC10978fh0, int i) {
        Context context = c12604pe2.f54953a;
        int i2 = 0;
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 2;
        if (i3 >= 31) {
            int i5 = AbstractC8772Cf0.f2125h;
            if (i >= i5) {
                throw new IllegalArgumentException(GD0.m2524f(i5, "Index of the root view cannot be more than ", i, ", currently ").toString());
            }
            AV1 av1 = new AV1(1, 1);
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), AbstractC8772Cf0.f2124g + i);
            Xs2 xs2 = (Xs2) interfaceC10978fh0.foldIn(null, C12312nr0.f53573s);
            int i6 = 2131362484;
            if (xs2 != null) {
                QF0.m5981m(remoteViews, xs2, 2131362484);
            }
            C9752Uj0 c9752Uj0 = (C9752Uj0) interfaceC10978fh0.foldIn(null, C12312nr0.f53574t);
            if (c9752Uj0 != null) {
                QF0.m5980l(remoteViews, c9752Uj0, 2131362484);
            }
            if (i3 >= 33) {
                remoteViews.removeAllViews(2131362484);
            }
            return new JG1(remoteViews, new C9454Ow0(i6, i2, i3 >= 33 ? C13157t00.f57499a : AbstractC11112gW0.m29787f0(new Pair(0, AbstractC11112gW0.m29787f0(new Pair(av1, 2131362483)))), i4));
        }
        int i7 = f16844b * i;
        int i8 = AbstractC8772Cf0.f2125h;
        if (i7 >= i8) {
            throw new IllegalArgumentException(("Index of the root view cannot be more than " + (i8 / 4) + ", currently " + i).toString());
        }
        Xs2 xs22 = (Xs2) interfaceC10978fh0.foldIn(null, C12312nr0.f53571q);
        AbstractC0900NT abstractC0900NT = C0836MT.f9364a;
        AbstractC0900NT abstractC0900NT2 = xs22 != null ? xs22.f18057a : abstractC0900NT;
        C9752Uj0 c9752Uj02 = (C9752Uj0) interfaceC10978fh0.foldIn(null, C12312nr0.f53572r);
        if (c9752Uj02 != null) {
            abstractC0900NT = c9752Uj02.f15685a;
        }
        C0769LT c0769lt = C0769LT.f8696a;
        int i9 = abstractC0900NT2.equals(c0769lt) ? 4 : 1;
        int i10 = abstractC0900NT.equals(c0769lt) ? 4 : 1;
        AV1 av12 = new AV1(i9 == 2 ? 1 : i9, i10 != 2 ? i10 : 1);
        Integer num = (Integer) AbstractC8772Cf0.f2123f.get(av12);
        if (num != null) {
            return new JG1(new RemoteViews(context.getPackageName(), i7 + AbstractC8772Cf0.f2124g + num.intValue()), new C9454Ow0(i2, i2, AbstractC11112gW0.m29787f0(new Pair(0, AbstractC11112gW0.m29787f0(new Pair(av12, 2131362483)))), 3));
        }
        throw new IllegalStateException("Cannot find root element for size [" + GD0.m2542x(i9) + ", " + GD0.m2542x(i10) + ']');
    }

    /* renamed from: b */
    public static final C9454Ow0 m7897b(RemoteViews remoteViews, C12604pe2 c12604pe2, EnumC10435cK0 enumC10435cK0, int i, InterfaceC10978fh0 interfaceC10978fh0, C7514k7 c7514k7, C7655m7 c7655m7) {
        int intValue;
        if (i > 10) {
            AbstractC6925S.m30752i("GlanceAppWidget", "Truncated " + enumC10435cK0 + " container from " + i + " to 10 elements", new IllegalArgumentException(enumC10435cK0 + " container cannot have more than 10 elements"));
        }
        int i2 = i <= 10 ? i : 10;
        Integer m7901f = m7901f(enumC10435cK0, interfaceC10978fh0);
        if (m7901f != null) {
            intValue = m7901f.intValue();
        } else {
            C0147CE c0147ce = (C0147CE) AbstractC8772Cf0.f2118a.get(new C0214DE(enumC10435cK0, i2, c7514k7, c7655m7));
            Integer valueOf = c0147ce != null ? Integer.valueOf(c0147ce.f1750a) : null;
            if (valueOf == null) {
                throw new IllegalArgumentException("Cannot find container " + enumC10435cK0 + " with " + i + " children");
            }
            intValue = valueOf.intValue();
        }
        Map map = (Map) AbstractC8772Cf0.f2119b.get(enumC10435cK0);
        if (map == null) {
            throw new IllegalArgumentException("Cannot find generated children for " + enumC10435cK0);
        }
        C9454Ow0 m7899d = m7899d(remoteViews, c12604pe2, intValue, interfaceC10978fh0);
        int i3 = m7899d.f11264a;
        C9454Ow0 c9454Ow0 = new C9454Ow0(i3, m7899d.f11265b, map);
        if (Build.VERSION.SDK_INT >= 33) {
            remoteViews.removeAllViews(i3);
        }
        return c9454Ow0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: c */
    public static final C9454Ow0 m7898c(RemoteViews remoteViews, C12604pe2 c12604pe2, EnumC10435cK0 enumC10435cK0, InterfaceC10978fh0 interfaceC10978fh0) {
        Integer m7901f = m7901f(enumC10435cK0, interfaceC10978fh0);
        if (m7901f != null || (m7901f = (Integer) f16843a.get(enumC10435cK0)) != null) {
            return m7899d(remoteViews, c12604pe2, m7901f.intValue(), interfaceC10978fh0);
        }
        throw new IllegalArgumentException("Cannot use `insertView` with a container like " + enumC10435cK0);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, java.util.Map] */
    /* renamed from: d */
    public static final C9454Ow0 m7899d(RemoteViews remoteViews, C12604pe2 c12604pe2, int i, InterfaceC10978fh0 interfaceC10978fh0) {
        Integer valueOf;
        int i2 = c12604pe2.f54957e;
        Map map = null;
        Xs2 xs2 = (Xs2) interfaceC10978fh0.foldIn(null, C12312nr0.f53575u);
        AbstractC0900NT abstractC0900NT = C0836MT.f9364a;
        AbstractC0900NT abstractC0900NT2 = xs2 != null ? xs2.f18057a : abstractC0900NT;
        C9752Uj0 c9752Uj0 = (C9752Uj0) interfaceC10978fh0.foldIn(null, C12312nr0.f53576v);
        if (c9752Uj0 != null) {
            abstractC0900NT = c9752Uj0.f15685a;
        }
        if (interfaceC10978fh0.mo28857a()) {
            valueOf = null;
        } else {
            if (c12604pe2.f54961i.getAndSet(true)) {
                throw new IllegalStateException("At most one view can be set as AppWidgetBackground.");
            }
            valueOf = Integer.valueOf(R.id.background);
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 6;
        int i5 = 0;
        if (i3 >= 33) {
            int intValue = valueOf != null ? valueOf.intValue() : c12604pe2.f54959g.incrementAndGet();
            RemoteViews m7620a = VJ0.f16200a.m7620a(c12604pe2.f54953a.getPackageName(), i, intValue);
            int i6 = c12604pe2.f54960h.f11264a;
            if (i3 >= 31) {
                LG1.f8564a.m4328a(remoteViews, i6, m7620a, i2);
            } else {
                remoteViews.addView(i6, m7620a);
            }
            return new C9454Ow0(intValue, i5, map, i4);
        }
        if (i3 >= 31) {
            C0705KT c0705kt = C0705KT.f7961a;
            return new C9454Ow0(QF0.m5955I(remoteViews, c12604pe2, m7900e(remoteViews, c12604pe2, i2, abstractC0900NT2.equals(c0705kt) ? 3 : 1, abstractC0900NT.equals(c0705kt) ? 3 : 1), i, valueOf), i5, map, i4);
        }
        int m7902g = m7902g(abstractC0900NT2);
        int m7902g2 = m7902g(abstractC0900NT);
        int m7900e = m7900e(remoteViews, c12604pe2, i2, m7902g, m7902g2);
        if (m7902g != 2 && m7902g2 != 2) {
            return new C9454Ow0(QF0.m5955I(remoteViews, c12604pe2, m7900e, i, valueOf), i5, map, i4);
        }
        C11575jJ0 c11575jJ0 = (C11575jJ0) AbstractC8772Cf0.f2122e.get(new AV1(m7902g, m7902g2));
        if (c11575jJ0 != null) {
            return new C9454Ow0(QF0.m5955I(remoteViews, c12604pe2, 2131362236, i, valueOf), QF0.m5955I(remoteViews, c12604pe2, m7900e, c11575jJ0.f49921a, null), map, 4);
        }
        throw new IllegalArgumentException("Could not find complex layout for width=" + GD0.m2542x(m7902g) + ", height=" + GD0.m2542x(m7902g2));
    }

    /* renamed from: e */
    public static final int m7900e(RemoteViews remoteViews, C12604pe2 c12604pe2, int i, int i2, int i3) {
        AV1 av1 = new AV1(i2 == 2 ? 1 : i2, i3 != 2 ? i3 : 1);
        Map map = (Map) c12604pe2.f54960h.f11266c.get(Integer.valueOf(i));
        if (map == null) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "Parent doesn't have child position "));
        }
        Integer num = (Integer) map.get(av1);
        if (num == null) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "No child for position ", " and size ");
            m4814u.append(GD0.m2542x(i2));
            m4814u.append(" x ");
            m4814u.append(GD0.m2542x(i3));
            throw new IllegalStateException(m4814u.toString());
        }
        int intValue = num.intValue();
        Collection values = map.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (((Number) obj).intValue() != intValue) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            QF0.m5955I(remoteViews, c12604pe2, ((Number) it.next()).intValue(), 2131558808, 2131362105);
        }
        return intValue;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.util.Map] */
    /* renamed from: f */
    public static final Integer m7901f(EnumC10435cK0 enumC10435cK0, InterfaceC10978fh0 interfaceC10978fh0) {
        if (Build.VERSION.SDK_INT >= 33) {
            C8282v7 c8282v7 = (C8282v7) interfaceC10978fh0.foldIn(null, C12312nr0.f53577w);
            Xs2 xs2 = (Xs2) interfaceC10978fh0.foldIn(null, C12312nr0.f53578x);
            C0705KT c0705kt = C0705KT.f7961a;
            boolean equals = xs2 != null ? xs2.f18057a.equals(c0705kt) : false;
            C9752Uj0 c9752Uj0 = (C9752Uj0) interfaceC10978fh0.foldIn(null, C12312nr0.f53579y);
            boolean equals2 = c9752Uj0 != null ? c9752Uj0.f15685a.equals(c0705kt) : false;
            if (c8282v7 != null) {
                C7785o7 c7785o7 = c8282v7.f58850a;
                C11575jJ0 c11575jJ0 = (C11575jJ0) AbstractC8772Cf0.f2120c.get(new C1710Zp(enumC10435cK0, c7785o7.f53758a, c7785o7.f53759b));
                if (c11575jJ0 != null) {
                    return Integer.valueOf(c11575jJ0.f49921a);
                }
                throw new IllegalArgumentException("Cannot find " + enumC10435cK0 + " with alignment " + c7785o7);
            }
            if (equals || equals2) {
                C11575jJ0 c11575jJ02 = (C11575jJ0) AbstractC8772Cf0.f2121d.get(new C10436cK1(enumC10435cK0, equals, equals2));
                if (c11575jJ02 != null) {
                    return Integer.valueOf(c11575jJ02.f49921a);
                }
                throw new IllegalArgumentException("Cannot find " + enumC10435cK0 + " with defaultWeight set");
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final int m7902g(AbstractC0900NT abstractC0900NT) {
        if (abstractC0900NT instanceof C0836MT) {
            return 1;
        }
        if (abstractC0900NT instanceof C0705KT) {
            return 3;
        }
        if (abstractC0900NT instanceof C0769LT) {
            return 4;
        }
        if (abstractC0900NT instanceof C0623JT) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }
}
