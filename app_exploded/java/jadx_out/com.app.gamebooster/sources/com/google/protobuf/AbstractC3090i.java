package com.google.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Logger;
import p000.AbstractC7505jz;
import p000.C12659px0;
import p000.C13717wT0;
import p000.InterfaceC10703dy0;
import p000.Q71;

/* renamed from: com.google.protobuf.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC3090i {

    /* renamed from: a */
    public static final Class f27446a;

    /* renamed from: b */
    public static final AbstractC3092k f27447b;

    /* renamed from: c */
    public static final C3094m f27448c;

    static {
        Class<?> cls;
        Class<?> cls2;
        AbstractC3092k abstractC3092k = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f27446a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                abstractC3092k = (AbstractC3092k) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        f27447b = abstractC3092k;
        f27448c = new C3094m();
    }

    /* renamed from: A */
    public static void m16780A(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29674m1(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += AbstractC7505jz.m31829S0(((Long) list.get(i4)).longValue());
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29675n1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: a */
    public static int m16781a(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C12659px0)) {
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC7505jz.m31825O0(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i3 = 0;
        while (i < size) {
            c12659px0.m33454d(i);
            i3 += AbstractC7505jz.m31825O0(c12659px0.f55229b[i]);
            i++;
        }
        return i3;
    }

    /* renamed from: b */
    public static int m16782b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC7505jz.m31827Q0(i) + 4) * size;
    }

    /* renamed from: c */
    public static int m16783c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC7505jz.m31827Q0(i) + 8) * size;
    }

    /* renamed from: d */
    public static int m16784d(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C12659px0)) {
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC7505jz.m31825O0(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i3 = 0;
        while (i < size) {
            c12659px0.m33454d(i);
            i3 += AbstractC7505jz.m31825O0(c12659px0.f55229b[i]);
            i++;
        }
        return i3;
    }

    /* renamed from: e */
    public static int m16785e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C13717wT0)) {
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC7505jz.m31829S0(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        C13717wT0 c13717wT0 = (C13717wT0) list;
        int i3 = 0;
        while (i < size) {
            c13717wT0.m35398d(i);
            i3 += AbstractC7505jz.m31829S0(c13717wT0.f59744b[i]);
            i++;
        }
        return i3;
    }

    /* renamed from: f */
    public static int m16786f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C12659px0)) {
            int i2 = 0;
            while (i < size) {
                int intValue = ((Integer) list.get(i)).intValue();
                i2 += AbstractC7505jz.m31828R0((intValue >> 31) ^ (intValue << 1));
                i++;
            }
            return i2;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i3 = 0;
        while (i < size) {
            c12659px0.m33454d(i);
            int i4 = c12659px0.f55229b[i];
            i3 += AbstractC7505jz.m31828R0((i4 >> 31) ^ (i4 << 1));
            i++;
        }
        return i3;
    }

    /* renamed from: g */
    public static int m16787g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C13717wT0)) {
            int i2 = 0;
            while (i < size) {
                long longValue = ((Long) list.get(i)).longValue();
                i2 += AbstractC7505jz.m31829S0((longValue >> 63) ^ (longValue << 1));
                i++;
            }
            return i2;
        }
        C13717wT0 c13717wT0 = (C13717wT0) list;
        int i3 = 0;
        while (i < size) {
            c13717wT0.m35398d(i);
            long j = c13717wT0.f59744b[i];
            i3 += AbstractC7505jz.m31829S0((j >> 63) ^ (j << 1));
            i++;
        }
        return i3;
    }

    /* renamed from: h */
    public static int m16788h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C12659px0)) {
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC7505jz.m31828R0(((Integer) list.get(i)).intValue());
                i++;
            }
            return i2;
        }
        C12659px0 c12659px0 = (C12659px0) list;
        int i3 = 0;
        while (i < size) {
            c12659px0.m33454d(i);
            i3 += AbstractC7505jz.m31828R0(c12659px0.f55229b[i]);
            i++;
        }
        return i3;
    }

    /* renamed from: i */
    public static int m16789i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C13717wT0)) {
            int i2 = 0;
            while (i < size) {
                i2 += AbstractC7505jz.m31829S0(((Long) list.get(i)).longValue());
                i++;
            }
            return i2;
        }
        C13717wT0 c13717wT0 = (C13717wT0) list;
        int i3 = 0;
        while (i < size) {
            c13717wT0.m35398d(i);
            i3 += AbstractC7505jz.m31829S0(c13717wT0.f59744b[i]);
            i++;
        }
        return i3;
    }

    /* renamed from: j */
    public static Object m16790j(Object obj, int i, List list, InterfaceC10703dy0 interfaceC10703dy0, Object obj2, AbstractC3092k abstractC3092k) {
        if (interfaceC10703dy0 == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!interfaceC10703dy0.isInRange(intValue)) {
                    obj2 = m16793m(obj, i, intValue, obj2, abstractC3092k);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int intValue2 = num.intValue();
            if (interfaceC10703dy0.isInRange(intValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = m16793m(obj, i, intValue2, obj2, abstractC3092k);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    /* renamed from: k */
    public static void m16791k(AbstractC3092k abstractC3092k, Object obj, Object obj2) {
        ((C3094m) abstractC3092k).getClass();
        AbstractC3086e abstractC3086e = (AbstractC3086e) obj;
        C3093l c3093l = abstractC3086e.unknownFields;
        C3093l c3093l2 = ((AbstractC3086e) obj2).unknownFields;
        C3093l c3093l3 = C3093l.f27449f;
        if (!c3093l3.equals(c3093l2)) {
            if (c3093l3.equals(c3093l)) {
                c3093l = C3093l.m16815e(c3093l, c3093l2);
            } else {
                c3093l.getClass();
                if (!c3093l2.equals(c3093l3)) {
                    c3093l.m16816a();
                    int i = c3093l.f27450a + c3093l2.f27450a;
                    c3093l.m16817b(i);
                    System.arraycopy(c3093l2.f27451b, 0, c3093l.f27451b, c3093l.f27450a, c3093l2.f27450a);
                    System.arraycopy(c3093l2.f27452c, 0, c3093l.f27452c, c3093l.f27450a, c3093l2.f27450a);
                    c3093l.f27450a = i;
                }
            }
        }
        abstractC3086e.unknownFields = c3093l;
    }

    /* renamed from: l */
    public static boolean m16792l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: m */
    public static Object m16793m(Object obj, int i, int i2, Object obj2, AbstractC3092k abstractC3092k) {
        if (obj2 == null) {
            obj2 = abstractC3092k.mo16813a(obj);
        }
        ((C3094m) abstractC3092k).getClass();
        ((C3093l) obj2).m16820f(i << 3, Long.valueOf(i2));
        return obj2;
    }

    /* renamed from: n */
    public static void m16794n(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29657V0(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = AbstractC7505jz.f50510j;
            i3++;
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29656U0(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* renamed from: o */
    public static void m16795o(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                abstractC7505jz.getClass();
                abstractC7505jz.mo29663b1(i, Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = AbstractC7505jz.f50510j;
            i3 += 8;
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29664c1(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* renamed from: p */
    public static void m16796p(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29665d1(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += AbstractC7505jz.m31825O0(((Integer) list.get(i4)).intValue());
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29666e1(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: q */
    public static void m16797q(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29661Z0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = AbstractC7505jz.f50510j;
            i3 += 4;
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29662a1(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: r */
    public static void m16798r(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29663b1(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = AbstractC7505jz.f50510j;
            i3 += 8;
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29664c1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: s */
    public static void m16799s(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float floatValue = ((Float) list.get(i2)).floatValue();
                abstractC7505jz.getClass();
                abstractC7505jz.mo29661Z0(i, Float.floatToRawIntBits(floatValue));
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = AbstractC7505jz.f50510j;
            i3 += 4;
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29662a1(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* renamed from: t */
    public static void m16800t(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29665d1(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += AbstractC7505jz.m31825O0(((Integer) list.get(i4)).intValue());
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29666e1(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: u */
    public static void m16801u(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29674m1(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += AbstractC7505jz.m31829S0(((Long) list.get(i4)).longValue());
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29675n1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: v */
    public static void m16802v(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29661Z0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = AbstractC7505jz.f50510j;
            i3 += 4;
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29662a1(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: w */
    public static void m16803w(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29663b1(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = AbstractC7505jz.f50510j;
            i3 += 8;
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29664c1(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: x */
    public static void m16804x(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                abstractC7505jz.mo29672k1(i, (intValue >> 31) ^ (intValue << 1));
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += AbstractC7505jz.m31828R0((intValue2 >> 31) ^ (intValue2 << 1));
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            abstractC7505jz.mo29673l1((intValue3 >> 31) ^ (intValue3 << 1));
            i2++;
        }
    }

    /* renamed from: y */
    public static void m16805y(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                abstractC7505jz.mo29674m1(i, (longValue >> 63) ^ (longValue << 1));
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += AbstractC7505jz.m31829S0((longValue2 >> 63) ^ (longValue2 << 1));
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            abstractC7505jz.mo29675n1((longValue3 >> 63) ^ (longValue3 << 1));
            i2++;
        }
    }

    /* renamed from: z */
    public static void m16806z(int i, List list, Q71 q71, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                abstractC7505jz.mo29672k1(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        abstractC7505jz.mo29671j1(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += AbstractC7505jz.m31828R0(((Integer) list.get(i4)).intValue());
        }
        abstractC7505jz.mo29673l1(i3);
        while (i2 < list.size()) {
            abstractC7505jz.mo29673l1(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }
}
