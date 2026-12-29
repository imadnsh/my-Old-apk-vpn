package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.RouteInfo;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;
import androidx.work.impl.WorkDatabase;
import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: bv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10369bv2 {

    /* renamed from: a */
    public static final C8352wB f22150a = new C8352wB(new C0307Eg(25), false, -343697759);

    /* renamed from: b */
    public static final C8352wB f22151b = new C8352wB(new C0307Eg(26), false, 1621493442);

    /* renamed from: c */
    public static final Gs2 f22152c = new Gs2(0.31006f, 0.31616f);

    /* renamed from: d */
    public static final Gs2 f22153d = new Gs2(0.34567f, 0.3585f);

    /* renamed from: e */
    public static final Gs2 f22154e = new Gs2(0.32168f, 0.33767f);

    /* renamed from: f */
    public static final Gs2 f22155f = new Gs2(0.31271f, 0.32902f);

    /* renamed from: g */
    public static final float[] f22156g = {0.964212f, 1.0f, 0.825188f};

    /* renamed from: h */
    public static final StackTraceElement[] f22157h = new StackTraceElement[0];

    /* renamed from: i */
    public static final C9701Tk1 f22158i = new C9701Tk1(6);

    /* renamed from: j */
    public static final Object f22159j = new Object();

    /* renamed from: A */
    public static String m10764A(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    /* renamed from: B */
    public static final HashMap m10765B(String str, Serializable serializable) {
        return AbstractC10949fW0.m29436i0(new Pair(str, serializable));
    }

    /* renamed from: C */
    public static final HashMap m10766C(String str, Serializable serializable, String str2, Serializable serializable2, String str3, Serializable serializable3) {
        return AbstractC10949fW0.m29436i0(new Pair(str, serializable), new Pair(str2, serializable2), new Pair(str3, serializable3));
    }

    /* renamed from: D */
    public static final HashMap m10767D(String str, String str2) {
        return AbstractC10949fW0.m29436i0(new Pair("bubbled", str), new Pair("captured", str2));
    }

    /* renamed from: G */
    public static final C1627Ya m10768G(InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        View view = (View) c6548fC.m29357j(AbstractC1010P8.f11361f);
        boolean m29349f = c6548fC.m29349f(view);
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29349f || m29325L == z81) {
            m29325L = new C1627Ya(view, null, interfaceC13254te0);
            c6548fC.m29358j0(m29325L);
        }
        C1627Ya c1627Ya = (C1627Ya) m29325L;
        boolean m29353h = c6548fC.m29353h(c1627Ya);
        Object m29325L2 = c6548fC.m29325L();
        if (m29353h || m29325L2 == z81) {
            m29325L2 = new C1301Ta(c1627Ya, 3);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2877e(c1627Ya, (Function1) m29325L2, c6548fC);
        return c1627Ya;
    }

    /* renamed from: H */
    public static C9929Xq1 m10769H(String str, T41 t41, Function1 function1, C8224uF c8224uF, int i) {
        if ((i & 2) != 0) {
            t41 = null;
        }
        if ((i & 4) != 0) {
            function1 = C9267Lj1.f8855s;
        }
        if ((i & 8) != 0) {
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            c8224uF = AbstractC1676ZI.m8923b(ExecutorC0554IO.f6345b.plus(AbstractC1609YI.m8520b()));
        }
        return new C9929Xq1(str, t41, function1, c8224uF);
    }

    /* renamed from: I */
    public static int m10770I(int i, ParsableByteArray parsableByteArray) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return parsableByteArray.readUnsignedByte() + 1;
            case 7:
                return parsableByteArray.readUnsignedShort() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    /* renamed from: J */
    public static final void m10771J(View view) {
        AbstractC10379bz0.m10865q(view, "<this>");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.endViewTransition(view);
            viewGroup.removeView(view);
        }
        view.setVisibility(0);
        view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: K */
    public static final long m10772K(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: L */
    public static final Rect m10773L(C8808Cx0 c8808Cx0) {
        return new Rect(c8808Cx0.f2320a, c8808Cx0.f2321b, c8808Cx0.f2322c, c8808Cx0.f2323d);
    }

    /* renamed from: M */
    public static final RectF m10774M(C11403iE1 c11403iE1) {
        return new RectF(c11403iE1.f47005a, c11403iE1.f47006b, c11403iE1.f47007c, c11403iE1.f47008d);
    }

    /* renamed from: N */
    public static final C11403iE1 m10775N(Rect rect) {
        return new C11403iE1(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: O */
    public static final C11403iE1 m10776O(RectF rectF) {
        return new C11403iE1(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* renamed from: P */
    public static C0095BR m10777P(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "changeOptions");
        C0291ER c0291er = new C0291ER();
        function1.invoke(c0291er);
        c0291er.f3374a = true;
        return new C0095BR(c0291er);
    }

    /* renamed from: Q */
    public static Object m10778Q(Function2 function2, Object obj, InterfaceC8489yF interfaceC8489yF) {
        AbstractC10379bz0.m10865q(function2, "<this>");
        AbstractC10379bz0.m10865q(interfaceC8489yF, "completion");
        InterfaceC0481HG interfaceC0481HG = interfaceC8489yF.get$context();
        Object c10869ez0 = interfaceC0481HG == C12505p00.f54523a ? new C10869ez0(interfaceC8489yF) : new C11032fz0(interfaceC8489yF, interfaceC0481HG);
        Cg2.m1340p(2, function2);
        return function2.invoke(obj, c10869ez0);
    }

    /* renamed from: a */
    public static final void m10779a(final AbstractC9917Xk1 abstractC9917Xk1, final InterfaceC11202h11 interfaceC11202h11, final C13273tk1 c13273tk1, final C13762wk1 c13762wk1, final int i, final float f, final C0184Cn c0184Cn, GW1 gw1, final boolean z, InterfaceC13016s71 interfaceC13016s71, MW1 mw1, C8083s9 c8083s9, final C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, final int i2) {
        int i3;
        int i4;
        C0184Cn c0184Cn2;
        final GW1 gw12;
        final InterfaceC13016s71 interfaceC13016s712;
        final MW1 mw12;
        final C8083s9 c8083s92;
        int i5;
        InterfaceC13016s71 interfaceC13016s713;
        C8083s9 m1954a;
        GW1 gw13;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1860873769);
        if ((i2 & 6) == 0) {
            i3 = (c6548fC.m29349f(abstractC9917Xk1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c6548fC.m29349f(c13273tk1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= c6548fC.m29349f(c13762wk1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 = i;
            i3 |= c6548fC.m29345d(i4) ? 16384 : 8192;
        } else {
            i4 = i;
        }
        if ((i2 & 196608) == 0) {
            i3 |= c6548fC.m29343c(f) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i2) == 0) {
            c0184Cn2 = c0184Cn;
            i3 |= c6548fC.m29349f(c0184Cn2) ? 1048576 : 524288;
        } else {
            c0184Cn2 = c0184Cn;
        }
        if ((12582912 & i2) == 0) {
            i3 |= 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= c6548fC.m29351g(z) ? 67108864 : 33554432;
        }
        int i6 = i3 | 805306368;
        if (c6548fC.m29327O(i6 & 1, (306783379 & i6) != 306783378)) {
            c6548fC.m29332T();
            if ((i2 & 1) == 0 || c6548fC.m29376y()) {
                int i7 = 196608 | (i6 & 14);
                C9377Nk1 c9377Nk1 = new C9377Nk1();
                C7529kM m1525a = DY1.m1525a(c6548fC);
                Object obj = Op2.f11164a;
                MY1 m4049x0 = AbstractC0677K8.m4049x0(400.0f, 1, Float.valueOf(1));
                InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h);
                EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) c6548fC.m29357j(AbstractC1277TC.f14557n);
                boolean m29349f = ((((i7 & 14) ^ 6) > 4 && c6548fC.m29349f(abstractC9917Xk1)) || (i7 & 6) == 4) | c6548fC.m29349f(m1525a) | c6548fC.m29349f(m4049x0) | c6548fC.m29349f(c9377Nk1) | c6548fC.m29349f(interfaceC2015cR) | c6548fC.m29345d(enumC10270bJ0.ordinal());
                Object m29325L = c6548fC.m29325L();
                Object obj2 = C1472WB.f16785a;
                Object obj3 = m29325L;
                if (m29349f || m29325L == obj2) {
                    C13051sM0 c13051sM0 = new C13051sM0(abstractC9917Xk1, new C7946qF(4, abstractC9917Xk1, enumC10270bJ0), c9377Nk1);
                    float f2 = KW1.f8015a;
                    Object gw14 = new GW1(c13051sM0, m1525a, m4049x0);
                    c6548fC.m29358j0(gw14);
                    obj3 = gw14;
                }
                GW1 gw15 = (GW1) obj3;
                i5 = i6 & (-29360129);
                EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
                int i8 = (i6 & 14) | 432;
                boolean z2 = (((i8 & 14) ^ 6) > 4 && c6548fC.m29349f(abstractC9917Xk1)) || (i8 & 6) == 4;
                Object m29325L2 = c6548fC.m29325L();
                if (z2 || m29325L2 == obj2) {
                    m29325L2 = new C7736nP(abstractC9917Xk1);
                    c6548fC.m29358j0(m29325L2);
                }
                interfaceC13016s713 = (C7736nP) m29325L2;
                mw12 = C6505eZ.f44225i;
                m1954a = AbstractC8889Ej1.m1954a(c6548fC);
                gw13 = gw15;
            } else {
                c6548fC.m29330R();
                i5 = i6 & (-29360129);
                gw13 = gw1;
                interfaceC13016s713 = interfaceC13016s71;
                mw12 = mw1;
                m1954a = c8083s9;
            }
            c6548fC.m29368q();
            EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4454a;
            int i9 = i5 >> 6;
            int i10 = i5 << 12;
            Cg2.m1317d(interfaceC11202h11, abstractC9917Xk1, c13273tk1, gw13, z, m1954a, i4, f, c13762wk1, interfaceC13016s713, c0184Cn2, mw12, c8352wB, c6548fC, ((i5 >> 3) & 14) | 24576 | ((i5 << 3) & 112) | (i5 & 896) | ((i5 >> 18) & 7168) | (3670016 & i9) | (234881024 & i10) | (i10 & 1879048192), ((i5 >> 9) & 14) | 3456 | (57344 & i9) | 1769472);
            gw12 = gw13;
            c8083s92 = m1954a;
            interfaceC13016s712 = interfaceC13016s713;
        } else {
            c6548fC.m29330R();
            gw12 = gw1;
            interfaceC13016s712 = interfaceC13016s71;
            mw12 = mw1;
            c8083s92 = c8083s9;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: Ck1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int m1345r0 = Cg2.m1345r0(i2 | 1);
                    AbstractC10369bv2.m10779a(AbstractC9917Xk1.this, interfaceC11202h11, c13273tk1, c13762wk1, i, f, c0184Cn, gw12, z, interfaceC13016s712, mw12, c8083s92, c8352wB, (InterfaceC1537XB) obj4, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m10780b(InterfaceC11202h11 interfaceC11202h11, AbstractC10695dv1 abstractC10695dv1, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C8352wB c8352wB2 = Cg2.f2135a;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-714464401);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(abstractC10695dv1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(c8352wB2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 2048 : 1024;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                C9433Ol1 c9433Ol1 = new C9433Ol1(null, Y81.f18282g);
                c6548fC.m29358j0(c9433Ol1);
                m29325L = c9433Ol1;
            }
            C1974bn m10788j = m10788j(c8352wB2, c6548fC, (i2 >> 6) & 14);
            AbstractC9028Gz0.m2871b(abstractC10695dv1.mo1432a(m10788j), FB1.m2174x0(274270255, new C2041cn(interfaceC11202h11, (V31) m29325L, c8352wB, m10788j, 0), c6548fC), c6548fC, 56);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(interfaceC11202h11, abstractC10695dv1, c8352wB, i, 1);
        }
    }

    /* renamed from: c */
    public static final void m10781c(InterfaceC11202h11 interfaceC11202h11, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(2064964257);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            m10782d(interfaceC11202h11, c8352wB, c6548fC, ((i2 << 3) & 896) | (i2 & 14) | 48);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1694Za(interfaceC11202h11, c8352wB, i, 0);
        }
    }

    /* renamed from: d */
    public static final void m10782d(InterfaceC11202h11 interfaceC11202h11, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(771959668);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 256 : 128;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                C9433Ol1 c9433Ol1 = new C9433Ol1(null, Y81.f18282g);
                c6548fC.m29358j0(c9433Ol1);
                m29325L = c9433Ol1;
            }
            V31 v31 = (V31) m29325L;
            Object m29325L2 = c6548fC.m29325L();
            if (m29325L2 == z81) {
                m29325L2 = new C1761ab(v31, 0);
                c6548fC.m29358j0(m29325L2);
            }
            AbstractC9028Gz0.m2871b(AbstractC12362o72.f53769b.mo1432a(m10768G((InterfaceC13254te0) m29325L2, c6548fC, 0)), FB1.m2174x0(-291176396, new C1962bb(interfaceC11202h11, v31, c8352wB, 0), c6548fC), c6548fC, 56);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1694Za(interfaceC11202h11, c8352wB, i, 1);
        }
    }

    /* renamed from: e */
    public static final void m10783e(InterfaceC11202h11 interfaceC11202h11, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1298353104);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (c6548fC.m29353h(function2) ? 32 : 16);
        if (c6548fC.m29327O(i3 & 1, (i3 & 19) != 18)) {
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = new Y12(C8364wN.f59687j);
                c6548fC.m29358j0(m29325L);
            }
            m10784f((Y12) m29325L, interfaceC11202h11, function2, c6548fC, (i3 << 3) & 1008);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7452j9(interfaceC11202h11, function2, i, 1);
        }
    }

    /* renamed from: f */
    public static final void m10784f(Y12 y12, InterfaceC11202h11 interfaceC11202h11, Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-511989831);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(y12) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(function2) ? 256 : 128;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            int hashCode = Long.hashCode(c6548fC.f44763T);
            C6417dC m33904L = AbstractC12937rh0.m33904L(c6548fC);
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            C1081QC c1081qc = C1081QC.f12303K;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, y12, y12.f18204c);
            C90.m1074Z(c6548fC, m33904L, y12.f18205d);
            C90.m1074Z(c6548fC, function2, y12.f18206e);
            InterfaceC1340UB.f15274S8.getClass();
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            c6548fC.m29367p(true);
            if (c6548fC.m29314A()) {
                c6548fC.m29337Y(-1266202711);
            } else {
                c6548fC.m29337Y(-1259244916);
                boolean m29353h = c6548fC.m29353h(y12);
                Object m29325L = c6548fC.m29325L();
                if (m29353h || m29325L == C1472WB.f16785a) {
                    m29325L = new C7684ma(y12, 27);
                    c6548fC.m29358j0(m29325L);
                }
                AbstractC9028Gz0.m2891p((InterfaceC13254te0) m29325L, c6548fC);
            }
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0105Bb(y12, interfaceC11202h11, function2, i, 2);
        }
    }

    /* renamed from: g */
    public static final long m10785g(int i, int i2) {
        if (i < 0 || i2 < 0) {
            AbstractC13308tw0.m34767a("start and end cannot be negative. [start: " + i + ", end: " + i2 + ']');
        }
        long j = (i2 & 4294967295L) | (i << 32);
        int i3 = C13512v92.f58876c;
        return j;
    }

    /* renamed from: h */
    public static final void m10786h(AbstractCollection abstractCollection, Object obj) {
        if (obj != null) {
            abstractCollection.add(obj);
        }
    }

    /* renamed from: i */
    public static final List m10787i(C13916xh1 c13916xh1, int i, int i2, ArrayList arrayList, C12349o31 c12349o31, int i3, int i4, int i5, Function1 function1) {
        int i6;
        C12349o31 c12349o312;
        long j;
        long j2;
        int i7;
        Object obj;
        int i8;
        if (c13916xh1 == null || arrayList.isEmpty() || (i6 = c12349o31.f53714b) == 0) {
            return C12994s00.f56619a;
        }
        int i9 = -1;
        if (i2 - i < 0 || i6 == 0) {
            c12349o312 = AbstractC13474ux0.f58731a;
        } else {
            C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, i6);
            int i10 = m29598w0.f62137a;
            int i11 = m29598w0.f62138b;
            int i12 = -1;
            if (i10 <= i11) {
                while (c12349o31.m32902c(i10) <= i) {
                    i12 = c12349o31.m32902c(i10);
                    if (i10 == i11) {
                        break;
                    }
                    i10++;
                }
            }
            if (i12 == -1) {
                c12349o312 = AbstractC13474ux0.f58731a;
            } else {
                C12349o31 c12349o313 = AbstractC13474ux0.f58731a;
                c12349o312 = new C12349o31(1);
                c12349o312.m32900a(i12);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            Object obj2 = arrayList.get(i13);
            int index = ((IL0) obj2).getIndex();
            int[] iArr = c12349o31.f53713a;
            int i14 = c12349o31.f53714b;
            int i15 = 0;
            while (true) {
                if (i15 >= i14) {
                    break;
                }
                if (iArr[i15] == index) {
                    arrayList3.add(obj2);
                    break;
                }
                i15++;
            }
        }
        int[] iArr2 = c12349o312.f53713a;
        int i16 = c12349o312.f53714b;
        int i17 = 0;
        while (i17 < i16) {
            int i18 = iArr2[i17];
            Iterator it = arrayList.iterator();
            int i19 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i19 = i9;
                    break;
                }
                if (((IL0) it.next()).getIndex() == i18) {
                    break;
                }
                i19++;
            }
            IL0 il0 = i19 == i9 ? (IL0) function1.invoke(Integer.valueOf(i18)) : (IL0) arrayList.remove(i19);
            int mo3523g = il0.mo3523g();
            if (i19 == i9) {
                j = 4294967295L;
                i7 = Integer.MIN_VALUE;
            } else {
                long mo3527k = il0.mo3527k(0);
                if (il0.mo3522f()) {
                    j = 4294967295L;
                    j2 = mo3527k & 4294967295L;
                } else {
                    j = 4294967295L;
                    j2 = mo3527k >> 32;
                }
                i7 = (int) j2;
            }
            int size2 = arrayList3.size();
            int i20 = 0;
            while (true) {
                if (i20 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i20);
                if (((IL0) obj).getIndex() != i18) {
                    break;
                }
                i20++;
            }
            IL0 il02 = (IL0) obj;
            if (il02 != null) {
                long mo3527k2 = il02.mo3527k(0);
                i8 = (int) (il02.mo3522f() ? mo3527k2 & j : mo3527k2 >> 32);
            } else {
                i8 = Integer.MIN_VALUE;
            }
            int max = i7 == Integer.MIN_VALUE ? -i3 : Math.max(-i3, i7);
            if (i8 != Integer.MIN_VALUE) {
                max = Math.min(max, i8 - mo3523g);
            }
            il0.mo3525i();
            il0.mo3526j(max, i4, i5);
            arrayList2.add(il0);
            i17++;
            i9 = -1;
        }
        return arrayList2;
    }

    /* renamed from: j */
    public static final C1974bn m10788j(C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && ((C6548fC) interfaceC1537XB).m29349f(c8352wB)) || (i & 6) == 4;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (z || m29325L == z81) {
            m29325L = new C1974bn(c8352wB);
            c6548fC.m29358j0(m29325L);
        }
        C1974bn c1974bn = (C1974bn) m29325L;
        boolean m29349f = c6548fC.m29349f(c1974bn);
        Object m29325L2 = c6548fC.m29325L();
        if (m29349f || m29325L2 == z81) {
            m29325L2 = new C7507k0(c1974bn, 10);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2877e(c1974bn, (Function1) m29325L2, c6548fC);
        return c1974bn;
    }

    /* renamed from: k */
    public static void m10789k(InterfaceC13983y32 interfaceC13983y32, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            if (obj == null) {
                interfaceC13983y32.mo30087a0(i);
            } else if (obj instanceof byte[]) {
                interfaceC13983y32.mo30086T(i, (byte[]) obj);
            } else if (obj instanceof Float) {
                interfaceC13983y32.mo30088q(i, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                interfaceC13983y32.mo30088q(i, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                interfaceC13983y32.mo30085R(i, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                interfaceC13983y32.mo30085R(i, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                interfaceC13983y32.mo30085R(i, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                interfaceC13983y32.mo30085R(i, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                interfaceC13983y32.mo30084J(i, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                interfaceC13983y32.mo30085R(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
    
        if (r11 == r18.f5492f) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0092, code lost:
    
        if ((r17.readUnsignedByte() * 1000) == r3) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a1, code lost:
    
        if (r4 == r3) goto L53;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m10790l(androidx.media3.common.util.ParsableByteArray r17, p000.H80 r18, int r19, p000.E80 r20) {
        /*
            r0 = r18
            int r1 = r17.getPosition()
            long r2 = r17.readUnsignedInt()
            r4 = 16
            long r4 = r2 >>> r4
            r6 = r19
            long r6 = (long) r6
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r7 = 0
            if (r6 == 0) goto L18
            goto Lb7
        L18:
            r8 = 1
            long r4 = r4 & r8
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            r5 = 1
            if (r4 != 0) goto L22
            r4 = r5
            goto L23
        L22:
            r4 = r7
        L23:
            r6 = 12
            long r10 = r2 >> r6
            r12 = 15
            long r10 = r10 & r12
            int r10 = (int) r10
            r11 = 8
            long r14 = r2 >> r11
            long r14 = r14 & r12
            int r11 = (int) r14
            r14 = 4
            long r14 = r2 >> r14
            long r12 = r12 & r14
            int r12 = (int) r12
            long r13 = r2 >> r5
            r15 = 7
            long r13 = r13 & r15
            int r13 = (int) r13
            long r2 = r2 & r8
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 != 0) goto L43
            r2 = r5
            goto L44
        L43:
            r2 = r7
        L44:
            r3 = 7
            if (r12 > r3) goto L4d
            int r3 = r0.f5493g
            int r3 = r3 - r5
            if (r12 != r3) goto Lb7
            goto L56
        L4d:
            r3 = 10
            if (r12 > r3) goto Lb7
            int r3 = r0.f5493g
            r8 = 2
            if (r3 != r8) goto Lb7
        L56:
            if (r13 != 0) goto L59
            goto L5d
        L59:
            int r3 = r0.f5495i
            if (r13 != r3) goto Lb7
        L5d:
            if (r2 != 0) goto Lb7
            long r2 = r17.readUtf8EncodedLong()     // Catch: java.lang.NumberFormatException -> Lb7
            if (r4 == 0) goto L68
        L65:
            r4 = r20
            goto L6d
        L68:
            int r4 = r0.f5488b
            long r8 = (long) r4
            long r2 = r2 * r8
            goto L65
        L6d:
            r4.f3157a = r2
            r2 = r17
            int r3 = m10770I(r10, r2)
            r4 = -1
            if (r3 == r4) goto Lb7
            int r4 = r0.f5488b
            if (r3 > r4) goto Lb7
            int r3 = r0.f5491e
            if (r11 != 0) goto L81
            goto La3
        L81:
            r4 = 11
            if (r11 > r4) goto L8a
            int r0 = r0.f5492f
            if (r11 != r0) goto Lb7
            goto La3
        L8a:
            if (r11 != r6) goto L95
            int r0 = r2.readUnsignedByte()
            int r0 = r0 * 1000
            if (r0 != r3) goto Lb7
            goto La3
        L95:
            r0 = 14
            if (r11 > r0) goto Lb7
            int r4 = r2.readUnsignedShort()
            if (r11 != r0) goto La1
            int r4 = r4 * 10
        La1:
            if (r4 != r3) goto Lb7
        La3:
            int r0 = r2.readUnsignedByte()
            int r3 = r2.getPosition()
            byte[] r2 = r2.getData()
            int r3 = r3 - r5
            int r1 = androidx.media3.common.util.Util.crc8(r2, r1, r3, r7)
            if (r0 != r1) goto Lb7
            return r5
        Lb7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10369bv2.m10790l(androidx.media3.common.util.ParsableByteArray, H80, int, E80):boolean");
    }

    /* renamed from: m */
    public static final long m10791m(int i, long j) {
        int i2 = C13512v92.f58876c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : m10785g(i4, i);
    }

    /* renamed from: n */
    public static final List m10792n(ArrayList arrayList) {
        AbstractC10379bz0.m10865q(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return C12994s00.f56619a;
        }
        if (size == 1) {
            return Uv2.m7483R(AbstractC8207tz.m34795Q0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* renamed from: o */
    public static final Wg2 m10793o(Rl2 rl2) {
        int ordinal = rl2.ordinal();
        if (ordinal == 0) {
            return Wg2.f17117d;
        }
        if (ordinal == 1) {
            return Wg2.f17115b;
        }
        if (ordinal == 2) {
            return Wg2.f17116c;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: p */
    public static final InterfaceC10978fh0 m10794p(InterfaceC10978fh0 interfaceC10978fh0, float f) {
        return interfaceC10978fh0.mo28858b(new C0084BG(new C0623JT(f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static InterfaceC8489yF m10795q(InterfaceC8489yF interfaceC8489yF, InterfaceC8489yF interfaceC8489yF2, Function2 function2) {
        AbstractC10379bz0.m10865q(function2, "<this>");
        if (function2 instanceof AbstractC7556km) {
            return ((AbstractC7556km) function2).create(interfaceC8489yF, interfaceC8489yF2);
        }
        InterfaceC0481HG interfaceC0481HG = interfaceC8489yF2.get$context();
        return interfaceC0481HG == C12505p00.f54523a ? new C10543cz0(interfaceC8489yF2, interfaceC8489yF, function2) : new C10706dz0(interfaceC8489yF2, interfaceC0481HG, function2, interfaceC8489yF);
    }

    /* renamed from: r */
    public static final BF0 m10796r(InterfaceC11728kE0 interfaceC11728kE0, List list, boolean z, List list2) {
        InterfaceC8602zx descriptor;
        C10651dg2 c10651dg2;
        IZ1 iz1;
        AbstractC10379bz0.m10865q(interfaceC11728kE0, "<this>");
        AbstractC10379bz0.m10865q(list, "arguments");
        AbstractC10379bz0.m10865q(list2, "annotations");
        InterfaceC11891lE0 interfaceC11891lE0 = interfaceC11728kE0 instanceof InterfaceC11891lE0 ? (InterfaceC11891lE0) interfaceC11728kE0 : null;
        if (interfaceC11891lE0 == null || (descriptor = interfaceC11891lE0.getDescriptor()) == null) {
            throw new C12554pI0("Cannot create type for an unsupported classifier: " + interfaceC11728kE0 + " (" + interfaceC11728kE0.getClass() + ')');
        }
        InterfaceC11466ig2 mo2811o = descriptor.mo2811o();
        AbstractC10379bz0.m10864p(mo2811o, "getTypeConstructor(...)");
        List parameters = mo2811o.getParameters();
        AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
        if (parameters.size() != list.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + list.size() + " were provided.");
        }
        if (list2.isEmpty()) {
            C10651dg2.f43522b.getClass();
            c10651dg2 = C10651dg2.f43523c;
        } else {
            C10651dg2.f43522b.getClass();
            c10651dg2 = C10651dg2.f43523c;
        }
        List parameters2 = mo2811o.getParameters();
        AbstractC10379bz0.m10864p(parameters2, "getParameters(...)");
        List list3 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
        int i = 0;
        for (Object obj : list3) {
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            GF0 gf0 = (GF0) obj;
            BF0 bf0 = (BF0) gf0.f4865b;
            AbstractC13206tI0 abstractC13206tI0 = bf0 != null ? bf0.f928a : null;
            IF0 if0 = gf0.f4864a;
            int i3 = if0 == null ? -1 : AbstractC12054mE0.f52278a[if0.ordinal()];
            if (i3 == -1) {
                Object obj2 = parameters2.get(i);
                AbstractC10379bz0.m10864p(obj2, "get(...)");
                iz1 = new IZ1((Eg2) obj2);
            } else if (i3 == 1) {
                Rl2 rl2 = Rl2.f13333c;
                AbstractC10379bz0.m10862n(abstractC13206tI0);
                iz1 = new IZ1(abstractC13206tI0, rl2);
            } else if (i3 == 2) {
                Rl2 rl22 = Rl2.f13334d;
                AbstractC10379bz0.m10862n(abstractC13206tI0);
                iz1 = new IZ1(abstractC13206tI0, rl22);
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Rl2 rl23 = Rl2.f13335e;
                AbstractC10379bz0.m10862n(abstractC13206tI0);
                iz1 = new IZ1(abstractC13206tI0, rl23);
            }
            arrayList.add(iz1);
            i = i2;
        }
        return new BF0(AbstractC11621je0.m31656Q(c10651dg2, mo2811o, arrayList, z), null);
    }

    /* renamed from: s */
    public static final Zu2 m10797s(Context context, C8087sD c8087sD) {
        AbstractC10379bz0.m10865q(context, "context");
        C10859ev2 c10859ev2 = new C10859ev2(c8087sD.f56810b);
        Mu2 mu2 = WorkDatabase.Companion;
        Context applicationContext = context.getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "context.applicationContext");
        DQ1 dq1 = c10859ev2.f44476a;
        AbstractC10379bz0.m10864p(dq1, "workTaskExecutor.serialTaskExecutor");
        C13252td1 c13252td1 = c8087sD.f56811c;
        boolean z = context.getResources().getBoolean(2131034121);
        mu2.getClass();
        WorkDatabase m4839a = Mu2.m4839a(applicationContext, dq1, c13252td1, z);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext2, "context.applicationContext");
        C11620jd2 c11620jd2 = new C11620jd2(applicationContext2, c10859ev2);
        C12971rs1 c12971rs1 = new C12971rs1(context.getApplicationContext(), c8087sD, c10859ev2, m4839a);
        return new Zu2(context.getApplicationContext(), c8087sD, c10859ev2, m4839a, (List) C10206av2.f21580b.invoke(context, c8087sD, c10859ev2, m4839a, c11620jd2, c12971rs1), c12971rs1, c11620jd2);
    }

    /* renamed from: t */
    public static final Locale m10798t(InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29337Y(-1190822718);
        Locale locale = ((Configuration) c6548fC.m29357j(AbstractC1010P8.f11356a)).getLocales().get(0);
        c6548fC.m29367p(false);
        return locale;
    }

    /* renamed from: u */
    public static final C7576kx m10799u(InterfaceC12681q41 interfaceC12681q41, int i) {
        AbstractC10379bz0.m10865q(interfaceC12681q41, "<this>");
        return C10987fk0.m29537J(interfaceC12681q41.mo10614r(i), interfaceC12681q41.mo10613o(i));
    }

    /* renamed from: v */
    public static String m10800v(ContextWrapper contextWrapper) {
        try {
            Object systemService = contextWrapper.getSystemService("connectivity");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                Log.d("GatewayDetector", "No active network");
                return null;
            }
            LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
            if (linkProperties == null) {
                Log.d("GatewayDetector", "No link properties for active network");
                return null;
            }
            for (RouteInfo routeInfo : linkProperties.getRoutes()) {
                if (routeInfo.isDefaultRoute()) {
                    InetAddress gateway = routeInfo.getGateway();
                    if ((gateway instanceof Inet4Address) && !((Inet4Address) gateway).isAnyLocalAddress()) {
                        String hostAddress = ((Inet4Address) gateway).getHostAddress();
                        Log.d("GatewayDetector", "Default gateway detected: " + hostAddress);
                        return hostAddress;
                    }
                }
            }
            Log.d("GatewayDetector", "No default IPv4 gateway found in route table");
            return null;
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to detect gateway: ", e.getMessage(), "GatewayDetector", e);
            return null;
        }
    }

    /* renamed from: w */
    public static final C12352o41 m10801w(InterfaceC12681q41 interfaceC12681q41, int i) {
        AbstractC10379bz0.m10865q(interfaceC12681q41, "<this>");
        return C12352o41.m32907d(interfaceC12681q41.getString(i));
    }

    /* renamed from: x */
    public static boolean m10802x(C11140gg2 c11140gg2, InterfaceC10108aJ1 interfaceC10108aJ1, FB1 fb1) {
        C10977fg2 c10977fg2 = C10977fg2.f45119h;
        AbstractC10379bz0.m10865q(c11140gg2, "<this>");
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "type");
        InterfaceC8537yx interfaceC8537yx = c11140gg2.f45756c;
        if ((interfaceC8537yx.mo807h(interfaceC10108aJ1) && !interfaceC8537yx.mo818m0(interfaceC10108aJ1)) || interfaceC8537yx.mo825q(interfaceC10108aJ1)) {
            return true;
        }
        c11140gg2.m29808c();
        ArrayDeque arrayDeque = c11140gg2.f45760g;
        AbstractC10379bz0.m10862n(arrayDeque);
        C14049yW1 c14049yW1 = c11140gg2.f45761h;
        AbstractC10379bz0.m10862n(c14049yW1);
        arrayDeque.push(interfaceC10108aJ1);
        while (!arrayDeque.isEmpty()) {
            InterfaceC10108aJ1 interfaceC10108aJ12 = (InterfaceC10108aJ1) arrayDeque.pop();
            AbstractC10379bz0.m10862n(interfaceC10108aJ12);
            if (c14049yW1.add(interfaceC10108aJ12)) {
                FB1 fb12 = interfaceC8537yx.mo818m0(interfaceC10108aJ12) ? c10977fg2 : fb1;
                if (fb12.equals(c10977fg2)) {
                    fb12 = null;
                }
                if (fb12 == null) {
                    continue;
                } else {
                    Iterator it = interfaceC8537yx.mo783Q(interfaceC8537yx.mo785S(interfaceC10108aJ12)).iterator();
                    while (it.hasNext()) {
                        InterfaceC10108aJ1 mo2183J0 = fb12.mo2183J0(c11140gg2, (InterfaceC13858xI0) it.next());
                        if ((interfaceC8537yx.mo807h(mo2183J0) && !interfaceC8537yx.mo818m0(mo2183J0)) || interfaceC8537yx.mo825q(mo2183J0)) {
                            c11140gg2.m29806a();
                            return true;
                        }
                        arrayDeque.add(mo2183J0);
                    }
                }
            }
        }
        c11140gg2.m29806a();
        return false;
    }

    /* renamed from: y */
    public static InterfaceC8489yF m10803y(InterfaceC8489yF interfaceC8489yF) {
        InterfaceC8489yF intercepted;
        AbstractC10379bz0.m10865q(interfaceC8489yF, "<this>");
        AbstractC0017AF abstractC0017AF = interfaceC8489yF instanceof AbstractC0017AF ? (AbstractC0017AF) interfaceC8489yF : null;
        return (abstractC0017AF == null || (intercepted = abstractC0017AF.intercepted()) == null) ? interfaceC8489yF : intercepted;
    }

    /* renamed from: z */
    public static boolean m10804z(C11140gg2 c11140gg2, InterfaceC10108aJ1 interfaceC10108aJ1, InterfaceC11629jg2 interfaceC11629jg2) {
        InterfaceC8537yx interfaceC8537yx = c11140gg2.f45756c;
        if (interfaceC8537yx.mo805g(interfaceC10108aJ1)) {
            return true;
        }
        if (interfaceC8537yx.mo818m0(interfaceC10108aJ1)) {
            return false;
        }
        if (c11140gg2.f45755b) {
            interfaceC8537yx.mo827s(interfaceC10108aJ1);
        }
        return interfaceC8537yx.mo796b0(interfaceC8537yx.mo785S(interfaceC10108aJ1), interfaceC11629jg2);
    }

    /* renamed from: E */
    public abstract void mo3832E(Throwable th);

    /* renamed from: F */
    public abstract void mo3833F(C1320Ts c1320Ts);
}
