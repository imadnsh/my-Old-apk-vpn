package p000;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: LC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0752LC implements InterfaceC0276EC {

    /* renamed from: a */
    public final AbstractC0340FC f8481a;

    /* renamed from: b */
    public final AbstractC0392G f8482b;

    /* renamed from: c */
    public final AtomicReference f8483c = new AtomicReference(null);

    /* renamed from: d */
    public final Object f8484d = new Object();

    /* renamed from: e */
    public final R31 f8485e;

    /* renamed from: f */
    public final C11113gW1 f8486f;

    /* renamed from: g */
    public final O31 f8487g;

    /* renamed from: h */
    public final P31 f8488h;

    /* renamed from: i */
    public final P31 f8489i;

    /* renamed from: j */
    public final O31 f8490j;

    /* renamed from: k */
    public final C7990qv f8491k;

    /* renamed from: l */
    public final C7990qv f8492l;

    /* renamed from: m */
    public final O31 f8493m;

    /* renamed from: n */
    public O31 f8494n;

    /* renamed from: o */
    public boolean f8495o;

    /* renamed from: p */
    public C0496HT f8496p;

    /* renamed from: q */
    public C9543Qm1 f8497q;

    /* renamed from: r */
    public C0752LC f8498r;

    /* renamed from: s */
    public int f8499s;

    /* renamed from: t */
    public final Ow2 f8500t;

    /* renamed from: u */
    public final C13366uG1 f8501u;

    /* renamed from: v */
    public final C6548fC f8502v;

    /* renamed from: w */
    public int f8503w;

    /* renamed from: x */
    public Function2 f8504x;

    public C0752LC(AbstractC0340FC abstractC0340FC, AbstractC0392G abstractC0392G) {
        this.f8481a = abstractC0340FC;
        this.f8482b = abstractC0392G;
        R31 r31 = new R31(new P31());
        this.f8485e = r31;
        C11113gW1 c11113gW1 = new C11113gW1();
        if (abstractC0340FC.mo2213d()) {
            c11113gW1.f45637k = new C12515p31();
        }
        if (abstractC0340FC.mo2215f()) {
            c11113gW1.m29790b();
        }
        this.f8486f = c11113gW1;
        this.f8487g = AbstractC11188gw2.m29909k();
        this.f8488h = new P31();
        this.f8489i = new P31();
        this.f8490j = AbstractC11188gw2.m29909k();
        C7990qv c7990qv = new C7990qv();
        this.f8491k = c7990qv;
        C7990qv c7990qv2 = new C7990qv();
        this.f8492l = c7990qv2;
        this.f8493m = AbstractC11188gw2.m29909k();
        this.f8494n = AbstractC11188gw2.m29909k();
        Ow2 ow2 = new Ow2(abstractC0340FC);
        this.f8500t = ow2;
        this.f8501u = new C13366uG1();
        C6548fC c6548fC = new C6548fC(abstractC0392G, abstractC0340FC, c11113gW1, r31, c7990qv, c7990qv2, ow2, this);
        abstractC0340FC.mo2225p(c6548fC);
        this.f8502v = c6548fC;
        this.f8504x = IK1.f6312a;
    }

    /* renamed from: A */
    public final void m4287A(Function2 function2) {
        boolean m4296i = m4296i();
        m4303p();
        AbstractC0340FC abstractC0340FC = this.f8481a;
        if (!m4296i) {
            this.f8504x = function2;
            abstractC0340FC.mo2210a(this, function2);
            return;
        }
        C6548fC c6548fC = this.f8502v;
        c6548fC.f44790z = 0;
        c6548fC.f44789y = true;
        this.f8504x = function2;
        abstractC0340FC.mo2210a(this, function2);
        c6548fC.m29370s();
    }

    /* renamed from: a */
    public final void m4288a() {
        this.f8483c.set(null);
        this.f8491k.f55853f.m31726W();
        this.f8492l.f55853f.m31726W();
        R31 r31 = this.f8485e;
        if (r31.f12876a.m5525g()) {
            return;
        }
        C13366uG1 c13366uG1 = this.f8501u;
        try {
            c13366uG1.m34869g(r31, this.f8502v.m29377z());
            c13366uG1.m34865b();
        } finally {
            c13366uG1.m34864a();
        }
    }

    /* renamed from: b */
    public final void m4289b(Object obj, boolean z) {
        int i;
        Object m5135g = this.f8487g.m5135g(obj);
        if (m5135g == null) {
            return;
        }
        boolean z2 = m5135g instanceof P31;
        P31 p31 = this.f8488h;
        P31 p312 = this.f8489i;
        O31 o31 = this.f8493m;
        if (!z2) {
            ND1 nd1 = (ND1) m5135g;
            if (AbstractC11188gw2.m29882P(o31, obj, nd1) || nd1.m4905c(obj) == EnumC12010lz0.f51992a) {
                return;
            }
            if (nd1.f9988g == null || z) {
                p31.m5519a(nd1);
                return;
            } else {
                p312.m5519a(nd1);
                return;
            }
        }
        P31 p313 = (P31) m5135g;
        Object[] objArr = p313.f11324b;
        long[] jArr = p313.f11323a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j) < 128) {
                        ND1 nd12 = (ND1) objArr[(i2 << 3) + i5];
                        if (!AbstractC11188gw2.m29882P(o31, obj, nd12)) {
                            i = i3;
                            if (nd12.m4905c(obj) != EnumC12010lz0.f51992a) {
                                if (nd12.f9988g == null || z) {
                                    p31.m5519a(nd12);
                                } else {
                                    p312.m5519a(nd12);
                                }
                            }
                            j >>= i;
                            i5++;
                            i3 = i;
                        }
                    }
                    i = i3;
                    j >>= i;
                    i5++;
                    i3 = i;
                }
                if (i4 != i3) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* renamed from: c */
    public final void m4290c(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        int i;
        long[] jArr;
        String str;
        long[] jArr2;
        String str2;
        long j4;
        boolean m5521c;
        String str3;
        long j5;
        long[] jArr3;
        long[] jArr4;
        int i2;
        long j6;
        boolean z2;
        int i3;
        long j7;
        long[] jArr5;
        long[] jArr6;
        char c2;
        long j8;
        int i4;
        int i5;
        long[] jArr7;
        boolean z3 = set instanceof C10114aM1;
        O31 o31 = this.f8490j;
        Object obj = null;
        int i6 = 8;
        if (z3) {
            P31 p31 = ((C10114aM1) set).f19991a;
            Object[] objArr = p31.f11324b;
            long[] jArr8 = p31.f11323a;
            int length = jArr8.length - 2;
            if (length >= 0) {
                int i7 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr8[i7];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i8 = 8 - ((~(i7 - length)) >>> 31);
                        int i9 = 0;
                        while (i9 < i8) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i7 << 3) + i9];
                                c2 = c3;
                                if (obj2 instanceof ND1) {
                                    ((ND1) obj2).m4905c(obj);
                                } else {
                                    m4289b(obj2, z);
                                    Object m5135g = o31.m5135g(obj2);
                                    if (m5135g != null) {
                                        if (m5135g instanceof P31) {
                                            P31 p312 = (P31) m5135g;
                                            Object[] objArr2 = p312.f11324b;
                                            long[] jArr9 = p312.f11323a;
                                            int length2 = jArr9.length - 2;
                                            if (length2 >= 0) {
                                                int i10 = i6;
                                                i4 = length;
                                                int i11 = 0;
                                                while (true) {
                                                    long j10 = jArr9[i11];
                                                    j8 = j9;
                                                    long[] jArr10 = jArr9;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                                        int i13 = 0;
                                                        while (i13 < i12) {
                                                            if ((j10 & 255) < 128) {
                                                                jArr7 = jArr8;
                                                                m4289b((C8024rR) objArr2[(i11 << 3) + i13], z);
                                                            } else {
                                                                jArr7 = jArr8;
                                                            }
                                                            j10 >>= i10;
                                                            i13++;
                                                            jArr8 = jArr7;
                                                        }
                                                        jArr6 = jArr8;
                                                        if (i12 != i10) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr6 = jArr8;
                                                    }
                                                    if (i11 == length2) {
                                                        break;
                                                    }
                                                    i11++;
                                                    jArr9 = jArr10;
                                                    j9 = j8;
                                                    jArr8 = jArr6;
                                                    i10 = 8;
                                                }
                                            }
                                        } else {
                                            jArr6 = jArr8;
                                            j8 = j9;
                                            i4 = length;
                                            m4289b((C8024rR) m5135g, z);
                                        }
                                        i5 = 8;
                                    }
                                }
                                jArr6 = jArr8;
                                j8 = j9;
                                i4 = length;
                                i5 = 8;
                            } else {
                                jArr6 = jArr8;
                                c2 = c3;
                                j8 = j9;
                                i4 = length;
                                i5 = i6;
                            }
                            j9 = j8 >> i5;
                            i9++;
                            length = i4;
                            i6 = i5;
                            c3 = c2;
                            jArr8 = jArr6;
                            obj = null;
                        }
                        jArr5 = jArr8;
                        c = c3;
                        int i14 = length;
                        if (i8 != i6) {
                            break;
                        } else {
                            length = i14;
                        }
                    } else {
                        jArr5 = jArr8;
                        c = 7;
                    }
                    if (i7 == length) {
                        break;
                    }
                    i7++;
                    jArr8 = jArr5;
                    obj = null;
                    i6 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof ND1) {
                    ((ND1) obj3).m4905c(null);
                } else {
                    m4289b(obj3, z);
                    Object m5135g2 = o31.m5135g(obj3);
                    if (m5135g2 != null) {
                        if (m5135g2 instanceof P31) {
                            P31 p313 = (P31) m5135g2;
                            Object[] objArr3 = p313.f11324b;
                            long[] jArr11 = p313.f11323a;
                            int length3 = jArr11.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j11 = jArr11[i];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i15 = 8 - ((~(i - length3)) >>> 31);
                                        for (int i16 = 0; i16 < i15; i16++) {
                                            if ((j11 & 255) < 128) {
                                                m4289b((C8024rR) objArr3[(i << 3) + i16], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i15 != 8) {
                                            break;
                                        }
                                    }
                                    i = i != length3 ? i + 1 : 0;
                                }
                            }
                        } else {
                            m4289b((C8024rR) m5135g2, z);
                        }
                    }
                }
            }
        }
        String str4 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>";
        O31 o312 = this.f8487g;
        P31 p314 = this.f8488h;
        if (z) {
            P31 p315 = this.f8489i;
            if (p315.m5526h()) {
                long[] jArr12 = o312.f10618a;
                int length4 = jArr12.length - 2;
                if (length4 >= 0) {
                    int i17 = 0;
                    while (true) {
                        long j12 = jArr12[i17];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i18 = 8 - ((~(i17 - length4)) >>> 31);
                            int i19 = 0;
                            while (i19 < i18) {
                                if ((j12 & j2) < j) {
                                    int i20 = (i17 << 3) + i19;
                                    Object obj4 = o312.f10619b[i20];
                                    Object obj5 = o312.f10620c[i20];
                                    if (obj5 instanceof P31) {
                                        AbstractC10379bz0.m10863o(obj5, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                        P31 p316 = (P31) obj5;
                                        Object[] objArr4 = p316.f11324b;
                                        long[] jArr13 = p316.f11323a;
                                        int length5 = jArr13.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i21 = 0;
                                            while (true) {
                                                long j13 = jArr13[i21];
                                                jArr4 = jArr12;
                                                i2 = length4;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i22 = 8 - ((~(i21 - length5)) >>> 31);
                                                    for (int i23 = 0; i23 < i22; i23 = i3 + 1) {
                                                        if ((j13 & j2) < j) {
                                                            i3 = i23;
                                                            int i24 = (i21 << 3) + i3;
                                                            j7 = j13;
                                                            ND1 nd1 = (ND1) objArr4[i24];
                                                            if (p315.m5521c(nd1) || p314.m5521c(nd1)) {
                                                                p316.m5531m(i24);
                                                            }
                                                        } else {
                                                            i3 = i23;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                    }
                                                    if (i22 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i21 == length5) {
                                                    break;
                                                }
                                                i21++;
                                                length4 = i2;
                                                jArr12 = jArr4;
                                            }
                                        } else {
                                            jArr4 = jArr12;
                                            i2 = length4;
                                            j6 = j12;
                                        }
                                        z2 = p316.m5525g();
                                    } else {
                                        jArr4 = jArr12;
                                        i2 = length4;
                                        j6 = j12;
                                        AbstractC10379bz0.m10863o(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        ND1 nd12 = (ND1) obj5;
                                        z2 = p315.m5521c(nd12) || p314.m5521c(nd12);
                                    }
                                    if (z2) {
                                        o312.m5140l(i20);
                                    }
                                } else {
                                    jArr4 = jArr12;
                                    i2 = length4;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i19++;
                                length4 = i2;
                                jArr12 = jArr4;
                            }
                            jArr3 = jArr12;
                            int i25 = length4;
                            if (i18 != 8) {
                                break;
                            } else {
                                length4 = i25;
                            }
                        } else {
                            jArr3 = jArr12;
                        }
                        if (i17 == length4) {
                            break;
                        }
                        i17++;
                        jArr12 = jArr3;
                    }
                }
                p315.m5520b();
                m4295h();
                return;
            }
        }
        if (p314.m5526h()) {
            long[] jArr14 = o312.f10618a;
            int length6 = jArr14.length - 2;
            if (length6 >= 0) {
                int i26 = 0;
                while (true) {
                    long j14 = jArr14[i26];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i27 = 8 - ((~(i26 - length6)) >>> 31);
                        int i28 = 0;
                        while (i28 < i27) {
                            if ((j14 & j2) < j) {
                                int i29 = (i26 << 3) + i28;
                                Object obj6 = o312.f10619b[i29];
                                Object obj7 = o312.f10620c[i29];
                                if (obj7 instanceof P31) {
                                    AbstractC10379bz0.m10863o(obj7, str4);
                                    P31 p317 = (P31) obj7;
                                    Object[] objArr5 = p317.f11324b;
                                    long[] jArr15 = p317.f11323a;
                                    int length7 = jArr15.length - 2;
                                    jArr2 = jArr14;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i30 = 0;
                                        while (true) {
                                            long j15 = jArr15[i30];
                                            Object[] objArr6 = objArr5;
                                            long[] jArr16 = jArr15;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i31 = 8 - ((~(i30 - length7)) >>> 31);
                                                int i32 = 0;
                                                while (i32 < i31) {
                                                    if ((j15 & j2) < j) {
                                                        str3 = str4;
                                                        int i33 = (i30 << 3) + i32;
                                                        j5 = j15;
                                                        if (p314.m5521c((ND1) objArr6[i33])) {
                                                            p317.m5531m(i33);
                                                        }
                                                    } else {
                                                        str3 = str4;
                                                        j5 = j15;
                                                    }
                                                    i32++;
                                                    str4 = str3;
                                                    j15 = j5 >> 8;
                                                }
                                                str2 = str4;
                                                if (i31 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str4;
                                            }
                                            if (i30 == length7) {
                                                break;
                                            }
                                            i30++;
                                            objArr5 = objArr6;
                                            jArr15 = jArr16;
                                            str4 = str2;
                                        }
                                    } else {
                                        str2 = str4;
                                        j4 = j14;
                                    }
                                    m5521c = p317.m5525g();
                                } else {
                                    jArr2 = jArr14;
                                    str2 = str4;
                                    j4 = j14;
                                    AbstractC10379bz0.m10863o(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                    m5521c = p314.m5521c((ND1) obj7);
                                }
                                if (m5521c) {
                                    o312.m5140l(i29);
                                }
                            } else {
                                jArr2 = jArr14;
                                str2 = str4;
                                j4 = j14;
                            }
                            i28++;
                            j14 = j4 >> 8;
                            jArr14 = jArr2;
                            str4 = str2;
                        }
                        jArr = jArr14;
                        str = str4;
                        if (i27 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr14;
                        str = str4;
                    }
                    if (i26 == length6) {
                        break;
                    }
                    i26++;
                    jArr14 = jArr;
                    str4 = str;
                }
            }
            m4295h();
            p314.m5520b();
        }
    }

    /* renamed from: d */
    public final void m4291d() {
        synchronized (this.f8484d) {
            try {
                m4292e(this.f8491k);
                m4301n();
            } catch (Throwable th) {
                try {
                    if (!this.f8485e.f12876a.m5525g()) {
                        C13366uG1 c13366uG1 = this.f8501u;
                        try {
                            c13366uG1.m34869g(this.f8485e, this.f8502v.m29377z());
                            c13366uG1.m34865b();
                            c13366uG1.m34864a();
                        } catch (Throwable th2) {
                            c13366uG1.m34864a();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    m4288a();
                    throw th3;
                }
            }
        }
    }

    @Override // p000.InterfaceC0276EC
    public final void dispose() {
        synchronized (this.f8484d) {
            try {
                if (this.f8502v.f44749F) {
                    AbstractC9119Iq1.m3679b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.f8503w != 3) {
                    this.f8503w = 3;
                    this.f8504x = IK1.f6313b;
                    C7990qv c7990qv = this.f8502v.f44755L;
                    if (c7990qv != null) {
                        m4292e(c7990qv);
                    }
                    boolean z = this.f8486f.f45628b > 0;
                    if (z || !this.f8485e.f12876a.m5525g()) {
                        C13366uG1 c13366uG1 = this.f8501u;
                        try {
                            c13366uG1.m34869g(this.f8485e, this.f8502v.m29377z());
                            if (z) {
                                C11602jW1 m29792f = this.f8486f.m29792f();
                                try {
                                    m29792f.m31574n(new C2025ca(this.f8501u, 1), m29792f.f50063t);
                                    m29792f.m31548H();
                                    m29792f.m31566e(true);
                                    this.f8482b.m2470b();
                                    this.f8482b.mo35496g();
                                    c13366uG1.m34866c();
                                } catch (Throwable th) {
                                    m29792f.m31566e(false);
                                    throw th;
                                }
                            }
                            c13366uG1.m34865b();
                            c13366uG1.m34864a();
                        } catch (Throwable th2) {
                            c13366uG1.m34864a();
                            throw th2;
                        }
                    }
                    C6548fC c6548fC = this.f8502v;
                    c6548fC.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c6548fC.f44766b.mo2230u(c6548fC);
                        c6548fC.f44748E.clear();
                        c6548fC.f44783s.clear();
                        c6548fC.f44769e.f55853f.m31726W();
                        c6548fC.f44786v = null;
                        c6548fC.f44765a.m2470b();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f8481a.mo2231v(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #9 {all -> 0x003e, blocks: (B:3:0x0013, B:5:0x0035, B:7:0x0039, B:11:0x0047, B:12:0x004b, B:16:0x0056, B:29:0x007d, B:31:0x008a, B:148:0x0043), top: B:2:0x0013 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m4292e(p000.C7990qv r34) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0752LC.m4292e(qv):void");
    }

    /* renamed from: f */
    public final void m4293f() {
        synchronized (this.f8484d) {
            try {
                if (this.f8492l.f55853f.m31729Z()) {
                    m4292e(this.f8492l);
                }
            } catch (Throwable th) {
                try {
                    if (!this.f8485e.f12876a.m5525g()) {
                        C13366uG1 c13366uG1 = this.f8501u;
                        try {
                            c13366uG1.m34869g(this.f8485e, this.f8502v.m29377z());
                            c13366uG1.m34865b();
                            c13366uG1.m34864a();
                        } catch (Throwable th2) {
                            c13366uG1.m34864a();
                            throw th2;
                        }
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    /* renamed from: g */
    public final void m4294g() {
        C13366uG1 c13366uG1;
        synchronized (this.f8484d) {
            try {
                this.f8502v.f44786v = null;
                if (!this.f8485e.f12876a.m5525g()) {
                    c13366uG1 = this.f8501u;
                    try {
                        c13366uG1.m34869g(this.f8485e, this.f8502v.m29377z());
                        c13366uG1.m34865b();
                        c13366uG1.m34864a();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (!this.f8485e.f12876a.m5525g()) {
                        c13366uG1 = this.f8501u;
                        try {
                            c13366uG1.m34869g(this.f8485e, this.f8502v.m29377z());
                            c13366uG1.m34865b();
                            c13366uG1.m34864a();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    m4288a();
                    throw th2;
                }
            }
        }
    }

    /* renamed from: h */
    public final void m4295h() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        long j4;
        char c2;
        long j5;
        long j6;
        int i2;
        boolean z;
        int i3;
        long j7;
        O31 o31 = this.f8490j;
        long[] jArr3 = o31.f10618a;
        int length = jArr3.length - 2;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i4 = 8;
        if (length >= 0) {
            int i5 = 0;
            long j9 = 128;
            while (true) {
                long j10 = jArr3[i5];
                j2 = 255;
                if ((((~j10) << c3) & j10 & j8) != j8) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((j10 & 255) < j9) {
                            c2 = c3;
                            int i8 = (i5 << 3) + i7;
                            j5 = j8;
                            Object obj = o31.f10619b[i8];
                            Object obj2 = o31.f10620c[i8];
                            boolean z2 = obj2 instanceof P31;
                            O31 o312 = this.f8487g;
                            if (z2) {
                                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                P31 p31 = (P31) obj2;
                                Object[] objArr = p31.f11324b;
                                long[] jArr4 = p31.f11323a;
                                j6 = j9;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j4 = j10;
                                    int i9 = i4;
                                    int i10 = 0;
                                    while (true) {
                                        long j11 = jArr4[i10];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j11) << c2) & j11 & j5) != j5) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                if ((j11 & 255) < j6) {
                                                    i3 = i12;
                                                    int i13 = (i10 << 3) + i3;
                                                    j7 = j11;
                                                    if (!o312.m5131c((C8024rR) objArr[i13])) {
                                                        p31.m5531m(i13);
                                                    }
                                                } else {
                                                    i3 = i12;
                                                    j7 = j11;
                                                }
                                                j11 = j7 >> i9;
                                                i12 = i3 + 1;
                                            }
                                            if (i11 != i9) {
                                                break;
                                            }
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    j4 = j10;
                                }
                                z = p31.m5525g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                j4 = j10;
                                j6 = j9;
                                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                z = !o312.m5131c((C8024rR) obj2);
                            }
                            if (z) {
                                o31.m5140l(i8);
                            }
                            i2 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            j4 = j10;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i2 = i4;
                        }
                        j10 = j4 >> i2;
                        i7++;
                        i4 = i2;
                        c3 = c2;
                        j8 = j5;
                        j9 = j6;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i14 = length;
                    c = c3;
                    j = j8;
                    j3 = j9;
                    if (i6 != i4) {
                        break;
                    } else {
                        length = i14;
                    }
                } else {
                    jArr = jArr3;
                    c = c3;
                    j = j8;
                    j3 = j9;
                }
                if (i5 == length) {
                    break;
                }
                i5++;
                c3 = c;
                j8 = j;
                j9 = j3;
                jArr3 = jArr;
                i4 = 8;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        P31 p312 = this.f8489i;
        if (!p312.m5526h()) {
            return;
        }
        Object[] objArr2 = p312.f11324b;
        long[] jArr5 = p312.f11323a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j12 = jArr5[i15];
            if ((((~j12) << c) & j12 & j) != j) {
                int i16 = 8 - ((~(i15 - length3)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((j12 & j2) < j3) {
                        int i18 = (i15 << 3) + i17;
                        if (!(((ND1) objArr2[i18]).f9988g != null)) {
                            p312.m5531m(i18);
                        }
                    }
                    j12 >>= 8;
                }
                if (i16 != 8) {
                    return;
                }
            }
            if (i15 == length3) {
                return;
            } else {
                i15++;
            }
        }
    }

    /* renamed from: i */
    public final boolean m4296i() {
        boolean z;
        synchronized (this.f8484d) {
            z = true;
            if (this.f8503w != 1) {
                z = false;
            }
            if (z) {
                this.f8503w = 0;
            }
        }
        return z;
    }

    /* renamed from: j */
    public final void m4297j(Function2 function2) {
        try {
            synchronized (this.f8484d) {
                m4300m();
                O31 o31 = this.f8494n;
                this.f8494n = AbstractC11188gw2.m29909k();
                try {
                    C6548fC c6548fC = this.f8502v;
                    C0496HT c0496ht = this.f8496p;
                    if (!c6548fC.f44769e.f55853f.m31728Y()) {
                        AbstractC6613gC.m29747a("Expected applyChanges() to have been called");
                    }
                    c6548fC.f44759P = c0496ht;
                    try {
                        c6548fC.m29365n(o31, function2);
                    } finally {
                        c6548fC.f44759P = null;
                    }
                } catch (Throwable th) {
                    this.f8494n = o31;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.f8485e.f12876a.m5525g()) {
                    C13366uG1 c13366uG1 = this.f8501u;
                    try {
                        c13366uG1.m34869g(this.f8485e, this.f8502v.m29377z());
                        c13366uG1.m34865b();
                        c13366uG1.m34864a();
                    } catch (Throwable th3) {
                        c13366uG1.m34864a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                m4288a();
                throw th4;
            }
        }
    }

    /* renamed from: k */
    public final C9543Qm1 m4298k(boolean z, Function2 function2) {
        if (this.f8497q != null) {
            AbstractC9119Iq1.m3679b("A pausable composition is in progress");
        }
        C9543Qm1 c9543Qm1 = new C9543Qm1(this, this.f8481a, this.f8502v, this.f8485e, function2, z, this.f8482b, this.f8484d);
        this.f8497q = c9543Qm1;
        return c9543Qm1;
    }

    /* renamed from: l */
    public final void m4299l() {
        C13366uG1 c13366uG1;
        synchronized (this.f8484d) {
            try {
                if (this.f8497q != null) {
                    AbstractC9119Iq1.m3679b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.f8486f.f45628b > 0;
                try {
                    try {
                        if (!z) {
                            if (!this.f8485e.f12876a.m5525g()) {
                            }
                            this.f8487g.m5129a();
                            this.f8490j.m5129a();
                            this.f8494n.m5129a();
                            this.f8491k.f55853f.m31726W();
                            this.f8492l.f55853f.m31726W();
                            C6548fC c6548fC = this.f8502v;
                            c6548fC.f44748E.clear();
                            c6548fC.f44783s.clear();
                            c6548fC.f44769e.f55853f.m31726W();
                            c6548fC.f44786v = null;
                            this.f8503w = 1;
                        }
                        c13366uG1.m34869g(this.f8485e, this.f8502v.m29377z());
                        if (z) {
                            C11602jW1 m29792f = this.f8486f.m29792f();
                            try {
                                m29792f.m31574n(new C6719hq(2, this.f8501u, m29792f), m29792f.f50063t);
                                m29792f.m31566e(true);
                                this.f8482b.mo35496g();
                                c13366uG1.m34866c();
                            } catch (Throwable th) {
                                m29792f.m31566e(false);
                                throw th;
                            }
                        }
                        c13366uG1.m34865b();
                        c13366uG1.m34864a();
                        this.f8487g.m5129a();
                        this.f8490j.m5129a();
                        this.f8494n.m5129a();
                        this.f8491k.f55853f.m31726W();
                        this.f8492l.f55853f.m31726W();
                        C6548fC c6548fC2 = this.f8502v;
                        c6548fC2.f44748E.clear();
                        c6548fC2.f44783s.clear();
                        c6548fC2.f44769e.f55853f.m31726W();
                        c6548fC2.f44786v = null;
                        this.f8503w = 1;
                    } catch (Throwable th2) {
                        c13366uG1.m34864a();
                        throw th2;
                    }
                    c13366uG1 = this.f8501u;
                } finally {
                    Trace.endSection();
                }
                Trace.beginSection("Compose:deactivate");
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: m */
    public final void m4300m() {
        Object obj = AbstractC14007yB2.f60958b;
        AtomicReference atomicReference = this.f8483c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                AbstractC6613gC.m29748b("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                m4290c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                AbstractC6613gC.m29748b("corrupt pendingModifications drain: " + atomicReference);
                throw new KotlinNothingValueException();
            }
            for (Set set : (Set[]) andSet) {
                m4290c(set, true);
            }
        }
    }

    /* renamed from: n */
    public final void m4301n() {
        AtomicReference atomicReference = this.f8483c;
        Object andSet = atomicReference.getAndSet(null);
        if (AbstractC10379bz0.m10859k(andSet, AbstractC14007yB2.f60958b)) {
            return;
        }
        if (andSet instanceof Set) {
            m4290c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                m4290c(set, false);
            }
            return;
        }
        if (andSet != null) {
            AbstractC6613gC.m29748b("corrupt pendingModifications drain: " + atomicReference);
            throw new KotlinNothingValueException();
        }
        if (this.f8497q == null) {
            AbstractC6613gC.m29747a("calling recordModificationsOf and applyChanges concurrently is not supported");
        }
    }

    /* renamed from: o */
    public final void m4302o() {
        C13972y00 c13972y00 = C13972y00.f60869a;
        AtomicReference atomicReference = this.f8483c;
        Object andSet = atomicReference.getAndSet(c13972y00);
        if (AbstractC10379bz0.m10859k(andSet, AbstractC14007yB2.f60958b) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            m4290c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            AbstractC6613gC.m29748b("corrupt pendingModifications drain: " + atomicReference);
            throw new KotlinNothingValueException();
        }
        for (Set set : (Set[]) andSet) {
            m4290c(set, false);
        }
    }

    /* renamed from: p */
    public final void m4303p() {
        int i = this.f8503w;
        if (i != 0) {
            AbstractC9119Iq1.m3679b(i != 1 ? i != 2 ? i != 3 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (this.f8497q == null) {
            return;
        }
        AbstractC9119Iq1.m3679b("A pausable composition is in progress");
    }

    /* renamed from: q */
    public final void m4304q(ArrayList arrayList) {
        R31 r31 = this.f8485e;
        C6548fC c6548fC = this.f8502v;
        if (arrayList.size() > 0) {
            ((AbstractC13327u21) ((Pair) arrayList.get(0)).f51157a).getClass();
            throw null;
        }
        try {
            c6548fC.getClass();
            try {
                c6548fC.m29315B(arrayList);
                c6548fC.m29355i();
            } catch (Throwable th) {
                c6548fC.m29339a();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!r31.f12876a.m5525g()) {
                    C13366uG1 c13366uG1 = this.f8501u;
                    try {
                        c13366uG1.m34869g(r31, c6548fC.m29377z());
                        c13366uG1.m34865b();
                        c13366uG1.m34864a();
                    } catch (Throwable th3) {
                        c13366uG1.m34864a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                m4288a();
                throw th4;
            }
        }
    }

    /* renamed from: r */
    public final EnumC12010lz0 m4305r(ND1 nd1, Object obj) {
        C0752LC c0752lc;
        int i = nd1.f9983b;
        if ((i & 2) != 0) {
            nd1.f9983b = i | 4;
        }
        C1009P7 c1009p7 = nd1.f9984c;
        if (c1009p7 == null || !c1009p7.m5540a()) {
            return EnumC12010lz0.f51992a;
        }
        if (this.f8486f.m29793j(c1009p7)) {
            if (nd1.f9985d == null) {
                return EnumC12010lz0.f51992a;
            }
            EnumC12010lz0 m4307t = m4307t(nd1, c1009p7, obj);
            if (m4307t != EnumC12010lz0.f51992a) {
                this.f8500t.m5459j();
            }
            return m4307t;
        }
        synchronized (this.f8484d) {
            c0752lc = this.f8498r;
        }
        if (c0752lc != null) {
            C6548fC c6548fC = c0752lc.f8502v;
            if (c6548fC.f44749F && c6548fC.m29348e0(nd1, obj)) {
                return EnumC12010lz0.f51995d;
            }
        }
        return EnumC12010lz0.f51992a;
    }

    /* renamed from: s */
    public final void m4306s() {
        C0752LC c0752lc;
        synchronized (this.f8484d) {
            try {
                for (Object obj : this.f8486f.f45629c) {
                    ND1 nd1 = obj instanceof ND1 ? (ND1) obj : null;
                    if (nd1 != null && (c0752lc = nd1.f9982a) != null) {
                        c0752lc.m4305r(nd1, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: t */
    public final EnumC12010lz0 m4307t(ND1 nd1, C1009P7 c1009p7, Object obj) {
        C0752LC c0752lc;
        int i;
        synchronized (this.f8484d) {
            try {
                C0752LC c0752lc2 = this.f8498r;
                if (c0752lc2 != null) {
                    C11113gW1 c11113gW1 = this.f8486f;
                    int i2 = this.f8499s;
                    if (c11113gW1.f45633g) {
                        AbstractC6613gC.m29747a("Writer is active");
                    }
                    if (i2 < 0 || i2 >= c11113gW1.f45628b) {
                        AbstractC6613gC.m29747a("Invalid group index");
                    }
                    if (c11113gW1.m29793j(c1009p7)) {
                        int i3 = c11113gW1.f45627a[(i2 * 5) + 3] + i2;
                        int i4 = c1009p7.f11348a;
                        c0752lc = (i2 <= i4 && i4 < i3) ? c0752lc2 : null;
                    }
                    c0752lc2 = null;
                }
                if (c0752lc == null) {
                    C6548fC c6548fC = this.f8502v;
                    if (c6548fC.f44749F && c6548fC.m29348e0(nd1, obj)) {
                        return EnumC12010lz0.f51995d;
                    }
                    if (obj == null) {
                        this.f8494n.m5141m(nd1, W81.f16757i);
                    } else if (obj instanceof C8024rR) {
                        Object m5135g = this.f8494n.m5135g(nd1);
                        if (m5135g != null) {
                            if (m5135g instanceof P31) {
                                P31 p31 = (P31) m5135g;
                                Object[] objArr = p31.f11324b;
                                long[] jArr = p31.f11323a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i5 = 0;
                                    loop0: while (true) {
                                        long j = jArr[i5];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i6 = 8;
                                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                                            int i8 = 0;
                                            while (i8 < i7) {
                                                if ((j & 255) < 128) {
                                                    i = i6;
                                                    if (objArr[(i5 << 3) + i8] == W81.f16757i) {
                                                        break loop0;
                                                    }
                                                } else {
                                                    i = i6;
                                                }
                                                j >>= i;
                                                i8++;
                                                i6 = i;
                                            }
                                            if (i7 != i6) {
                                                break;
                                            }
                                        }
                                        if (i5 == length) {
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                            } else if (m5135g == W81.f16757i) {
                            }
                        }
                        AbstractC11188gw2.m29900f(this.f8494n, nd1, obj);
                    } else {
                        this.f8494n.m5141m(nd1, W81.f16757i);
                    }
                }
                if (c0752lc != null) {
                    return c0752lc.m4307t(nd1, c1009p7, obj);
                }
                this.f8481a.mo2221l(this);
                return this.f8502v.f44749F ? EnumC12010lz0.f51994c : EnumC12010lz0.f51993b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: u */
    public final void m4308u(Object obj) {
        Object m5135g = this.f8487g.m5135g(obj);
        if (m5135g == null) {
            return;
        }
        boolean z = m5135g instanceof P31;
        O31 o31 = this.f8493m;
        if (!z) {
            ND1 nd1 = (ND1) m5135g;
            if (nd1.m4905c(obj) == EnumC12010lz0.f51995d) {
                AbstractC11188gw2.m29900f(o31, obj, nd1);
                return;
            }
            return;
        }
        P31 p31 = (P31) m5135g;
        Object[] objArr = p31.f11324b;
        long[] jArr = p31.f11323a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        ND1 nd12 = (ND1) objArr[(i << 3) + i3];
                        if (nd12.m4905c(obj) == EnumC12010lz0.f51995d) {
                            AbstractC11188gw2.m29900f(o31, obj, nd12);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m4309v(java.util.Set r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            boolean r2 = r1 instanceof p000.C10114aM1
            O31 r3 = r0.f8490j
            O31 r4 = r0.f8487g
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L5e
            aM1 r1 = (p000.C10114aM1) r1
            P31 r1 = r1.f19991a
            java.lang.Object[] r2 = r1.f11324b
            long[] r1 = r1.f11323a
            int r7 = r1.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L7b
            r8 = r5
        L1c:
            r9 = r1[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L59
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r5
        L36:
            if (r13 >= r11) goto L57
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.32E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L53
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r2[r14]
            boolean r15 = r4.m5131c(r14)
            if (r15 != 0) goto L52
            boolean r14 = r3.m5131c(r14)
            if (r14 == 0) goto L53
        L52:
            return r6
        L53:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L36
        L57:
            if (r11 != r12) goto L7b
        L59:
            if (r8 == r7) goto L7b
            int r8 = r8 + 1
            goto L1c
        L5e:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r1.next()
            boolean r7 = r4.m5131c(r2)
            if (r7 != 0) goto L7a
            boolean r2 = r3.m5131c(r2)
            if (r2 == 0) goto L64
        L7a:
            return r6
        L7b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0752LC.m4309v(java.util.Set):boolean");
    }

    /* renamed from: w */
    public final boolean m4310w() {
        synchronized (this.f8484d) {
            C9543Qm1 c9543Qm1 = this.f8497q;
            boolean z = false;
            if (c9543Qm1 != null && (c9543Qm1.f12668h.get() != EnumC9651Sm1.f14122e || c9543Qm1.f12669i != AbstractC1609YI.m8525g())) {
                AtomicReference atomicReference = c9543Qm1.f12668h;
                EnumC9651Sm1 enumC9651Sm1 = EnumC9651Sm1.f14123f;
                EnumC9651Sm1 enumC9651Sm12 = EnumC9651Sm1.f14121d;
                while (!atomicReference.compareAndSet(enumC9651Sm1, enumC9651Sm12) && atomicReference.get() == enumC9651Sm1) {
                }
                ((C12349o31) c9543Qm1.f12672l.f5793a).m32900a(9);
                return false;
            }
            m4300m();
            try {
                O31 o31 = this.f8494n;
                this.f8494n = AbstractC11188gw2.m29909k();
                try {
                    C6548fC c6548fC = this.f8502v;
                    C0496HT c0496ht = this.f8496p;
                    C11628jg1 c11628jg1 = c6548fC.f44769e.f55853f;
                    if (!c11628jg1.m31728Y()) {
                        AbstractC6613gC.m29747a("Expected applyChanges() to have been called");
                    }
                    if (o31.f10622e > 0 || !c6548fC.f44783s.isEmpty()) {
                        c6548fC.f44759P = c0496ht;
                        try {
                            c6548fC.m29365n(o31, null);
                            c6548fC.f44759P = null;
                            z = c11628jg1.m31729Z();
                        } catch (Throwable th) {
                            c6548fC.f44759P = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        m4301n();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.f8494n = o31;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.f8485e.f12876a.m5525g()) {
                        C13366uG1 c13366uG1 = this.f8501u;
                        try {
                            c13366uG1.m34869g(this.f8485e, this.f8502v.m29377z());
                            c13366uG1.m34865b();
                            c13366uG1.m34864a();
                        } catch (Throwable th4) {
                            c13366uG1.m34864a();
                            throw th4;
                        }
                    }
                    throw th3;
                } catch (Throwable th5) {
                    m4288a();
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.Set[]] */
    /* renamed from: x */
    public final void m4311x(C10114aM1 c10114aM1) {
        C10114aM1 c10114aM12;
        while (true) {
            Object obj = this.f8483c.get();
            if (obj == null || obj.equals(AbstractC14007yB2.f60958b)) {
                c10114aM12 = c10114aM1;
            } else if (obj instanceof Set) {
                c10114aM12 = new Set[]{obj, c10114aM1};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f8483c).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                ?? copyOf = Arrays.copyOf(setArr, length + 1);
                copyOf[length] = c10114aM1;
                c10114aM12 = copyOf;
            }
            AtomicReference atomicReference = this.f8483c;
            while (!atomicReference.compareAndSet(obj, c10114aM12)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.f8484d) {
                    m4301n();
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m4312y(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0752LC.m4312y(java.lang.Object):void");
    }

    /* renamed from: z */
    public final void m4313z(Object obj) {
        synchronized (this.f8484d) {
            try {
                m4308u(obj);
                Object m5135g = this.f8490j.m5135g(obj);
                if (m5135g != null) {
                    if (m5135g instanceof P31) {
                        P31 p31 = (P31) m5135g;
                        Object[] objArr = p31.f11324b;
                        long[] jArr = p31.f11323a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            m4308u((C8024rR) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    }
                                }
                                if (i == length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    } else {
                        m4308u((C8024rR) m5135g);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
