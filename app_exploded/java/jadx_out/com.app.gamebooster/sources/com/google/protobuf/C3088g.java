package com.google.protobuf;

import androidx.media3.common.C1848C;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import p000.AbstractC0265E1;
import p000.AbstractC0804Lz;
import p000.AbstractC0937O1;
import p000.AbstractC10336bk2;
import p000.AbstractC10772eP0;
import p000.AbstractC10826ek2;
import p000.AbstractC12333ny0;
import p000.AbstractC6466dz;
import p000.AbstractC7505jz;
import p000.AbstractC8264us;
import p000.AbstractC8323vk;
import p000.Au2;
import p000.C10071a50;
import p000.C10987fk0;
import p000.C1114Qh;
import p000.C11682jy1;
import p000.C12366o90;
import p000.C12659px0;
import p000.C13717wT0;
import p000.C6598fz;
import p000.C7473jU;
import p000.C7915pp;
import p000.C8065rs;
import p000.C8105sV;
import p000.C9991Yu1;
import p000.Du2;
import p000.E81;
import p000.GD0;
import p000.InterfaceC10703dy0;
import p000.InterfaceC11844ky0;
import p000.InterfaceC12399oM1;
import p000.J60;
import p000.KM0;
import p000.KV0;
import p000.N60;
import p000.Q71;
import p000.QV0;
import p000.TV0;
import p000.W40;
import p000.ZZ0;
import p000.Zk2;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3088g implements InterfaceC12399oM1 {

    /* renamed from: n */
    public static final int[] f27428n = new int[0];

    /* renamed from: o */
    public static final Unsafe f27429o = AbstractC10826ek2.m29190h();

    /* renamed from: a */
    public final int[] f27430a;

    /* renamed from: b */
    public final Object[] f27431b;

    /* renamed from: c */
    public final int f27432c;

    /* renamed from: d */
    public final int f27433d;

    /* renamed from: e */
    public final ZZ0 f27434e;

    /* renamed from: f */
    public final boolean f27435f;

    /* renamed from: g */
    public final int[] f27436g;

    /* renamed from: h */
    public final int f27437h;

    /* renamed from: i */
    public final int f27438i;

    /* renamed from: j */
    public final E81 f27439j;

    /* renamed from: k */
    public final AbstractC10772eP0 f27440k;

    /* renamed from: l */
    public final AbstractC3092k f27441l;

    /* renamed from: m */
    public final TV0 f27442m;

    public C3088g(int[] iArr, Object[] objArr, int i, int i2, ZZ0 zz0, int[] iArr2, int i3, int i4, E81 e81, AbstractC10772eP0 abstractC10772eP0, AbstractC3092k abstractC3092k, C10071a50 c10071a50, TV0 tv0) {
        this.f27430a = iArr;
        this.f27431b = objArr;
        this.f27432c = i;
        this.f27433d = i2;
        this.f27435f = zz0 instanceof AbstractC3086e;
        this.f27436g = iArr2;
        this.f27437h = i3;
        this.f27438i = i4;
        this.f27439j = e81;
        this.f27440k = abstractC10772eP0;
        this.f27441l = abstractC3092k;
        this.f27434e = zz0;
        this.f27442m = tv0;
    }

    /* renamed from: B */
    public static C3088g m16731B(C11682jy1 c11682jy1, E81 e81, AbstractC10772eP0 abstractC10772eP0, AbstractC3092k abstractC3092k, C10071a50 c10071a50, TV0 tv0) {
        if (c11682jy1 instanceof C11682jy1) {
            return m16732C(c11682jy1, e81, abstractC10772eP0, abstractC3092k, c10071a50, tv0);
        }
        c11682jy1.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03bb  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.protobuf.C3088g m16732C(p000.C11682jy1 r36, p000.E81 r37, p000.AbstractC10772eP0 r38, com.google.protobuf.AbstractC3092k r39, p000.C10071a50 r40, p000.TV0 r41) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3088g.m16732C(jy1, E81, eP0, com.google.protobuf.k, a50, TV0):com.google.protobuf.g");
    }

    /* renamed from: D */
    public static long m16733D(int i) {
        return i & 1048575;
    }

    /* renamed from: E */
    public static int m16734E(long j, Object obj) {
        return ((Integer) AbstractC10826ek2.f44369c.m10722j(j, obj)).intValue();
    }

    /* renamed from: F */
    public static long m16735F(long j, Object obj) {
        return ((Long) AbstractC10826ek2.f44369c.m10722j(j, obj)).longValue();
    }

    /* renamed from: O */
    public static Field m16736O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Field ", str, " for ");
            m4597n.append(cls.getName());
            m4597n.append(" not found. Known fields are ");
            m4597n.append(Arrays.toString(declaredFields));
            throw new RuntimeException(m4597n.toString());
        }
    }

    /* renamed from: U */
    public static int m16737U(int i) {
        return (i & 267386880) >>> 20;
    }

    /* renamed from: l */
    public static void m16738l(Object obj) {
        if (!m16741u(obj)) {
            throw new IllegalArgumentException(AbstractC8323vk.m35201l(obj, "Mutating immutable message: "));
        }
    }

    /* renamed from: m */
    public static int m16739m(byte[] bArr, int i, int i2, Au2 au2, Class cls, C1114Qh c1114Qh) {
        switch (au2.ordinal()) {
            case 0:
                c1114Qh.f12598d = Double.valueOf(Double.longBitsToDouble(C10987fk0.m29599x(i, bArr)));
                return i + 8;
            case 1:
                c1114Qh.f12598d = Float.valueOf(Float.intBitsToFloat(C10987fk0.m29597w(i, bArr)));
                return i + 4;
            case 2:
            case 3:
                int m29532E = C10987fk0.m29532E(bArr, i, c1114Qh);
                c1114Qh.f12598d = Long.valueOf(c1114Qh.f12595a);
                return m29532E;
            case 4:
            case 12:
            case 13:
                int m29530C = C10987fk0.m29530C(bArr, i, c1114Qh);
                c1114Qh.f12598d = Integer.valueOf(c1114Qh.f12596b);
                return m29530C;
            case 5:
            case 15:
                c1114Qh.f12598d = Long.valueOf(C10987fk0.m29599x(i, bArr));
                return i + 8;
            case 6:
            case 14:
                c1114Qh.f12598d = Integer.valueOf(C10987fk0.m29597w(i, bArr));
                return i + 4;
            case 7:
                int m29532E2 = C10987fk0.m29532E(bArr, i, c1114Qh);
                c1114Qh.f12598d = Boolean.valueOf(c1114Qh.f12595a != 0);
                return m29532E2;
            case 8:
                int m29530C2 = C10987fk0.m29530C(bArr, i, c1114Qh);
                int i3 = c1114Qh.f12596b;
                if (i3 < 0) {
                    throw InvalidProtocolBufferException.m16646e();
                }
                if (i3 == 0) {
                    c1114Qh.f12598d = "";
                    return m29530C2;
                }
                c1114Qh.f12598d = Zk2.f19558a.m35826c(m29530C2, bArr, i3);
                return m29530C2 + i3;
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                InterfaceC12399oM1 m8727a = C9991Yu1.f18909c.m8727a(cls);
                Object mo16758a = m8727a.mo16758a();
                int m29552Z = C10987fk0.m29552Z(mo16758a, m8727a, bArr, i, i2, c1114Qh);
                m8727a.mo16760c(mo16758a);
                c1114Qh.f12598d = mo16758a;
                return m29552Z;
            case 11:
                return C10987fk0.m29595v(bArr, i, c1114Qh);
            case 16:
                int m29530C3 = C10987fk0.m29530C(bArr, i, c1114Qh);
                c1114Qh.f12598d = Integer.valueOf(AbstractC6466dz.m28981b(c1114Qh.f12596b));
                return m29530C3;
            case 17:
                int m29532E3 = C10987fk0.m29532E(bArr, i, c1114Qh);
                c1114Qh.f12598d = Long.valueOf(AbstractC6466dz.m28982c(c1114Qh.f12595a));
                return m29532E3;
        }
    }

    /* renamed from: r */
    public static C3093l m16740r(Object obj) {
        AbstractC3086e abstractC3086e = (AbstractC3086e) obj;
        C3093l c3093l = abstractC3086e.unknownFields;
        if (c3093l != C3093l.f27449f) {
            return c3093l;
        }
        C3093l c3093l2 = new C3093l();
        abstractC3086e.unknownFields = c3093l2;
        return c3093l2;
    }

    /* renamed from: u */
    public static boolean m16741u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC3086e) {
            return ((AbstractC3086e) obj).isMutable();
        }
        return true;
    }

    /* renamed from: A */
    public final Object m16742A(int i, int i2, Object obj) {
        InterfaceC12399oM1 m16772q = m16772q(i2);
        if (!m16775v(i, i2, obj)) {
            return m16772q.mo16758a();
        }
        Object object = f27429o.getObject(obj, m16756V(i2) & 1048575);
        if (m16741u(object)) {
            return object;
        }
        Object mo16758a = m16772q.mo16758a();
        if (object != null) {
            m16772q.mo16759b(mo16758a, object);
        }
        return mo16758a;
    }

    /* renamed from: G */
    public final int m16743G(Object obj, byte[] bArr, int i, int i2, int i3, long j, C1114Qh c1114Qh) {
        int m16739m;
        Unsafe unsafe = f27429o;
        Object m16771p = m16771p(i3);
        Object object = unsafe.getObject(obj, j);
        this.f27442m.getClass();
        if (!((QV0) object).f12503a) {
            QV0 m6048c = QV0.f12502b.m6048c();
            TV0.m7006a(m6048c, object);
            unsafe.putObject(obj, j, m6048c);
            object = m6048c;
        }
        C7473jU c7473jU = ((KV0) m16771p).f7987a;
        QV0 qv0 = (QV0) object;
        int m29530C = C10987fk0.m29530C(bArr, i, c1114Qh);
        int i4 = c1114Qh.f12596b;
        if (i4 < 0 || i4 > i2 - m29530C) {
            throw InvalidProtocolBufferException.m16648g();
        }
        int i5 = m29530C + i4;
        Object obj2 = c7473jU.f50022d;
        Object obj3 = "";
        Object obj4 = obj2;
        while (m29530C < i5) {
            int i6 = m29530C + 1;
            int i7 = bArr[m29530C];
            if (i7 < 0) {
                i6 = C10987fk0.m29529B(i7, bArr, i6, c1114Qh);
                i7 = c1114Qh.f12596b;
            }
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i8 != 1) {
                if (i8 == 2) {
                    Au2 au2 = (Au2) c7473jU.f50021c;
                    if (i9 == au2.f659b) {
                        m16739m = m16739m(bArr, i6, i2, au2, obj2.getClass(), c1114Qh);
                        obj4 = c1114Qh.f12598d;
                        m29530C = m16739m;
                    }
                }
                m29530C = C10987fk0.m29584p0(i7, bArr, i6, i2, c1114Qh);
            } else {
                Au2 au22 = (Au2) c7473jU.f50020b;
                if (i9 == au22.f659b) {
                    m16739m = m16739m(bArr, i6, i2, au22, null, c1114Qh);
                    obj3 = c1114Qh.f12598d;
                    m29530C = m16739m;
                } else {
                    m29530C = C10987fk0.m29584p0(i7, bArr, i6, i2, c1114Qh);
                }
            }
        }
        if (m29530C != i5) {
            throw InvalidProtocolBufferException.m16647f();
        }
        qv0.put(obj3, obj4);
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H */
    public final int m16744H(Object obj, byte[] bArr, int i, int i2, int i3, C1114Qh c1114Qh) {
        C3088g c3088g;
        int i4;
        Unsafe unsafe;
        Object obj2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Unsafe unsafe2;
        C1114Qh c1114Qh2;
        Object obj3;
        byte[] bArr2;
        int i14;
        int i15;
        Unsafe unsafe3;
        int i16;
        Unsafe unsafe4;
        int i17;
        C1114Qh c1114Qh3;
        byte[] bArr3;
        Unsafe unsafe5;
        C1114Qh c1114Qh4;
        byte[] bArr4;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        C3088g c3088g2 = this;
        Object obj4 = obj;
        byte[] bArr5 = bArr;
        int i23 = i2;
        C1114Qh c1114Qh5 = c1114Qh;
        m16738l(obj4);
        Unsafe unsafe6 = f27429o;
        int i24 = i;
        int i25 = -1;
        int i26 = 0;
        int i27 = 0;
        int i28 = 1048575;
        int i29 = 0;
        while (true) {
            if (i24 < i23) {
                int i30 = i24 + 1;
                int i31 = bArr5[i24];
                if (i31 < 0) {
                    i30 = C10987fk0.m29529B(i31, bArr5, i30, c1114Qh5);
                    i31 = c1114Qh5.f12596b;
                }
                int i32 = i30;
                int i33 = i31;
                int i34 = i33 >>> 3;
                int i35 = i33 & 7;
                int i36 = c3088g2.f27433d;
                int i37 = c3088g2.f27432c;
                if (i34 > i25) {
                    i7 = (i34 < i37 || i34 > i36) ? -1 : c3088g2.m16753R(i34, i26 / 3);
                    i6 = 0;
                } else if (i34 < i37 || i34 > i36) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = c3088g2.m16753R(i34, 0);
                }
                int i38 = i7;
                if (i38 == -1) {
                    c3088g = c3088g2;
                    i8 = i32;
                    unsafe = unsafe6;
                    i9 = i34;
                    i38 = i6;
                    i10 = i33;
                    obj2 = obj4;
                } else {
                    int[] iArr = c3088g2.f27430a;
                    int i39 = iArr[i38 + 1];
                    int i40 = i6;
                    int m16737U = m16737U(i39);
                    long j = i39 & 1048575;
                    if (m16737U <= 17) {
                        int i41 = iArr[i38 + 2];
                        int i42 = 1 << (i41 >>> 20);
                        int i43 = i41 & 1048575;
                        if (i43 != i28) {
                            if (i28 != 1048575) {
                                unsafe6.putInt(obj4, i28, i29);
                            }
                            i28 = i43;
                            i29 = i43 == 1048575 ? i40 : unsafe6.getInt(obj4, i43);
                        }
                        switch (m16737U) {
                            case 0:
                                i11 = i34;
                                i12 = i33;
                                i13 = i32;
                                unsafe5 = unsafe6;
                                C1114Qh c1114Qh6 = c1114Qh5;
                                if (i35 != 1) {
                                    unsafe3 = unsafe5;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    AbstractC10826ek2.f44369c.mo8010n(obj, j, Double.longBitsToDouble(C10987fk0.m29599x(i13, bArr)));
                                    obj4 = obj;
                                    i24 = i13 + 8;
                                    i29 |= i42;
                                    i25 = i11;
                                    i23 = i2;
                                    bArr5 = bArr;
                                    c1114Qh5 = c1114Qh6;
                                    i26 = i38;
                                    unsafe6 = unsafe5;
                                    i27 = i12;
                                }
                            case 1:
                                i11 = i34;
                                i12 = i33;
                                i13 = i32;
                                unsafe5 = unsafe6;
                                c1114Qh4 = c1114Qh5;
                                bArr4 = bArr;
                                if (i35 != 5) {
                                    unsafe3 = unsafe5;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    AbstractC10826ek2.f44369c.mo8011o(obj4, j, Float.intBitsToFloat(C10987fk0.m29597w(i13, bArr4)));
                                    i24 = i13 + 4;
                                    i29 |= i42;
                                    i23 = i2;
                                    bArr5 = bArr4;
                                    c1114Qh5 = c1114Qh4;
                                    i27 = i12;
                                    i26 = i38;
                                    unsafe6 = unsafe5;
                                    i25 = i11;
                                }
                            case 2:
                            case 3:
                                unsafe2 = unsafe6;
                                i11 = i34;
                                i12 = i33;
                                i13 = i32;
                                c1114Qh4 = c1114Qh5;
                                bArr4 = bArr;
                                if (i35 != 0) {
                                    unsafe3 = unsafe2;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    int m29532E = C10987fk0.m29532E(bArr4, i13, c1114Qh4);
                                    Object obj5 = obj4;
                                    unsafe2.putLong(obj5, j, c1114Qh4.f12595a);
                                    unsafe5 = unsafe2;
                                    obj4 = obj5;
                                    i29 |= i42;
                                    i23 = i2;
                                    i24 = m29532E;
                                    bArr5 = bArr4;
                                    c1114Qh5 = c1114Qh4;
                                    i27 = i12;
                                    i26 = i38;
                                    unsafe6 = unsafe5;
                                    i25 = i11;
                                }
                            case 4:
                            case 11:
                                unsafe2 = unsafe6;
                                i11 = i34;
                                i12 = i33;
                                i13 = i32;
                                C1114Qh c1114Qh7 = c1114Qh5;
                                if (i35 != 0) {
                                    unsafe3 = unsafe2;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    int m29530C = C10987fk0.m29530C(bArr, i13, c1114Qh7);
                                    unsafe2.putInt(obj4, j, c1114Qh7.f12596b);
                                    i29 |= i42;
                                    unsafe6 = unsafe2;
                                    bArr5 = bArr;
                                    c1114Qh5 = c1114Qh7;
                                    i23 = i2;
                                    i24 = m29530C;
                                    i27 = i12;
                                    i26 = i38;
                                    i25 = i11;
                                }
                            case 5:
                            case 14:
                                C1114Qh c1114Qh8 = c1114Qh5;
                                i11 = i34;
                                i12 = i33;
                                i13 = i32;
                                Object obj6 = obj4;
                                if (i35 != 1) {
                                    obj4 = obj6;
                                    unsafe2 = unsafe6;
                                    unsafe3 = unsafe2;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    Unsafe unsafe7 = unsafe6;
                                    unsafe7.putLong(obj6, j, C10987fk0.m29599x(i13, bArr));
                                    obj4 = obj6;
                                    i24 = i13 + 8;
                                    i29 |= i42;
                                    unsafe6 = unsafe7;
                                    bArr5 = bArr;
                                    c1114Qh5 = c1114Qh8;
                                    i25 = i11;
                                    i23 = i2;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 6:
                            case 13:
                                c1114Qh2 = c1114Qh5;
                                i11 = i34;
                                i12 = i33;
                                i13 = i32;
                                obj3 = obj4;
                                bArr2 = bArr;
                                if (i35 != 5) {
                                    obj4 = obj3;
                                    unsafe3 = unsafe6;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    unsafe6.putInt(obj3, j, C10987fk0.m29597w(i13, bArr2));
                                    i14 = i13 + 4;
                                    i29 |= i42;
                                    int i44 = i14;
                                    bArr5 = bArr2;
                                    obj4 = obj3;
                                    c1114Qh5 = c1114Qh2;
                                    i24 = i44;
                                    i25 = i11;
                                    i23 = i2;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 7:
                                c1114Qh2 = c1114Qh5;
                                i11 = i34;
                                i12 = i33;
                                i15 = i32;
                                obj3 = obj4;
                                bArr2 = bArr;
                                if (i35 != 0) {
                                    obj4 = obj3;
                                    i13 = i15;
                                    unsafe3 = unsafe6;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    i14 = C10987fk0.m29532E(bArr2, i15, c1114Qh2);
                                    AbstractC10826ek2.f44369c.mo8008l(obj3, j, c1114Qh2.f12595a != 0 ? 1 : i40);
                                    i29 |= i42;
                                    int i442 = i14;
                                    bArr5 = bArr2;
                                    obj4 = obj3;
                                    c1114Qh5 = c1114Qh2;
                                    i24 = i442;
                                    i25 = i11;
                                    i23 = i2;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 8:
                                c1114Qh2 = c1114Qh5;
                                i11 = i34;
                                i12 = i33;
                                i15 = i32;
                                obj3 = obj4;
                                bArr2 = bArr;
                                if (i35 != 2) {
                                    obj4 = obj3;
                                    i13 = i15;
                                    unsafe3 = unsafe6;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    if ((i39 & C1848C.BUFFER_FLAG_LAST_SAMPLE) != 0) {
                                        i14 = C10987fk0.m29530C(bArr2, i15, c1114Qh2);
                                        i16 = c1114Qh2.f12596b;
                                        if (i16 < 0) {
                                            throw InvalidProtocolBufferException.m16646e();
                                        }
                                        if (i16 == 0) {
                                            c1114Qh2.f12598d = "";
                                            unsafe6.putObject(obj3, j, c1114Qh2.f12598d);
                                            i29 |= i42;
                                            int i4422 = i14;
                                            bArr5 = bArr2;
                                            obj4 = obj3;
                                            c1114Qh5 = c1114Qh2;
                                            i24 = i4422;
                                        } else {
                                            c1114Qh2.f12598d = Zk2.f19558a.m35826c(i14, bArr2, i16);
                                            i14 += i16;
                                            unsafe6.putObject(obj3, j, c1114Qh2.f12598d);
                                            i29 |= i42;
                                            int i44222 = i14;
                                            bArr5 = bArr2;
                                            obj4 = obj3;
                                            c1114Qh5 = c1114Qh2;
                                            i24 = i44222;
                                        }
                                    } else {
                                        i14 = C10987fk0.m29530C(bArr2, i15, c1114Qh2);
                                        i16 = c1114Qh2.f12596b;
                                        if (i16 < 0) {
                                            throw InvalidProtocolBufferException.m16646e();
                                        }
                                        if (i16 == 0) {
                                            c1114Qh2.f12598d = "";
                                            unsafe6.putObject(obj3, j, c1114Qh2.f12598d);
                                            i29 |= i42;
                                            int i442222 = i14;
                                            bArr5 = bArr2;
                                            obj4 = obj3;
                                            c1114Qh5 = c1114Qh2;
                                            i24 = i442222;
                                        } else {
                                            c1114Qh2.f12598d = new String(bArr2, i14, i16, AbstractC12333ny0.f53668a);
                                            i14 += i16;
                                            unsafe6.putObject(obj3, j, c1114Qh2.f12598d);
                                            i29 |= i42;
                                            int i4422222 = i14;
                                            bArr5 = bArr2;
                                            obj4 = obj3;
                                            c1114Qh5 = c1114Qh2;
                                            i24 = i4422222;
                                        }
                                    }
                                    i25 = i11;
                                    i23 = i2;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 9:
                                Unsafe unsafe8 = unsafe6;
                                i12 = i33;
                                C1114Qh c1114Qh9 = c1114Qh5;
                                if (i35 != 2) {
                                    c1114Qh2 = c1114Qh9;
                                    obj4 = obj4;
                                    unsafe3 = unsafe8;
                                    i11 = i34;
                                    i13 = i32;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    Object obj7 = obj4;
                                    Object m16779z = c3088g2.m16779z(i38, obj7);
                                    unsafe6 = unsafe8;
                                    int m29552Z = C10987fk0.m29552Z(m16779z, c3088g2.m16772q(i38), bArr, i32, i2, c1114Qh9);
                                    c3088g2.m16754S(i38, obj7, m16779z);
                                    i29 |= i42;
                                    bArr5 = bArr;
                                    obj4 = obj7;
                                    c1114Qh5 = c1114Qh9;
                                    i24 = m29552Z;
                                    i23 = i2;
                                    i25 = i34;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 10:
                                unsafe4 = unsafe6;
                                i12 = i33;
                                i17 = i32;
                                c1114Qh3 = c1114Qh5;
                                bArr3 = bArr;
                                if (i35 != 2) {
                                    unsafe3 = unsafe4;
                                    i11 = i34;
                                    i13 = i17;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    i24 = C10987fk0.m29595v(bArr3, i17, c1114Qh3);
                                    unsafe4.putObject(obj4, j, c1114Qh3.f12598d);
                                    i29 |= i42;
                                    C1114Qh c1114Qh10 = c1114Qh3;
                                    unsafe6 = unsafe4;
                                    bArr5 = bArr3;
                                    c1114Qh5 = c1114Qh10;
                                    i23 = i2;
                                    i25 = i34;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 12:
                                unsafe4 = unsafe6;
                                i12 = i33;
                                i17 = i32;
                                C1114Qh c1114Qh11 = c1114Qh5;
                                if (i35 != 0) {
                                    unsafe3 = unsafe4;
                                    i11 = i34;
                                    i13 = i17;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    int m29530C2 = C10987fk0.m29530C(bArr, i17, c1114Qh11);
                                    int i45 = c1114Qh11.f12596b;
                                    InterfaceC10703dy0 m16770o = c3088g2.m16770o(i38);
                                    if ((i39 & Integer.MIN_VALUE) == 0 || m16770o == null || m16770o.isInRange(i45)) {
                                        unsafe4.putInt(obj4, j, i45);
                                        i29 |= i42;
                                    } else {
                                        m16740r(obj4).m16820f(i12, Long.valueOf(i45));
                                    }
                                    unsafe6 = unsafe4;
                                    bArr5 = bArr;
                                    c1114Qh5 = c1114Qh11;
                                    i24 = m29530C2;
                                    i23 = i2;
                                    i25 = i34;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 15:
                                unsafe4 = unsafe6;
                                i12 = i33;
                                i17 = i32;
                                c1114Qh3 = c1114Qh5;
                                bArr3 = bArr;
                                if (i35 != 0) {
                                    unsafe3 = unsafe4;
                                    i11 = i34;
                                    i13 = i17;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    i24 = C10987fk0.m29530C(bArr3, i17, c1114Qh3);
                                    unsafe4.putInt(obj4, j, AbstractC6466dz.m28981b(c1114Qh3.f12596b));
                                    i29 |= i42;
                                    C1114Qh c1114Qh102 = c1114Qh3;
                                    unsafe6 = unsafe4;
                                    bArr5 = bArr3;
                                    c1114Qh5 = c1114Qh102;
                                    i23 = i2;
                                    i25 = i34;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 16:
                                C1114Qh c1114Qh12 = c1114Qh5;
                                i12 = i33;
                                i17 = i32;
                                if (i35 != 0) {
                                    unsafe4 = unsafe6;
                                    unsafe3 = unsafe4;
                                    i11 = i34;
                                    i13 = i17;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    int m29532E2 = C10987fk0.m29532E(bArr, i17, c1114Qh12);
                                    long m28982c = AbstractC6466dz.m28982c(c1114Qh12.f12595a);
                                    Object obj8 = obj4;
                                    Unsafe unsafe9 = unsafe6;
                                    unsafe9.putLong(obj8, j, m28982c);
                                    obj4 = obj8;
                                    i29 |= i42;
                                    unsafe6 = unsafe9;
                                    bArr5 = bArr;
                                    c1114Qh5 = c1114Qh12;
                                    i23 = i2;
                                    i24 = m29532E2;
                                    i25 = i34;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            case 17:
                                if (i35 != 3) {
                                    i12 = i33;
                                    unsafe3 = unsafe6;
                                    i11 = i34;
                                    i13 = i32;
                                    i9 = i11;
                                    c3088g = c3088g2;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i8 = i13;
                                    i10 = i12;
                                    break;
                                } else {
                                    Object m16779z2 = c3088g2.m16779z(i38, obj4);
                                    i12 = i33;
                                    i24 = C10987fk0.m29551Y(m16779z2, c3088g2.m16772q(i38), bArr, i32, i2, (i34 << 3) | 4, c1114Qh5);
                                    c3088g2.m16754S(i38, obj4, m16779z2);
                                    i29 |= i42;
                                    c1114Qh5 = c1114Qh5;
                                    bArr5 = bArr;
                                    i23 = i2;
                                    i25 = i34;
                                    i27 = i12;
                                    i26 = i38;
                                }
                            default:
                                unsafe3 = unsafe6;
                                i11 = i34;
                                i12 = i33;
                                i13 = i32;
                                i9 = i11;
                                c3088g = c3088g2;
                                obj2 = obj4;
                                unsafe = unsafe3;
                                i8 = i13;
                                i10 = i12;
                                break;
                        }
                    } else {
                        Unsafe unsafe10 = unsafe6;
                        i11 = i34;
                        C1114Qh c1114Qh13 = c1114Qh5;
                        if (m16737U != 27) {
                            if (m16737U <= 49) {
                                unsafe = unsafe10;
                                i18 = i28;
                                i19 = i29;
                                int m16746J = c3088g2.m16746J(obj, bArr, i32, i2, i33, i11, i35, i38, i39, m16737U, j, c1114Qh);
                                i20 = i33;
                                i38 = i38;
                                if (m16746J != i32) {
                                    c3088g2 = this;
                                    obj4 = obj;
                                    bArr5 = bArr;
                                    i23 = i2;
                                    c1114Qh5 = c1114Qh;
                                    i24 = m16746J;
                                    i25 = i11;
                                } else {
                                    c3088g = this;
                                    i8 = m16746J;
                                    i9 = i11;
                                    i10 = i20;
                                    i28 = i18;
                                    i29 = i19;
                                    obj2 = obj;
                                }
                            } else {
                                unsafe = unsafe10;
                                i21 = i32;
                                i18 = i28;
                                i19 = i29;
                                i22 = i11;
                                i20 = i33;
                                if (m16737U != 50) {
                                    i9 = i22;
                                    i10 = i20;
                                    int m16745I = m16745I(obj, bArr, i21, i2, i10, i9, i35, i39, m16737U, j, i38, c1114Qh);
                                    c3088g = this;
                                    obj2 = obj;
                                    if (m16745I != i21) {
                                        bArr5 = bArr;
                                        i23 = i2;
                                        i24 = m16745I;
                                        c3088g2 = c3088g;
                                        obj4 = obj2;
                                        i28 = i18;
                                        i29 = i19;
                                        unsafe6 = unsafe;
                                        c1114Qh5 = c1114Qh;
                                        i27 = i10;
                                        i25 = i9;
                                        i26 = i38;
                                    } else {
                                        i8 = m16745I;
                                        i28 = i18;
                                        i29 = i19;
                                    }
                                } else if (i35 == 2) {
                                    int m16743G = m16743G(obj, bArr, i21, i2, i38, j, c1114Qh);
                                    if (m16743G != i21) {
                                        c3088g2 = this;
                                        obj4 = obj;
                                        bArr5 = bArr;
                                        i23 = i2;
                                        c1114Qh5 = c1114Qh;
                                        i24 = m16743G;
                                        i25 = i22;
                                    } else {
                                        c3088g = this;
                                        obj2 = obj;
                                        i8 = m16743G;
                                        i9 = i22;
                                        i10 = i20;
                                        i28 = i18;
                                        i29 = i19;
                                    }
                                }
                            }
                            i27 = i20;
                            i26 = i38;
                            i28 = i18;
                            i29 = i19;
                            unsafe6 = unsafe;
                        } else if (i35 == 2) {
                            InterfaceC11844ky0 interfaceC11844ky0 = (InterfaceC11844ky0) unsafe10.getObject(obj4, j);
                            if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
                                int size = interfaceC11844ky0.size();
                                interfaceC11844ky0 = interfaceC11844ky0.mo2565g(size == 0 ? 10 : size * 2);
                                unsafe10.putObject(obj4, j, interfaceC11844ky0);
                            }
                            unsafe6 = unsafe10;
                            bArr5 = bArr;
                            i23 = i2;
                            c1114Qh5 = c1114Qh;
                            i24 = C10987fk0.m29602z(c3088g2.m16772q(i38), i33, bArr, i32, i2, interfaceC11844ky0, c1114Qh13);
                            i27 = i33;
                            i26 = i38;
                            obj4 = obj;
                            i25 = i11;
                        } else {
                            unsafe = unsafe10;
                            i21 = i32;
                            i19 = i29;
                            i20 = i33;
                            i22 = i11;
                            i18 = i28;
                        }
                        c3088g = this;
                        obj2 = obj;
                        i8 = i21;
                        i9 = i22;
                        i10 = i20;
                        i28 = i18;
                        i29 = i19;
                    }
                }
                if (i10 != i3 || i3 == 0) {
                    int i46 = i10;
                    int m29528A = C10987fk0.m29528A(i46, bArr, i8, i2, m16740r(obj2), c1114Qh);
                    i23 = i2;
                    i27 = i46;
                    i25 = i9;
                    c3088g2 = c3088g;
                    obj4 = obj2;
                    i26 = i38;
                    unsafe6 = unsafe;
                    c1114Qh5 = c1114Qh;
                    i24 = m29528A;
                    bArr5 = bArr;
                } else {
                    i4 = i2;
                    i5 = i8;
                    i27 = i10;
                }
            } else {
                c3088g = c3088g2;
                i4 = i23;
                unsafe = unsafe6;
                obj2 = obj4;
                i5 = i24;
            }
        }
        if (i28 != 1048575) {
            unsafe.putInt(obj2, i28, i29);
        }
        C3093l c3093l = null;
        int i47 = c3088g.f27437h;
        while (i47 < c3088g.f27438i) {
            c3093l = (C3093l) c3088g.m16769n(obj2, c3088g.f27436g[i47], c3093l, c3088g.f27441l, obj);
            i47++;
            obj2 = obj;
        }
        C3088g c3088g3 = c3088g;
        if (c3093l != null) {
            ((C3094m) c3088g3.f27441l).getClass();
            ((AbstractC3086e) obj).unknownFields = c3093l;
        }
        if (i3 == 0) {
            if (i5 != i4) {
                throw InvalidProtocolBufferException.m16647f();
            }
        } else if (i5 > i4 || i27 != i3) {
            throw InvalidProtocolBufferException.m16647f();
        }
        return i5;
    }

    /* renamed from: I */
    public final int m16745I(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, C1114Qh c1114Qh) {
        Unsafe unsafe = f27429o;
        long j2 = this.f27430a[i8 + 2] & 1048575;
        switch (i7) {
            case AD_REWARD_USER_VALUE:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(C10987fk0.m29599x(i, bArr))));
                int i9 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i9;
            case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(C10987fk0.m29597w(i, bArr))));
                int i10 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i10;
            case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
            case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                if (i5 != 0) {
                    return i;
                }
                int m29532E = C10987fk0.m29532E(bArr, i, c1114Qh);
                unsafe.putObject(obj, j, Long.valueOf(c1114Qh.f12595a));
                unsafe.putInt(obj, j2, i4);
                return m29532E;
            case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int m29530C = C10987fk0.m29530C(bArr, i, c1114Qh);
                unsafe.putObject(obj, j, Integer.valueOf(c1114Qh.f12596b));
                unsafe.putInt(obj, j2, i4);
                return m29530C;
            case AD_VISIBILITY_VALUE:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(C10987fk0.m29599x(i, bArr)));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(C10987fk0.m29597w(i, bArr)));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                if (i5 != 0) {
                    return i;
                }
                int m29532E2 = C10987fk0.m29532E(bArr, i, c1114Qh);
                unsafe.putObject(obj, j, Boolean.valueOf(c1114Qh.f12595a != 0));
                unsafe.putInt(obj, j2, i4);
                return m29532E2;
            case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                if (i5 != 2) {
                    return i;
                }
                int m29530C2 = C10987fk0.m29530C(bArr, i, c1114Qh);
                int i13 = c1114Qh.f12596b;
                if (i13 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & C1848C.BUFFER_FLAG_LAST_SAMPLE) != 0) {
                        if (!Zk2.f19558a.m35827f(m29530C2, bArr, m29530C2 + i13)) {
                            throw InvalidProtocolBufferException.m16643b();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, m29530C2, i13, AbstractC12333ny0.f53668a));
                    m29530C2 += i13;
                }
                unsafe.putInt(obj, j2, i4);
                return m29530C2;
            case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                if (i5 != 2) {
                    return i;
                }
                Object m16742A = m16742A(i4, i8, obj);
                int m29552Z = C10987fk0.m29552Z(m16742A, m16772q(i8), bArr, i, i2, c1114Qh);
                m16755T(obj, i4, i8, m16742A);
                return m29552Z;
            case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                if (i5 != 2) {
                    return i;
                }
                int m29595v = C10987fk0.m29595v(bArr, i, c1114Qh);
                unsafe.putObject(obj, j, c1114Qh.f12598d);
                unsafe.putInt(obj, j2, i4);
                return m29595v;
            case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                if (i5 != 0) {
                    return i;
                }
                int m29530C3 = C10987fk0.m29530C(bArr, i, c1114Qh);
                int i14 = c1114Qh.f12596b;
                InterfaceC10703dy0 m16770o = m16770o(i8);
                if (m16770o != null && !m16770o.isInRange(i14)) {
                    m16740r(obj).m16820f(i3, Long.valueOf(i14));
                    return m29530C3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i14));
                unsafe.putInt(obj, j2, i4);
                return m29530C3;
            case BLACK_SCREEN_IS_DETECTED_VALUE:
                if (i5 != 0) {
                    return i;
                }
                int m29530C4 = C10987fk0.m29530C(bArr, i, c1114Qh);
                unsafe.putObject(obj, j, Integer.valueOf(AbstractC6466dz.m28981b(c1114Qh.f12596b)));
                unsafe.putInt(obj, j2, i4);
                return m29530C4;
            case NATIVE_PLAY_ASSET_TYPE_VALUE:
                if (i5 != 0) {
                    return i;
                }
                int m29532E3 = C10987fk0.m29532E(bArr, i, c1114Qh);
                unsafe.putObject(obj, j, Long.valueOf(AbstractC6466dz.m28982c(c1114Qh.f12595a)));
                unsafe.putInt(obj, j2, i4);
                return m29532E3;
            case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                if (i5 == 3) {
                    Object m16742A2 = m16742A(i4, i8, obj);
                    int m29551Y = C10987fk0.m29551Y(m16742A2, m16772q(i8), bArr, i, i2, (i3 & (-8)) | 4, c1114Qh);
                    m16755T(obj, i4, i8, m16742A2);
                    return m29551Y;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: J */
    public final int m16746J(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, C1114Qh c1114Qh) {
        int m29531D;
        Unsafe unsafe = f27429o;
        InterfaceC11844ky0 interfaceC11844ky0 = (InterfaceC11844ky0) unsafe.getObject(obj, j2);
        if (!((AbstractC0937O1) interfaceC11844ky0).f10598a) {
            int size = interfaceC11844ky0.size();
            interfaceC11844ky0 = interfaceC11844ky0.mo2565g(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, interfaceC11844ky0);
        }
        InterfaceC11844ky0 interfaceC11844ky02 = interfaceC11844ky0;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    C8105sV c8105sV = (C8105sV) interfaceC11844ky02;
                    int m29530C = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i8 = c1114Qh.f12596b + m29530C;
                    while (m29530C < i8) {
                        c8105sV.m34257b(Double.longBitsToDouble(C10987fk0.m29599x(m29530C, bArr)));
                        m29530C += 8;
                    }
                    if (m29530C == i8) {
                        return m29530C;
                    }
                    throw InvalidProtocolBufferException.m16648g();
                }
                if (i5 == 1) {
                    C8105sV c8105sV2 = (C8105sV) interfaceC11844ky02;
                    c8105sV2.m34257b(Double.longBitsToDouble(C10987fk0.m29599x(i, bArr)));
                    int i9 = i + 8;
                    while (i9 < i2) {
                        int m29530C2 = C10987fk0.m29530C(bArr, i9, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return i9;
                        }
                        c8105sV2.m34257b(Double.longBitsToDouble(C10987fk0.m29599x(m29530C2, bArr)));
                        i9 = m29530C2 + 8;
                    }
                    return i9;
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    C12366o90 c12366o90 = (C12366o90) interfaceC11844ky02;
                    int m29530C3 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i10 = c1114Qh.f12596b + m29530C3;
                    while (m29530C3 < i10) {
                        c12366o90.m32946b(Float.intBitsToFloat(C10987fk0.m29597w(m29530C3, bArr)));
                        m29530C3 += 4;
                    }
                    if (m29530C3 == i10) {
                        return m29530C3;
                    }
                    throw InvalidProtocolBufferException.m16648g();
                }
                if (i5 == 5) {
                    C12366o90 c12366o902 = (C12366o90) interfaceC11844ky02;
                    c12366o902.m32946b(Float.intBitsToFloat(C10987fk0.m29597w(i, bArr)));
                    int i11 = i + 4;
                    while (i11 < i2) {
                        int m29530C4 = C10987fk0.m29530C(bArr, i11, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return i11;
                        }
                        c12366o902.m32946b(Float.intBitsToFloat(C10987fk0.m29597w(m29530C4, bArr)));
                        i11 = m29530C4 + 4;
                    }
                    return i11;
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    C13717wT0 c13717wT0 = (C13717wT0) interfaceC11844ky02;
                    int m29530C5 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i12 = c1114Qh.f12596b + m29530C5;
                    while (m29530C5 < i12) {
                        m29530C5 = C10987fk0.m29532E(bArr, m29530C5, c1114Qh);
                        c13717wT0.m35397b(c1114Qh.f12595a);
                    }
                    if (m29530C5 == i12) {
                        return m29530C5;
                    }
                    throw InvalidProtocolBufferException.m16648g();
                }
                if (i5 == 0) {
                    C13717wT0 c13717wT02 = (C13717wT0) interfaceC11844ky02;
                    int m29532E = C10987fk0.m29532E(bArr, i, c1114Qh);
                    c13717wT02.m35397b(c1114Qh.f12595a);
                    while (m29532E < i2) {
                        int m29530C6 = C10987fk0.m29530C(bArr, m29532E, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return m29532E;
                        }
                        m29532E = C10987fk0.m29532E(bArr, m29530C6, c1114Qh);
                        c13717wT02.m35397b(c1114Qh.f12595a);
                    }
                    return m29532E;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                    if (i5 == 0) {
                        return C10987fk0.m29531D(i3, bArr, i, i2, interfaceC11844ky02, c1114Qh);
                    }
                    return i;
                }
                C12659px0 c12659px0 = (C12659px0) interfaceC11844ky02;
                int m29530C7 = C10987fk0.m29530C(bArr, i, c1114Qh);
                int i13 = c1114Qh.f12596b + m29530C7;
                while (m29530C7 < i13) {
                    m29530C7 = C10987fk0.m29530C(bArr, m29530C7, c1114Qh);
                    c12659px0.m33453b(c1114Qh.f12596b);
                }
                if (m29530C7 == i13) {
                    return m29530C7;
                }
                throw InvalidProtocolBufferException.m16648g();
            case 23:
            case 32:
            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
            case AD_START_EVENT_VALUE:
                if (i5 == 2) {
                    C13717wT0 c13717wT03 = (C13717wT0) interfaceC11844ky02;
                    int m29530C8 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i14 = c1114Qh.f12596b + m29530C8;
                    while (m29530C8 < i14) {
                        c13717wT03.m35397b(C10987fk0.m29599x(m29530C8, bArr));
                        m29530C8 += 8;
                    }
                    if (m29530C8 == i14) {
                        return m29530C8;
                    }
                    throw InvalidProtocolBufferException.m16648g();
                }
                if (i5 == 1) {
                    C13717wT0 c13717wT04 = (C13717wT0) interfaceC11844ky02;
                    c13717wT04.m35397b(C10987fk0.m29599x(i, bArr));
                    int i15 = i + 8;
                    while (i15 < i2) {
                        int m29530C9 = C10987fk0.m29530C(bArr, i15, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return i15;
                        }
                        c13717wT04.m35397b(C10987fk0.m29599x(m29530C9, bArr));
                        i15 = m29530C9 + 8;
                    }
                    return i15;
                }
                return i;
            case 24:
            case 31:
            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
            case SDK_INIT_API_VALUE:
                if (i5 == 2) {
                    C12659px0 c12659px02 = (C12659px0) interfaceC11844ky02;
                    int m29530C10 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i16 = c1114Qh.f12596b + m29530C10;
                    while (m29530C10 < i16) {
                        c12659px02.m33453b(C10987fk0.m29597w(m29530C10, bArr));
                        m29530C10 += 4;
                    }
                    if (m29530C10 == i16) {
                        return m29530C10;
                    }
                    throw InvalidProtocolBufferException.m16648g();
                }
                if (i5 == 5) {
                    C12659px0 c12659px03 = (C12659px0) interfaceC11844ky02;
                    c12659px03.m33453b(C10987fk0.m29597w(i, bArr));
                    int i17 = i + 4;
                    while (i17 < i2) {
                        int m29530C11 = C10987fk0.m29530C(bArr, i17, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return i17;
                        }
                        c12659px03.m33453b(C10987fk0.m29597w(m29530C11, bArr));
                        i17 = m29530C11 + 4;
                    }
                    return i17;
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    C7915pp c7915pp = (C7915pp) interfaceC11844ky02;
                    int m29530C12 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i18 = c1114Qh.f12596b + m29530C12;
                    while (m29530C12 < i18) {
                        m29530C12 = C10987fk0.m29532E(bArr, m29530C12, c1114Qh);
                        c7915pp.m33433b(c1114Qh.f12595a != 0);
                    }
                    if (m29530C12 == i18) {
                        return m29530C12;
                    }
                    throw InvalidProtocolBufferException.m16648g();
                }
                if (i5 == 0) {
                    C7915pp c7915pp2 = (C7915pp) interfaceC11844ky02;
                    int m29532E2 = C10987fk0.m29532E(bArr, i, c1114Qh);
                    c7915pp2.m33433b(c1114Qh.f12595a != 0);
                    while (m29532E2 < i2) {
                        int m29530C13 = C10987fk0.m29530C(bArr, m29532E2, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return m29532E2;
                        }
                        m29532E2 = C10987fk0.m29532E(bArr, m29530C13, c1114Qh);
                        c7915pp2.m33433b(c1114Qh.f12595a != 0);
                    }
                    return m29532E2;
                }
                return i;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int m29530C14 = C10987fk0.m29530C(bArr, i, c1114Qh);
                        int i19 = c1114Qh.f12596b;
                        if (i19 < 0) {
                            throw InvalidProtocolBufferException.m16646e();
                        }
                        if (i19 == 0) {
                            interfaceC11844ky02.add("");
                        } else {
                            interfaceC11844ky02.add(new String(bArr, m29530C14, i19, AbstractC12333ny0.f53668a));
                            m29530C14 += i19;
                        }
                        while (m29530C14 < i2) {
                            int m29530C15 = C10987fk0.m29530C(bArr, m29530C14, c1114Qh);
                            if (i3 != c1114Qh.f12596b) {
                                return m29530C14;
                            }
                            m29530C14 = C10987fk0.m29530C(bArr, m29530C15, c1114Qh);
                            int i20 = c1114Qh.f12596b;
                            if (i20 < 0) {
                                throw InvalidProtocolBufferException.m16646e();
                            }
                            if (i20 == 0) {
                                interfaceC11844ky02.add("");
                            } else {
                                interfaceC11844ky02.add(new String(bArr, m29530C14, i20, AbstractC12333ny0.f53668a));
                                m29530C14 += i20;
                            }
                        }
                        return m29530C14;
                    }
                    int m29530C16 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i21 = c1114Qh.f12596b;
                    if (i21 < 0) {
                        throw InvalidProtocolBufferException.m16646e();
                    }
                    if (i21 == 0) {
                        interfaceC11844ky02.add("");
                    } else {
                        int i22 = m29530C16 + i21;
                        if (!Zk2.f19558a.m35827f(m29530C16, bArr, i22)) {
                            throw InvalidProtocolBufferException.m16643b();
                        }
                        interfaceC11844ky02.add(new String(bArr, m29530C16, i21, AbstractC12333ny0.f53668a));
                        m29530C16 = i22;
                    }
                    while (m29530C16 < i2) {
                        int m29530C17 = C10987fk0.m29530C(bArr, m29530C16, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return m29530C16;
                        }
                        m29530C16 = C10987fk0.m29530C(bArr, m29530C17, c1114Qh);
                        int i23 = c1114Qh.f12596b;
                        if (i23 < 0) {
                            throw InvalidProtocolBufferException.m16646e();
                        }
                        if (i23 == 0) {
                            interfaceC11844ky02.add("");
                        } else {
                            int i24 = m29530C16 + i23;
                            if (!Zk2.f19558a.m35827f(m29530C16, bArr, i24)) {
                                throw InvalidProtocolBufferException.m16643b();
                            }
                            interfaceC11844ky02.add(new String(bArr, m29530C16, i23, AbstractC12333ny0.f53668a));
                            m29530C16 = i24;
                        }
                    }
                    return m29530C16;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return C10987fk0.m29602z(m16772q(i6), i3, bArr, i, i2, interfaceC11844ky02, c1114Qh);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int m29530C18 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i25 = c1114Qh.f12596b;
                    if (i25 < 0) {
                        throw InvalidProtocolBufferException.m16646e();
                    }
                    if (i25 > bArr.length - m29530C18) {
                        throw InvalidProtocolBufferException.m16648g();
                    }
                    if (i25 == 0) {
                        interfaceC11844ky02.add(AbstractC8264us.f58684b);
                    } else {
                        interfaceC11844ky02.add(AbstractC8264us.m34999f(m29530C18, bArr, i25));
                        m29530C18 += i25;
                    }
                    while (m29530C18 < i2) {
                        int m29530C19 = C10987fk0.m29530C(bArr, m29530C18, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return m29530C18;
                        }
                        m29530C18 = C10987fk0.m29530C(bArr, m29530C19, c1114Qh);
                        int i26 = c1114Qh.f12596b;
                        if (i26 < 0) {
                            throw InvalidProtocolBufferException.m16646e();
                        }
                        if (i26 > bArr.length - m29530C18) {
                            throw InvalidProtocolBufferException.m16648g();
                        }
                        if (i26 == 0) {
                            interfaceC11844ky02.add(AbstractC8264us.f58684b);
                        } else {
                            interfaceC11844ky02.add(AbstractC8264us.m34999f(m29530C18, bArr, i26));
                            m29530C18 += i26;
                        }
                    }
                    return m29530C18;
                }
                return i;
            case 30:
            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                if (i5 != 2) {
                    if (i5 == 0) {
                        m29531D = C10987fk0.m29531D(i3, bArr, i, i2, interfaceC11844ky02, c1114Qh);
                    }
                    return i;
                }
                C12659px0 c12659px04 = (C12659px0) interfaceC11844ky02;
                m29531D = C10987fk0.m29530C(bArr, i, c1114Qh);
                int i27 = c1114Qh.f12596b + m29531D;
                while (m29531D < i27) {
                    m29531D = C10987fk0.m29530C(bArr, m29531D, c1114Qh);
                    c12659px04.m33453b(c1114Qh.f12596b);
                }
                if (m29531D != i27) {
                    throw InvalidProtocolBufferException.m16648g();
                }
                AbstractC3090i.m16790j(obj, i4, interfaceC11844ky02, m16770o(i6), null, this.f27441l);
                return m29531D;
            case 33:
            case AD_CLICK_EVENT_VALUE:
                if (i5 == 2) {
                    C12659px0 c12659px05 = (C12659px0) interfaceC11844ky02;
                    int m29530C20 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i28 = c1114Qh.f12596b + m29530C20;
                    while (m29530C20 < i28) {
                        m29530C20 = C10987fk0.m29530C(bArr, m29530C20, c1114Qh);
                        c12659px05.m33453b(AbstractC6466dz.m28981b(c1114Qh.f12596b));
                    }
                    if (m29530C20 == i28) {
                        return m29530C20;
                    }
                    throw InvalidProtocolBufferException.m16648g();
                }
                if (i5 == 0) {
                    C12659px0 c12659px06 = (C12659px0) interfaceC11844ky02;
                    int m29530C21 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    c12659px06.m33453b(AbstractC6466dz.m28981b(c1114Qh.f12596b));
                    while (m29530C21 < i2) {
                        int m29530C22 = C10987fk0.m29530C(bArr, m29530C21, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return m29530C21;
                        }
                        m29530C21 = C10987fk0.m29530C(bArr, m29530C22, c1114Qh);
                        c12659px06.m33453b(AbstractC6466dz.m28981b(c1114Qh.f12596b));
                    }
                    return m29530C21;
                }
                return i;
            case 34:
            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                if (i5 == 2) {
                    C13717wT0 c13717wT05 = (C13717wT0) interfaceC11844ky02;
                    int m29530C23 = C10987fk0.m29530C(bArr, i, c1114Qh);
                    int i29 = c1114Qh.f12596b + m29530C23;
                    while (m29530C23 < i29) {
                        m29530C23 = C10987fk0.m29532E(bArr, m29530C23, c1114Qh);
                        c13717wT05.m35397b(AbstractC6466dz.m28982c(c1114Qh.f12595a));
                    }
                    if (m29530C23 == i29) {
                        return m29530C23;
                    }
                    throw InvalidProtocolBufferException.m16648g();
                }
                if (i5 == 0) {
                    C13717wT0 c13717wT06 = (C13717wT0) interfaceC11844ky02;
                    int m29532E3 = C10987fk0.m29532E(bArr, i, c1114Qh);
                    c13717wT06.m35397b(AbstractC6466dz.m28982c(c1114Qh.f12595a));
                    while (m29532E3 < i2) {
                        int m29530C24 = C10987fk0.m29530C(bArr, m29532E3, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return m29532E3;
                        }
                        m29532E3 = C10987fk0.m29532E(bArr, m29530C24, c1114Qh);
                        c13717wT06.m35397b(AbstractC6466dz.m28982c(c1114Qh.f12595a));
                    }
                    return m29532E3;
                }
                return i;
            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                if (i5 == 3) {
                    InterfaceC12399oM1 m16772q = m16772q(i6);
                    int i30 = (i3 & (-8)) | 4;
                    int m29601y = C10987fk0.m29601y(m16772q, bArr, i, i2, i30, c1114Qh);
                    InterfaceC12399oM1 interfaceC12399oM1 = m16772q;
                    interfaceC11844ky02.add(c1114Qh.f12598d);
                    while (m29601y < i2) {
                        int m29530C25 = C10987fk0.m29530C(bArr, m29601y, c1114Qh);
                        if (i3 != c1114Qh.f12596b) {
                            return m29601y;
                        }
                        InterfaceC12399oM1 interfaceC12399oM12 = interfaceC12399oM1;
                        m29601y = C10987fk0.m29601y(interfaceC12399oM12, bArr, m29530C25, i2, i30, c1114Qh);
                        interfaceC11844ky02.add(c1114Qh.f12598d);
                        interfaceC12399oM1 = interfaceC12399oM12;
                    }
                    return m29601y;
                }
                return i;
            default:
                return i;
        }
    }

    /* renamed from: K */
    public final void m16747K(Object obj, long j, C3085d c3085d, InterfaceC12399oM1 interfaceC12399oM1, W40 w40) {
        int mo16679z;
        List mo9263c = this.f27440k.mo9263c(j, obj);
        AbstractC6466dz abstractC6466dz = c3085d.f27423a;
        int i = c3085d.f27424b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.m16644c();
        }
        do {
            Object mo16758a = interfaceC12399oM1.mo16758a();
            c3085d.m16702b(mo16758a, interfaceC12399oM1, w40);
            interfaceC12399oM1.mo16760c(mo16758a);
            mo9263c.add(mo16758a);
            if (abstractC6466dz.mo16661e() || c3085d.f27426d != 0) {
                return;
            } else {
                mo16679z = abstractC6466dz.mo16679z();
            }
        } while (mo16679z == i);
        c3085d.f27426d = mo16679z;
    }

    /* renamed from: L */
    public final void m16748L(Object obj, int i, C3085d c3085d, InterfaceC12399oM1 interfaceC12399oM1, W40 w40) {
        int mo16679z;
        List mo9263c = this.f27440k.mo9263c(i & 1048575, obj);
        AbstractC6466dz abstractC6466dz = c3085d.f27423a;
        int i2 = c3085d.f27424b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.m16644c();
        }
        do {
            Object mo16758a = interfaceC12399oM1.mo16758a();
            c3085d.m16703c(mo16758a, interfaceC12399oM1, w40);
            interfaceC12399oM1.mo16760c(mo16758a);
            mo9263c.add(mo16758a);
            if (abstractC6466dz.mo16661e() || c3085d.f27426d != 0) {
                return;
            } else {
                mo16679z = abstractC6466dz.mo16679z();
            }
        } while (mo16679z == i2);
        c3085d.f27426d = mo16679z;
    }

    /* renamed from: M */
    public final void m16749M(int i, C3085d c3085d, Object obj) {
        if ((536870912 & i) != 0) {
            c3085d.m16723w(2);
            AbstractC10826ek2.m29196n(obj, i & 1048575, c3085d.f27423a.mo16678y());
        } else if (!this.f27435f) {
            AbstractC10826ek2.m29196n(obj, i & 1048575, c3085d.m16705e());
        } else {
            c3085d.m16723w(2);
            AbstractC10826ek2.m29196n(obj, i & 1048575, c3085d.f27423a.mo16677x());
        }
    }

    /* renamed from: N */
    public final void m16750N(int i, C3085d c3085d, Object obj) {
        int i2 = 536870912 & i;
        AbstractC10772eP0 abstractC10772eP0 = this.f27440k;
        if (i2 != 0) {
            c3085d.m16719s(abstractC10772eP0.mo9263c(i & 1048575, obj), true);
        } else {
            c3085d.m16719s(abstractC10772eP0.mo9263c(i & 1048575, obj), false);
        }
    }

    /* renamed from: P */
    public final void m16751P(int i, Object obj) {
        int i2 = this.f27430a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        AbstractC10826ek2.m29194l((1 << (i2 >>> 20)) | AbstractC10826ek2.f44369c.m10720h(j, obj), j, obj);
    }

    /* renamed from: Q */
    public final void m16752Q(int i, int i2, Object obj) {
        AbstractC10826ek2.m29194l(i, this.f27430a[i2 + 2] & 1048575, obj);
    }

    /* renamed from: R */
    public final int m16753R(int i, int i2) {
        int[] iArr = this.f27430a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* renamed from: S */
    public final void m16754S(int i, Object obj, Object obj2) {
        f27429o.putObject(obj, m16756V(i) & 1048575, obj2);
        m16751P(i, obj);
    }

    /* renamed from: T */
    public final void m16755T(Object obj, int i, int i2, Object obj2) {
        f27429o.putObject(obj, m16756V(i2) & 1048575, obj2);
        m16752Q(i, i2, obj);
    }

    /* renamed from: V */
    public final int m16756V(int i) {
        return this.f27430a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: W */
    public final void m16757W(Object obj, Q71 q71) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        C3088g c3088g = this;
        int[] iArr = c3088g.f27430a;
        int length = iArr.length;
        Unsafe unsafe = f27429o;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int m16756V = c3088g.m16756V(i7);
            int i9 = iArr[i7];
            int m16737U = m16737U(m16756V);
            if (m16737U <= 17) {
                int i10 = iArr[i7 + 2];
                int i11 = i10 & i5;
                if (i11 != i6) {
                    i8 = i11 == i5 ? 0 : unsafe.getInt(obj, i11);
                    i6 = i11;
                }
                i = m16756V;
                i2 = 1 << (i10 >>> 20);
            } else {
                i = m16756V;
                i2 = 0;
            }
            long j = i & i5;
            switch (m16737U) {
                case 0:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        double mo8006f = AbstractC10826ek2.f44369c.mo8006f(j, obj);
                        AbstractC7505jz abstractC7505jz = (AbstractC7505jz) q71.f12243a;
                        abstractC7505jz.getClass();
                        abstractC7505jz.mo29663b1(i9, Double.doubleToRawLongBits(mo8006f));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        float mo8007g = AbstractC10826ek2.f44369c.mo8007g(j, obj);
                        AbstractC7505jz abstractC7505jz2 = (AbstractC7505jz) q71.f12243a;
                        abstractC7505jz2.getClass();
                        abstractC7505jz2.mo29661Z0(i9, Float.floatToRawIntBits(mo8007g));
                    }
                    c3088g = this;
                    break;
                case 2:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29674m1(i9, unsafe.getLong(obj, j));
                    }
                    c3088g = this;
                    break;
                case 3:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29674m1(i9, unsafe.getLong(obj, j));
                    }
                    c3088g = this;
                    break;
                case 4:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29665d1(i9, unsafe.getInt(obj, j));
                    }
                    c3088g = this;
                    break;
                case 5:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29663b1(i9, unsafe.getLong(obj, j));
                    }
                    c3088g = this;
                    break;
                case 6:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29661Z0(i9, unsafe.getInt(obj, j));
                    }
                    c3088g = this;
                    break;
                case 7:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29657V0(i9, AbstractC10826ek2.f44369c.mo8004d(j, obj));
                    }
                    c3088g = this;
                    break;
                case 8:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((AbstractC7505jz) q71.f12243a).mo29669h1(i9, (String) object);
                        } else {
                            ((AbstractC7505jz) q71.f12243a).mo29659X0(i9, (AbstractC8264us) object);
                        }
                    }
                    c3088g = this;
                    break;
                case 9:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29667f1(i9, (ZZ0) unsafe.getObject(obj, j), c3088g.m16772q(i7));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29659X0(i9, (AbstractC8264us) unsafe.getObject(obj, j));
                    }
                    c3088g = this;
                    break;
                case 11:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29672k1(i9, unsafe.getInt(obj, j));
                    }
                    c3088g = this;
                    break;
                case 12:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29665d1(i9, unsafe.getInt(obj, j));
                    }
                    c3088g = this;
                    break;
                case 13:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29661Z0(i9, unsafe.getInt(obj, j));
                    }
                    c3088g = this;
                    break;
                case 14:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        ((AbstractC7505jz) q71.f12243a).mo29663b1(i9, unsafe.getLong(obj, j));
                    }
                    c3088g = this;
                    break;
                case 15:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        ((AbstractC7505jz) q71.f12243a).mo29672k1(i9, (i12 >> 31) ^ (i12 << 1));
                    }
                    c3088g = this;
                    break;
                case 16:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((AbstractC7505jz) q71.f12243a).mo29674m1(i9, (j2 >> 63) ^ (j2 << 1));
                    }
                    c3088g = this;
                    break;
                case 17:
                    if (c3088g.m16774t(obj, i7, i6, i8, i2)) {
                        q71.m5893O(i9, unsafe.getObject(obj, j), c3088g.m16772q(i7));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i3 = i6;
                    AbstractC3090i.m16795o(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 19:
                    i3 = i6;
                    AbstractC3090i.m16799s(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 20:
                    i3 = i6;
                    AbstractC3090i.m16801u(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 21:
                    i3 = i6;
                    AbstractC3090i.m16780A(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 22:
                    i3 = i6;
                    AbstractC3090i.m16800t(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 23:
                    i3 = i6;
                    AbstractC3090i.m16798r(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 24:
                    i3 = i6;
                    AbstractC3090i.m16797q(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 25:
                    i3 = i6;
                    AbstractC3090i.m16794n(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 26:
                    i4 = i6;
                    int i13 = iArr[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = AbstractC3090i.f27446a;
                    if (list != null && !list.isEmpty()) {
                        AbstractC7505jz abstractC7505jz3 = (AbstractC7505jz) q71.f12243a;
                        if (list instanceof KM0) {
                            KM0 km0 = (KM0) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object mo2567i = km0.mo2567i(i14);
                                if (mo2567i instanceof String) {
                                    abstractC7505jz3.mo29669h1(i13, (String) mo2567i);
                                } else {
                                    abstractC7505jz3.mo29659X0(i13, (AbstractC8264us) mo2567i);
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                abstractC7505jz3.mo29669h1(i13, (String) list.get(i15));
                            }
                        }
                    }
                    i6 = i4;
                    break;
                case 27:
                    i4 = i6;
                    int i16 = iArr[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    InterfaceC12399oM1 m16772q = c3088g.m16772q(i7);
                    Class cls2 = AbstractC3090i.f27446a;
                    if (list2 != null && !list2.isEmpty()) {
                        q71.getClass();
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            ((AbstractC7505jz) q71.f12243a).mo29667f1(i16, (ZZ0) list2.get(i17), m16772q);
                        }
                    }
                    i6 = i4;
                    break;
                case 28:
                    i4 = i6;
                    int i18 = iArr[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = AbstractC3090i.f27446a;
                    if (list3 != null && !list3.isEmpty()) {
                        q71.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((AbstractC7505jz) q71.f12243a).mo29659X0(i18, (AbstractC8264us) list3.get(i19));
                        }
                    }
                    i6 = i4;
                    break;
                case 29:
                    i3 = i6;
                    z = false;
                    AbstractC3090i.m16806z(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 30:
                    i3 = i6;
                    z = false;
                    AbstractC3090i.m16796p(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 31:
                    i3 = i6;
                    z = false;
                    AbstractC3090i.m16802v(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 32:
                    i3 = i6;
                    z = false;
                    AbstractC3090i.m16803w(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 33:
                    i3 = i6;
                    z = false;
                    AbstractC3090i.m16804x(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 34:
                    i3 = i6;
                    z = false;
                    AbstractC3090i.m16805y(iArr[i7], (List) unsafe.getObject(obj, j), q71, false);
                    i6 = i3;
                    break;
                case 35:
                    i4 = i6;
                    AbstractC3090i.m16795o(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case 36:
                    i4 = i6;
                    AbstractC3090i.m16799s(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case 37:
                    i4 = i6;
                    AbstractC3090i.m16801u(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case 38:
                    i4 = i6;
                    AbstractC3090i.m16780A(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case 39:
                    i4 = i6;
                    AbstractC3090i.m16800t(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    i4 = i6;
                    AbstractC3090i.m16798r(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    i4 = i6;
                    AbstractC3090i.m16797q(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case 42:
                    i4 = i6;
                    AbstractC3090i.m16794n(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case 43:
                    i4 = i6;
                    AbstractC3090i.m16806z(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    i4 = i6;
                    AbstractC3090i.m16796p(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case SDK_INIT_API_VALUE:
                    i4 = i6;
                    AbstractC3090i.m16802v(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case AD_START_EVENT_VALUE:
                    i4 = i6;
                    AbstractC3090i.m16803w(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case AD_CLICK_EVENT_VALUE:
                    i4 = i6;
                    AbstractC3090i.m16804x(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    i4 = i6;
                    AbstractC3090i.m16805y(iArr[i7], (List) unsafe.getObject(obj, j), q71, true);
                    i6 = i4;
                    break;
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    i4 = i6;
                    int i20 = iArr[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    InterfaceC12399oM1 m16772q2 = c3088g.m16772q(i7);
                    Class cls4 = AbstractC3090i.f27446a;
                    if (list4 != null && !list4.isEmpty()) {
                        q71.getClass();
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            q71.m5893O(i20, list4.get(i21), m16772q2);
                        }
                    }
                    i6 = i4;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object m16771p = c3088g.m16771p(i7);
                        c3088g.f27442m.getClass();
                        C7473jU c7473jU = ((KV0) m16771p).f7987a;
                        AbstractC7505jz abstractC7505jz4 = (AbstractC7505jz) q71.f12243a;
                        abstractC7505jz4.getClass();
                        for (Map.Entry entry : ((QV0) object2).entrySet()) {
                            abstractC7505jz4.mo29671j1(i9, 2);
                            abstractC7505jz4.mo29673l1(KV0.m4138a(c7473jU, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            J60.m3738e(abstractC7505jz4, (Au2) c7473jU.f50020b, 1, key);
                            J60.m3738e(abstractC7505jz4, (Au2) c7473jU.f50021c, 2, value);
                            i6 = i6;
                        }
                    }
                    i4 = i6;
                    i6 = i4;
                    break;
                case AD_REWARD_USER_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        double doubleValue = ((Double) AbstractC10826ek2.f44369c.m10722j(j, obj)).doubleValue();
                        AbstractC7505jz abstractC7505jz5 = (AbstractC7505jz) q71.f12243a;
                        abstractC7505jz5.getClass();
                        abstractC7505jz5.mo29663b1(i9, Double.doubleToRawLongBits(doubleValue));
                    }
                    break;
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        float floatValue = ((Float) AbstractC10826ek2.f44369c.m10722j(j, obj)).floatValue();
                        AbstractC7505jz abstractC7505jz6 = (AbstractC7505jz) q71.f12243a;
                        abstractC7505jz6.getClass();
                        abstractC7505jz6.mo29661Z0(i9, Float.floatToRawIntBits(floatValue));
                    }
                    break;
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29674m1(i9, m16735F(j, obj));
                    }
                    break;
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29674m1(i9, m16735F(j, obj));
                    }
                    break;
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29665d1(i9, m16734E(j, obj));
                    }
                    break;
                case AD_VISIBILITY_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29663b1(i9, m16735F(j, obj));
                    }
                    break;
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29661Z0(i9, m16734E(j, obj));
                    }
                    break;
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29657V0(i9, ((Boolean) AbstractC10826ek2.f44369c.m10722j(j, obj)).booleanValue());
                    }
                    break;
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((AbstractC7505jz) q71.f12243a).mo29669h1(i9, (String) object3);
                        } else {
                            ((AbstractC7505jz) q71.f12243a).mo29659X0(i9, (AbstractC8264us) object3);
                        }
                    }
                    break;
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29667f1(i9, (ZZ0) unsafe.getObject(obj, j), c3088g.m16772q(i7));
                    }
                    break;
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29659X0(i9, (AbstractC8264us) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29672k1(i9, m16734E(j, obj));
                    }
                    break;
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29665d1(i9, m16734E(j, obj));
                    }
                    break;
                case 64:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29661Z0(i9, m16734E(j, obj));
                    }
                    break;
                case 65:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        ((AbstractC7505jz) q71.f12243a).mo29663b1(i9, m16735F(j, obj));
                    }
                    break;
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        int m16734E = m16734E(j, obj);
                        ((AbstractC7505jz) q71.f12243a).mo29672k1(i9, (m16734E >> 31) ^ (m16734E << 1));
                    }
                    break;
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        long m16735F = m16735F(j, obj);
                        ((AbstractC7505jz) q71.f12243a).mo29674m1(i9, (m16735F << 1) ^ (m16735F >> 63));
                    }
                    break;
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i9, i7, obj)) {
                        q71.m5893O(i9, unsafe.getObject(obj, j), c3088g.m16772q(i7));
                    }
                    break;
            }
            i7 += 3;
            i5 = 1048575;
        }
        ((C3094m) c3088g.f27441l).getClass();
        ((AbstractC3086e) obj).unknownFields.m16821g(q71);
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: a */
    public final Object mo16758a() {
        this.f27439j.getClass();
        return ((AbstractC3086e) this.f27434e).newMutableInstance();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000.InterfaceC12399oM1
    /* renamed from: b */
    public final void mo16759b(Object obj, Object obj2) {
        Object obj3;
        m16738l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f27430a;
            if (i >= iArr.length) {
                AbstractC3090i.m16791k(this.f27441l, obj, obj2);
                return;
            }
            int m16756V = m16756V(i);
            long j = 1048575 & m16756V;
            int i2 = iArr[i];
            switch (m16737U(m16756V)) {
                case 0:
                    if (m16773s(i, obj2)) {
                        AbstractC10336bk2 abstractC10336bk2 = AbstractC10826ek2.f44369c;
                        obj3 = obj;
                        abstractC10336bk2.mo8010n(obj3, j, abstractC10336bk2.mo8006f(j, obj2));
                        m16751P(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (m16773s(i, obj2)) {
                        AbstractC10336bk2 abstractC10336bk22 = AbstractC10826ek2.f44369c;
                        abstractC10336bk22.mo8011o(obj, j, abstractC10336bk22.mo8007g(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29195m(obj, j, AbstractC10826ek2.f44369c.m10721i(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29195m(obj, j, AbstractC10826ek2.f44369c.m10721i(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29194l(AbstractC10826ek2.f44369c.m10720h(j, obj2), j, obj);
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29195m(obj, j, AbstractC10826ek2.f44369c.m10721i(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29194l(AbstractC10826ek2.f44369c.m10720h(j, obj2), j, obj);
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m16773s(i, obj2)) {
                        AbstractC10336bk2 abstractC10336bk23 = AbstractC10826ek2.f44369c;
                        abstractC10336bk23.mo8008l(obj, j, abstractC10336bk23.mo8004d(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29196n(obj, j, AbstractC10826ek2.f44369c.m10722j(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m16777x(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29196n(obj, j, AbstractC10826ek2.f44369c.m10722j(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29194l(AbstractC10826ek2.f44369c.m10720h(j, obj2), j, obj);
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29194l(AbstractC10826ek2.f44369c.m10720h(j, obj2), j, obj);
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29194l(AbstractC10826ek2.f44369c.m10720h(j, obj2), j, obj);
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29195m(obj, j, AbstractC10826ek2.f44369c.m10721i(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29194l(AbstractC10826ek2.f44369c.m10720h(j, obj2), j, obj);
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m16773s(i, obj2)) {
                        AbstractC10826ek2.m29195m(obj, j, AbstractC10826ek2.f44369c.m10721i(j, obj2));
                        m16751P(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m16777x(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                case 42:
                case 43:
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                case SDK_INIT_API_VALUE:
                case AD_START_EVENT_VALUE:
                case AD_CLICK_EVENT_VALUE:
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    this.f27440k.mo9262b(obj, j, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = AbstractC3090i.f27446a;
                    AbstractC10336bk2 abstractC10336bk24 = AbstractC10826ek2.f44369c;
                    Object m10722j = abstractC10336bk24.m10722j(j, obj);
                    Object m10722j2 = abstractC10336bk24.m10722j(j, obj2);
                    this.f27442m.getClass();
                    AbstractC10826ek2.m29196n(obj, j, TV0.m7006a(m10722j, m10722j2));
                    obj3 = obj;
                    break;
                case AD_REWARD_USER_VALUE:
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                case AD_VISIBILITY_VALUE:
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (m16775v(i2, i, obj2)) {
                        AbstractC10826ek2.m29196n(obj, j, AbstractC10826ek2.f44369c.m10722j(j, obj2));
                        m16752Q(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    m16778y(i, obj, obj2);
                    obj3 = obj;
                    break;
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                case 62:
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                case 64:
                case 65:
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (m16775v(i2, i, obj2)) {
                        AbstractC10826ek2.m29196n(obj, j, AbstractC10826ek2.f44369c.m10722j(j, obj2));
                        m16752Q(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    m16778y(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: c */
    public final void mo16760c(Object obj) {
        if (m16741u(obj)) {
            if (obj instanceof AbstractC3086e) {
                AbstractC3086e abstractC3086e = (AbstractC3086e) obj;
                abstractC3086e.clearMemoizedSerializedSize();
                abstractC3086e.clearMemoizedHashCode();
                abstractC3086e.markImmutable();
            }
            int[] iArr = this.f27430a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int m16756V = m16756V(i);
                long j = 1048575 & m16756V;
                int m16737U = m16737U(m16756V);
                if (m16737U != 9) {
                    if (m16737U != 60 && m16737U != 68) {
                        switch (m16737U) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                            case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                            case 42:
                            case 43:
                            case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                            case SDK_INIT_API_VALUE:
                            case AD_START_EVENT_VALUE:
                            case AD_CLICK_EVENT_VALUE:
                            case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                            case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                                this.f27440k.mo9261a(j, obj);
                                break;
                            case 50:
                                Unsafe unsafe = f27429o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f27442m.getClass();
                                    ((QV0) object).f12503a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (m16775v(iArr[i], i, obj)) {
                        m16772q(i).mo16760c(f27429o.getObject(obj, j));
                    }
                }
                if (m16773s(i, obj)) {
                    m16772q(i).mo16760c(f27429o.getObject(obj, j));
                }
            }
            ((C3094m) this.f27441l).getClass();
            C3093l c3093l = ((AbstractC3086e) obj).unknownFields;
            if (c3093l.f27454e) {
                c3093l.f27454e = false;
            }
        }
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: d */
    public final boolean mo16761d(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.f27437h) {
            int i7 = this.f27436g[i6];
            int[] iArr = this.f27430a;
            int i8 = iArr[i7];
            int m16756V = m16756V(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = f27429o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & m16756V) == 0 || m16774t(obj, i2, i, i3, i11)) {
                int m16737U = m16737U(m16756V);
                if (m16737U == 9 || m16737U == 17) {
                    if (m16774t(obj, i2, i, i3, i11)) {
                        if (!m16772q(i2).mo16761d(AbstractC10826ek2.f44369c.m10722j(m16756V & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (m16737U != 27) {
                        if (m16737U == 60 || m16737U == 68) {
                            if (m16775v(i8, i2, obj)) {
                                if (!m16772q(i2).mo16761d(AbstractC10826ek2.f44369c.m10722j(m16756V & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (m16737U != 49) {
                            if (m16737U != 50) {
                                continue;
                            } else {
                                Object m10722j = AbstractC10826ek2.f44369c.m10722j(m16756V & 1048575, obj);
                                this.f27442m.getClass();
                                QV0 qv0 = (QV0) m10722j;
                                if (!qv0.isEmpty() && ((Au2) ((KV0) m16771p(i2)).f7987a.f50021c).f658a == Du2.MESSAGE) {
                                    InterfaceC12399oM1 interfaceC12399oM1 = null;
                                    for (Object obj2 : qv0.values()) {
                                        if (interfaceC12399oM1 == null) {
                                            interfaceC12399oM1 = C9991Yu1.f18909c.m8727a(obj2.getClass());
                                        }
                                        if (!interfaceC12399oM1.mo16761d(obj2)) {
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) AbstractC10826ek2.f44369c.m10722j(m16756V & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC12399oM1 m16772q = m16772q(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m16772q.mo16761d(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: e */
    public final void mo16762e(Object obj, Q71 q71) {
        q71.getClass();
        m16757W(obj, q71);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        r4 = (com.google.protobuf.C3093l) r4;
        r0 = (com.google.protobuf.AbstractC3086e) r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0777 A[LOOP:2: B:45:0x0775->B:46:0x0777, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0742 A[Catch: all -> 0x00fa, TryCatch #10 {all -> 0x00fa, blocks: (B:53:0x00e5, B:57:0x073d, B:59:0x0742, B:60:0x0747, B:72:0x0101, B:73:0x0119, B:74:0x0131, B:75:0x014a, B:76:0x0163, B:78:0x0173, B:81:0x017a, B:82:0x0183, B:83:0x0191, B:84:0x01a9, B:85:0x01b8, B:86:0x01ce, B:87:0x01d6, B:88:0x01ee, B:89:0x0208, B:90:0x0222, B:91:0x023b, B:92:0x0254, B:93:0x026d, B:94:0x0287, B:97:0x02a2, B:119:0x02e6, B:123:0x02f1, B:124:0x0300, B:125:0x030f, B:177:0x044f, B:180:0x0458, B:183:0x046d, B:197:0x048f, B:200:0x0497, B:201:0x04aa, B:202:0x04bd, B:203:0x04d0, B:204:0x04e3, B:205:0x04f6, B:206:0x0509, B:207:0x051c, B:208:0x052f, B:209:0x054a, B:210:0x0566, B:211:0x0582, B:212:0x059e, B:213:0x05ba, B:215:0x05d2, B:218:0x05d9, B:219:0x05e0, B:220:0x05eb, B:221:0x0606, B:222:0x061c, B:223:0x0637, B:224:0x0645, B:225:0x0663, B:226:0x0680, B:227:0x069d, B:228:0x06b9, B:229:0x06d5, B:230:0x06f1, B:231:0x0710, B:233:0x0725, B:237:0x0730), top: B:52:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x074d A[SYNTHETIC] */
    @Override // p000.InterfaceC12399oM1
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo16763f(java.lang.Object r19, com.google.protobuf.C3085d r20, p000.W40 r21) {
        /*
            Method dump skipped, instructions count: 2086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3088g.mo16763f(java.lang.Object, com.google.protobuf.d, W40):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        r3 = r8 + r3;
     */
    @Override // p000.InterfaceC12399oM1
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo16764g(com.google.protobuf.AbstractC3086e r12) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3088g.mo16764g(com.google.protobuf.e):int");
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: h */
    public final int mo16765h(AbstractC3086e abstractC3086e) {
        int i;
        int m31827Q0;
        int m31827Q02;
        int m31827Q03;
        int m31829S0;
        int m31827Q04;
        int m31825O0;
        int m31827Q05;
        int m31827Q06;
        int m31823M0;
        int m31827Q07;
        int serializedSize;
        int m16783c;
        int m31827Q08;
        int size;
        int m16789i;
        int m31827Q09;
        int m31827Q010;
        int size2;
        int m31827Q011;
        int m31828R0;
        int i2;
        int i3;
        int m31827Q012;
        int m31828R02;
        C3088g c3088g = this;
        AbstractC3086e abstractC3086e2 = abstractC3086e;
        Unsafe unsafe = f27429o;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = c3088g.f27430a;
            if (i5 >= iArr.length) {
                ((C3094m) c3088g.f27441l).getClass();
                return abstractC3086e2.unknownFields.m16818c() + i7;
            }
            int m16756V = c3088g.m16756V(i5);
            int m16737U = m16737U(m16756V);
            int i8 = iArr[i5];
            int i9 = iArr[i5 + 2];
            int i10 = i9 & 1048575;
            if (m16737U <= 17) {
                if (i10 != i4) {
                    i6 = i10 == 1048575 ? 0 : unsafe.getInt(abstractC3086e2, i10);
                    i4 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            long j = m16756V & 1048575;
            if (m16737U >= N60.f9902b.f9906a) {
                int i11 = N60.f9903c.f9906a;
            }
            switch (m16737U) {
                case 0:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        m31827Q0 = AbstractC7505jz.m31827Q0(i8);
                        m16783c = m31827Q0 + 8;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        m31827Q02 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q06 = m31827Q02 + 4;
                        i7 += m31827Q06;
                    }
                    c3088g = this;
                    abstractC3086e2 = abstractC3086e;
                    break;
                case 2:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        long j2 = unsafe.getLong(abstractC3086e2, j);
                        m31827Q03 = AbstractC7505jz.m31827Q0(i8);
                        m31829S0 = AbstractC7505jz.m31829S0(j2);
                        i7 += m31829S0 + m31827Q03;
                    }
                    c3088g = this;
                    break;
                case 3:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        long j3 = unsafe.getLong(abstractC3086e2, j);
                        m31827Q03 = AbstractC7505jz.m31827Q0(i8);
                        m31829S0 = AbstractC7505jz.m31829S0(j3);
                        i7 += m31829S0 + m31827Q03;
                    }
                    c3088g = this;
                    break;
                case 4:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        int i12 = unsafe.getInt(abstractC3086e2, j);
                        m31827Q04 = AbstractC7505jz.m31827Q0(i8);
                        m31825O0 = AbstractC7505jz.m31825O0(i12);
                        m31823M0 = m31825O0 + m31827Q04;
                        i7 += m31823M0;
                    }
                    c3088g = this;
                    break;
                case 5:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        m31827Q05 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q06 = m31827Q05 + 8;
                        i7 += m31827Q06;
                    }
                    c3088g = this;
                    abstractC3086e2 = abstractC3086e;
                    break;
                case 6:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        m31827Q02 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q06 = m31827Q02 + 4;
                        i7 += m31827Q06;
                    }
                    c3088g = this;
                    abstractC3086e2 = abstractC3086e;
                    break;
                case 7:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        m31827Q06 = AbstractC7505jz.m31827Q0(i8) + 1;
                        i7 += m31827Q06;
                    }
                    c3088g = this;
                    abstractC3086e2 = abstractC3086e;
                    break;
                case 8:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        Object object = unsafe.getObject(abstractC3086e2, j);
                        i7 = (object instanceof AbstractC8264us ? AbstractC7505jz.m31823M0(i8, (AbstractC8264us) object) : AbstractC7505jz.m31826P0((String) object) + AbstractC7505jz.m31827Q0(i8)) + i7;
                    }
                    c3088g = this;
                    break;
                case 9:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        Object object2 = unsafe.getObject(abstractC3086e2, j);
                        InterfaceC12399oM1 m16772q = c3088g.m16772q(i5);
                        Class cls = AbstractC3090i.f27446a;
                        int m31827Q013 = AbstractC7505jz.m31827Q0(i8);
                        int serializedSize2 = ((AbstractC0265E1) ((ZZ0) object2)).getSerializedSize(m16772q);
                        i7 += AbstractC7505jz.m31828R0(serializedSize2) + serializedSize2 + m31827Q013;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        m31823M0 = AbstractC7505jz.m31823M0(i8, (AbstractC8264us) unsafe.getObject(abstractC3086e2, j));
                        i7 += m31823M0;
                    }
                    c3088g = this;
                    break;
                case 11:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        int i13 = unsafe.getInt(abstractC3086e2, j);
                        m31827Q04 = AbstractC7505jz.m31827Q0(i8);
                        m31825O0 = AbstractC7505jz.m31828R0(i13);
                        m31823M0 = m31825O0 + m31827Q04;
                        i7 += m31823M0;
                    }
                    c3088g = this;
                    break;
                case 12:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        int i14 = unsafe.getInt(abstractC3086e2, j);
                        m31827Q04 = AbstractC7505jz.m31827Q0(i8);
                        m31825O0 = AbstractC7505jz.m31825O0(i14);
                        m31823M0 = m31825O0 + m31827Q04;
                        i7 += m31823M0;
                    }
                    c3088g = this;
                    break;
                case 13:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        m31827Q02 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q06 = m31827Q02 + 4;
                        i7 += m31827Q06;
                    }
                    c3088g = this;
                    abstractC3086e2 = abstractC3086e;
                    break;
                case 14:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        m31827Q05 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q06 = m31827Q05 + 8;
                        i7 += m31827Q06;
                    }
                    c3088g = this;
                    abstractC3086e2 = abstractC3086e;
                    break;
                case 15:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        int i15 = unsafe.getInt(abstractC3086e2, j);
                        m31827Q04 = AbstractC7505jz.m31827Q0(i8);
                        m31825O0 = AbstractC7505jz.m31828R0((i15 >> 31) ^ (i15 << 1));
                        m31823M0 = m31825O0 + m31827Q04;
                        i7 += m31823M0;
                    }
                    c3088g = this;
                    break;
                case 16:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        long j4 = unsafe.getLong(abstractC3086e2, j);
                        m31827Q03 = AbstractC7505jz.m31827Q0(i8);
                        m31829S0 = AbstractC7505jz.m31829S0((j4 << 1) ^ (j4 >> 63));
                        i7 += m31829S0 + m31827Q03;
                    }
                    c3088g = this;
                    break;
                case 17:
                    if (c3088g.m16774t(abstractC3086e2, i5, i4, i6, i)) {
                        ZZ0 zz0 = (ZZ0) unsafe.getObject(abstractC3086e2, j);
                        InterfaceC12399oM1 m16772q2 = c3088g.m16772q(i5);
                        m31827Q07 = AbstractC7505jz.m31827Q0(i8) * 2;
                        serializedSize = ((AbstractC0265E1) zz0).getSerializedSize(m16772q2);
                        m16783c = serializedSize + m31827Q07;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    m16783c = AbstractC3090i.m16783c(i8, (List) unsafe.getObject(abstractC3086e2, j));
                    i7 += m16783c;
                    break;
                case 19:
                    m16783c = AbstractC3090i.m16782b(i8, (List) unsafe.getObject(abstractC3086e2, j));
                    i7 += m16783c;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls2 = AbstractC3090i.f27446a;
                    if (list.size() != 0) {
                        m31827Q08 = (AbstractC7505jz.m31827Q0(i8) * list.size()) + AbstractC3090i.m16785e(list);
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls3 = AbstractC3090i.f27446a;
                    size = list2.size();
                    if (size != 0) {
                        m16789i = AbstractC3090i.m16789i(list2);
                        m31827Q09 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q08 = (m31827Q09 * size) + m16789i;
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls4 = AbstractC3090i.f27446a;
                    size = list3.size();
                    if (size != 0) {
                        m16789i = AbstractC3090i.m16784d(list3);
                        m31827Q09 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q08 = (m31827Q09 * size) + m16789i;
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 23:
                    m16783c = AbstractC3090i.m16783c(i8, (List) unsafe.getObject(abstractC3086e2, j));
                    i7 += m16783c;
                    break;
                case 24:
                    m16783c = AbstractC3090i.m16782b(i8, (List) unsafe.getObject(abstractC3086e2, j));
                    i7 += m16783c;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls5 = AbstractC3090i.f27446a;
                    int size3 = list4.size();
                    i7 += size3 == 0 ? 0 : (AbstractC7505jz.m31827Q0(i8) + 1) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls6 = AbstractC3090i.f27446a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        m31827Q08 = AbstractC7505jz.m31827Q0(i8) * size4;
                        if (list5 instanceof KM0) {
                            KM0 km0 = (KM0) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object mo2567i = km0.mo2567i(i16);
                                m31827Q08 = (mo2567i instanceof AbstractC8264us ? AbstractC7505jz.m31824N0((AbstractC8264us) mo2567i) : AbstractC7505jz.m31826P0((String) mo2567i)) + m31827Q08;
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                m31827Q08 = (obj instanceof AbstractC8264us ? AbstractC7505jz.m31824N0((AbstractC8264us) obj) : AbstractC7505jz.m31826P0((String) obj)) + m31827Q08;
                            }
                        }
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractC3086e2, j);
                    InterfaceC12399oM1 m16772q3 = c3088g.m16772q(i5);
                    Class cls7 = AbstractC3090i.f27446a;
                    int size5 = list6.size();
                    if (size5 != 0) {
                        m31827Q010 = AbstractC7505jz.m31827Q0(i8) * size5;
                        for (int i18 = 0; i18 < size5; i18++) {
                            int serializedSize3 = ((AbstractC0265E1) ((ZZ0) list6.get(i18))).getSerializedSize(m16772q3);
                            m31827Q010 += AbstractC7505jz.m31828R0(serializedSize3) + serializedSize3;
                        }
                        i7 += m31827Q010;
                        break;
                    }
                    m31827Q010 = 0;
                    i7 += m31827Q010;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls8 = AbstractC3090i.f27446a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        m31827Q08 = AbstractC7505jz.m31827Q0(i8) * size6;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            m31827Q08 += AbstractC7505jz.m31824N0((AbstractC8264us) list7.get(i19));
                        }
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls9 = AbstractC3090i.f27446a;
                    size = list8.size();
                    if (size != 0) {
                        m16789i = AbstractC3090i.m16788h(list8);
                        m31827Q09 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q08 = (m31827Q09 * size) + m16789i;
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls10 = AbstractC3090i.f27446a;
                    size = list9.size();
                    if (size != 0) {
                        m16789i = AbstractC3090i.m16781a(list9);
                        m31827Q09 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q08 = (m31827Q09 * size) + m16789i;
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 31:
                    m16783c = AbstractC3090i.m16782b(i8, (List) unsafe.getObject(abstractC3086e2, j));
                    i7 += m16783c;
                    break;
                case 32:
                    m16783c = AbstractC3090i.m16783c(i8, (List) unsafe.getObject(abstractC3086e2, j));
                    i7 += m16783c;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls11 = AbstractC3090i.f27446a;
                    size = list10.size();
                    if (size != 0) {
                        m16789i = AbstractC3090i.m16786f(list10);
                        m31827Q09 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q08 = (m31827Q09 * size) + m16789i;
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls12 = AbstractC3090i.f27446a;
                    size = list11.size();
                    if (size != 0) {
                        m16789i = AbstractC3090i.m16787g(list11);
                        m31827Q09 = AbstractC7505jz.m31827Q0(i8);
                        m31827Q08 = (m31827Q09 * size) + m16789i;
                        i7 += m31827Q08;
                        break;
                    }
                    m31827Q08 = 0;
                    i7 += m31827Q08;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls13 = AbstractC3090i.f27446a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls14 = AbstractC3090i.f27446a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    size2 = AbstractC3090i.m16785e((List) unsafe.getObject(abstractC3086e2, j));
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    size2 = AbstractC3090i.m16789i((List) unsafe.getObject(abstractC3086e2, j));
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    size2 = AbstractC3090i.m16784d((List) unsafe.getObject(abstractC3086e2, j));
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    List list14 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls15 = AbstractC3090i.f27446a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    List list15 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls16 = AbstractC3090i.f27446a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls17 = AbstractC3090i.f27446a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    size2 = AbstractC3090i.m16788h((List) unsafe.getObject(abstractC3086e2, j));
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    size2 = AbstractC3090i.m16781a((List) unsafe.getObject(abstractC3086e2, j));
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case SDK_INIT_API_VALUE:
                    List list17 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls18 = AbstractC3090i.f27446a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case AD_START_EVENT_VALUE:
                    List list18 = (List) unsafe.getObject(abstractC3086e2, j);
                    Class cls19 = AbstractC3090i.f27446a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case AD_CLICK_EVENT_VALUE:
                    size2 = AbstractC3090i.m16786f((List) unsafe.getObject(abstractC3086e2, j));
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    size2 = AbstractC3090i.m16787g((List) unsafe.getObject(abstractC3086e2, j));
                    if (size2 > 0) {
                        m31827Q011 = AbstractC7505jz.m31827Q0(i8);
                        m31828R0 = AbstractC7505jz.m31828R0(size2);
                        i2 = m31828R0 + m31827Q011;
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    List list19 = (List) unsafe.getObject(abstractC3086e2, j);
                    InterfaceC12399oM1 m16772q4 = c3088g.m16772q(i5);
                    Class cls20 = AbstractC3090i.f27446a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                        for (int i20 = 0; i20 < size7; i20++) {
                            i3 += ((AbstractC0265E1) ((ZZ0) list19.get(i20))).getSerializedSize(m16772q4) + (AbstractC7505jz.m31827Q0(i8) * 2);
                        }
                    }
                    i7 += i3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC3086e2, j);
                    Object m16771p = c3088g.m16771p(i5);
                    c3088g.f27442m.getClass();
                    QV0 qv0 = (QV0) object3;
                    KV0 kv0 = (KV0) m16771p;
                    if (!qv0.isEmpty()) {
                        m31827Q010 = 0;
                        for (Map.Entry entry : qv0.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            kv0.getClass();
                            int m31827Q014 = AbstractC7505jz.m31827Q0(i8);
                            int m4138a = KV0.m4138a(kv0.f7987a, key, value);
                            m31827Q010 += AbstractC7505jz.m31828R0(m4138a) + m4138a + m31827Q014;
                        }
                        i7 += m31827Q010;
                        break;
                    }
                    m31827Q010 = 0;
                    i7 += m31827Q010;
                case AD_REWARD_USER_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m31827Q0 = AbstractC7505jz.m31827Q0(i8);
                        m16783c = m31827Q0 + 8;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m31827Q012 = AbstractC7505jz.m31827Q0(i8);
                        m16783c = m31827Q012 + 4;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        long m16735F = m16735F(j, abstractC3086e2);
                        size2 = AbstractC7505jz.m31827Q0(i8);
                        i2 = AbstractC7505jz.m31829S0(m16735F);
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        long m16735F2 = m16735F(j, abstractC3086e2);
                        size2 = AbstractC7505jz.m31827Q0(i8);
                        i2 = AbstractC7505jz.m31829S0(m16735F2);
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        int m16734E = m16734E(j, abstractC3086e2);
                        m31827Q07 = AbstractC7505jz.m31827Q0(i8);
                        serializedSize = AbstractC7505jz.m31825O0(m16734E);
                        m16783c = serializedSize + m31827Q07;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m31827Q0 = AbstractC7505jz.m31827Q0(i8);
                        m16783c = m31827Q0 + 8;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m31827Q012 = AbstractC7505jz.m31827Q0(i8);
                        m16783c = m31827Q012 + 4;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m16783c = AbstractC7505jz.m31827Q0(i8) + 1;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        Object object4 = unsafe.getObject(abstractC3086e2, j);
                        i7 = (object4 instanceof AbstractC8264us ? AbstractC7505jz.m31823M0(i8, (AbstractC8264us) object4) : AbstractC7505jz.m31826P0((String) object4) + AbstractC7505jz.m31827Q0(i8)) + i7;
                        break;
                    } else {
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        Object object5 = unsafe.getObject(abstractC3086e2, j);
                        InterfaceC12399oM1 m16772q5 = c3088g.m16772q(i5);
                        Class cls21 = AbstractC3090i.f27446a;
                        int m31827Q015 = AbstractC7505jz.m31827Q0(i8);
                        int serializedSize4 = ((AbstractC0265E1) ((ZZ0) object5)).getSerializedSize(m16772q5);
                        m31828R02 = AbstractC7505jz.m31828R0(serializedSize4) + serializedSize4 + m31827Q015;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m16783c = AbstractC7505jz.m31823M0(i8, (AbstractC8264us) unsafe.getObject(abstractC3086e2, j));
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        int m16734E2 = m16734E(j, abstractC3086e2);
                        m31827Q07 = AbstractC7505jz.m31827Q0(i8);
                        serializedSize = AbstractC7505jz.m31828R0(m16734E2);
                        m16783c = serializedSize + m31827Q07;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        int m16734E3 = m16734E(j, abstractC3086e2);
                        m31827Q07 = AbstractC7505jz.m31827Q0(i8);
                        serializedSize = AbstractC7505jz.m31825O0(m16734E3);
                        m16783c = serializedSize + m31827Q07;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m31827Q012 = AbstractC7505jz.m31827Q0(i8);
                        m16783c = m31827Q012 + 4;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m31827Q0 = AbstractC7505jz.m31827Q0(i8);
                        m16783c = m31827Q0 + 8;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        int m16734E4 = m16734E(j, abstractC3086e2);
                        m31827Q07 = AbstractC7505jz.m31827Q0(i8);
                        serializedSize = AbstractC7505jz.m31828R0((m16734E4 >> 31) ^ (m16734E4 << 1));
                        m16783c = serializedSize + m31827Q07;
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        long m16735F3 = m16735F(j, abstractC3086e2);
                        size2 = AbstractC7505jz.m31827Q0(i8);
                        i2 = AbstractC7505jz.m31829S0((m16735F3 << 1) ^ (m16735F3 >> 63));
                        m31828R02 = i2 + size2;
                        i7 += m31828R02;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (c3088g.m16775v(i8, i5, abstractC3086e2)) {
                        m16783c = ((AbstractC0265E1) ((ZZ0) unsafe.getObject(abstractC3086e2, j))).getSerializedSize(c3088g.m16772q(i5)) + (AbstractC7505jz.m31827Q0(i8) * 2);
                        i7 += m16783c;
                        break;
                    } else {
                        break;
                    }
            }
            i5 += 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (com.google.protobuf.AbstractC3090i.m16792l(r5.m10722j(r7, r12), r5.m10722j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.m10721i(r7, r12) == r5.m10721i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.m10720h(r7, r12) == r5.m10720h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.m10721i(r7, r12) == r5.m10721i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.m10720h(r7, r12) == r5.m10720h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.m10720h(r7, r12) == r5.m10720h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.m10720h(r7, r12) == r5.m10720h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (com.google.protobuf.AbstractC3090i.m16792l(r5.m10722j(r7, r12), r5.m10722j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (com.google.protobuf.AbstractC3090i.m16792l(r5.m10722j(r7, r12), r5.m10722j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (com.google.protobuf.AbstractC3090i.m16792l(r5.m10722j(r7, r12), r5.m10722j(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.mo8004d(r7, r12) == r5.mo8004d(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.m10720h(r7, r12) == r5.m10720h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.m10721i(r7, r12) == r5.m10721i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.m10720h(r7, r12) == r5.m10720h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.m10721i(r7, r12) == r5.m10721i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.m10721i(r7, r12) == r5.m10721i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.mo8007g(r7, r12)) == java.lang.Float.floatToIntBits(r5.mo8007g(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.mo8006f(r7, r12)) == java.lang.Double.doubleToLongBits(r5.mo8006f(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (com.google.protobuf.AbstractC3090i.m16792l(r9.m10722j(r7, r12), r9.m10722j(r7, r13)) != false) goto L105;
     */
    @Override // p000.InterfaceC12399oM1
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo16766i(com.google.protobuf.AbstractC3086e r12, com.google.protobuf.AbstractC3086e r13) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3088g.mo16766i(com.google.protobuf.e, com.google.protobuf.e):boolean");
    }

    @Override // p000.InterfaceC12399oM1
    /* renamed from: j */
    public final void mo16767j(Object obj, byte[] bArr, int i, int i2, C1114Qh c1114Qh) {
        m16744H(obj, bArr, i, i2, 0, c1114Qh);
    }

    /* renamed from: k */
    public final boolean m16768k(AbstractC3086e abstractC3086e, AbstractC3086e abstractC3086e2, int i) {
        return m16773s(i, abstractC3086e) == m16773s(i, abstractC3086e2);
    }

    /* renamed from: n */
    public final Object m16769n(Object obj, int i, Object obj2, AbstractC3092k abstractC3092k, Object obj3) {
        InterfaceC10703dy0 m16770o;
        int i2 = this.f27430a[i];
        Object m10722j = AbstractC10826ek2.f44369c.m10722j(m16756V(i) & 1048575, obj);
        if (m10722j == null || (m16770o = m16770o(i)) == null) {
            return obj2;
        }
        this.f27442m.getClass();
        C7473jU c7473jU = ((KV0) m16771p(i)).f7987a;
        Iterator it = ((QV0) m10722j).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!m16770o.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = abstractC3092k.mo16813a(obj3);
                }
                int m4138a = KV0.m4138a(c7473jU, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[m4138a];
                Logger logger = AbstractC7505jz.f50510j;
                C6598fz c6598fz = new C6598fz(bArr, m4138a);
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    J60.m3738e(c6598fz, (Au2) c7473jU.f50020b, 1, key);
                    J60.m3738e(c6598fz, (Au2) c7473jU.f50021c, 2, value);
                    if (c6598fz.m29676o1() != 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    C8065rs c8065rs = new C8065rs(bArr);
                    ((C3094m) abstractC3092k).getClass();
                    ((C3093l) obj2).m16820f((i2 << 3) | 2, c8065rs);
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    /* renamed from: o */
    public final InterfaceC10703dy0 m16770o(int i) {
        return (InterfaceC10703dy0) this.f27431b[GD0.m2520b(i, 3, 2, 1)];
    }

    /* renamed from: p */
    public final Object m16771p(int i) {
        return this.f27431b[(i / 3) * 2];
    }

    /* renamed from: q */
    public final InterfaceC12399oM1 m16772q(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.f27431b;
        InterfaceC12399oM1 interfaceC12399oM1 = (InterfaceC12399oM1) objArr[i2];
        if (interfaceC12399oM1 != null) {
            return interfaceC12399oM1;
        }
        InterfaceC12399oM1 m8727a = C9991Yu1.f18909c.m8727a((Class) objArr[i2 + 1]);
        objArr[i2] = m8727a;
        return m8727a;
    }

    /* renamed from: s */
    public final boolean m16773s(int i, Object obj) {
        int i2 = this.f27430a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int m16756V = m16756V(i);
            long j2 = m16756V & 1048575;
            switch (m16737U(m16756V)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC10826ek2.f44369c.mo8006f(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC10826ek2.f44369c.mo8007g(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC10826ek2.f44369c.m10721i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC10826ek2.f44369c.m10721i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC10826ek2.f44369c.m10720h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC10826ek2.f44369c.m10721i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC10826ek2.f44369c.m10720h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC10826ek2.f44369c.mo8004d(j2, obj);
                case 8:
                    Object m10722j = AbstractC10826ek2.f44369c.m10722j(j2, obj);
                    if (m10722j instanceof String) {
                        return !((String) m10722j).isEmpty();
                    }
                    if (m10722j instanceof AbstractC8264us) {
                        return !AbstractC8264us.f58684b.equals(m10722j);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (AbstractC10826ek2.f44369c.m10722j(j2, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC8264us.f58684b.equals(AbstractC10826ek2.f44369c.m10722j(j2, obj));
                case 11:
                    if (AbstractC10826ek2.f44369c.m10720h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC10826ek2.f44369c.m10720h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC10826ek2.f44369c.m10720h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC10826ek2.f44369c.m10721i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC10826ek2.f44369c.m10720h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC10826ek2.f44369c.m10721i(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC10826ek2.f44369c.m10722j(j2, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i2 >>> 20)) & AbstractC10826ek2.f44369c.m10720h(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: t */
    public final boolean m16774t(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? m16773s(i, obj) : (i3 & i4) != 0;
    }

    /* renamed from: v */
    public final boolean m16775v(int i, int i2, Object obj) {
        return AbstractC10826ek2.f44369c.m10720h((long) (this.f27430a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r10.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        r0.mo16662h(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        return;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m16776w(java.lang.Object r9, int r10, java.lang.Object r11, p000.W40 r12, com.google.protobuf.C3085d r13) {
        /*
            r8 = this;
            int r10 = r8.m16756V(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            bk2 r10 = p000.AbstractC10826ek2.f44369c
            java.lang.Object r10 = r10.m10722j(r0, r9)
            TV0 r2 = r8.f27442m
            if (r10 != 0) goto L20
            r2.getClass()
            QV0 r10 = p000.QV0.f12502b
            QV0 r10 = r10.m6048c()
            p000.AbstractC10826ek2.m29196n(r9, r0, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            QV0 r3 = (p000.QV0) r3
            boolean r3 = r3.f12503a
            if (r3 != 0) goto L37
            QV0 r3 = p000.QV0.f12502b
            QV0 r3 = r3.m6048c()
            p000.TV0.m7006a(r3, r10)
            p000.AbstractC10826ek2.m29196n(r9, r0, r3)
            r10 = r3
        L37:
            r2.getClass()
            QV0 r10 = (p000.QV0) r10
            KV0 r11 = (p000.KV0) r11
            jU r9 = r11.f7987a
            r11 = 2
            r13.m16723w(r11)
            dz r0 = r13.f27423a
            int r1 = r0.mo16649A()
            int r1 = r0.mo16663i(r1)
            java.lang.Object r2 = r9.f50022d
            java.lang.String r3 = ""
            r4 = r2
        L53:
            int r5 = r13.m16701a()     // Catch: java.lang.Throwable -> L77
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9d
            boolean r6 = r0.mo16661e()     // Catch: java.lang.Throwable -> L77
            if (r6 == 0) goto L63
            goto L9d
        L63:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L79
            boolean r5 = r13.m16724x()     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            if (r5 == 0) goto L71
            goto L53
        L71:
            com.google.protobuf.InvalidProtocolBufferException r5 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            throw r5     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
        L77:
            r9 = move-exception
            goto La4
        L79:
            java.lang.Object r5 = r9.f50021c     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            Au2 r5 = (p000.Au2) r5     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            java.lang.Class r6 = r2.getClass()     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            java.lang.Object r4 = r13.m16709i(r5, r6, r12)     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            goto L53
        L86:
            java.lang.Object r5 = r9.f50020b     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            Au2 r5 = (p000.Au2) r5     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            r6 = 0
            java.lang.Object r3 = r13.m16709i(r5, r6, r6)     // Catch: java.lang.Throwable -> L77 com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L90
            goto L53
        L90:
            boolean r5 = r13.m16724x()     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L97
            goto L53
        L97:
            com.google.protobuf.InvalidProtocolBufferException r9 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L77
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L77
            throw r9     // Catch: java.lang.Throwable -> L77
        L9d:
            r10.put(r3, r4)     // Catch: java.lang.Throwable -> L77
            r0.mo16662h(r1)
            return
        La4:
            r0.mo16662h(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C3088g.m16776w(java.lang.Object, int, java.lang.Object, W40, com.google.protobuf.d):void");
    }

    /* renamed from: x */
    public final void m16777x(int i, Object obj, Object obj2) {
        if (m16773s(i, obj2)) {
            long m16756V = m16756V(i) & 1048575;
            Unsafe unsafe = f27429o;
            Object object = unsafe.getObject(obj2, m16756V);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f27430a[i] + " is present but null: " + obj2);
            }
            InterfaceC12399oM1 m16772q = m16772q(i);
            if (!m16773s(i, obj)) {
                if (m16741u(object)) {
                    Object mo16758a = m16772q.mo16758a();
                    m16772q.mo16759b(mo16758a, object);
                    unsafe.putObject(obj, m16756V, mo16758a);
                } else {
                    unsafe.putObject(obj, m16756V, object);
                }
                m16751P(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m16756V);
            if (!m16741u(object2)) {
                Object mo16758a2 = m16772q.mo16758a();
                m16772q.mo16759b(mo16758a2, object2);
                unsafe.putObject(obj, m16756V, mo16758a2);
                object2 = mo16758a2;
            }
            m16772q.mo16759b(object2, object);
        }
    }

    /* renamed from: y */
    public final void m16778y(int i, Object obj, Object obj2) {
        int[] iArr = this.f27430a;
        int i2 = iArr[i];
        if (m16775v(i2, i, obj2)) {
            long m16756V = m16756V(i) & 1048575;
            Unsafe unsafe = f27429o;
            Object object = unsafe.getObject(obj2, m16756V);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            InterfaceC12399oM1 m16772q = m16772q(i);
            if (!m16775v(i2, i, obj)) {
                if (m16741u(object)) {
                    Object mo16758a = m16772q.mo16758a();
                    m16772q.mo16759b(mo16758a, object);
                    unsafe.putObject(obj, m16756V, mo16758a);
                } else {
                    unsafe.putObject(obj, m16756V, object);
                }
                m16752Q(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m16756V);
            if (!m16741u(object2)) {
                Object mo16758a2 = m16772q.mo16758a();
                m16772q.mo16759b(mo16758a2, object2);
                unsafe.putObject(obj, m16756V, mo16758a2);
                object2 = mo16758a2;
            }
            m16772q.mo16759b(object2, object);
        }
    }

    /* renamed from: z */
    public final Object m16779z(int i, Object obj) {
        InterfaceC12399oM1 m16772q = m16772q(i);
        long m16756V = m16756V(i) & 1048575;
        if (!m16773s(i, obj)) {
            return m16772q.mo16758a();
        }
        Object object = f27429o.getObject(obj, m16756V);
        if (m16741u(object)) {
            return object;
        }
        Object mo16758a = m16772q.mo16758a();
        if (object != null) {
            m16772q.mo16759b(mo16758a, object);
        }
        return mo16758a;
    }
}
