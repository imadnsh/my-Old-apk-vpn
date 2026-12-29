package p000;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.os.Build;
import android.view.View;
import android.widget.EdgeEffect;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.C1848C;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.nntp.NNTPReply;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class R81 {

    /* renamed from: a */
    public static final Object[] f12912a = new Object[0];

    /* renamed from: b */
    public static final Object f12913b = new Object();

    /* renamed from: A */
    public static C13321u01 m6203A(C13321u01 c13321u01, EnumC10270bJ0 enumC10270bJ0, F92 f92, InterfaceC2015cR interfaceC2015cR, InterfaceC9033Hb0 interfaceC9033Hb0) {
        if (c13321u01 != null && enumC10270bJ0 == c13321u01.f58138a && AbstractC11188gw2.m29885S(f92, enumC10270bJ0).equals(c13321u01.f58139b) && interfaceC2015cR.getDensity() == c13321u01.f58140c.f43369a && interfaceC9033Hb0 == c13321u01.f58141d) {
            return c13321u01;
        }
        C13321u01 c13321u012 = C13321u01.f58137h;
        if (c13321u012 != null && enumC10270bJ0 == c13321u012.f58138a && AbstractC11188gw2.m29885S(f92, enumC10270bJ0).equals(c13321u012.f58139b) && interfaceC2015cR.getDensity() == c13321u012.f58140c.f43369a && interfaceC9033Hb0 == c13321u012.f58141d) {
            return c13321u012;
        }
        C13321u01 c13321u013 = new C13321u01(enumC10270bJ0, AbstractC11188gw2.m29885S(f92, enumC10270bJ0), new C6432dR(interfaceC2015cR.getDensity(), interfaceC2015cR.mo498d0()), interfaceC9033Hb0);
        C13321u01.f58137h = c13321u013;
        return c13321u013;
    }

    /* renamed from: B */
    public static long m6204B(long j, long j2) {
        AbstractC0492HP.m3128l("a", j);
        AbstractC0492HP.m3128l(FutureC5932b.f41786b, j2);
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long j3 = j >> numberOfTrailingZeros;
        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j4 = j2 >> numberOfTrailingZeros2;
        while (j3 != j4) {
            long j5 = j3 - j4;
            long j6 = (j5 >> 63) & j5;
            long j7 = (j5 - j6) - j6;
            j4 += j6;
            j3 = j7 >> Long.numberOfTrailingZeros(j7);
        }
        return j3 << Math.min(numberOfTrailingZeros, numberOfTrailingZeros2);
    }

    /* renamed from: C */
    public static final XD0 m6205C(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "<this>");
        if (aq1 instanceof C7663mF) {
            return ((C7663mF) aq1).f52286b;
        }
        if (aq1 instanceof BQ1) {
            return m6205C(((BQ1) aq1).f1055a);
        }
        return null;
    }

    /* renamed from: D */
    public static String m6206D(String str) {
        String property = System.getProperty(String.join(".", "uuidcreator", str));
        if (property != null && !property.isEmpty()) {
            return property;
        }
        String str2 = System.getenv(String.join("_", "uuidcreator", str).toUpperCase().replace(".", "_"));
        if (str2 == null || str2.isEmpty()) {
            return null;
        }
        return str2;
    }

    /* renamed from: E */
    public static final C10465cZ0 m6207E(C13140su1 c13140su1, InterfaceC12681q41 interfaceC12681q41, QU1 qu1, boolean z, boolean z2, boolean z3) {
        AbstractC10379bz0.m10865q(c13140su1, "proto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        C9582Rf0 c9582Rf0 = ED0.f3236d;
        AbstractC10379bz0.m10864p(c9582Rf0, "propertySignature");
        C14010yD0 c14010yD0 = (C14010yD0) C90.m1060L(c13140su1, c9582Rf0);
        if (c14010yD0 != null) {
            if (z) {
                X40 x40 = FD0.f4107a;
                C11237hD0 m2246b = FD0.m2246b(c13140su1, interfaceC12681q41, qu1, z3);
                if (m2246b != null) {
                    return AbstractC9028Gz0.m2853K(m2246b);
                }
            } else if (z2 && (c14010yD0.f60973b & 2) == 2) {
                C13685wD0 c13685wD0 = c14010yD0.f60975d;
                AbstractC10379bz0.m10864p(c13685wD0, "getSyntheticMethod(...)");
                return new C10465cZ0(interfaceC12681q41.getString(c13685wD0.f59604c).concat(interfaceC12681q41.getString(c13685wD0.f59605d)));
            }
        }
        return null;
    }

    /* renamed from: G */
    public static final C12341o02 m6209G(C11930lX1 c11930lX1) {
        C12341o02 c12341o02 = c11930lX1.f51626a;
        AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (C12341o02) VW1.m7660t(c12341o02, c11930lX1);
    }

    /* renamed from: H */
    public static final int m6210H(C11930lX1 c11930lX1) {
        C12341o02 c12341o02 = c11930lX1.f51626a;
        AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((C12341o02) VW1.m7648h(c12341o02)).f53698e;
    }

    /* renamed from: I */
    public static final Object m6211I(B91 b91, InterfaceC12711qF0 interfaceC12711qF0) {
        AbstractC10379bz0.m10865q(b91, "<this>");
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "p");
        return b91.invoke();
    }

    /* renamed from: J */
    public static final boolean m6212J(StackTraceElement[] stackTraceElementArr) {
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            AbstractC10379bz0.m10864p(className, "getClassName(...)");
            if (E12.m1735v0(className, "com.onesignal", false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: K */
    public static int m6213K(int i) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i <= 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "x (", ") must be > 0"));
        }
        switch (AbstractC13637vx0.f59414a[roundingMode.ordinal()]) {
            case 1:
                if (!((i > 0) & (((i + (-1)) & i) == 0))) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - numberOfLeadingZeros) + ((~(~(((-1257966797) >>> numberOfLeadingZeros) - i))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: L */
    public static final boolean m6214L(C11930lX1 c11930lX1, Function1 function1) {
        int i;
        AbstractC0669K1 abstractC0669K1;
        Object invoke;
        OW1 m7650j;
        boolean m6238o;
        do {
            synchronized (f12913b) {
                C12341o02 c12341o02 = c11930lX1.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            C8897En1 mo1613f = abstractC0669K1.mo1613f();
            invoke = function1.invoke(mo1613f);
            AbstractC0669K1 m1986d = mo1613f.m1986d();
            if (AbstractC10379bz0.m10859k(m1986d, abstractC0669K1)) {
                break;
            }
            C12341o02 c12341o023 = c11930lX1.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = m6238o((C12341o02) VW1.m7663w(c12341o023, c11930lX1, m7650j), i, m1986d, true);
            }
            VW1.m7654n(m7650j, c11930lX1);
        } while (!m6238o);
        return ((Boolean) invoke).booleanValue();
    }

    /* renamed from: M */
    public static final InterfaceC11202h11 m6215M(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C8922Fa0(function1));
    }

    /* renamed from: N */
    public static final InterfaceC11202h11 m6216N(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C10154ae1(function1));
    }

    /* renamed from: O */
    public static void m6217O(C8875Ec1 c8875Ec1, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, Function1 function1, int i) {
        Cursor query;
        String[] strArr3 = (i & 2) != 0 ? null : strArr;
        String str5 = (i & 4) != 0 ? null : str2;
        String[] strArr4 = (i & 8) != 0 ? null : strArr2;
        String str6 = (i & 64) != 0 ? null : str3;
        String str7 = (i & 128) != 0 ? null : str4;
        synchronized (C8875Ec1.f3527b) {
            try {
                if (str7 == null) {
                    query = c8875Ec1.m1927g().query(str, strArr3, str5, strArr4, null, null, str6);
                    AbstractC10379bz0.m10864p(query, "query(...)");
                } else {
                    query = c8875Ec1.m1927g().query(str, strArr3, str5, strArr4, null, null, str6, str7);
                    AbstractC10379bz0.m10864p(query, "query(...)");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            function1.invoke(new C0689KK(query));
            query.close();
        } finally {
        }
    }

    /* renamed from: P */
    public static int m6218P(InputStream inputStream, int i, byte[] bArr) {
        inputStream.getClass();
        if (i < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read == -1) {
                break;
            }
            i2 += read;
        }
        return i2;
    }

    /* renamed from: Q */
    public static long m6219Q(long j, long j2) {
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (numberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if (!((numberOfLeadingZeros < 64) | ((j2 == Long.MIN_VALUE) & (j < 0)))) {
            long j4 = j * j2;
            if (j == 0 || j4 / j == j2) {
                return j4;
            }
        }
        return j3;
    }

    /* renamed from: R */
    public static void m6220R(View view, int i, boolean z) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (AbstractC13935xn2.m35846f(view) != null) {
            return;
        }
        if (view.getTag(2131361849) == null && view.getTag(2131361850) == null && view.getTag(2131361809) == null && view.getTag(2131362458) == null && view.getTag(2131361811) == null && view.getTag(2131361846) == null && view.getTag(2131362482) == null) {
            return;
        }
        AbstractC13935xn2.m35857q(view, new JC1(view, i, z));
    }

    /* renamed from: S */
    public static int m6221S(int i, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* renamed from: T */
    public static final Object[] m6222T(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "collection");
        int size = collection.size();
        Object[] objArr = f12912a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArr2 = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArr2[i] = it.next();
            if (i2 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i3);
                AbstractC10379bz0.m10864p(objArr2, "copyOf(...)");
            } else if (!it.hasNext()) {
                Object[] copyOf = Arrays.copyOf(objArr2, i2);
                AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
                return copyOf;
            }
            i = i2;
        }
    }

    /* renamed from: U */
    public static final Object[] m6223U(Collection collection, Object[] objArr) {
        Object[] objArr2;
        AbstractC10379bz0.m10865q(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArr2[i] = it.next();
                    if (i2 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i3);
                        AbstractC10379bz0.m10864p(objArr2, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        if (objArr2 == objArr) {
                            objArr[i2] = null;
                            return objArr;
                        }
                        Object[] copyOf = Arrays.copyOf(objArr2, i2);
                        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
                        return copyOf;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    /* renamed from: V */
    public static final String m6224V(boolean z) {
        return z ? "1" : "0";
    }

    /* renamed from: a */
    public static /* synthetic */ void m6225a(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = FutureC5932b.f41786b;
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: b */
    public static final void m6226b(final String str, final String str2, final InterfaceC13254te0 interfaceC13254te0, final String str3, final String str4, final boolean z, final int i, final int i2, final String str5, final String str6, final String str7, final String str8, final String str9, final Map map, InterfaceC1537XB interfaceC1537XB, final int i3) {
        float f;
        String str10;
        AbstractC10379bz0.m10865q(str, "gameName");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onOpenApp");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1977251877);
        int i4 = i3 | (c6548fC.m29349f(str) ? 4 : 2) | (c6548fC.m29349f(str2) ? 32 : 16) | (c6548fC.m29353h(interfaceC13254te0) ? 256 : 128) | (c6548fC.m29349f(str3) ? 2048 : 1024) | (c6548fC.m29349f(str4) ? 16384 : 8192) | (c6548fC.m29351g(z) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC.m29345d(i) ? 1048576 : 524288) | (c6548fC.m29345d(i2) ? 8388608 : 4194304) | (c6548fC.m29349f(str5) ? 67108864 : 33554432) | (c6548fC.m29349f(str6) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456);
        int i5 = (c6548fC.m29349f(str7) ? 4 : 2) | (c6548fC.m29349f(str8) ? 32 : 16) | (c6548fC.m29349f(str9) ? 256 : 128) | (c6548fC.m29353h(map) ? 2048 : 1024);
        if (c6548fC.m29327O(i4 & 1, ((306783379 & i4) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC);
            m6227c(str, str2, interfaceC13254te0, c6548fC, i4 & IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW);
            float f2 = 10;
            C0648Jh m4472g = AbstractC0785Lh.m4472g(f2);
            C0184Cn c0184Cn = C14046yV0.f61200k;
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(m4472g, c0184Cn, c6548fC, 6);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m30281a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            C12067mK1 c12067mK1 = C12067mK1.f52348a;
            InterfaceC11202h11 mo690a = c12067mK1.mo690a(c10713e11, 1.0f);
            String m7515l0 = Uv2.m7515l0(c6548fC, 2131952164);
            if (z) {
                c6548fC.m29337Y(273641314);
                String m7515l02 = Uv2.m7515l0(c6548fC, 2131952166);
                c6548fC.m29367p(false);
                f = f2;
                str10 = m7515l02;
            } else {
                f = f2;
                c6548fC.m29337Y(-106993004);
                c6548fC.m29367p(false);
                str10 = null;
            }
            List list = (List) map.get(EnumC12289nj1.f53411c);
            C12994s00 c12994s00 = C12994s00.f56619a;
            m6228d(mo690a, m7515l0, str3, list == null ? c12994s00 : list, z ? AbstractC11370i30.f46822e : AbstractC11370i30.f46826i, str10, c6548fC, (i4 >> 3) & 896, 0);
            InterfaceC11202h11 mo690a2 = c12067mK1.mo690a(c10713e11, 1.0f);
            String m7515l03 = Uv2.m7515l0(c6548fC, 2131952165);
            List list2 = (List) map.get(EnumC12289nj1.f53412d);
            List list3 = list2 == null ? c12994s00 : list2;
            long j = AbstractC11370i30.f46826i;
            m6228d(mo690a2, m7515l03, str4, list3, j, null, c6548fC, ((i4 >> 6) & 896) | 24576, 32);
            c6548fC.m29367p(true);
            m6229e(Uv2.m7484S(new C11046g32(Uv2.m7515l0(c6548fC, 2131952163), AbstractC8323vk.m35198i(i, "ms")), new C11046g32(Uv2.m7515l0(c6548fC, 2131952170), String.valueOf(i2))), c6548fC, 0);
            V82.m7584b(Uv2.m7515l0(c6548fC, 2131952162), null, AbstractC11370i30.f46824g, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9848c, c6548fC, 384, 0, 65530);
            C11578jK1 m30281a2 = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(f), c0184Cn, c6548fC, 6);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a2, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            float f3 = 72;
            m6230f(AbstractC1783b.m9426e(c12067mK1.mo690a(c10713e11, 1.0f), f3), Uv2.m7515l0(c6548fC, 2131952172), str5, str6, c6548fC, (i4 >> 18) & 8064);
            InterfaceC11202h11 m9426e = AbstractC1783b.m9426e(c12067mK1.mo690a(c10713e11, 1.0f), f3);
            String m7515l04 = Uv2.m7515l0(c6548fC, 2131952168);
            List list4 = (List) map.get(EnumC12289nj1.f53413e);
            m6228d(m9426e, m7515l04, str7, list4 == null ? c12994s00 : list4, j, null, c6548fC, ((i5 << 6) & 896) | 24576, 32);
            c6548fC.m29367p(true);
            C11578jK1 m30281a3 = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(f), c0184Cn, c6548fC, 6);
            int hashCode3 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l3 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a3, c0039Ab);
            C90.m1074Z(c6548fC, m29361l3, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode3, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E3, c0039Ab4);
            InterfaceC11202h11 m9426e2 = AbstractC1783b.m9426e(c12067mK1.mo690a(c10713e11, 1.0f), f3);
            String m7515l05 = Uv2.m7515l0(c6548fC, 2131952171);
            List list5 = (List) map.get(EnumC12289nj1.f53414f);
            m6228d(m9426e2, m7515l05, str8, list5 == null ? c12994s00 : list5, j, null, c6548fC, ((i5 << 3) & 896) | 24576, 32);
            InterfaceC11202h11 m9426e3 = AbstractC1783b.m9426e(c12067mK1.mo690a(c10713e11, 1.0f), f3);
            String m7515l06 = Uv2.m7515l0(c6548fC, 2131952161);
            List list6 = (List) map.get(EnumC12289nj1.f53415g);
            m6228d(m9426e3, m7515l06, str9, list6 == null ? c12994s00 : list6, j, null, c6548fC, (i5 & 896) | 24576, 32);
            c6548fC.m29367p(true);
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC1783b.m9433l(c10713e11, 18));
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(str, str2, interfaceC13254te0, str3, str4, z, i, i2, str5, str6, str7, str8, str9, map, i3) { // from class: hi1

                /* renamed from: a */
                public final /* synthetic */ String f46513a;

                /* renamed from: b */
                public final /* synthetic */ String f46514b;

                /* renamed from: c */
                public final /* synthetic */ InterfaceC13254te0 f46515c;

                /* renamed from: d */
                public final /* synthetic */ String f46516d;

                /* renamed from: e */
                public final /* synthetic */ String f46517e;

                /* renamed from: f */
                public final /* synthetic */ boolean f46518f;

                /* renamed from: g */
                public final /* synthetic */ int f46519g;

                /* renamed from: h */
                public final /* synthetic */ int f46520h;

                /* renamed from: i */
                public final /* synthetic */ String f46521i;

                /* renamed from: j */
                public final /* synthetic */ String f46522j;

                /* renamed from: k */
                public final /* synthetic */ String f46523k;

                /* renamed from: l */
                public final /* synthetic */ String f46524l;

                /* renamed from: m */
                public final /* synthetic */ String f46525m;

                /* renamed from: n */
                public final /* synthetic */ Map f46526n;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(1);
                    R81.m6226b(this.f46513a, this.f46514b, this.f46515c, this.f46516d, this.f46517e, this.f46518f, this.f46519g, this.f46520h, this.f46521i, this.f46522j, this.f46523k, this.f46524l, this.f46525m, this.f46526n, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: c */
    public static final void m6227c(String str, String str2, InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC13254te0 interfaceC13254te02 = interfaceC13254te0;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(442486598);
        int i2 = i | (c6548fC.m29349f(str) ? 4 : 2) | (c6548fC.m29349f(str2) ? 32 : 16) | (c6548fC.m29353h(interfaceC13254te02) ? 256 : 128);
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC);
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            C0510Hh c0510Hh = AbstractC0785Lh.f8816f;
            C0184Cn c0184Cn = C14046yV0.f61201l;
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(c0510Hh, c0184Cn, c6548fC, 54);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m9425d);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m30281a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            C11578jK1 m30281a2 = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(8), c0184Cn, c6548fC, 54);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a2, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            F92 f92 = m10839V.f9849d;
            F92 f922 = m10839V.f9851f;
            V82.m7584b(str, null, AbstractC11370i30.f46824g, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, F92.m2119a(f92, 0L, AbstractC14007yB2.m36001E(20), null, null, 0L, null, 0L, null, null, 16777213), c6548fC, (i2 & 14) | 384, 0, 65530);
            F92 m2119a = F92.m2119a(f922, 0L, AbstractC14007yB2.m36001E(14), null, null, 0L, null, 0L, null, null, 16777213);
            long j = AbstractC11370i30.f46822e;
            V82.m7584b(str2, null, j, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m2119a, c6548fC, (14 & (i2 >> 3)) | 384, 0, 65530);
            c6548fC.m29367p(true);
            C11578jK1 m30281a3 = AbstractC11415iK1.m30281a(c0510Hh, c0184Cn, c6548fC, 54);
            int hashCode3 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l3 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a3, c0039Ab);
            C90.m1074Z(c6548fC, m29361l3, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode3, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E3, c0039Ab4);
            String m7515l0 = Uv2.m7515l0(c6548fC, 2131952139);
            InterfaceC11202h11 m2913L = H02.m2913L(c10713e11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC13492v30.f58821d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11);
            boolean z = (i2 & 896) == 256;
            Object m29325L = c6548fC.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                interfaceC13254te02 = interfaceC13254te0;
                m29325L = new C6730i(interfaceC13254te02, 4);
                c6548fC.m29358j0(m29325L);
            } else {
                interfaceC13254te02 = interfaceC13254te0;
            }
            V82.m7584b(m7515l0, AbstractC13019s81.m34117r(m2913L, false, null, null, (InterfaceC13254te0) m29325L, 15), j, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, f922, c6548fC, 384, 0, 65528);
            c6548fC = c6548fC;
            C90.m1081d(AbstractC1609YI.m8497F(2131231076, c6548fC, 0), null, AbstractC1783b.m9433l(c10713e11, 10), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, c6548fC, NNTPReply.POSTING_NOT_ALLOWED, 120);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1962bb(i, 3, str, str2, interfaceC13254te02);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0093  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6228d(final p000.InterfaceC11202h11 r36, final java.lang.String r37, final java.lang.String r38, final java.util.List r39, final long r40, java.lang.String r42, p000.InterfaceC1537XB r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.R81.m6228d(h11, java.lang.String, java.lang.String, java.util.List, long, java.lang.String, XB, int, int):void");
    }

    /* renamed from: e */
    public static final void m6229e(List list, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-2130106680);
        int i2 = i | (c6548fC2.m29353h(list) ? 4 : 2);
        boolean z = false;
        boolean z2 = true;
        if (c6548fC2.m29327O(i2 & 1, (i2 & 3) != 2)) {
            SJ1 sj1 = AbstractC12840r30.f55919d;
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC2);
            C10713e11 c10713e11 = C10713e11.f43760a;
            float f = 1.0f;
            InterfaceC11202h11 m2909H = H02.m2909H(AbstractC9028Gz0.m2901z(AbstractC1676ZI.m8930i(AbstractC1783b.m9425d(c10713e11, 1.0f), 1, AbstractC12185n30.f52896a, sj1), C8604zz.m36408b(0.08f, AbstractC11370i30.f46824g), sj1), AbstractC13492v30.f58823f);
            V81 v81 = AbstractC0785Lh.f8811a;
            int i3 = 6;
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.m4472g(AbstractC13492v30.f58821d), C14046yV0.f61203n, c6548fC2, 6);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m2909H);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m8779a, C1276TB.f14537f);
            C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC2, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC2, C1276TB.f14539h);
            C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
            c6548fC2.m29337Y(-1700358523);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C11046g32 c11046g32 = (C11046g32) it.next();
                InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, f);
                C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8816f, C14046yV0.f61200k, c6548fC2, i3);
                int hashCode2 = Long.hashCode(c6548fC2.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC2, m9425d);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc2 = C1276TB.f14533b;
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc2);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(c6548fC2, m30281a, C1276TB.f14537f);
                C90.m1074Z(c6548fC2, m29361l2, C1276TB.f14536e);
                C90.m1064P(c6548fC2, Integer.valueOf(hashCode2), C1276TB.f14538g);
                C90.m1070V(c6548fC2, C1276TB.f14539h);
                C90.m1074Z(c6548fC2, m34941E2, C1276TB.f14535d);
                C6548fC c6548fC3 = c6548fC2;
                N30 n30 = m10839V;
                V82.m7584b(c11046g32.f45361a, null, AbstractC11370i30.f46823f, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9851f, c6548fC3, 384, 0, 65530);
                V82.m7584b(c11046g32.f45362b, null, AbstractC11370i30.f46824g, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, n30.f9853h, c6548fC3, 384, 0, 65530);
                c6548fC3.m29367p(true);
                m10839V = n30;
                c6548fC2 = c6548fC3;
                z2 = true;
                f = f;
                i3 = i3;
                c10713e11 = c10713e11;
                z = false;
            }
            c6548fC = c6548fC2;
            c6548fC.m29367p(z);
            c6548fC.m29367p(z2);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C11471ii1(list, i);
        }
    }

    /* renamed from: f */
    public static final void m6230f(InterfaceC11202h11 interfaceC11202h11, String str, String str2, String str3, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-14259909);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29349f(str3) ? 2048 : 1024;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            Context context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
            boolean z = (i2 & 7168) == 2048;
            Object m29325L = c6548fC.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                int i3 = 2131231107;
                if (str3 != null && !str3.equals(context.getString(2131951932))) {
                    if (str3.equals(context.getString(2131951809))) {
                        i3 = 2131231093;
                    } else if (str3.equals(context.getString(2131951873))) {
                        i3 = 2131231097;
                    } else if (str3.equals(context.getString(2131951891))) {
                        i3 = 2131231099;
                    } else if (str3.equals(context.getString(2131951814))) {
                        i3 = 2131231095;
                    }
                }
                m29325L = Integer.valueOf(i3);
                c6548fC.m29358j0(m29325L);
            }
            int intValue = ((Number) m29325L).intValue();
            SJ1 sj1 = AbstractC12840r30.f55920e;
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC);
            InterfaceC11202h11 m8930i = AbstractC1676ZI.m8930i(interfaceC11202h11, 1, AbstractC12185n30.f52896a, sj1);
            long j = AbstractC11370i30.f46824g;
            InterfaceC11202h11 m2909H = H02.m2909H(AbstractC9028Gz0.m2901z(m8930i, C8604zz.m36408b(0.08f, j), sj1), AbstractC13492v30.f58823f);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8816f, C14046yV0.f61201l, c6548fC, 54);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m2909H);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            int i4 = i2;
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m30281a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, C14046yV0.f61203n, c6548fC, 0);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m8779a, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            V82.m7584b(str, null, AbstractC11370i30.f46823f, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9851f, c6548fC, ((i4 >> 3) & 14) | 384, 0, 65530);
            V82.m7584b(str2, null, j, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9851f, c6548fC, ((i4 >> 6) & 14) | 384, 0, 65530);
            c6548fC = c6548fC;
            c6548fC.m29367p(true);
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC1783b.m9433l(c10713e11, AbstractC13492v30.f58821d));
            C90.m1081d(AbstractC1609YI.m8497F(intValue, c6548fC, 0), null, AbstractC1783b.m9433l(c10713e11, 50), null, C1739aF.f19907b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, c6548fC, 25016, 104);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8220uB(i, 2, interfaceC11202h11, str, str2, str3);
        }
    }

    /* renamed from: g */
    public static float m6231g(EdgeEffect edgeEffect, float f, float f2, InterfaceC2015cR interfaceC2015cR) {
        float f3 = AbstractC1236SY.f13962a;
        double density = interfaceC2015cR.getDensity() * 386.0878f * 160.0f * 0.84f;
        double d = AbstractC1236SY.f13962a * density;
        float exp = (float) (Math.exp((AbstractC1236SY.f13963b / AbstractC1236SY.f13964c) * Math.log((Math.abs(f) * 0.35f) / d)) * d);
        int i = Build.VERSION.SDK_INT;
        if (exp > (i >= 31 ? AbstractC8381we.m35487c(edgeEffect) : 0.0f) * f2) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        int m29576l0 = C10987fk0.m29576l0(f);
        if (i >= 31) {
            edgeEffect.onAbsorb(m29576l0);
            return f;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(m29576l0);
        }
        return f;
    }

    /* renamed from: h */
    public static final float m6232h(AbstractC10674do1 abstractC10674do1, boolean z, C10174al0[] c10174al0Arr, float f) {
        float f2 = Float.NaN;
        for (C10174al0 c10174al0 : c10174al0Arr) {
            float mo8964c = abstractC10674do1.mo8964c(c10174al0);
            if (!Float.isNaN(f2)) {
                int i = z != (mo8964c > f2) ? i + 1 : 0;
            }
            f2 = mo8964c;
        }
        return Float.isNaN(f2) ? f : f2;
    }

    /* renamed from: i */
    public static final void m6233i(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
    }

    /* renamed from: k */
    public static void m6234k(boolean z) {
        if (!z) {
            throw new AssertionError();
        }
    }

    /* renamed from: l */
    public static void m6235l(boolean z, String str) {
        if (!z) {
            throw new AssertionError(str);
        }
    }

    /* renamed from: m */
    public static void m6236m(Object obj) {
        if (obj == null) {
            throw new AssertionError();
        }
    }

    /* renamed from: n */
    public static void m6237n(Object obj, String str) {
        if (obj == null) {
            throw new AssertionError(str);
        }
    }

    /* renamed from: o */
    public static final boolean m6238o(C12341o02 c12341o02, int i, AbstractC0669K1 abstractC0669K1, boolean z) {
        boolean z2;
        synchronized (f12913b) {
            try {
                int i2 = c12341o02.f53697d;
                if (i2 == i) {
                    c12341o02.f53696c = abstractC0669K1;
                    z2 = true;
                    if (z) {
                        c12341o02.f53698e++;
                    }
                    c12341o02.f53697d = i2 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    /* renamed from: p */
    public static final List m6239p(EL0 el0, PL0 pl0, C13893xZ1 c13893xZ1) {
        C8754Bx0 c8754Bx0;
        X31 x31 = (X31) c13893xZ1.f60442b;
        if (!(x31.f17380c != 0) && pl0.f11486a.isEmpty()) {
            return C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList();
        if (((X31) c13893xZ1.f60442b).f17380c != 0) {
            int i = x31.f17380c;
            if (i == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr = x31.f17378a;
            int i2 = ((C12886rL0) objArr[0]).f56078a;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = ((C12886rL0) objArr[i3]).f56078a;
                if (i4 < i2) {
                    i2 = i4;
                }
            }
            if (i2 < 0) {
                AbstractC13634vw0.m35244a("negative minIndex");
            }
            int i5 = x31.f17380c;
            if (i5 == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr2 = x31.f17378a;
            int i6 = ((C12886rL0) objArr2[0]).f56079b;
            for (int i7 = 0; i7 < i5; i7++) {
                int i8 = ((C12886rL0) objArr2[i7]).f56079b;
                if (i8 > i6) {
                    i6 = i8;
                }
            }
            c8754Bx0 = new C8754Bx0(i2, Math.min(i6, el0.mo1852a() - 1), 1);
        } else {
            c8754Bx0 = C8754Bx0.f1443d;
        }
        int size = pl0.f11486a.size();
        for (int i9 = 0; i9 < size; i9++) {
            OL0 ol0 = (OL0) pl0.get(i9);
            int m2948w = H02.m2948w(el0, ol0.f10851a, ol0.f10853c);
            int i10 = c8754Bx0.f62137a;
            if ((m2948w > c8754Bx0.f62138b || i10 > m2948w) && m2948w >= 0 && m2948w < el0.mo1852a()) {
                arrayList.add(Integer.valueOf(m2948w));
            }
        }
        int i11 = c8754Bx0.f62137a;
        int i12 = c8754Bx0.f62138b;
        if (i11 <= i12) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == i12) {
                    break;
                }
                i11++;
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public static int m6240q(int i, int i2) {
        long j = i + i2;
        int i3 = (int) j;
        if (j == ((long) i3)) {
            return i3;
        }
        throw new ArithmeticException(GD0.m2525g(i, "overflow: checkedAdd(", i2, ", ", ")"));
    }

    /* renamed from: r */
    public static long m6241r(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j2) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException(GD0.m2527i(j2, ")", AbstractC9327Mm1.m4815v(j, "overflow: checkedAdd(", ", ")));
    }

    /* renamed from: s */
    public static final InterfaceC11202h11 m6242s(InterfaceC11202h11 interfaceC11202h11, AS1 as1) {
        return Cg2.m1309Y(interfaceC11202h11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, as1, 518143);
    }

    /* renamed from: t */
    public static final InterfaceC11202h11 m6243t(InterfaceC11202h11 interfaceC11202h11) {
        return Cg2.m1309Y(interfaceC11202h11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 520191);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r0 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r4 > 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r4 < 0) goto L19;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m6244u(int r4, int r5) {
        /*
            java.math.RoundingMode r0 = java.math.RoundingMode.CEILING
            r0.getClass()
            if (r5 == 0) goto L4c
            int r1 = r4 / r5
            int r2 = r5 * r1
            int r2 = r4 - r2
            if (r2 != 0) goto L10
            goto L43
        L10:
            r4 = r4 ^ r5
            int r4 = r4 >> 31
            r4 = r4 | 1
            int[] r3 = p000.AbstractC13637vx0.f59414a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            switch(r0) {
                case 1: goto L41;
                case 2: goto L43;
                case 3: goto L3d;
                case 4: goto L3f;
                case 5: goto L3a;
                case 6: goto L26;
                case 7: goto L26;
                case 8: goto L26;
                default: goto L20;
            }
        L20:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            r4.<init>()
            throw r4
        L26:
            int r0 = java.lang.Math.abs(r2)
            int r5 = java.lang.Math.abs(r5)
            int r5 = r5 - r0
            int r0 = r0 - r5
            if (r0 != 0) goto L37
            java.math.RoundingMode r4 = java.math.RoundingMode.HALF_UP
            java.math.RoundingMode r4 = java.math.RoundingMode.HALF_EVEN
            goto L43
        L37:
            if (r0 <= 0) goto L43
            goto L3f
        L3a:
            if (r4 <= 0) goto L43
            goto L3f
        L3d:
            if (r4 >= 0) goto L43
        L3f:
            int r1 = r1 + r4
            return r1
        L41:
            if (r2 != 0) goto L44
        L43:
            return r1
        L44:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "mode was UNNECESSARY, but rounding was necessary"
            r4.<init>(r5)
            throw r4
        L4c:
            java.lang.ArithmeticException r4 = new java.lang.ArithmeticException
            java.lang.String r5 = "/ by zero"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.R81.m6244u(int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r8 > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r8 < 0) goto L23;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long m6245v(long r8, long r10, java.math.RoundingMode r12) {
        /*
            r12.getClass()
            long r0 = r8 / r10
            long r2 = r10 * r0
            long r2 = r8 - r2
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L10
            goto L53
        L10:
            long r8 = r8 ^ r10
            r7 = 63
            long r8 = r8 >> r7
            int r8 = (int) r8
            r8 = r8 | 1
            int[] r9 = p000.AbstractC14204zT0.f61842a
            int r7 = r12.ordinal()
            r9 = r9[r7]
            switch(r9) {
                case 1: goto L51;
                case 2: goto L53;
                case 3: goto L4c;
                case 4: goto L4e;
                case 5: goto L49;
                case 6: goto L28;
                case 7: goto L28;
                case 8: goto L28;
                default: goto L22;
            }
        L22:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            throw r8
        L28:
            long r2 = java.lang.Math.abs(r2)
            long r9 = java.lang.Math.abs(r10)
            long r9 = r9 - r2
            long r2 = r2 - r9
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 != 0) goto L46
            java.math.RoundingMode r9 = java.math.RoundingMode.HALF_UP
            if (r12 == r9) goto L4e
            java.math.RoundingMode r9 = java.math.RoundingMode.HALF_EVEN
            if (r12 != r9) goto L53
            r9 = 1
            long r9 = r9 & r0
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L53
            goto L4e
        L46:
            if (r9 <= 0) goto L53
            goto L4e
        L49:
            if (r8 <= 0) goto L53
            goto L4e
        L4c:
            if (r8 >= 0) goto L53
        L4e:
            long r8 = (long) r8
            long r0 = r0 + r8
            return r0
        L51:
            if (r6 != 0) goto L54
        L53:
            return r0
        L54:
            java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
            java.lang.String r9 = "mode was UNNECESSARY, but rounding was necessary"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.R81.m6245v(long, long, java.math.RoundingMode):long");
    }

    /* renamed from: w */
    public static final boolean m6246w(long j, long j2) {
        return j == j2;
    }

    /* renamed from: x */
    public static String m6247x(C7985qs c7985qs) {
        StringBuilder sb = new StringBuilder(c7985qs.size());
        for (int i = 0; i < c7985qs.size(); i++) {
            byte mo32333a = c7985qs.mo32333a(i);
            if (mo32333a == 34) {
                sb.append("\\\"");
            } else if (mo32333a == 39) {
                sb.append("\\'");
            } else if (mo32333a != 92) {
                switch (mo32333a) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (mo32333a < 32 || mo32333a > 126) {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb.append((char) (((mo32333a >>> 6) & 3) + 48));
                            sb.append((char) (((mo32333a >>> 3) & 7) + 48));
                            sb.append((char) ((mo32333a & 7) + 48));
                            break;
                        } else {
                            sb.append((char) mo32333a);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* renamed from: y */
    public static final void m6248y(C11332hq1 c11332hq1, InterfaceC7519kC interfaceC7519kC, String str) {
        AbstractC10379bz0.m10865q(c11332hq1, "<this>");
        C14084yj1 mo2562a = interfaceC7519kC.mo2562a();
        XD0 xd0 = c11332hq1.f46622a;
        mo2562a.getClass();
        AbstractC10379bz0.m10865q(xd0, "baseClass");
        Cg2.m1312a0(1, null);
        Uv2.m7525q0(str, xd0);
        throw null;
    }

    /* renamed from: z */
    public static final void m6249z(C11332hq1 c11332hq1, I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(c11332hq1, "<this>");
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(obj, "value");
        C14084yj1 mo3396a = i00.mo3396a();
        XD0 xd0 = c11332hq1.f46622a;
        mo3396a.getClass();
        AbstractC10379bz0.m10865q(xd0, "baseClass");
        if (xd0.mo8166g(obj)) {
            Cg2.m1312a0(1, null);
        }
        XD0 mo3768b = IF1.f6249a.mo3768b(obj.getClass());
        String mo8168i = mo3768b.mo8168i();
        if (mo8168i == null) {
            mo8168i = String.valueOf(mo3768b);
        }
        Uv2.m7525q0(mo8168i, xd0);
        throw null;
    }

    /* renamed from: j */
    public abstract String mo6250j();
}
