package androidx.glance.appwidget.protobuf;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import p000.AbstractC0804Lz;
import p000.AbstractC10173ak2;
import p000.AbstractC10663dk2;
import p000.AbstractC10935fP0;
import p000.AbstractC6401cz;
import p000.AbstractC8323vk;
import p000.C11519iy1;
import p000.C6664gz;
import p000.C7985qs;
import p000.C9937Xu1;
import p000.D81;
import p000.GD0;
import p000.InterfaceC12234nM1;
import p000.K71;
import p000.M60;
import p000.PV0;
import p000.SV0;
import p000.V40;
import p000.Z40;
import sun.misc.Unsafe;

/* renamed from: androidx.glance.appwidget.protobuf.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1840g implements InterfaceC12234nM1 {

    /* renamed from: o */
    public static final int[] f21116o = new int[0];

    /* renamed from: p */
    public static final Unsafe f21117p = AbstractC10663dk2.m28876j();

    /* renamed from: a */
    public final int[] f21118a;

    /* renamed from: b */
    public final Object[] f21119b;

    /* renamed from: c */
    public final int f21120c;

    /* renamed from: d */
    public final int f21121d;

    /* renamed from: e */
    public final AbstractC1834a f21122e;

    /* renamed from: f */
    public final boolean f21123f;

    /* renamed from: g */
    public final boolean f21124g;

    /* renamed from: h */
    public final int[] f21125h;

    /* renamed from: i */
    public final int f21126i;

    /* renamed from: j */
    public final int f21127j;

    /* renamed from: k */
    public final D81 f21128k;

    /* renamed from: l */
    public final AbstractC10935fP0 f21129l;

    /* renamed from: m */
    public final AbstractC1843j f21130m;

    /* renamed from: n */
    public final SV0 f21131n;

    public C1840g(int[] iArr, Object[] objArr, int i, int i2, AbstractC1834a abstractC1834a, boolean z, int[] iArr2, int i3, int i4, D81 d81, AbstractC10935fP0 abstractC10935fP0, AbstractC1843j abstractC1843j, Z40 z40, SV0 sv0) {
        this.f21118a = iArr;
        this.f21119b = objArr;
        this.f21120c = i;
        this.f21121d = i2;
        this.f21123f = abstractC1834a instanceof AbstractC1838e;
        this.f21124g = z;
        this.f21125h = iArr2;
        this.f21126i = i3;
        this.f21127j = i4;
        this.f21128k = d81;
        this.f21129l = abstractC10935fP0;
        this.f21130m = abstractC1843j;
        this.f21122e = abstractC1834a;
        this.f21131n = sv0;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03b6  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.glance.appwidget.protobuf.C1840g m9964A(p000.C11519iy1 r35, p000.D81 r36, p000.AbstractC10935fP0 r37, androidx.glance.appwidget.protobuf.AbstractC1843j r38, p000.Z40 r39, p000.SV0 r40) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.C1840g.m9964A(iy1, D81, fP0, androidx.glance.appwidget.protobuf.j, Z40, SV0):androidx.glance.appwidget.protobuf.g");
    }

    /* renamed from: B */
    public static long m9965B(int i) {
        return i & 1048575;
    }

    /* renamed from: C */
    public static int m9966C(long j, Object obj) {
        return ((Integer) AbstractC10663dk2.f43578c.m9360i(j, obj)).intValue();
    }

    /* renamed from: D */
    public static long m9967D(long j, Object obj) {
        return ((Long) AbstractC10663dk2.f43578c.m9360i(j, obj)).longValue();
    }

    /* renamed from: I */
    public static Field m9968I(Class cls, String str) {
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

    /* renamed from: N */
    public static int m9969N(int i) {
        return (i & 267386880) >>> 20;
    }

    /* renamed from: Q */
    public static void m9970Q(int i, Object obj, K71 k71) {
        if (!(obj instanceof String)) {
            k71.m3998z(i, (C7985qs) obj);
        } else {
            ((C6664gz) k71.f7670b).m29935A0(i, (String) obj);
        }
    }

    /* renamed from: r */
    public static boolean m9971r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1838e) {
            return ((AbstractC1838e) obj).m9957f();
        }
        return true;
    }

    /* renamed from: t */
    public static List m9972t(AbstractC1838e abstractC1838e, long j) {
        return (List) AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e);
    }

    /* renamed from: z */
    public static C1840g m9973z(C11519iy1 c11519iy1, D81 d81, AbstractC10935fP0 abstractC10935fP0, AbstractC1843j abstractC1843j, Z40 z40, SV0 sv0) {
        if (c11519iy1 instanceof C11519iy1) {
            return m9964A(c11519iy1, d81, abstractC10935fP0, abstractC1843j, z40, sv0);
        }
        c11519iy1.getClass();
        throw new ClassCastException();
    }

    /* renamed from: E */
    public final void m9974E(Object obj, long j, C1837d c1837d, InterfaceC12234nM1 interfaceC12234nM1, V40 v40) {
        int mo9642v;
        List mo10648c = this.f21129l.mo10648c(j, obj);
        AbstractC6401cz abstractC6401cz = c1837d.f21111a;
        int i = c1837d.f21112b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.m9905b();
        }
        do {
            AbstractC1838e mo9984a = interfaceC12234nM1.mo9984a();
            c1837d.m9932b(mo9984a, interfaceC12234nM1, v40);
            interfaceC12234nM1.mo9986c(mo9984a);
            mo10648c.add(mo9984a);
            if (abstractC6401cz.mo9624c() || c1837d.f21114d != 0) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == i);
        c1837d.f21114d = mo9642v;
    }

    /* renamed from: F */
    public final void m9975F(Object obj, int i, C1837d c1837d, InterfaceC12234nM1 interfaceC12234nM1, V40 v40) {
        int mo9642v;
        List mo10648c = this.f21129l.mo10648c(i & 1048575, obj);
        AbstractC6401cz abstractC6401cz = c1837d.f21111a;
        int i2 = c1837d.f21112b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.m9905b();
        }
        do {
            AbstractC1838e mo9984a = interfaceC12234nM1.mo9984a();
            c1837d.m9933c(mo9984a, interfaceC12234nM1, v40);
            interfaceC12234nM1.mo9986c(mo9984a);
            mo10648c.add(mo9984a);
            if (abstractC6401cz.mo9624c() || c1837d.f21114d != 0) {
                return;
            } else {
                mo9642v = abstractC6401cz.mo9642v();
            }
        } while (mo9642v == i2);
        c1837d.f21114d = mo9642v;
    }

    /* renamed from: G */
    public final void m9976G(Object obj, int i, C1837d c1837d) {
        if ((536870912 & i) != 0) {
            c1837d.m9952v(2);
            AbstractC10663dk2.m28882p(obj, i & 1048575, c1837d.f21111a.mo9641u());
        } else if (!this.f21123f) {
            AbstractC10663dk2.m28882p(obj, i & 1048575, c1837d.m9935e());
        } else {
            c1837d.m9952v(2);
            AbstractC10663dk2.m28882p(obj, i & 1048575, c1837d.f21111a.mo9640t());
        }
    }

    /* renamed from: H */
    public final void m9977H(Object obj, int i, C1837d c1837d) {
        int i2 = 536870912 & i;
        AbstractC10935fP0 abstractC10935fP0 = this.f21129l;
        if (i2 != 0) {
            c1837d.m9948r(abstractC10935fP0.mo10648c(i & 1048575, obj), true);
        } else {
            c1837d.m9948r(abstractC10935fP0.mo10648c(i & 1048575, obj), false);
        }
    }

    /* renamed from: J */
    public final void m9978J(int i, Object obj) {
        int i2 = this.f21118a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        AbstractC10663dk2.m28880n((1 << (i2 >>> 20)) | AbstractC10663dk2.f43578c.m9358g(j, obj), j, obj);
    }

    /* renamed from: K */
    public final void m9979K(int i, int i2, Object obj) {
        AbstractC10663dk2.m28880n(i, this.f21118a[i2 + 2] & 1048575, obj);
    }

    /* renamed from: L */
    public final void m9980L(Object obj, int i, AbstractC1834a abstractC1834a) {
        f21117p.putObject(obj, m9982O(i) & 1048575, abstractC1834a);
        m9978J(i, obj);
    }

    /* renamed from: M */
    public final void m9981M(Object obj, int i, int i2, AbstractC1834a abstractC1834a) {
        f21117p.putObject(obj, m9982O(i2) & 1048575, abstractC1834a);
        m9979K(i, i2, obj);
    }

    /* renamed from: O */
    public final int m9982O(int i) {
        return this.f21118a[i + 1];
    }

    /* renamed from: P */
    public final void m9983P(Object obj, K71 k71) {
        int i;
        int i2;
        int i3;
        int[] iArr = this.f21118a;
        int length = iArr.length;
        Unsafe unsafe = f21117p;
        int i4 = 1048575;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 = i3 + 3) {
            int m9982O = m9982O(i6);
            int i7 = iArr[i6];
            int m9969N = m9969N(m9982O);
            if (m9969N <= 17) {
                int i8 = iArr[i6 + 2];
                i = 1048575;
                int i9 = i8 & 1048575;
                if (i9 != i4) {
                    i5 = unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i = 1048575;
                i2 = 0;
            }
            int i10 = i6;
            long j = m9982O & i;
            switch (m9969N) {
                case 0:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        double mo7735e = AbstractC10663dk2.f43578c.mo7735e(j, obj);
                        C6664gz c6664gz = (C6664gz) k71.f7670b;
                        c6664gz.getClass();
                        c6664gz.m29953v0(i7, Double.doubleToRawLongBits(mo7735e));
                        continue;
                    }
                case 1:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        float mo7736f = AbstractC10663dk2.f43578c.mo7736f(j, obj);
                        C6664gz c6664gz2 = (C6664gz) k71.f7670b;
                        c6664gz2.getClass();
                        c6664gz2.m29951t0(i7, Float.floatToRawIntBits(mo7736f));
                    } else {
                        continue;
                    }
                case 2:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29939E0(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                case 3:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29939E0(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                case 4:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29955x0(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                case 5:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29953v0(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                case 6:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29951t0(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                case 7:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29949r0(i7, AbstractC10663dk2.f43578c.mo7733c(j, obj));
                    } else {
                        continue;
                    }
                case 8:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        m9970Q(i7, unsafe.getObject(obj, j), k71);
                    } else {
                        continue;
                    }
                case 9:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29957z0(i7, (AbstractC1834a) unsafe.getObject(obj, j), m9997n(i3));
                    } else {
                        continue;
                    }
                case 10:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        k71.m3998z(i7, (C7985qs) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                case 11:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29937C0(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                case 12:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29955x0(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                case 13:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29951t0(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                case 14:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        ((C6664gz) k71.f7670b).m29953v0(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                case 15:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        int i11 = unsafe.getInt(obj, j);
                        ((C6664gz) k71.f7670b).m29937C0(i7, (i11 >> 31) ^ (i11 << 1));
                    } else {
                        continue;
                    }
                case 16:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        ((C6664gz) k71.f7670b).m29939E0(i7, (j2 << 1) ^ (j2 >> 63));
                    } else {
                        continue;
                    }
                case 17:
                    i3 = i10;
                    if ((i2 & i5) != 0) {
                        k71.m3978A(i7, unsafe.getObject(obj, j), m9997n(i3));
                    } else {
                        continue;
                    }
                case 18:
                    i3 = i10;
                    AbstractC1842i.m10008B(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 19:
                    i3 = i10;
                    AbstractC1842i.m10012F(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 20:
                    i3 = i10;
                    AbstractC1842i.m10015I(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 21:
                    i3 = i10;
                    AbstractC1842i.m10023Q(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 22:
                    i3 = i10;
                    AbstractC1842i.m10014H(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 23:
                    i3 = i10;
                    AbstractC1842i.m10011E(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 24:
                    i3 = i10;
                    AbstractC1842i.m10010D(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 25:
                    i3 = i10;
                    AbstractC1842i.m10049z(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 26:
                    i3 = i10;
                    AbstractC1842i.m10021O(iArr[i3], (List) unsafe.getObject(obj, j), k71);
                    break;
                case 27:
                    i3 = i10;
                    AbstractC1842i.m10016J(iArr[i3], (List) unsafe.getObject(obj, j), k71, m9997n(i3));
                    break;
                case 28:
                    i3 = i10;
                    AbstractC1842i.m10007A(iArr[i3], (List) unsafe.getObject(obj, j), k71);
                    break;
                case 29:
                    i3 = i10;
                    AbstractC1842i.m10022P(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    break;
                case 30:
                    i3 = i10;
                    AbstractC1842i.m10009C(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 31:
                    i3 = i10;
                    AbstractC1842i.m10017K(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 32:
                    i3 = i10;
                    AbstractC1842i.m10018L(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 33:
                    i3 = i10;
                    AbstractC1842i.m10019M(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 34:
                    i3 = i10;
                    AbstractC1842i.m10020N(iArr[i3], (List) unsafe.getObject(obj, j), k71, false);
                    continue;
                case 35:
                    i3 = i10;
                    AbstractC1842i.m10008B(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case 36:
                    i3 = i10;
                    AbstractC1842i.m10012F(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case 37:
                    i3 = i10;
                    AbstractC1842i.m10015I(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case 38:
                    i3 = i10;
                    AbstractC1842i.m10023Q(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case 39:
                    i3 = i10;
                    AbstractC1842i.m10014H(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    i3 = i10;
                    AbstractC1842i.m10011E(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    i3 = i10;
                    AbstractC1842i.m10010D(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case 42:
                    i3 = i10;
                    AbstractC1842i.m10049z(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case 43:
                    i3 = i10;
                    AbstractC1842i.m10022P(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    i3 = i10;
                    AbstractC1842i.m10009C(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case SDK_INIT_API_VALUE:
                    i3 = i10;
                    AbstractC1842i.m10017K(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case AD_START_EVENT_VALUE:
                    i3 = i10;
                    AbstractC1842i.m10018L(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case AD_CLICK_EVENT_VALUE:
                    i3 = i10;
                    AbstractC1842i.m10019M(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    i3 = i10;
                    AbstractC1842i.m10020N(iArr[i3], (List) unsafe.getObject(obj, j), k71, true);
                    break;
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    i3 = i10;
                    AbstractC1842i.m10013G(iArr[i3], (List) unsafe.getObject(obj, j), k71, m9997n(i3));
                    break;
                case 50:
                    i3 = i10;
                    if (unsafe.getObject(obj, j) != null) {
                        Object m9996m = m9996m(i3);
                        this.f21131n.getClass();
                        GD0.m2537s(m9996m);
                        throw null;
                    }
                    break;
                case AD_REWARD_USER_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        double doubleValue = ((Double) AbstractC10663dk2.f43578c.m9360i(j, obj)).doubleValue();
                        C6664gz c6664gz3 = (C6664gz) k71.f7670b;
                        c6664gz3.getClass();
                        c6664gz3.m29953v0(i7, Double.doubleToRawLongBits(doubleValue));
                        break;
                    }
                    break;
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        float floatValue = ((Float) AbstractC10663dk2.f43578c.m9360i(j, obj)).floatValue();
                        C6664gz c6664gz4 = (C6664gz) k71.f7670b;
                        c6664gz4.getClass();
                        c6664gz4.m29951t0(i7, Float.floatToRawIntBits(floatValue));
                        break;
                    }
                    break;
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29939E0(i7, m9967D(j, obj));
                        break;
                    }
                    break;
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29939E0(i7, m9967D(j, obj));
                        break;
                    }
                    break;
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29955x0(i7, m9966C(j, obj));
                        break;
                    }
                    break;
                case AD_VISIBILITY_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29953v0(i7, m9967D(j, obj));
                        break;
                    }
                    break;
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29951t0(i7, m9966C(j, obj));
                        break;
                    }
                    break;
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29949r0(i7, ((Boolean) AbstractC10663dk2.f43578c.m9360i(j, obj)).booleanValue());
                        break;
                    }
                    break;
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        m9970Q(i7, unsafe.getObject(obj, j), k71);
                        break;
                    }
                    break;
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29957z0(i7, (AbstractC1834a) unsafe.getObject(obj, j), m9997n(i3));
                        break;
                    }
                    break;
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        k71.m3998z(i7, (C7985qs) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 62:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29937C0(i7, m9966C(j, obj));
                        break;
                    }
                    break;
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29955x0(i7, m9966C(j, obj));
                        break;
                    }
                    break;
                case 64:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29951t0(i7, m9966C(j, obj));
                        break;
                    }
                    break;
                case 65:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        ((C6664gz) k71.f7670b).m29953v0(i7, m9967D(j, obj));
                        break;
                    }
                    break;
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        int m9966C = m9966C(j, obj);
                        ((C6664gz) k71.f7670b).m29937C0(i7, (m9966C >> 31) ^ (m9966C << 1));
                        break;
                    }
                    break;
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        long m9967D = m9967D(j, obj);
                        ((C6664gz) k71.f7670b).m29939E0(i7, (m9967D << 1) ^ (m9967D >> 63));
                        break;
                    }
                    break;
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    i3 = i10;
                    if (m10001s(i7, i3, obj)) {
                        k71.m3978A(i7, unsafe.getObject(obj, j), m9997n(i3));
                        break;
                    }
                    break;
                default:
                    i3 = i10;
                    break;
            }
        }
        ((C1845l) this.f21130m).getClass();
        ((AbstractC1838e) obj).unknownFields.m10055d(k71);
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: a */
    public final AbstractC1838e mo9984a() {
        this.f21128k.getClass();
        return ((AbstractC1838e) this.f21122e).m9959h();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000.InterfaceC12234nM1
    /* renamed from: b */
    public final void mo9985b(Object obj, Object obj2) {
        Object obj3;
        if (!m9971r(obj)) {
            throw new IllegalArgumentException(AbstractC8323vk.m35201l(obj, "Mutating immutable message: "));
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.f21118a;
            if (i >= iArr.length) {
                AbstractC1842i.m10047x(this.f21130m, obj, obj2);
                return;
            }
            int m9982O = m9982O(i);
            long j = 1048575 & m9982O;
            int i2 = iArr[i];
            switch (m9969N(m9982O)) {
                case 0:
                    if (m10000q(i, obj2)) {
                        AbstractC10173ak2 abstractC10173ak2 = AbstractC10663dk2.f43578c;
                        obj3 = obj;
                        abstractC10173ak2.mo7739m(obj3, j, abstractC10173ak2.mo7735e(j, obj2));
                        m9978J(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (m10000q(i, obj2)) {
                        AbstractC10173ak2 abstractC10173ak22 = AbstractC10663dk2.f43578c;
                        abstractC10173ak22.mo7740n(obj, j, abstractC10173ak22.mo7736f(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28881o(obj, j, AbstractC10663dk2.f43578c.m9359h(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28881o(obj, j, AbstractC10663dk2.f43578c.m9359h(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28880n(AbstractC10663dk2.f43578c.m9358g(j, obj2), j, obj);
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28881o(obj, j, AbstractC10663dk2.f43578c.m9359h(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28880n(AbstractC10663dk2.f43578c.m9358g(j, obj2), j, obj);
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m10000q(i, obj2)) {
                        AbstractC10173ak2 abstractC10173ak23 = AbstractC10663dk2.f43578c;
                        abstractC10173ak23.mo7737k(obj, j, abstractC10173ak23.mo7733c(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28882p(obj, j, AbstractC10663dk2.f43578c.m9360i(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    m10003v(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28882p(obj, j, AbstractC10663dk2.f43578c.m9360i(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28880n(AbstractC10663dk2.f43578c.m9358g(j, obj2), j, obj);
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28880n(AbstractC10663dk2.f43578c.m9358g(j, obj2), j, obj);
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28880n(AbstractC10663dk2.f43578c.m9358g(j, obj2), j, obj);
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28881o(obj, j, AbstractC10663dk2.f43578c.m9359h(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28880n(AbstractC10663dk2.f43578c.m9358g(j, obj2), j, obj);
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m10000q(i, obj2)) {
                        AbstractC10663dk2.m28881o(obj, j, AbstractC10663dk2.f43578c.m9359h(j, obj2));
                        m9978J(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    m10003v(i, obj, obj2);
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
                    this.f21129l.mo10647b(obj, j, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = AbstractC1842i.f21135a;
                    AbstractC10173ak2 abstractC10173ak24 = AbstractC10663dk2.f43578c;
                    Object m9360i = abstractC10173ak24.m9360i(j, obj);
                    Object m9360i2 = abstractC10173ak24.m9360i(j, obj2);
                    this.f21131n.getClass();
                    AbstractC10663dk2.m28882p(obj, j, SV0.m6737b(m9360i, m9360i2));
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
                    if (m10001s(i2, i, obj2)) {
                        AbstractC10663dk2.m28882p(obj, j, AbstractC10663dk2.f43578c.m9360i(j, obj2));
                        m9979K(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    m10004w(i, obj, obj2);
                    obj3 = obj;
                    break;
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                case 62:
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                case 64:
                case 65:
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (m10001s(i2, i, obj2)) {
                        AbstractC10663dk2.m28882p(obj, j, AbstractC10663dk2.f43578c.m9360i(j, obj2));
                        m9979K(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    m10004w(i, obj, obj2);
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

    @Override // p000.InterfaceC12234nM1
    /* renamed from: c */
    public final void mo9986c(Object obj) {
        if (m9971r(obj)) {
            if (obj instanceof AbstractC1838e) {
                AbstractC1838e abstractC1838e = (AbstractC1838e) obj;
                abstractC1838e.m9960j(Integer.MAX_VALUE);
                abstractC1838e.memoizedHashCode = 0;
                abstractC1838e.m9958g();
            }
            int[] iArr = this.f21118a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int m9982O = m9982O(i);
                long j = 1048575 & m9982O;
                int m9969N = m9969N(m9982O);
                if (m9969N != 9) {
                    if (m9969N != 60 && m9969N != 68) {
                        switch (m9969N) {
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
                                this.f21129l.mo10646a(j, obj);
                                break;
                            case 50:
                                Unsafe unsafe = f21117p;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f21131n.getClass();
                                    ((PV0) object).f11602a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (m10001s(iArr[i], i, obj)) {
                        m9997n(i).mo9986c(f21117p.getObject(obj, j));
                    }
                }
                if (m10000q(i, obj)) {
                    m9997n(i).mo9986c(f21117p.getObject(obj, j));
                }
            }
            ((C1845l) this.f21130m).getClass();
            ((AbstractC1838e) obj).unknownFields.f21144e = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ee, code lost:
    
        return false;
     */
    @Override // p000.InterfaceC12234nM1
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo9987d(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.C1840g.mo9987d(java.lang.Object):boolean");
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
    @Override // p000.InterfaceC12234nM1
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo9988e(androidx.glance.appwidget.protobuf.AbstractC1838e r12) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.C1840g.mo9988e(androidx.glance.appwidget.protobuf.e):int");
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: f */
    public final int mo9989f(AbstractC1838e abstractC1838e) {
        return this.f21124g ? m9999p(abstractC1838e) : m9998o(abstractC1838e);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // p000.InterfaceC12234nM1
    /* renamed from: g */
    public final void mo9990g(java.lang.Object r22, androidx.glance.appwidget.protobuf.C1837d r23, p000.V40 r24) {
        /*
            Method dump skipped, instructions count: 1884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.C1840g.mo9990g(java.lang.Object, androidx.glance.appwidget.protobuf.d, V40):void");
    }

    @Override // p000.InterfaceC12234nM1
    /* renamed from: h */
    public final void mo9991h(Object obj, K71 k71) {
        k71.getClass();
        C6664gz c6664gz = (C6664gz) k71.f7670b;
        if (!this.f21124g) {
            m9983P(obj, k71);
            return;
        }
        int[] iArr = this.f21118a;
        int length = iArr.length;
        for (int i = 0; i < length; i += 3) {
            int m9982O = m9982O(i);
            int i2 = iArr[i];
            switch (m9969N(m9982O)) {
                case 0:
                    if (m10000q(i, obj)) {
                        double mo7735e = AbstractC10663dk2.f43578c.mo7735e(m9982O & 1048575, obj);
                        c6664gz.getClass();
                        c6664gz.m29953v0(i2, Double.doubleToRawLongBits(mo7735e));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m10000q(i, obj)) {
                        float mo7736f = AbstractC10663dk2.f43578c.mo7736f(m9982O & 1048575, obj);
                        c6664gz.getClass();
                        c6664gz.m29951t0(i2, Float.floatToRawIntBits(mo7736f));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m10000q(i, obj)) {
                        c6664gz.m29939E0(i2, AbstractC10663dk2.f43578c.m9359h(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m10000q(i, obj)) {
                        c6664gz.m29939E0(i2, AbstractC10663dk2.f43578c.m9359h(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m10000q(i, obj)) {
                        c6664gz.m29955x0(i2, AbstractC10663dk2.f43578c.m9358g(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m10000q(i, obj)) {
                        c6664gz.m29953v0(i2, AbstractC10663dk2.f43578c.m9359h(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m10000q(i, obj)) {
                        c6664gz.m29951t0(i2, AbstractC10663dk2.f43578c.m9358g(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m10000q(i, obj)) {
                        c6664gz.m29949r0(i2, AbstractC10663dk2.f43578c.mo7733c(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (m10000q(i, obj)) {
                        m9970Q(i2, AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (m10000q(i, obj)) {
                        c6664gz.m29957z0(i2, (AbstractC1834a) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), m9997n(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (m10000q(i, obj)) {
                        k71.m3998z(i2, (C7985qs) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m10000q(i, obj)) {
                        c6664gz.m29937C0(i2, AbstractC10663dk2.f43578c.m9358g(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m10000q(i, obj)) {
                        c6664gz.m29955x0(i2, AbstractC10663dk2.f43578c.m9358g(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m10000q(i, obj)) {
                        c6664gz.m29951t0(i2, AbstractC10663dk2.f43578c.m9358g(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m10000q(i, obj)) {
                        c6664gz.m29953v0(i2, AbstractC10663dk2.f43578c.m9359h(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m10000q(i, obj)) {
                        int m9358g = AbstractC10663dk2.f43578c.m9358g(m9982O & 1048575, obj);
                        c6664gz.m29937C0(i2, (m9358g >> 31) ^ (m9358g << 1));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m10000q(i, obj)) {
                        long m9359h = AbstractC10663dk2.f43578c.m9359h(m9982O & 1048575, obj);
                        c6664gz.m29939E0(i2, (m9359h >> 63) ^ (m9359h << 1));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (m10000q(i, obj)) {
                        k71.m3978A(i2, AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), m9997n(i));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    AbstractC1842i.m10008B(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 19:
                    AbstractC1842i.m10012F(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 20:
                    AbstractC1842i.m10015I(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 21:
                    AbstractC1842i.m10023Q(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 22:
                    AbstractC1842i.m10014H(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 23:
                    AbstractC1842i.m10011E(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 24:
                    AbstractC1842i.m10010D(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 25:
                    AbstractC1842i.m10049z(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 26:
                    AbstractC1842i.m10021O(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71);
                    break;
                case 27:
                    AbstractC1842i.m10016J(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, m9997n(i));
                    break;
                case 28:
                    AbstractC1842i.m10007A(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71);
                    break;
                case 29:
                    AbstractC1842i.m10022P(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 30:
                    AbstractC1842i.m10009C(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 31:
                    AbstractC1842i.m10017K(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 32:
                    AbstractC1842i.m10018L(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 33:
                    AbstractC1842i.m10019M(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 34:
                    AbstractC1842i.m10020N(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, false);
                    break;
                case 35:
                    AbstractC1842i.m10008B(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case 36:
                    AbstractC1842i.m10012F(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case 37:
                    AbstractC1842i.m10015I(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case 38:
                    AbstractC1842i.m10023Q(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case 39:
                    AbstractC1842i.m10014H(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    AbstractC1842i.m10011E(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    AbstractC1842i.m10010D(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case 42:
                    AbstractC1842i.m10049z(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case 43:
                    AbstractC1842i.m10022P(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    AbstractC1842i.m10009C(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case SDK_INIT_API_VALUE:
                    AbstractC1842i.m10017K(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case AD_START_EVENT_VALUE:
                    AbstractC1842i.m10018L(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case AD_CLICK_EVENT_VALUE:
                    AbstractC1842i.m10019M(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    AbstractC1842i.m10020N(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, true);
                    break;
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    AbstractC1842i.m10013G(iArr[i], (List) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71, m9997n(i));
                    break;
                case 50:
                    if (AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj) != null) {
                        Object m9996m = m9996m(i);
                        this.f21131n.getClass();
                        GD0.m2537s(m9996m);
                        throw null;
                    }
                    break;
                case AD_REWARD_USER_VALUE:
                    if (m10001s(i2, i, obj)) {
                        double doubleValue = ((Double) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj)).doubleValue();
                        c6664gz.getClass();
                        c6664gz.m29953v0(i2, Double.doubleToRawLongBits(doubleValue));
                        break;
                    } else {
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i2, i, obj)) {
                        float floatValue = ((Float) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj)).floatValue();
                        c6664gz.getClass();
                        c6664gz.m29951t0(i2, Float.floatToRawIntBits(floatValue));
                        break;
                    } else {
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29939E0(i2, m9967D(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29939E0(i2, m9967D(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29955x0(i2, m9966C(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29953v0(i2, m9967D(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29951t0(i2, m9966C(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29949r0(i2, ((Boolean) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj)).booleanValue());
                        break;
                    } else {
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (m10001s(i2, i, obj)) {
                        m9970Q(i2, AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), k71);
                        break;
                    } else {
                        break;
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29957z0(i2, (AbstractC1834a) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), m9997n(i));
                        break;
                    } else {
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (m10001s(i2, i, obj)) {
                        k71.m3998z(i2, (C7985qs) AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29937C0(i2, m9966C(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29955x0(i2, m9966C(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29951t0(i2, m9966C(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m10001s(i2, i, obj)) {
                        c6664gz.m29953v0(i2, m9967D(m9982O & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (m10001s(i2, i, obj)) {
                        int m9966C = m9966C(m9982O & 1048575, obj);
                        c6664gz.m29937C0(i2, (m9966C >> 31) ^ (m9966C << 1));
                        break;
                    } else {
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (m10001s(i2, i, obj)) {
                        long m9967D = m9967D(m9982O & 1048575, obj);
                        c6664gz.m29939E0(i2, (m9967D >> 63) ^ (m9967D << 1));
                        break;
                    } else {
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (m10001s(i2, i, obj)) {
                        k71.m3978A(i2, AbstractC10663dk2.f43578c.m9360i(m9982O & 1048575, obj), m9997n(i));
                        break;
                    } else {
                        break;
                    }
            }
        }
        ((C1845l) this.f21130m).getClass();
        ((AbstractC1838e) obj).unknownFields.m10055d(k71);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (androidx.glance.appwidget.protobuf.AbstractC1842i.m10048y(r5.m9360i(r7, r12), r5.m9360i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.m9359h(r7, r12) == r5.m9359h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.m9358g(r7, r12) == r5.m9358g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.m9359h(r7, r12) == r5.m9359h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.m9358g(r7, r12) == r5.m9358g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.m9358g(r7, r12) == r5.m9358g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.m9358g(r7, r12) == r5.m9358g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (androidx.glance.appwidget.protobuf.AbstractC1842i.m10048y(r5.m9360i(r7, r12), r5.m9360i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (androidx.glance.appwidget.protobuf.AbstractC1842i.m10048y(r5.m9360i(r7, r12), r5.m9360i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (androidx.glance.appwidget.protobuf.AbstractC1842i.m10048y(r5.m9360i(r7, r12), r5.m9360i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.mo7733c(r7, r12) == r5.mo7733c(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.m9358g(r7, r12) == r5.m9358g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.m9359h(r7, r12) == r5.m9359h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.m9358g(r7, r12) == r5.m9358g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.m9359h(r7, r12) == r5.m9359h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.m9359h(r7, r12) == r5.m9359h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.mo7736f(r7, r12)) == java.lang.Float.floatToIntBits(r5.mo7736f(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.mo7735e(r7, r12)) == java.lang.Double.doubleToLongBits(r5.mo7735e(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (androidx.glance.appwidget.protobuf.AbstractC1842i.m10048y(r9.m9360i(r7, r12), r9.m9360i(r7, r13)) != false) goto L105;
     */
    @Override // p000.InterfaceC12234nM1
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo9992i(androidx.glance.appwidget.protobuf.AbstractC1838e r12, androidx.glance.appwidget.protobuf.AbstractC1838e r13) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.C1840g.mo9992i(androidx.glance.appwidget.protobuf.e, androidx.glance.appwidget.protobuf.e):boolean");
    }

    /* renamed from: j */
    public final boolean m9993j(AbstractC1838e abstractC1838e, AbstractC1838e abstractC1838e2, int i) {
        return m10000q(i, abstractC1838e) == m10000q(i, abstractC1838e2);
    }

    /* renamed from: k */
    public final void m9994k(int i, Object obj, Object obj2) {
        int i2 = this.f21118a[i];
        if (AbstractC10663dk2.f43578c.m9360i(m9982O(i) & 1048575, obj) == null) {
            return;
        }
        m9995l(i);
    }

    /* renamed from: l */
    public final void m9995l(int i) {
        if (this.f21119b[GD0.m2520b(i, 3, 2, 1)] != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: m */
    public final Object m9996m(int i) {
        return this.f21119b[(i / 3) * 2];
    }

    /* renamed from: n */
    public final InterfaceC12234nM1 m9997n(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.f21119b;
        InterfaceC12234nM1 interfaceC12234nM1 = (InterfaceC12234nM1) objArr[i2];
        if (interfaceC12234nM1 != null) {
            return interfaceC12234nM1;
        }
        InterfaceC12234nM1 m8303a = C9937Xu1.f18102c.m8303a((Class) objArr[i2 + 1]);
        objArr[i2] = m8303a;
        return m8303a;
    }

    /* renamed from: o */
    public final int m9998o(AbstractC1838e abstractC1838e) {
        int i;
        int m29932l0;
        int m29934n0;
        int m29932l02;
        int m29930j0;
        int m29928h0;
        int m29932l03;
        int m29931k0;
        int m29925e0;
        int i2;
        Unsafe unsafe = f21117p;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = this.f21118a;
            if (i5 >= iArr.length) {
                ((C1845l) this.f21130m).getClass();
                return abstractC1838e.unknownFields.m10053b() + i6;
            }
            int m9982O = m9982O(i5);
            int i8 = iArr[i5];
            int m9969N = m9969N(m9982O);
            if (m9969N <= 17) {
                int i9 = iArr[i5 + 2];
                int i10 = i9 & i3;
                i = 1 << (i9 >>> 20);
                if (i10 != i4) {
                    i7 = unsafe.getInt(abstractC1838e, i10);
                    i4 = i10;
                }
            } else {
                i = 0;
            }
            long j = m9982O & i3;
            switch (m9969N) {
                case 0:
                    if ((i7 & i) != 0) {
                        i6 = GD0.m2540v(i8, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i7 & i) != 0) {
                        i6 = GD0.m2540v(i8, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i & i7) != 0) {
                        long j2 = unsafe.getLong(abstractC1838e, j);
                        m29932l0 = C6664gz.m29932l0(i8);
                        m29934n0 = C6664gz.m29934n0(j2);
                        m29928h0 = m29934n0 + m29932l0;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i & i7) != 0) {
                        long j3 = unsafe.getLong(abstractC1838e, j);
                        m29932l0 = C6664gz.m29932l0(i8);
                        m29934n0 = C6664gz.m29934n0(j3);
                        m29928h0 = m29934n0 + m29932l0;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i & i7) != 0) {
                        int i11 = unsafe.getInt(abstractC1838e, j);
                        m29932l02 = C6664gz.m29932l0(i8);
                        m29930j0 = C6664gz.m29930j0(i11);
                        m29928h0 = m29930j0 + m29932l02;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i7 & i) != 0) {
                        m29928h0 = C6664gz.m29928h0(i8);
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i7 & i) != 0) {
                        m29928h0 = C6664gz.m29927g0(i8);
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i7 & i) != 0) {
                        i6 = GD0.m2540v(i8, 1, i6);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i & i7) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(abstractC1838e, j);
                        if (object instanceof C7985qs) {
                            m29925e0 = C6664gz.m29925e0(i8, (C7985qs) object);
                            i6 = m29925e0 + i6;
                            break;
                        } else {
                            m29932l03 = C6664gz.m29932l0(i8);
                            m29931k0 = C6664gz.m29931k0((String) object);
                            m29925e0 = m29931k0 + m29932l03;
                            i6 = m29925e0 + i6;
                        }
                    }
                case 9:
                    if ((i & i7) != 0) {
                        Object object2 = unsafe.getObject(abstractC1838e, j);
                        InterfaceC12234nM1 m9997n = m9997n(i5);
                        Class cls = AbstractC1842i.f21135a;
                        int m29932l04 = C6664gz.m29932l0(i8);
                        int mo9909a = ((AbstractC1834a) object2).mo9909a(m9997n);
                        i6 = GD0.m2541w(mo9909a, mo9909a, m29932l04, i6);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i & i7) != 0) {
                        m29928h0 = C6664gz.m29925e0(i8, (C7985qs) unsafe.getObject(abstractC1838e, j));
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i & i7) != 0) {
                        int i12 = unsafe.getInt(abstractC1838e, j);
                        m29932l02 = C6664gz.m29932l0(i8);
                        m29930j0 = C6664gz.m29933m0(i12);
                        m29928h0 = m29930j0 + m29932l02;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i & i7) != 0) {
                        int i13 = unsafe.getInt(abstractC1838e, j);
                        m29932l02 = C6664gz.m29932l0(i8);
                        m29930j0 = C6664gz.m29930j0(i13);
                        m29928h0 = m29930j0 + m29932l02;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i7 & i) != 0) {
                        i6 = GD0.m2540v(i8, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i7 & i) != 0) {
                        i6 = GD0.m2540v(i8, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i & i7) != 0) {
                        int i14 = unsafe.getInt(abstractC1838e, j);
                        m29932l02 = C6664gz.m29932l0(i8);
                        m29930j0 = C6664gz.m29933m0((i14 >> 31) ^ (i14 << 1));
                        m29928h0 = m29930j0 + m29932l02;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i & i7) != 0) {
                        long j4 = unsafe.getLong(abstractC1838e, j);
                        m29932l0 = C6664gz.m29932l0(i8);
                        m29934n0 = C6664gz.m29934n0((j4 >> 63) ^ (j4 << 1));
                        m29928h0 = m29934n0 + m29932l0;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i & i7) != 0) {
                        m29928h0 = C6664gz.m29929i0(i8, (AbstractC1834a) unsafe.getObject(abstractC1838e, j), m9997n(i5));
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    m29928h0 = AbstractC1842i.m10029f(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 19:
                    m29928h0 = AbstractC1842i.m10027d(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 20:
                    m29928h0 = AbstractC1842i.m10033j(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 21:
                    m29928h0 = AbstractC1842i.m10043t(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 22:
                    m29928h0 = AbstractC1842i.m10031h(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 23:
                    m29928h0 = AbstractC1842i.m10029f(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 24:
                    m29928h0 = AbstractC1842i.m10027d(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 25:
                    List list = (List) unsafe.getObject(abstractC1838e, j);
                    Class cls2 = AbstractC1842i.f21135a;
                    int size = list.size();
                    i6 += size == 0 ? 0 : (C6664gz.m29932l0(i8) + 1) * size;
                    break;
                case 26:
                    m29928h0 = AbstractC1842i.m10040q(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 27:
                    m29928h0 = AbstractC1842i.m10035l(i8, (List) unsafe.getObject(abstractC1838e, j), m9997n(i5));
                    i6 += m29928h0;
                    break;
                case 28:
                    m29928h0 = AbstractC1842i.m10024a(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 29:
                    m29928h0 = AbstractC1842i.m10041r(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 30:
                    m29928h0 = AbstractC1842i.m10025b(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 31:
                    m29928h0 = AbstractC1842i.m10027d(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 32:
                    m29928h0 = AbstractC1842i.m10029f(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 33:
                    m29928h0 = AbstractC1842i.m10036m(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 34:
                    m29928h0 = AbstractC1842i.m10038o(i8, (List) unsafe.getObject(abstractC1838e, j));
                    i6 += m29928h0;
                    break;
                case 35:
                    int m10030g = AbstractC1842i.m10030g((List) unsafe.getObject(abstractC1838e, j));
                    if (m10030g > 0) {
                        i6 = GD0.m2541w(m10030g, C6664gz.m29932l0(i8), m10030g, i6);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int m10028e = AbstractC1842i.m10028e((List) unsafe.getObject(abstractC1838e, j));
                    if (m10028e > 0) {
                        i6 = GD0.m2541w(m10028e, C6664gz.m29932l0(i8), m10028e, i6);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int m10034k = AbstractC1842i.m10034k((List) unsafe.getObject(abstractC1838e, j));
                    if (m10034k > 0) {
                        i6 = GD0.m2541w(m10034k, C6664gz.m29932l0(i8), m10034k, i6);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int m10044u = AbstractC1842i.m10044u((List) unsafe.getObject(abstractC1838e, j));
                    if (m10044u > 0) {
                        i6 = GD0.m2541w(m10044u, C6664gz.m29932l0(i8), m10044u, i6);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int m10032i = AbstractC1842i.m10032i((List) unsafe.getObject(abstractC1838e, j));
                    if (m10032i > 0) {
                        i6 = GD0.m2541w(m10032i, C6664gz.m29932l0(i8), m10032i, i6);
                        break;
                    } else {
                        break;
                    }
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    int m10030g2 = AbstractC1842i.m10030g((List) unsafe.getObject(abstractC1838e, j));
                    if (m10030g2 > 0) {
                        i6 = GD0.m2541w(m10030g2, C6664gz.m29932l0(i8), m10030g2, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    int m10028e2 = AbstractC1842i.m10028e((List) unsafe.getObject(abstractC1838e, j));
                    if (m10028e2 > 0) {
                        i6 = GD0.m2541w(m10028e2, C6664gz.m29932l0(i8), m10028e2, i6);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list2 = (List) unsafe.getObject(abstractC1838e, j);
                    Class cls3 = AbstractC1842i.f21135a;
                    int size2 = list2.size();
                    if (size2 > 0) {
                        i6 = GD0.m2541w(size2, C6664gz.m29932l0(i8), size2, i6);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int m10042s = AbstractC1842i.m10042s((List) unsafe.getObject(abstractC1838e, j));
                    if (m10042s > 0) {
                        i6 = GD0.m2541w(m10042s, C6664gz.m29932l0(i8), m10042s, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    int m10026c = AbstractC1842i.m10026c((List) unsafe.getObject(abstractC1838e, j));
                    if (m10026c > 0) {
                        i6 = GD0.m2541w(m10026c, C6664gz.m29932l0(i8), m10026c, i6);
                        break;
                    } else {
                        break;
                    }
                case SDK_INIT_API_VALUE:
                    int m10028e3 = AbstractC1842i.m10028e((List) unsafe.getObject(abstractC1838e, j));
                    if (m10028e3 > 0) {
                        i6 = GD0.m2541w(m10028e3, C6664gz.m29932l0(i8), m10028e3, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_START_EVENT_VALUE:
                    int m10030g3 = AbstractC1842i.m10030g((List) unsafe.getObject(abstractC1838e, j));
                    if (m10030g3 > 0) {
                        i6 = GD0.m2541w(m10030g3, C6664gz.m29932l0(i8), m10030g3, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_CLICK_EVENT_VALUE:
                    int m10037n = AbstractC1842i.m10037n((List) unsafe.getObject(abstractC1838e, j));
                    if (m10037n > 0) {
                        i6 = GD0.m2541w(m10037n, C6664gz.m29932l0(i8), m10037n, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    int m10039p = AbstractC1842i.m10039p((List) unsafe.getObject(abstractC1838e, j));
                    if (m10039p > 0) {
                        i6 = GD0.m2541w(m10039p, C6664gz.m29932l0(i8), m10039p, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    List list3 = (List) unsafe.getObject(abstractC1838e, j);
                    InterfaceC12234nM1 m9997n2 = m9997n(i5);
                    Class cls4 = AbstractC1842i.f21135a;
                    int size3 = list3.size();
                    if (size3 == 0) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        for (int i15 = 0; i15 < size3; i15++) {
                            i2 += C6664gz.m29929i0(i8, (AbstractC1834a) list3.get(i15), m9997n2);
                        }
                    }
                    i6 += i2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractC1838e, j);
                    Object m9996m = m9996m(i5);
                    this.f21131n.getClass();
                    SV0.m6736a(object3, m9996m);
                    break;
                case AD_REWARD_USER_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        i6 = GD0.m2540v(i8, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        i6 = GD0.m2540v(i8, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        long m9967D = m9967D(j, abstractC1838e);
                        m29932l0 = C6664gz.m29932l0(i8);
                        m29934n0 = C6664gz.m29934n0(m9967D);
                        m29928h0 = m29934n0 + m29932l0;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        long m9967D2 = m9967D(j, abstractC1838e);
                        m29932l0 = C6664gz.m29932l0(i8);
                        m29934n0 = C6664gz.m29934n0(m9967D2);
                        m29928h0 = m29934n0 + m29932l0;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        int m9966C = m9966C(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i8);
                        m29930j0 = C6664gz.m29930j0(m9966C);
                        m29928h0 = m29930j0 + m29932l02;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        m29928h0 = C6664gz.m29928h0(i8);
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        m29928h0 = C6664gz.m29927g0(i8);
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        i6 = GD0.m2540v(i8, 1, i6);
                        break;
                    } else {
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (!m10001s(i8, i5, abstractC1838e)) {
                        break;
                    } else {
                        Object object4 = unsafe.getObject(abstractC1838e, j);
                        if (object4 instanceof C7985qs) {
                            m29925e0 = C6664gz.m29925e0(i8, (C7985qs) object4);
                            i6 = m29925e0 + i6;
                            break;
                        } else {
                            m29932l03 = C6664gz.m29932l0(i8);
                            m29931k0 = C6664gz.m29931k0((String) object4);
                            m29925e0 = m29931k0 + m29932l03;
                            i6 = m29925e0 + i6;
                        }
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        Object object5 = unsafe.getObject(abstractC1838e, j);
                        InterfaceC12234nM1 m9997n3 = m9997n(i5);
                        Class cls5 = AbstractC1842i.f21135a;
                        int m29932l05 = C6664gz.m29932l0(i8);
                        int mo9909a2 = ((AbstractC1834a) object5).mo9909a(m9997n3);
                        i6 = GD0.m2541w(mo9909a2, mo9909a2, m29932l05, i6);
                        break;
                    } else {
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        m29928h0 = C6664gz.m29925e0(i8, (C7985qs) unsafe.getObject(abstractC1838e, j));
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        int m9966C2 = m9966C(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i8);
                        m29930j0 = C6664gz.m29933m0(m9966C2);
                        m29928h0 = m29930j0 + m29932l02;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        int m9966C3 = m9966C(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i8);
                        m29930j0 = C6664gz.m29930j0(m9966C3);
                        m29928h0 = m29930j0 + m29932l02;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        i6 = GD0.m2540v(i8, 4, i6);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        i6 = GD0.m2540v(i8, 8, i6);
                        break;
                    } else {
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        int m9966C4 = m9966C(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i8);
                        m29930j0 = C6664gz.m29933m0((m9966C4 >> 31) ^ (m9966C4 << 1));
                        m29928h0 = m29930j0 + m29932l02;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        long m9967D3 = m9967D(j, abstractC1838e);
                        m29932l0 = C6664gz.m29932l0(i8);
                        m29934n0 = C6664gz.m29934n0((m9967D3 >> 63) ^ (m9967D3 << 1));
                        m29928h0 = m29934n0 + m29932l0;
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (m10001s(i8, i5, abstractC1838e)) {
                        m29928h0 = C6664gz.m29929i0(i8, (AbstractC1834a) unsafe.getObject(abstractC1838e, j), m9997n(i5));
                        i6 += m29928h0;
                        break;
                    } else {
                        break;
                    }
            }
            i5 += 3;
            i3 = 1048575;
        }
    }

    /* renamed from: p */
    public final int m9999p(AbstractC1838e abstractC1838e) {
        int m29932l0;
        int m29934n0;
        int m29932l02;
        int m29930j0;
        int m29928h0;
        int m29932l03;
        int m29931k0;
        int m29925e0;
        int m29932l04;
        int m29934n02;
        int i;
        Unsafe unsafe = f21117p;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f21118a;
            if (i2 >= iArr.length) {
                ((C1845l) this.f21130m).getClass();
                return abstractC1838e.unknownFields.m10053b() + i3;
            }
            int m9982O = m9982O(i2);
            int m9969N = m9969N(m9982O);
            int i4 = iArr[i2];
            long j = m9982O & 1048575;
            if (m9969N >= M60.f9170b.f9174a && m9969N <= M60.f9171c.f9174a) {
                int i5 = iArr[i2 + 2];
            }
            switch (m9969N) {
                case 0:
                    if (m10000q(i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 8, i3);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m10000q(i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 4, i3);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m10000q(i2, abstractC1838e)) {
                        long m9359h = AbstractC10663dk2.f43578c.m9359h(j, abstractC1838e);
                        m29932l0 = C6664gz.m29932l0(i4);
                        m29934n0 = C6664gz.m29934n0(m9359h);
                        m29928h0 = m29934n0 + m29932l0;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m10000q(i2, abstractC1838e)) {
                        long m9359h2 = AbstractC10663dk2.f43578c.m9359h(j, abstractC1838e);
                        m29932l0 = C6664gz.m29932l0(i4);
                        m29934n0 = C6664gz.m29934n0(m9359h2);
                        m29928h0 = m29934n0 + m29932l0;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m10000q(i2, abstractC1838e)) {
                        int m9358g = AbstractC10663dk2.f43578c.m9358g(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i4);
                        m29930j0 = C6664gz.m29930j0(m9358g);
                        m29928h0 = m29930j0 + m29932l02;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m10000q(i2, abstractC1838e)) {
                        m29928h0 = C6664gz.m29928h0(i4);
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m10000q(i2, abstractC1838e)) {
                        m29928h0 = C6664gz.m29927g0(i4);
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m10000q(i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 1, i3);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!m10000q(i2, abstractC1838e)) {
                        break;
                    } else {
                        Object m9360i = AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e);
                        if (m9360i instanceof C7985qs) {
                            m29925e0 = C6664gz.m29925e0(i4, (C7985qs) m9360i);
                            i3 = m29925e0 + i3;
                            break;
                        } else {
                            m29932l03 = C6664gz.m29932l0(i4);
                            m29931k0 = C6664gz.m29931k0((String) m9360i);
                            m29925e0 = m29931k0 + m29932l03;
                            i3 = m29925e0 + i3;
                        }
                    }
                case 9:
                    if (m10000q(i2, abstractC1838e)) {
                        Object m9360i2 = AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e);
                        InterfaceC12234nM1 m9997n = m9997n(i2);
                        Class cls = AbstractC1842i.f21135a;
                        int m29932l05 = C6664gz.m29932l0(i4);
                        int mo9909a = ((AbstractC1834a) m9360i2).mo9909a(m9997n);
                        i3 = GD0.m2541w(mo9909a, mo9909a, m29932l05, i3);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (m10000q(i2, abstractC1838e)) {
                        m29928h0 = C6664gz.m29925e0(i4, (C7985qs) AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e));
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m10000q(i2, abstractC1838e)) {
                        int m9358g2 = AbstractC10663dk2.f43578c.m9358g(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i4);
                        m29930j0 = C6664gz.m29933m0(m9358g2);
                        m29928h0 = m29930j0 + m29932l02;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m10000q(i2, abstractC1838e)) {
                        int m9358g3 = AbstractC10663dk2.f43578c.m9358g(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i4);
                        m29930j0 = C6664gz.m29930j0(m9358g3);
                        m29928h0 = m29930j0 + m29932l02;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m10000q(i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 4, i3);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m10000q(i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 8, i3);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m10000q(i2, abstractC1838e)) {
                        int m9358g4 = AbstractC10663dk2.f43578c.m9358g(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i4);
                        m29930j0 = C6664gz.m29933m0((m9358g4 >> 31) ^ (m9358g4 << 1));
                        m29928h0 = m29930j0 + m29932l02;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m10000q(i2, abstractC1838e)) {
                        long m9359h3 = AbstractC10663dk2.f43578c.m9359h(j, abstractC1838e);
                        m29932l04 = C6664gz.m29932l0(i4);
                        m29934n02 = C6664gz.m29934n0((m9359h3 >> 63) ^ (m9359h3 << 1));
                        m29928h0 = m29934n02 + m29932l04;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (m10000q(i2, abstractC1838e)) {
                        m29928h0 = C6664gz.m29929i0(i4, (AbstractC1834a) AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e), m9997n(i2));
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    m29928h0 = AbstractC1842i.m10029f(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 19:
                    m29928h0 = AbstractC1842i.m10027d(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 20:
                    m29928h0 = AbstractC1842i.m10033j(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 21:
                    m29928h0 = AbstractC1842i.m10043t(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 22:
                    m29928h0 = AbstractC1842i.m10031h(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 23:
                    m29928h0 = AbstractC1842i.m10029f(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 24:
                    m29928h0 = AbstractC1842i.m10027d(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 25:
                    List m9972t = m9972t(abstractC1838e, j);
                    Class cls2 = AbstractC1842i.f21135a;
                    int size = m9972t.size();
                    i3 += size == 0 ? 0 : (C6664gz.m29932l0(i4) + 1) * size;
                    break;
                case 26:
                    m29928h0 = AbstractC1842i.m10040q(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 27:
                    m29928h0 = AbstractC1842i.m10035l(i4, m9972t(abstractC1838e, j), m9997n(i2));
                    i3 += m29928h0;
                    break;
                case 28:
                    m29928h0 = AbstractC1842i.m10024a(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 29:
                    m29928h0 = AbstractC1842i.m10041r(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 30:
                    m29928h0 = AbstractC1842i.m10025b(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 31:
                    m29928h0 = AbstractC1842i.m10027d(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 32:
                    m29928h0 = AbstractC1842i.m10029f(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 33:
                    m29928h0 = AbstractC1842i.m10036m(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 34:
                    m29928h0 = AbstractC1842i.m10038o(i4, m9972t(abstractC1838e, j));
                    i3 += m29928h0;
                    break;
                case 35:
                    int m10030g = AbstractC1842i.m10030g((List) unsafe.getObject(abstractC1838e, j));
                    if (m10030g > 0) {
                        i3 = GD0.m2541w(m10030g, C6664gz.m29932l0(i4), m10030g, i3);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int m10028e = AbstractC1842i.m10028e((List) unsafe.getObject(abstractC1838e, j));
                    if (m10028e > 0) {
                        i3 = GD0.m2541w(m10028e, C6664gz.m29932l0(i4), m10028e, i3);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int m10034k = AbstractC1842i.m10034k((List) unsafe.getObject(abstractC1838e, j));
                    if (m10034k > 0) {
                        i3 = GD0.m2541w(m10034k, C6664gz.m29932l0(i4), m10034k, i3);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int m10044u = AbstractC1842i.m10044u((List) unsafe.getObject(abstractC1838e, j));
                    if (m10044u > 0) {
                        i3 = GD0.m2541w(m10044u, C6664gz.m29932l0(i4), m10044u, i3);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int m10032i = AbstractC1842i.m10032i((List) unsafe.getObject(abstractC1838e, j));
                    if (m10032i > 0) {
                        i3 = GD0.m2541w(m10032i, C6664gz.m29932l0(i4), m10032i, i3);
                        break;
                    } else {
                        break;
                    }
                case BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE:
                    int m10030g2 = AbstractC1842i.m10030g((List) unsafe.getObject(abstractC1838e, j));
                    if (m10030g2 > 0) {
                        i3 = GD0.m2541w(m10030g2, C6664gz.m29932l0(i4), m10030g2, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    int m10028e2 = AbstractC1842i.m10028e((List) unsafe.getObject(abstractC1838e, j));
                    if (m10028e2 > 0) {
                        i3 = GD0.m2541w(m10028e2, C6664gz.m29932l0(i4), m10028e2, i3);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list = (List) unsafe.getObject(abstractC1838e, j);
                    Class cls3 = AbstractC1842i.f21135a;
                    int size2 = list.size();
                    if (size2 > 0) {
                        i3 = GD0.m2541w(size2, C6664gz.m29932l0(i4), size2, i3);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int m10042s = AbstractC1842i.m10042s((List) unsafe.getObject(abstractC1838e, j));
                    if (m10042s > 0) {
                        i3 = GD0.m2541w(m10042s, C6664gz.m29932l0(i4), m10042s, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE:
                    int m10026c = AbstractC1842i.m10026c((List) unsafe.getObject(abstractC1838e, j));
                    if (m10026c > 0) {
                        i3 = GD0.m2541w(m10026c, C6664gz.m29932l0(i4), m10026c, i3);
                        break;
                    } else {
                        break;
                    }
                case SDK_INIT_API_VALUE:
                    int m10028e3 = AbstractC1842i.m10028e((List) unsafe.getObject(abstractC1838e, j));
                    if (m10028e3 > 0) {
                        i3 = GD0.m2541w(m10028e3, C6664gz.m29932l0(i4), m10028e3, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_START_EVENT_VALUE:
                    int m10030g3 = AbstractC1842i.m10030g((List) unsafe.getObject(abstractC1838e, j));
                    if (m10030g3 > 0) {
                        i3 = GD0.m2541w(m10030g3, C6664gz.m29932l0(i4), m10030g3, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_CLICK_EVENT_VALUE:
                    int m10037n = AbstractC1842i.m10037n((List) unsafe.getObject(abstractC1838e, j));
                    if (m10037n > 0) {
                        i3 = GD0.m2541w(m10037n, C6664gz.m29932l0(i4), m10037n, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE:
                    int m10039p = AbstractC1842i.m10039p((List) unsafe.getObject(abstractC1838e, j));
                    if (m10039p > 0) {
                        i3 = GD0.m2541w(m10039p, C6664gz.m29932l0(i4), m10039p, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE:
                    List m9972t2 = m9972t(abstractC1838e, j);
                    InterfaceC12234nM1 m9997n2 = m9997n(i2);
                    Class cls4 = AbstractC1842i.f21135a;
                    int size3 = m9972t2.size();
                    if (size3 == 0) {
                        i = 0;
                    } else {
                        i = 0;
                        for (int i6 = 0; i6 < size3; i6++) {
                            i += C6664gz.m29929i0(i4, (AbstractC1834a) m9972t2.get(i6), m9997n2);
                        }
                    }
                    i3 += i;
                    break;
                case 50:
                    Object m9360i3 = AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e);
                    Object m9996m = m9996m(i2);
                    this.f21131n.getClass();
                    SV0.m6736a(m9360i3, m9996m);
                    break;
                case AD_REWARD_USER_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 8, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_REQUIRED_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 4, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        long m9967D = m9967D(j, abstractC1838e);
                        m29932l0 = C6664gz.m29932l0(i4);
                        m29934n0 = C6664gz.m29934n0(m9967D);
                        m29928h0 = m29934n0 + m29932l0;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case AD_BACKGROUND_BEFORE_IMPRESSION_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        long m9967D2 = m9967D(j, abstractC1838e);
                        m29932l0 = C6664gz.m29932l0(i4);
                        m29934n0 = C6664gz.m29934n0(m9967D2);
                        m29928h0 = m29934n0 + m29932l0;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case AD_CLOSED_BEFORE_IMPRESSION_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        int m9966C = m9966C(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i4);
                        m29930j0 = C6664gz.m29930j0(m9966C);
                        m29928h0 = m29930j0 + m29932l02;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case AD_VISIBILITY_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        m29928h0 = C6664gz.m29928h0(i4);
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_SUCCESS_CALLBACK_DURATION_MS_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        m29928h0 = C6664gz.m29927g0(i4);
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 1, i3);
                        break;
                    } else {
                        break;
                    }
                case AD_START_TO_BACKGROUND_DURATION_MS_VALUE:
                    if (!m10001s(i4, i2, abstractC1838e)) {
                        break;
                    } else {
                        Object m9360i4 = AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e);
                        if (m9360i4 instanceof C7985qs) {
                            m29925e0 = C6664gz.m29925e0(i4, (C7985qs) m9360i4);
                            i3 = m29925e0 + i3;
                            break;
                        } else {
                            m29932l03 = C6664gz.m29932l0(i4);
                            m29931k0 = C6664gz.m29931k0((String) m9360i4);
                            m29925e0 = m29931k0 + m29932l03;
                            i3 = m29925e0 + i3;
                        }
                    }
                case ASSET_PARTIAL_DOWNLOAD_DURATION_MS_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        Object m9360i5 = AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e);
                        InterfaceC12234nM1 m9997n3 = m9997n(i2);
                        Class cls5 = AbstractC1842i.f21135a;
                        int m29932l06 = C6664gz.m29932l0(i4);
                        int mo9909a2 = ((AbstractC1834a) m9360i5).mo9909a(m9997n3);
                        i3 = GD0.m2541w(mo9909a2, mo9909a2, m29932l06, i3);
                        break;
                    } else {
                        break;
                    }
                case APP_BACKGROUND_DURING_AD_LOAD_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        m29928h0 = C6664gz.m29925e0(i4, (C7985qs) AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e));
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        int m9966C2 = m9966C(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i4);
                        m29930j0 = C6664gz.m29933m0(m9966C2);
                        m29928h0 = m29930j0 + m29932l02;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case AD_PLAY_WITH_PARTIAL_DOWNLOAD_ASSET_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        int m9966C3 = m9966C(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i4);
                        m29930j0 = C6664gz.m29930j0(m9966C3);
                        m29928h0 = m29930j0 + m29932l02;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 4, i3);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        i3 = GD0.m2540v(i4, 8, i3);
                        break;
                    } else {
                        break;
                    }
                case BLACK_SCREEN_IS_DETECTED_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        int m9966C4 = m9966C(j, abstractC1838e);
                        m29932l02 = C6664gz.m29932l0(i4);
                        m29930j0 = C6664gz.m29933m0((m9966C4 >> 31) ^ (m9966C4 << 1));
                        m29928h0 = m29930j0 + m29932l02;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_PLAY_ASSET_TYPE_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        long m9967D3 = m9967D(j, abstractC1838e);
                        m29932l04 = C6664gz.m29932l0(i4);
                        m29934n02 = C6664gz.m29934n0((m9967D3 >> 63) ^ (m9967D3 << 1));
                        m29928h0 = m29934n02 + m29932l04;
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
                case NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE:
                    if (m10001s(i4, i2, abstractC1838e)) {
                        m29928h0 = C6664gz.m29929i0(i4, (AbstractC1834a) AbstractC10663dk2.f43578c.m9360i(j, abstractC1838e), m9997n(i2));
                        i3 += m29928h0;
                        break;
                    } else {
                        break;
                    }
            }
            i2 += 3;
        }
    }

    /* renamed from: q */
    public final boolean m10000q(int i, Object obj) {
        int i2 = this.f21118a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int m9982O = m9982O(i);
            long j2 = m9982O & 1048575;
            switch (m9969N(m9982O)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC10663dk2.f43578c.mo7735e(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC10663dk2.f43578c.mo7736f(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC10663dk2.f43578c.m9359h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC10663dk2.f43578c.m9359h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC10663dk2.f43578c.m9358g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC10663dk2.f43578c.m9359h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC10663dk2.f43578c.m9358g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC10663dk2.f43578c.mo7733c(j2, obj);
                case 8:
                    Object m9360i = AbstractC10663dk2.f43578c.m9360i(j2, obj);
                    if (m9360i instanceof String) {
                        return !((String) m9360i).isEmpty();
                    }
                    if (m9360i instanceof C7985qs) {
                        return !C7985qs.f55823c.equals(m9360i);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (AbstractC10663dk2.f43578c.m9360i(j2, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C7985qs.f55823c.equals(AbstractC10663dk2.f43578c.m9360i(j2, obj));
                case 11:
                    if (AbstractC10663dk2.f43578c.m9358g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC10663dk2.f43578c.m9358g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC10663dk2.f43578c.m9358g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC10663dk2.f43578c.m9359h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC10663dk2.f43578c.m9358g(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC10663dk2.f43578c.m9359h(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC10663dk2.f43578c.m9360i(j2, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i2 >>> 20)) & AbstractC10663dk2.f43578c.m9358g(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: s */
    public final boolean m10001s(int i, int i2, Object obj) {
        return AbstractC10663dk2.f43578c.m9358g((long) (this.f21118a[i2 + 2] & 1048575), obj) == i;
    }

    /* renamed from: u */
    public final void m10002u(int i, Object obj, Object obj2) {
        long m9982O = m9982O(i) & 1048575;
        Object m9360i = AbstractC10663dk2.f43578c.m9360i(m9982O, obj);
        SV0 sv0 = this.f21131n;
        if (m9360i != null) {
            sv0.getClass();
            if (!((PV0) m9360i).f11602a) {
                PV0 m5645c = PV0.f11601b.m5645c();
                SV0.m6737b(m5645c, m9360i);
                AbstractC10663dk2.m28882p(obj, m9982O, m5645c);
                m9360i = m5645c;
            }
        } else {
            sv0.getClass();
            m9360i = PV0.f11601b.m5645c();
            AbstractC10663dk2.m28882p(obj, m9982O, m9360i);
        }
        sv0.getClass();
        GD0.m2537s(obj2);
        throw null;
    }

    /* renamed from: v */
    public final void m10003v(int i, Object obj, Object obj2) {
        if (m10000q(i, obj2)) {
            long m9982O = m9982O(i) & 1048575;
            Unsafe unsafe = f21117p;
            Object object = unsafe.getObject(obj2, m9982O);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f21118a[i] + " is present but null: " + obj2);
            }
            InterfaceC12234nM1 m9997n = m9997n(i);
            if (!m10000q(i, obj)) {
                if (m9971r(object)) {
                    AbstractC1838e mo9984a = m9997n.mo9984a();
                    m9997n.mo9985b(mo9984a, object);
                    unsafe.putObject(obj, m9982O, mo9984a);
                } else {
                    unsafe.putObject(obj, m9982O, object);
                }
                m9978J(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m9982O);
            if (!m9971r(object2)) {
                AbstractC1838e mo9984a2 = m9997n.mo9984a();
                m9997n.mo9985b(mo9984a2, object2);
                unsafe.putObject(obj, m9982O, mo9984a2);
                object2 = mo9984a2;
            }
            m9997n.mo9985b(object2, object);
        }
    }

    /* renamed from: w */
    public final void m10004w(int i, Object obj, Object obj2) {
        int[] iArr = this.f21118a;
        int i2 = iArr[i];
        if (m10001s(i2, i, obj2)) {
            long m9982O = m9982O(i) & 1048575;
            Unsafe unsafe = f21117p;
            Object object = unsafe.getObject(obj2, m9982O);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            InterfaceC12234nM1 m9997n = m9997n(i);
            if (!m10001s(i2, i, obj)) {
                if (m9971r(object)) {
                    AbstractC1838e mo9984a = m9997n.mo9984a();
                    m9997n.mo9985b(mo9984a, object);
                    unsafe.putObject(obj, m9982O, mo9984a);
                } else {
                    unsafe.putObject(obj, m9982O, object);
                }
                m9979K(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m9982O);
            if (!m9971r(object2)) {
                AbstractC1838e mo9984a2 = m9997n.mo9984a();
                m9997n.mo9985b(mo9984a2, object2);
                unsafe.putObject(obj, m9982O, mo9984a2);
                object2 = mo9984a2;
            }
            m9997n.mo9985b(object2, object);
        }
    }

    /* renamed from: x */
    public final Object m10005x(int i, Object obj) {
        InterfaceC12234nM1 m9997n = m9997n(i);
        long m9982O = m9982O(i) & 1048575;
        if (!m10000q(i, obj)) {
            return m9997n.mo9984a();
        }
        Object object = f21117p.getObject(obj, m9982O);
        if (m9971r(object)) {
            return object;
        }
        AbstractC1838e mo9984a = m9997n.mo9984a();
        if (object != null) {
            m9997n.mo9985b(mo9984a, object);
        }
        return mo9984a;
    }

    /* renamed from: y */
    public final Object m10006y(int i, int i2, Object obj) {
        InterfaceC12234nM1 m9997n = m9997n(i2);
        if (!m10001s(i, i2, obj)) {
            return m9997n.mo9984a();
        }
        Object object = f21117p.getObject(obj, m9982O(i2) & 1048575);
        if (m9971r(object)) {
            return object;
        }
        AbstractC1838e mo9984a = m9997n.mo9984a();
        if (object != null) {
            m9997n.mo9985b(mo9984a, object);
        }
        return mo9984a;
    }
}
