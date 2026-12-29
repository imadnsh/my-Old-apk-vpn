package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: li */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7626li extends Y51 {
    /* renamed from: A0 */
    public static Object m32263A0(int i, Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    /* renamed from: B0 */
    public static int m32264B0(Object[] objArr, Object obj) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: C0 */
    public static final void m32265C0(Object[] objArr, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            AbstractC13032sC2.m34184h(sb, obj, function1);
        }
        sb.append(charSequence3);
    }

    /* renamed from: D0 */
    public static String m32266D0(int i, int[] iArr) {
        AbstractC10379bz0.m10865q(iArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (int i3 : iArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) String.valueOf(i3));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* renamed from: E0 */
    public static String m32267E0(byte[] bArr, String str, Function1 function1, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str2 = (i & 2) != 0 ? "" : C5126m4.j.f36037d;
        String str3 = (i & 4) == 0 ? C5126m4.j.f36039e : "";
        int i2 = (i & 8) != 0 ? -1 : 32;
        if ((i & 32) != 0) {
            function1 = null;
        }
        AbstractC10379bz0.m10865q(bArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i3 = 0;
        for (byte b : bArr) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) str);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            if (function1 != null) {
                sb.append((CharSequence) function1.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        if (i2 >= 0 && i3 > i2) {
            sb.append((CharSequence) "...");
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    /* renamed from: F0 */
    public static String m32268F0(Object[] objArr, String str, String str2, String str3, Function1 function1, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            function1 = null;
        }
        AbstractC10379bz0.m10865q(objArr, "<this>");
        StringBuilder sb = new StringBuilder();
        m32265C0(objArr, sb, str4, str5, str6, "...", function1);
        return sb.toString();
    }

    /* renamed from: G0 */
    public static Object m32269G0(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: H0 */
    public static void m32270H0(Object[] objArr) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException("null element found in " + objArr + FilenameUtils.EXTENSION_SEPARATOR);
            }
        }
    }

    /* renamed from: I0 */
    public static char m32271I0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* renamed from: J0 */
    public static Object m32272J0(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* renamed from: K0 */
    public static void m32273K0(Object[] objArr, Comparator comparator) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        AbstractC10379bz0.m10865q(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    /* renamed from: L0 */
    public static void m32274L0(Object[] objArr, Comparator comparator, int i, int i2) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        AbstractC10379bz0.m10865q(comparator, "comparator");
        Arrays.sort(objArr, i, i2, comparator);
    }

    /* renamed from: M0 */
    public static List m32275M0(Object[] objArr, Comparator comparator) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            AbstractC10379bz0.m10864p(objArr, "copyOf(...)");
            m32273K0(objArr, comparator);
        }
        return m32282a0(objArr);
    }

    /* renamed from: N0 */
    public static final void m32276N0(Object[] objArr, LinkedHashSet linkedHashSet) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
    }

    /* renamed from: O0 */
    public static List m32277O0(byte[] bArr) {
        AbstractC10379bz0.m10865q(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            return C12994s00.f56619a;
        }
        if (length == 1) {
            return Uv2.m7483R(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    /* renamed from: P0 */
    public static List m32278P0(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? m32279Q0(objArr) : Uv2.m7483R(objArr[0]) : C12994s00.f56619a;
    }

    /* renamed from: Q0 */
    public static ArrayList m32279Q0(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        return new ArrayList(new C0850Mh(objArr, false));
    }

    /* renamed from: R0 */
    public static Set m32280R0(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return C13972y00.f60869a;
        }
        if (length == 1) {
            return AbstractC13019s81.m34095f0(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC11112gW0.m29786e0(objArr.length));
        m32276N0(objArr, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: Z */
    public static Iterable m32281Z(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        return objArr.length == 0 ? C12994s00.f56619a : new C7755ni(objArr, 0);
    }

    /* renamed from: a0 */
    public static List m32282a0(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        List asList = Arrays.asList(objArr);
        AbstractC10379bz0.m10864p(asList, "asList(...)");
        return asList;
    }

    /* renamed from: b0 */
    public static InterfaceC12571pQ1 m32283b0(Object[] objArr) {
        return objArr.length == 0 ? C13809x00.f60063a : new C7826oi(objArr, 0);
    }

    /* renamed from: c0 */
    public static boolean m32284c0(int[] iArr, int i) {
        AbstractC10379bz0.m10865q(iArr, "<this>");
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (i == iArr[i2]) {
                break;
            }
            i2++;
        }
        return i2 >= 0;
    }

    /* renamed from: d0 */
    public static boolean m32285d0(Object[] objArr, Object obj) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        return m32264B0(objArr, obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [long[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v6, types: [short[]] */
    /* renamed from: e0 */
    public static boolean m32286e0(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Object obj2 = objArr2[i];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!m32286e0((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof C13754wh2) && (obj2 instanceof C13754wh2)) {
                    byte[] bArr = ((C13754wh2) obj).f59891a;
                    byte[] bArr2 = ((C13754wh2) obj2).f59891a;
                    if (bArr == null) {
                        bArr = null;
                    }
                    if (!Arrays.equals(bArr, bArr2 != null ? bArr2 : null)) {
                        return false;
                    }
                } else if ((obj instanceof C12942ri2) && (obj2 instanceof C12942ri2)) {
                    short[] sArr = ((C12942ri2) obj).f56392a;
                    ?? r5 = ((C12942ri2) obj2).f56392a;
                    if (sArr == null) {
                        sArr = null;
                    }
                    if (!Arrays.equals(sArr, (short[]) (r5 != 0 ? r5 : null))) {
                        return false;
                    }
                } else if ((obj instanceof C11146gi2) && (obj2 instanceof C11146gi2)) {
                    int[] iArr = ((C11146gi2) obj).f45776a;
                    ?? r52 = ((C11146gi2) obj2).f45776a;
                    if (iArr == null) {
                        iArr = null;
                    }
                    if (!Arrays.equals(iArr, (int[]) (r52 != 0 ? r52 : null))) {
                        return false;
                    }
                } else if ((obj instanceof C11961li2) && (obj2 instanceof C11961li2)) {
                    long[] jArr = ((C11961li2) obj).f51760a;
                    ?? r53 = ((C11961li2) obj2).f51760a;
                    if (jArr == null) {
                        jArr = null;
                    }
                    if (!Arrays.equals(jArr, (long[]) (r53 != 0 ? r53 : null))) {
                        return false;
                    }
                } else if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: f0 */
    public static void m32287f0(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        AbstractC10379bz0.m10865q(bArr, "<this>");
        AbstractC10379bz0.m10865q(bArr2, FirebaseAnalytics.Param.DESTINATION);
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    /* renamed from: g0 */
    public static void m32288g0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        AbstractC10379bz0.m10865q(iArr, "<this>");
        AbstractC10379bz0.m10865q(iArr2, FirebaseAnalytics.Param.DESTINATION);
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    /* renamed from: h0 */
    public static void m32289h0(char[] cArr, char[] cArr2, int i, int i2, int i3) {
        AbstractC10379bz0.m10865q(cArr, "<this>");
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
    }

    /* renamed from: i0 */
    public static void m32290i0(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        AbstractC10379bz0.m10865q(jArr, "<this>");
        AbstractC10379bz0.m10865q(jArr2, FirebaseAnalytics.Param.DESTINATION);
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
    }

    /* renamed from: j0 */
    public static void m32291j0(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        AbstractC10379bz0.m10865q(objArr2, FirebaseAnalytics.Param.DESTINATION);
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    /* renamed from: k0 */
    public static /* synthetic */ void m32292k0(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        m32288g0(i, 0, i2, iArr, iArr2);
    }

    /* renamed from: l0 */
    public static /* synthetic */ void m32293l0(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        m32287f0(i, i2, i3, bArr, bArr2);
    }

    /* renamed from: m0 */
    public static /* synthetic */ void m32294m0(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        m32291j0(objArr, 0, objArr2, i, i2);
    }

    /* renamed from: n0 */
    public static byte[] m32295n0(int i, byte[] bArr, int i2) {
        AbstractC10379bz0.m10865q(bArr, "<this>");
        Y51.m8428l(i2, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
        AbstractC10379bz0.m10864p(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    /* renamed from: o0 */
    public static Object[] m32296o0(Object[] objArr, int i, int i2) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        Y51.m8428l(i2, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i, i2);
        AbstractC10379bz0.m10864p(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    /* renamed from: p0 */
    public static List m32297p0(int i, Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Requested element count ", " is less than zero.").toString());
        }
        int length = objArr.length - i;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(GD0.m2526h(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            return C12994s00.f56619a;
        }
        int length2 = objArr.length;
        if (length >= length2) {
            return m32278P0(objArr);
        }
        if (length == 1) {
            return Uv2.m7483R(objArr[length2 - 1]);
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i2 = length2 - length; i2 < length2; i2++) {
            arrayList.add(objArr[i2]);
        }
        return arrayList;
    }

    /* renamed from: q0 */
    public static void m32298q0(int i, int i2, Object obj, Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    /* renamed from: r0 */
    public static void m32299r0(int i, int[] iArr) {
        int length = iArr.length;
        AbstractC10379bz0.m10865q(iArr, "<this>");
        Arrays.fill(iArr, 0, length, i);
    }

    /* renamed from: s0 */
    public static void m32300s0(long[] jArr, long j) {
        int length = jArr.length;
        AbstractC10379bz0.m10865q(jArr, "<this>");
        Arrays.fill(jArr, 0, length, j);
    }

    /* renamed from: u0 */
    public static List m32302u0(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: v0 */
    public static Object m32303v0(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* renamed from: w0 */
    public static Object m32304w0(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    /* renamed from: x0 */
    public static C8754Bx0 m32305x0(int[] iArr) {
        return new C8754Bx0(0, iArr.length - 1, 1);
    }

    /* renamed from: y0 */
    public static int m32306y0(long[] jArr) {
        AbstractC10379bz0.m10865q(jArr, "<this>");
        return jArr.length - 1;
    }

    /* renamed from: z0 */
    public static Integer m32307z0(int i, int[] iArr) {
        AbstractC10379bz0.m10865q(iArr, "<this>");
        if (i < 0 || i >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }
}
