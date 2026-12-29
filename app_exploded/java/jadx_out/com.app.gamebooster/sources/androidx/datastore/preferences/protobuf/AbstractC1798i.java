package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import p000.AbstractC12532p90;
import p000.AbstractC12822qx0;
import p000.AbstractC13880xT0;
import p000.AbstractC7982qp;
import p000.AbstractC8176tV;
import p000.C10045Zu1;
import p000.C13893xZ1;
import p000.C7440iz;
import p000.InterfaceC12007ly0;

/* renamed from: androidx.datastore.preferences.protobuf.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC1798i {

    /* renamed from: a */
    public static final Class f20922a;

    /* renamed from: b */
    public static final AbstractC1799j f20923b;

    /* renamed from: c */
    public static final C1801l f20924c;

    static {
        Class<?> cls;
        Class<?> cls2;
        C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
        AbstractC1799j abstractC1799j = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f20922a = cls;
        try {
            C10045Zu1 c10045Zu12 = C10045Zu1.f19683c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                abstractC1799j = (AbstractC1799j) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        f20923b = abstractC1799j;
        f20924c = new C1801l();
    }

    /* renamed from: a */
    public static int m9735a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC12822qx0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C7440iz.m31358B0(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    /* renamed from: b */
    public static int m9736b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C7440iz.m31362z0(i) + 4) * size;
    }

    /* renamed from: c */
    public static int m9737c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C7440iz.m31362z0(i) + 8) * size;
    }

    /* renamed from: d */
    public static int m9738d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC12822qx0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C7440iz.m31358B0(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    /* renamed from: e */
    public static int m9739e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC13880xT0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C7440iz.m31358B0(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    /* renamed from: f */
    public static int m9740f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof AbstractC12822qx0)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    i += C7440iz.m31357A0((intValue >> 31) ^ (intValue << 1));
                }
                return i;
            }
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    /* renamed from: g */
    public static int m9741g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof AbstractC13880xT0)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    long longValue = ((Long) list.get(i2)).longValue();
                    i += C7440iz.m31358B0((longValue >> 63) ^ (longValue << 1));
                }
                return i;
            }
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    /* renamed from: h */
    public static int m9742h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC12822qx0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C7440iz.m31357A0(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    /* renamed from: i */
    public static int m9743i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof AbstractC13880xT0) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += C7440iz.m31358B0(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    /* renamed from: j */
    public static Object m9744j(Object obj, int i, InterfaceC12007ly0 interfaceC12007ly0, Object obj2, AbstractC1799j abstractC1799j) {
        return obj2;
    }

    /* renamed from: k */
    public static void m9745k(AbstractC1799j abstractC1799j, Object obj, Object obj2) {
        ((C1801l) abstractC1799j).getClass();
        AbstractC1794e abstractC1794e = (AbstractC1794e) obj;
        C1800k c1800k = abstractC1794e.unknownFields;
        C1800k c1800k2 = ((AbstractC1794e) obj2).unknownFields;
        C1800k c1800k3 = C1800k.f20925f;
        if (!c1800k3.equals(c1800k2)) {
            if (c1800k3.equals(c1800k)) {
                int i = c1800k.f20926a + c1800k2.f20926a;
                int[] copyOf = Arrays.copyOf(c1800k.f20927b, i);
                System.arraycopy(c1800k2.f20927b, 0, copyOf, c1800k.f20926a, c1800k2.f20926a);
                Object[] copyOf2 = Arrays.copyOf(c1800k.f20928c, i);
                System.arraycopy(c1800k2.f20928c, 0, copyOf2, c1800k.f20926a, c1800k2.f20926a);
                c1800k = new C1800k(i, copyOf, copyOf2, true);
            } else {
                c1800k.getClass();
                if (!c1800k2.equals(c1800k3)) {
                    if (!c1800k.f20930e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = c1800k.f20926a + c1800k2.f20926a;
                    c1800k.m9763a(i2);
                    System.arraycopy(c1800k2.f20927b, 0, c1800k.f20927b, c1800k.f20926a, c1800k2.f20926a);
                    System.arraycopy(c1800k2.f20928c, 0, c1800k.f20928c, c1800k.f20926a, c1800k2.f20926a);
                    c1800k.f20926a = i2;
                }
            }
        }
        abstractC1794e.unknownFields = c1800k;
    }

    /* renamed from: l */
    public static boolean m9746l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: m */
    public static void m9747m(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC7982qp) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31367G0(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = C7440iz.f49665n;
            i3++;
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31365E0(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* renamed from: n */
    public static void m9748n(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC8176tV) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                c7440iz.getClass();
                c7440iz.m31372L0(i, Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = C7440iz.f49665n;
            i3 += 8;
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31373M0(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* renamed from: o */
    public static void m9749o(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC12822qx0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31374N0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C7440iz.m31358B0(((Integer) list.get(i4)).intValue());
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31375O0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: p */
    public static void m9750p(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC12822qx0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31370J0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = C7440iz.f49665n;
            i3 += 4;
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31371K0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: q */
    public static void m9751q(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC13880xT0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31372L0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = C7440iz.f49665n;
            i3 += 8;
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31373M0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: r */
    public static void m9752r(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC12532p90) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float floatValue = ((Float) list.get(i2)).floatValue();
                c7440iz.getClass();
                c7440iz.m31370J0(i, Float.floatToRawIntBits(floatValue));
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = C7440iz.f49665n;
            i3 += 4;
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31371K0(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* renamed from: s */
    public static void m9753s(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC12822qx0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31374N0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C7440iz.m31358B0(((Integer) list.get(i4)).intValue());
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31375O0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: t */
    public static void m9754t(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC13880xT0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31382V0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C7440iz.m31358B0(((Long) list.get(i4)).longValue());
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31383W0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: u */
    public static void m9755u(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC12822qx0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31370J0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = C7440iz.f49665n;
            i3 += 4;
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31371K0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: v */
    public static void m9756v(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC13880xT0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31372L0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = C7440iz.f49665n;
            i3 += 8;
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31373M0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* renamed from: w */
    public static void m9757w(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC12822qx0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                c7440iz.m31380T0(i, (intValue >> 31) ^ (intValue << 1));
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += C7440iz.m31357A0((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            c7440iz.m31381U0((intValue3 >> 31) ^ (intValue3 << 1));
            i2++;
        }
    }

    /* renamed from: x */
    public static void m9758x(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC13880xT0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                c7440iz.m31382V0(i, (longValue >> 63) ^ (longValue << 1));
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += C7440iz.m31358B0((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            c7440iz.m31383W0((longValue3 >> 63) ^ (longValue3 << 1));
            i2++;
        }
    }

    /* renamed from: y */
    public static void m9759y(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC12822qx0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31380T0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C7440iz.m31357A0(((Integer) list.get(i4)).intValue());
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31381U0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* renamed from: z */
    public static void m9760z(int i, List list, C13893xZ1 c13893xZ1, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C7440iz c7440iz = (C7440iz) c13893xZ1.f60442b;
        if (list instanceof AbstractC13880xT0) {
            throw new ClassCastException();
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                c7440iz.m31382V0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        c7440iz.m31379S0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += C7440iz.m31358B0(((Long) list.get(i4)).longValue());
        }
        c7440iz.m31381U0(i3);
        while (i2 < list.size()) {
            c7440iz.m31383W0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
