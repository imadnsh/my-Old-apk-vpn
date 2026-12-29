package p000;

import com.adapty.internal.utils.Logger$log$1;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.utils.AssetKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.measurement.internal.zzic;
import com.ironsource.EnumC3544O5;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;

/* renamed from: Lz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract /* synthetic */ class AbstractC0804Lz {

    /* renamed from: a */
    public static final /* synthetic */ int[] f9064a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48};

    /* renamed from: A */
    public static /* synthetic */ int m4582A(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    /* renamed from: B */
    public static /* synthetic */ int[] m4583B(int i) {
        int[] iArr = new int[i];
        System.arraycopy(f9064a, 0, iArr, 0, i);
        return iArr;
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m4584a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    /* renamed from: b */
    public static double m4585b(long j) {
        return TimeExtensionsKt.elapsedMillis(new C8765Cb2(j));
    }

    /* renamed from: c */
    public static float m4586c(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    /* renamed from: d */
    public static int m4587d(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    /* renamed from: e */
    public static int m4588e(int i, int i2, Map map) {
        return (map.hashCode() + i) * i2;
    }

    /* renamed from: f */
    public static Object m4589f(JF1 jf1, Class cls, C13052sM1 c13052sM1, InterfaceC9291Lv1 interfaceC9291Lv1, C13765wl1 c13765wl1) {
        XD0 mo3768b = jf1.mo3768b(cls);
        c13052sM1.getClass();
        return c13052sM1.m34219a(mo3768b, c13765wl1, interfaceC9291Lv1);
    }

    /* renamed from: g */
    public static String m4590g(int i, String str, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: h */
    public static String m4591h(C6548fC c6548fC, int i, VisualValue visualValue, C6548fC c6548fC2, int i2) {
        c6548fC.m29338Z(i);
        return AssetKt.resolve(visualValue.getSource(), c6548fC2, i2);
    }

    /* renamed from: i */
    public static String m4592i(String str, C8343w2 c8343w2, String str2) {
        return str + c8343w2 + str2;
    }

    /* renamed from: j */
    public static String m4593j(String str, String str2) {
        return str + str2;
    }

    /* renamed from: k */
    public static String m4594k(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* renamed from: l */
    public static String m4595l(String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: m */
    public static String m4596m(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: n */
    public static StringBuilder m4597n(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    /* renamed from: o */
    public static Map m4598o(C6548fC c6548fC, int i, C6548fC c6548fC2, int i2, int i3) {
        c6548fC.m29338Z(i);
        Map<String, AdaptyUI.FlowConfiguration.Asset> resolveAssets = CompositionLocalUtilsKt.resolveAssets(c6548fC2, i2);
        c6548fC.m29338Z(i3);
        return resolveAssets;
    }

    /* renamed from: p */
    public static Map m4599p(String str, String str2) {
        return AbstractC11112gW0.m29787f0(new Pair(str, str2));
    }

    /* renamed from: q */
    public static KotlinNothingValueException m4600q(String str) {
        AbstractC13145sw0.m34492c(str);
        return new KotlinNothingValueException();
    }

    /* renamed from: r */
    public static void m4601r(int i, int i2, String str, String str2, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    /* renamed from: s */
    public static void m4602s(int i, C6548fC c6548fC, int i2, C0039Ab c0039Ab) {
        c6548fC.m29358j0(Integer.valueOf(i));
        c6548fC.m29341b(Integer.valueOf(i2), c0039Ab);
    }

    /* renamed from: t */
    public static void m4603t(AdaptyLogLevel adaptyLogLevel, String str, ExecutorService executorService) {
        executorService.execute(new Logger$log$1(adaptyLogLevel, str));
    }

    /* renamed from: u */
    public static void m4604u(zzic zzicVar, String str) {
        zzicVar.zzaW().zzb().zza(str);
    }

    /* renamed from: v */
    public static void m4605v(EnumC3544O5 enumC3544O5, Set set) {
        set.add(Integer.valueOf(enumC3544O5.m19232c()));
    }

    /* renamed from: w */
    public static void m4606w(String str, String str2, StringBuilder sb, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    /* renamed from: x */
    public static void m4607x(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    /* renamed from: y */
    public static int m4608y(int i, int i2, int i3, int i4) {
        return i + i2 + i3 + i4;
    }

    /* renamed from: z */
    public static void m4609z(zzic zzicVar, String str) {
        zzicVar.zzaW().zze().zza(str);
    }
}
