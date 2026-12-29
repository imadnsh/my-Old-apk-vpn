package p000;

import androidx.media3.common.util.Log;
import com.applovin.impl.sdk.C2803p;
import com.applovin.mediation.MaxAdListener;
import com.applovin.shadow.okio.Path;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract /* synthetic */ class GD0 {
    /* renamed from: a */
    public static int m2519a(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    /* renamed from: b */
    public static int m2520b(int i, int i2, int i3, int i4) {
        return ((i / i2) * i3) + i4;
    }

    /* renamed from: c */
    public static InterfaceC11241hF0 m2521c(Class cls, String str, String str2, int i, JF1 jf1) {
        return jf1.mo3774h(new C8963Ft1(cls, str, str2, i));
    }

    /* renamed from: d */
    public static ClassCastException m2522d(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    /* renamed from: e */
    public static Comparable m2523e(float f, C0432GV c0432gv) {
        return C10987fk0.m29579n(c0432gv, new C0432GV(f));
    }

    /* renamed from: f */
    public static String m2524f(int i, String str, int i2, String str2) {
        return str + i + str2 + i2;
    }

    /* renamed from: g */
    public static String m2525g(int i, String str, int i2, String str2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    /* renamed from: h */
    public static String m2526h(int i, String str, String str2) {
        return str + i + str2;
    }

    /* renamed from: i */
    public static String m2527i(long j, String str, StringBuilder sb) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: j */
    public static String m2528j(Path path, String str) {
        return str + path;
    }

    /* renamed from: k */
    public static String m2529k(String str, long j) {
        return str + j;
    }

    /* renamed from: l */
    public static String m2530l(String str, String str2, StringBuilder sb, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    /* renamed from: m */
    public static String m2531m(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: n */
    public static String m2532n(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: o */
    public static StringBuilder m2533o(int i, String str, int i2, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    /* renamed from: p */
    public static void m2534p(int i, int i2, int i3, int i4, int i5) {
        AbstractC0677K8.m4030i(i);
        AbstractC0677K8.m4030i(i2);
        AbstractC0677K8.m4030i(i3);
        AbstractC0677K8.m4030i(i4);
        AbstractC0677K8.m4030i(i5);
    }

    /* renamed from: q */
    public static void m2535q(int i, String str, String str2) {
        Log.m10132w(str2, str + i);
    }

    /* renamed from: r */
    public static void m2536r(long j, String str, StringBuilder sb) {
        sb.append((Object) C8604zz.m36415i(j));
        sb.append(str);
    }

    /* renamed from: s */
    public static /* synthetic */ void m2537s(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: t */
    public static void m2538t(StringBuilder sb, MaxAdListener maxAdListener, C2803p c2803p, String str) {
        sb.append(maxAdListener);
        c2803p.m15050a(str, sb.toString());
    }

    /* renamed from: u */
    public static void m2539u(Throwable th, StringBuilder sb, Throwable th2) {
        sb.append(th.getMessage());
        PS0.m5640g(sb.toString(), th2);
    }

    /* renamed from: v */
    public static int m2540v(int i, int i2, int i3) {
        return C6664gz.m29932l0(i) + i2 + i3;
    }

    /* renamed from: w */
    public static int m2541w(int i, int i2, int i3, int i4) {
        return C6664gz.m29933m0(i) + i2 + i3 + i4;
    }

    /* renamed from: x */
    public static /* synthetic */ String m2542x(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "MatchParent" : "Expand" : "Fixed" : "Wrap";
    }

    /* renamed from: y */
    public static /* synthetic */ String m2543y(int i) {
        switch (i) {
            case 1:
                return "NOT_REQUIRED";
            case 2:
                return "CONNECTED";
            case 3:
                return "UNMETERED";
            case 4:
                return "NOT_ROAMING";
            case 5:
                return "METERED";
            case 6:
                return "TEMPORARILY_UNMETERED";
            default:
                return "null";
        }
    }
}
