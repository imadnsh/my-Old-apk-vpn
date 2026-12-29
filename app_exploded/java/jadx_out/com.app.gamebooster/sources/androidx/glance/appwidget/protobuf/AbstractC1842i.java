package androidx.glance.appwidget.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import p000.AbstractC12496ox0;
import p000.AbstractC13554vT0;
import p000.C6664gz;
import p000.C7985qs;
import p000.InterfaceC12234nM1;
import p000.JM0;
import p000.K71;

/* renamed from: androidx.glance.appwidget.protobuf.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1842i {

    /* renamed from: a */
    public static final Class f21135a;

    /* renamed from: b */
    public static final AbstractC1843j f21136b;

    /* renamed from: c */
    public static final AbstractC1843j f21137c;

    /* renamed from: d */
    public static final C1845l f21138d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.glance.appwidget.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f21135a = cls;
        f21136b = m10046w(false);
        f21137c = m10046w(true);
        f21138d = new C1845l();
    }

    /* renamed from: A */
    public static void m10007A(int i, List list, K71 k71) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k71.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((C6664gz) k71.f7670b).m29950s0(i, (C7985qs) list.get(i2));
        }
    }

    /* renamed from: B */
    public static void m10008B(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                c6664gz.getClass();
                c6664gz.m29953v0(i, Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = C6664gz.f45961p;
            i3 += 8;
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29954w0(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* renamed from: C */
    public static void m10009C(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29955x0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C6664gz.m29930j0(((Integer) list.get(i4)).intValue());
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29956y0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: D */
    public static void m10010D(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29951t0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = C6664gz.f45961p;
            i3 += 4;
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29952u0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: E */
    public static void m10011E(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29953v0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = C6664gz.f45961p;
            i3 += 8;
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29954w0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: F */
    public static void m10012F(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float floatValue = ((Float) list.get(i2)).floatValue();
                c6664gz.getClass();
                c6664gz.m29951t0(i, Float.floatToRawIntBits(floatValue));
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = C6664gz.f45961p;
            i3 += 4;
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29952u0(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* renamed from: G */
    public static void m10013G(int i, List list, K71 k71, InterfaceC12234nM1 interfaceC12234nM1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k71.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            k71.m3978A(i, list.get(i2), interfaceC12234nM1);
        }
    }

    /* renamed from: H */
    public static void m10014H(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29955x0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C6664gz.m29930j0(((Integer) list.get(i4)).intValue());
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29956y0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: I */
    public static void m10015I(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29939E0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C6664gz.m29934n0(((Long) list.get(i4)).longValue());
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29940F0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: J */
    public static void m10016J(int i, List list, K71 k71, InterfaceC12234nM1 interfaceC12234nM1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k71.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((C6664gz) k71.f7670b).m29957z0(i, (AbstractC1834a) list.get(i2), interfaceC12234nM1);
        }
    }

    /* renamed from: K */
    public static void m10017K(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29951t0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = C6664gz.f45961p;
            i3 += 4;
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29952u0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: L */
    public static void m10018L(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29953v0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = C6664gz.f45961p;
            i3 += 8;
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29954w0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: M */
    public static void m10019M(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                c6664gz.m29937C0(i, (intValue >> 31) ^ (intValue << 1));
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += C6664gz.m29933m0((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            c6664gz.m29938D0((intValue3 >> 31) ^ (intValue3 << 1));
            i2++;
        }
    }

    /* renamed from: N */
    public static void m10020N(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                c6664gz.m29939E0(i, (longValue >> 63) ^ (longValue << 1));
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += C6664gz.m29934n0((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            c6664gz.m29940F0((longValue3 >> 63) ^ (longValue3 << 1));
            i2++;
        }
    }

    /* renamed from: O */
    public static void m10021O(int i, List list, K71 k71) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!(list instanceof JM0)) {
            while (i2 < list.size()) {
                c6664gz.m29935A0(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        JM0 jm0 = (JM0) list;
        while (i2 < list.size()) {
            Object mo3534i = jm0.mo3534i(i2);
            if (mo3534i instanceof String) {
                c6664gz.m29935A0(i, (String) mo3534i);
            } else {
                c6664gz.m29950s0(i, (C7985qs) mo3534i);
            }
            i2++;
        }
    }

    /* renamed from: P */
    public static void m10022P(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29937C0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C6664gz.m29933m0(((Integer) list.get(i4)).intValue());
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29938D0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: Q */
    public static void m10023Q(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29939E0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C6664gz.m29934n0(((Long) list.get(i4)).longValue());
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            c6664gz.m29940F0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: a */
    public static int m10024a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m29932l0 = C6664gz.m29932l0(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            m29932l0 += C6664gz.m29926f0((C7985qs) list.get(i2));
        }
        return m29932l0;
    }

    /* renamed from: b */
    public static int m10025b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6664gz.m29932l0(i) * size) + m10026c(list);
    }

    /* renamed from: c */
    public static int m10026c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC12496ox0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C6664gz.m29930j0(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    /* renamed from: d */
    public static int m10027d(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C6664gz.m29927g0(i) * size;
    }

    /* renamed from: e */
    public static int m10028e(List list) {
        return list.size() * 4;
    }

    /* renamed from: f */
    public static int m10029f(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C6664gz.m29928h0(i) * size;
    }

    /* renamed from: g */
    public static int m10030g(List list) {
        return list.size() * 8;
    }

    /* renamed from: h */
    public static int m10031h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6664gz.m29932l0(i) * size) + m10032i(list);
    }

    /* renamed from: i */
    public static int m10032i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC12496ox0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C6664gz.m29930j0(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    /* renamed from: j */
    public static int m10033j(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C6664gz.m29932l0(i) * list.size()) + m10034k(list);
    }

    /* renamed from: k */
    public static int m10034k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC13554vT0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C6664gz.m29934n0(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    /* renamed from: l */
    public static int m10035l(int i, List list, InterfaceC12234nM1 interfaceC12234nM1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int m29932l0 = C6664gz.m29932l0(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int mo9909a = ((AbstractC1834a) list.get(i2)).mo9909a(interfaceC12234nM1);
            m29932l0 += C6664gz.m29933m0(mo9909a) + mo9909a;
        }
        return m29932l0;
    }

    /* renamed from: m */
    public static int m10036m(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6664gz.m29932l0(i) * size) + m10037n(list);
    }

    /* renamed from: n */
    public static int m10037n(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof AbstractC12496ox0)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += C6664gz.m29933m0((intValue >> 31) ^ (intValue << 1));
                }
                return i;
            }
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    /* renamed from: o */
    public static int m10038o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6664gz.m29932l0(i) * size) + m10039p(list);
    }

    /* renamed from: p */
    public static int m10039p(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof AbstractC13554vT0)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += C6664gz.m29934n0((longValue >> 63) ^ (longValue << 1));
                }
                return i;
            }
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    /* renamed from: q */
    public static int m10040q(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int m29932l0 = C6664gz.m29932l0(i) * size;
        if (!(list instanceof JM0)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                m29932l0 = (obj instanceof C7985qs ? C6664gz.m29926f0((C7985qs) obj) : C6664gz.m29931k0((String) obj)) + m29932l0;
                i2++;
            }
            return m29932l0;
        }
        JM0 jm0 = (JM0) list;
        while (i2 < size) {
            Object mo3534i = jm0.mo3534i(i2);
            m29932l0 = (mo3534i instanceof C7985qs ? C6664gz.m29926f0((C7985qs) mo3534i) : C6664gz.m29931k0((String) mo3534i)) + m29932l0;
            i2++;
        }
        return m29932l0;
    }

    /* renamed from: r */
    public static int m10041r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6664gz.m29932l0(i) * size) + m10042s(list);
    }

    /* renamed from: s */
    public static int m10042s(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC12496ox0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C6664gz.m29933m0(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    /* renamed from: t */
    public static int m10043t(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C6664gz.m29932l0(i) * size) + m10044u(list);
    }

    /* renamed from: u */
    public static int m10044u(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC13554vT0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C6664gz.m29934n0(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    /* renamed from: v */
    public static Object m10045v(Object obj, int i, List list, Object obj2, AbstractC1843j abstractC1843j) {
        return obj2;
    }

    /* renamed from: w */
    public static AbstractC1843j m10046w(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.glance.appwidget.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (AbstractC1843j) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    /* renamed from: x */
    public static void m10047x(AbstractC1843j abstractC1843j, Object obj, Object obj2) {
        ((C1845l) abstractC1843j).getClass();
        AbstractC1838e abstractC1838e = (AbstractC1838e) obj;
        C1844k c1844k = abstractC1838e.unknownFields;
        C1844k c1844k2 = ((AbstractC1838e) obj2).unknownFields;
        C1844k c1844k3 = C1844k.f21139f;
        if (!c1844k3.equals(c1844k2)) {
            if (c1844k3.equals(c1844k)) {
                int i = c1844k.f21140a + c1844k2.f21140a;
                int[] copyOf = Arrays.copyOf(c1844k.f21141b, i);
                System.arraycopy(c1844k2.f21141b, 0, copyOf, c1844k.f21140a, c1844k2.f21140a);
                Object[] copyOf2 = Arrays.copyOf(c1844k.f21142c, i);
                System.arraycopy(c1844k2.f21142c, 0, copyOf2, c1844k.f21140a, c1844k2.f21140a);
                c1844k = new C1844k(i, copyOf, copyOf2, true);
            } else {
                c1844k.getClass();
                if (!c1844k2.equals(c1844k3)) {
                    if (!c1844k.f21144e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = c1844k.f21140a + c1844k2.f21140a;
                    c1844k.m10052a(i2);
                    System.arraycopy(c1844k2.f21141b, 0, c1844k.f21141b, c1844k.f21140a, c1844k2.f21140a);
                    System.arraycopy(c1844k2.f21142c, 0, c1844k.f21142c, c1844k.f21140a, c1844k2.f21140a);
                    c1844k.f21140a = i2;
                }
            }
        }
        abstractC1838e.unknownFields = c1844k;
    }

    /* renamed from: y */
    public static boolean m10048y(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: z */
    public static void m10049z(int i, List list, K71 k71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c6664gz.m29949r0(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        c6664gz.m29936B0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = C6664gz.f45961p;
            i3++;
        }
        c6664gz.m29938D0(i3);
        while (i2 < list.size()) {
            byte b = ((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0;
            if (c6664gz.f45966n == c6664gz.f45965m) {
                c6664gz.m29946o0();
            }
            byte[] bArr = c6664gz.f45964l;
            int i5 = c6664gz.f45966n;
            c6664gz.f45966n = i5 + 1;
            bArr[i5] = b;
            i2++;
        }
    }
}
