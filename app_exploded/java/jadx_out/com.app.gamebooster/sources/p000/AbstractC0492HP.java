package p000;

import android.R;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.AbstractC1783b;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.soloader.SoLoader;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: HP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0492HP {

    /* renamed from: a */
    public static final int[] f5741a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* renamed from: b */
    public static final int[] f5742b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* renamed from: c */
    public static final int[] f5743c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* renamed from: d */
    public static final int[] f5744d = {R.attr.name, R.attr.pathData, R.attr.fillType};

    /* renamed from: e */
    public static final int[] f5745e = {R.attr.drawable};

    /* renamed from: f */
    public static final int[] f5746f = {R.attr.name, R.attr.animation};

    /* renamed from: g */
    public static final C1752aS f5747g = new C1752aS();

    /* renamed from: h */
    public static final C8488yE f5748h = new C8488yE("ResolutionAnchorProvider", 1);

    /* renamed from: i */
    public static final C7894pV f5749i = new C7894pV("NO_THREAD_ELEMENTS", 2);

    /* renamed from: j */
    public static final NQ1 f5750j = new NQ1(3);

    /* renamed from: k */
    public static final NQ1 f5751k = new NQ1(4);

    /* renamed from: l */
    public static final NQ1 f5752l = new NQ1(5);

    /* renamed from: m */
    public static C1320Ts f5753m;

    /* renamed from: n */
    public static float f5754n;

    /* renamed from: o */
    public static int f5755o;

    /* renamed from: p */
    public static int f5756p;

    /* renamed from: q */
    public static String f5757q;

    /* renamed from: r */
    public static Path f5758r;

    /* renamed from: s */
    public static ArrayList f5759s;

    /* renamed from: t */
    public static float f5760t;

    /* renamed from: u */
    public static float f5761u;

    /* renamed from: v */
    public static float f5762v;

    /* renamed from: w */
    public static float f5763w;

    /* renamed from: x */
    public static float f5764x;

    /* renamed from: y */
    public static float f5765y;

    /* renamed from: z */
    public static boolean f5766z;

    /* renamed from: A */
    public static C1320Ts m3097A() {
        C1320Ts c1320Ts;
        C1320Ts c1320Ts2 = f5753m;
        if (c1320Ts2 != null) {
            return c1320Ts2;
        }
        Object obj = null;
        try {
            c1320Ts = new C1320Ts(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 16);
        } catch (NoSuchMethodException unused) {
            c1320Ts = new C1320Ts(obj, obj, obj, obj, 16);
        }
        f5753m = c1320Ts;
        return c1320Ts;
    }

    /* renamed from: B */
    public static final boolean m3098B(Object obj) {
        return obj == AbstractC13032sC2.f56798b;
    }

    /* renamed from: C */
    public static final boolean m3099C(C0236DZ c0236dz) {
        return true;
    }

    /* renamed from: D */
    public static final boolean m3100D(int i, String str) {
        char charAt = str.charAt(i);
        return 'A' <= charAt && charAt < '[';
    }

    /* renamed from: E */
    public static final InterfaceC11202h11 m3101E(InterfaceC11202h11 interfaceC11202h11, Object obj) {
        return interfaceC11202h11.then(new C11249hJ0(obj));
    }

    /* renamed from: F */
    public static void m3102F(float f, float f2) {
        m3112P();
        f5760t = f;
        f5762v = f;
        f5761u = f2;
        f5763w = f2;
        Path path = f5758r;
        float f3 = f5754n;
        path.lineTo(f * f3, f3 * f2);
        f5759s.add(new C12464om1(4, new C9063Hp1[]{new C9063Hp1(f, f2)}));
    }

    /* renamed from: G */
    public static int m3103G(int i, int... iArr) {
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* renamed from: H */
    public static Comparable m3104H(Comparable comparable, Comparable comparable2) {
        AbstractC10379bz0.m10865q(comparable, "a");
        AbstractC10379bz0.m10865q(comparable2, FutureC5932b.f41786b);
        return comparable.compareTo(comparable2) >= 0 ? comparable : comparable2;
    }

    /* renamed from: I */
    public static final synchronized void m3105I() {
        synchronized (AbstractC0492HP.class) {
            SoLoader.m16276m("react_newarchdefaults");
            try {
                SoLoader.m16276m("appmodules");
            } catch (UnsatisfiedLinkError unused) {
            }
        }
    }

    /* renamed from: J */
    public static void m3106J(float f, float f2) {
        f5760t = f;
        f5762v = f;
        f5764x = f;
        f5761u = f2;
        f5763w = f2;
        f5765y = f2;
        Path path = f5758r;
        float f3 = f5754n;
        path.moveTo(f * f3, f3 * f2);
        f5759s.add(new C12464om1(3, new C9063Hp1[]{new C9063Hp1(f, f2)}));
    }

    /* renamed from: K */
    public static boolean m3107K() {
        m3114R();
        char charAt = f5757q.charAt(f5755o);
        if (charAt != '0' && charAt != '1') {
            throw new Error(String.format("Unexpected flag '%c' (i=%d, s=%s)", Character.valueOf(charAt), Integer.valueOf(f5755o), f5757q));
        }
        int i = f5755o + 1;
        f5755o = i;
        if (i < f5756p && f5757q.charAt(i) == ',') {
            f5755o++;
        }
        m3114R();
        return charAt == '1';
    }

    /* renamed from: L */
    public static float m3108L() {
        int i;
        char charAt;
        if (f5755o == f5756p) {
            throw new Error(AbstractC8323vk.m35203n("Unexpected end (s=", f5757q, ")"));
        }
        m3114R();
        int i2 = f5755o;
        if (i2 == f5756p) {
            throw new Error(AbstractC8323vk.m35203n("Unexpected end (s=", f5757q, ")"));
        }
        char charAt2 = f5757q.charAt(i2);
        if (charAt2 == '-' || charAt2 == '+') {
            int i3 = f5755o + 1;
            f5755o = i3;
            charAt2 = f5757q.charAt(i3);
        }
        if (charAt2 >= '0' && charAt2 <= '9') {
            m3113Q();
            int i4 = f5755o;
            if (i4 < f5756p) {
                charAt2 = f5757q.charAt(i4);
            }
        } else if (charAt2 != '.') {
            throw new IllegalArgumentException(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(charAt2), Integer.valueOf(f5755o), f5757q));
        }
        if (charAt2 == '.') {
            f5755o++;
            m3113Q();
            int i5 = f5755o;
            if (i5 < f5756p) {
                charAt2 = f5757q.charAt(i5);
            }
        }
        if ((charAt2 == 'e' || charAt2 == 'E') && (i = f5755o + 1) < f5756p && (charAt = f5757q.charAt(i)) != 'm' && charAt != 'x') {
            int i6 = f5755o + 1;
            f5755o = i6;
            char charAt3 = f5757q.charAt(i6);
            if (charAt3 == '+' || charAt3 == '-') {
                f5755o++;
                m3113Q();
            } else {
                if (charAt3 < '0' || charAt3 > '9') {
                    throw new IllegalArgumentException(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(charAt3), Integer.valueOf(f5755o), f5757q));
                }
                m3113Q();
            }
        }
        String substring = f5757q.substring(i2, f5755o);
        float parseFloat = Float.parseFloat(substring);
        if (Float.isInfinite(parseFloat) || Float.isNaN(parseFloat)) {
            throw new IllegalArgumentException(String.format("Invalid number '%s' (start=%d, i=%d, s=%s)", substring, Integer.valueOf(i2), Integer.valueOf(f5755o), f5757q));
        }
        m3114R();
        int i7 = f5755o;
        if (i7 < f5756p && f5757q.charAt(i7) == ',') {
            f5755o++;
        }
        return parseFloat;
    }

    /* renamed from: M */
    public static C12352o41 m3109M(C12352o41 c12352o41, String str, String str2, int i) {
        char charAt;
        char charAt2;
        Object obj;
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if (!c12352o41.f53732b) {
            String m32912c = c12352o41.m32912c();
            if (E12.m1735v0(m32912c, str, false) && m32912c.length() != str.length() && ('a' > (charAt = m32912c.charAt(str.length())) || charAt >= '{')) {
                if (str2 != null) {
                    return C12352o41.m32908e(str2.concat(AbstractC13814x12.m35606R0(m32912c, str)));
                }
                if (!z) {
                    return c12352o41;
                }
                String m35606R0 = AbstractC13814x12.m35606R0(m32912c, str);
                if (m35606R0.length() != 0 && m3100D(0, m35606R0)) {
                    if (m35606R0.length() != 1 && m3100D(1, m35606R0)) {
                        C8700Ax0 it = new C8754Bx0(0, m35606R0.length() - 1, 1).iterator();
                        while (true) {
                            if (!it.f700c) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            if (!m3100D(((Number) obj).intValue(), m35606R0)) {
                                break;
                            }
                        }
                        Integer num = (Integer) obj;
                        if (num != null) {
                            int intValue = num.intValue() - 1;
                            String substring = m35606R0.substring(0, intValue);
                            AbstractC10379bz0.m10864p(substring, "substring(...)");
                            String m3116T = m3116T(substring);
                            String substring2 = m35606R0.substring(intValue);
                            AbstractC10379bz0.m10864p(substring2, "substring(...)");
                            m35606R0 = m3116T.concat(substring2);
                        } else {
                            m35606R0 = m3116T(m35606R0);
                        }
                    } else if (m35606R0.length() != 0 && 'A' <= (charAt2 = m35606R0.charAt(0)) && charAt2 < '[') {
                        char lowerCase = Character.toLowerCase(charAt2);
                        String substring3 = m35606R0.substring(1);
                        AbstractC10379bz0.m10864p(substring3, "substring(...)");
                        m35606R0 = lowerCase + substring3;
                    }
                }
                if (C12352o41.m32909f(m35606R0)) {
                    return C12352o41.m32908e(m35606R0);
                }
            }
        }
        return null;
    }

    /* renamed from: N */
    public static void m3110N(float f, float f2, float f3, float f4) {
        f5762v = f;
        f5763w = f2;
        float f5 = f * 2.0f;
        float f6 = f2 * 2.0f;
        m3137u((f5760t + f5) / 3.0f, (f5761u + f6) / 3.0f, (f3 + f5) / 3.0f, (f4 + f6) / 3.0f, f3, f4);
    }

    /* renamed from: O */
    public static final void m3111O(InterfaceC0481HG interfaceC0481HG, Object obj) {
        if (obj == f5749i) {
            return;
        }
        if (!(obj instanceof C10143aa2)) {
            Object fold = interfaceC0481HG.fold(null, f5751k);
            AbstractC10379bz0.m10863o(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            GD0.m2537s(fold);
            throw null;
        }
        C10143aa2 c10143aa2 = (C10143aa2) obj;
        U92[] u92Arr = c10143aa2.f20149b;
        int length = u92Arr.length - 1;
        if (length < 0) {
            return;
        }
        U92 u92 = u92Arr[length];
        AbstractC10379bz0.m10862n(null);
        Object obj2 = c10143aa2.f20148a[length];
        throw null;
    }

    /* renamed from: P */
    public static void m3112P() {
        if (f5766z) {
            return;
        }
        f5764x = f5760t;
        f5765y = f5761u;
        f5766z = true;
    }

    /* renamed from: Q */
    public static void m3113Q() {
        while (true) {
            int i = f5755o;
            if (i >= f5756p || !Character.isDigit(f5757q.charAt(i))) {
                return;
            } else {
                f5755o++;
            }
        }
    }

    /* renamed from: R */
    public static void m3114R() {
        while (true) {
            int i = f5755o;
            if (i >= f5756p || !Character.isWhitespace(f5757q.charAt(i))) {
                return;
            } else {
                f5755o++;
            }
        }
    }

    /* renamed from: S */
    public static final Object m3115S(InterfaceC0481HG interfaceC0481HG) {
        Object fold = interfaceC0481HG.fold(0, f5750j);
        AbstractC10379bz0.m10862n(fold);
        return fold;
    }

    /* renamed from: T */
    public static final String m3116T(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('A' <= charAt && charAt < '[') {
                charAt = Character.toLowerCase(charAt);
            }
            sb.append(charAt);
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: U */
    public static final double m3117U(long j) {
        return ((j >>> 11) * 2048) + (j & 2047);
    }

    /* renamed from: V */
    public static final Object m3118V(InterfaceC0481HG interfaceC0481HG, Object obj) {
        if (obj == null) {
            obj = m3115S(interfaceC0481HG);
        }
        if (obj == 0) {
            return f5749i;
        }
        if (obj instanceof Integer) {
            return interfaceC0481HG.fold(new C10143aa2(((Number) obj).intValue(), interfaceC0481HG), f5752l);
        }
        GD0.m2537s(obj);
        throw null;
    }

    /* renamed from: a */
    public static final void m3119a(InterfaceC10978fh0 interfaceC10978fh0, C7785o7 c7785o7, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1959221577);
        int i4 = (c6548fC.m29349f(interfaceC10978fh0) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (c6548fC.m29349f(c7785o7) ? 32 : 16);
        }
        if ((i3 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            if (i5 != 0) {
                c7785o7 = C7785o7.f53753c;
            }
            C1913aq c1913aq = C1913aq.f21539b;
            c6548fC.m29338Z(578571862);
            c6548fC.m29338Z(-548224868);
            if (!(c6548fC.f44765a instanceof C8453xh)) {
                AbstractC12937rh0.m33894B();
                throw null;
            }
            c6548fC.m29335W();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1913aq);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC10978fh0, C0039Ab.f329s);
            C90.m1074Z(c6548fC, c7785o7, C0039Ab.f330t);
            c8352wB.invoke(c6548fC, 6);
            c6548fC.m29367p(true);
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
        }
        C7785o7 c7785o72 = c7785o7;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0105Bb(interfaceC10978fh0, c7785o72, c8352wB, i, i2);
        }
    }

    /* renamed from: b */
    public static final CancellationException m3120b(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* renamed from: c */
    public static final void m3121c(InterfaceC11202h11 interfaceC11202h11, float f, long j, InterfaceC1537XB interfaceC1537XB, int i) {
        float f2;
        InterfaceC11202h11 interfaceC11202h112;
        InterfaceC11202h11 interfaceC11202h113;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(75144485);
        int i2 = i | 54 | (c6548fC.m29347e(j) ? 256 : 128);
        if ((i2 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            interfaceC11202h113 = interfaceC11202h11;
            f2 = f;
        } else {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                f2 = AbstractC1621YU.f18594a;
                interfaceC11202h112 = C10713e11.f43760a;
            } else {
                c6548fC.m29330R();
                interfaceC11202h112 = interfaceC11202h11;
                f2 = f;
            }
            c6548fC.m29368q();
            InterfaceC11202h11 m9426e = AbstractC1783b.m9426e(AbstractC1783b.m9425d(interfaceC11202h112, 1.0f), f2);
            boolean z = (((i2 & 896) ^ 384) > 256 && c6548fC.m29347e(j)) || (i2 & 384) == 256;
            Object m29325L = c6548fC.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                m29325L = new C1688ZU(f2, j);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC1609YI.m8518a((Function1) m29325L, m9426e, c6548fC, 0);
            interfaceC11202h113 = interfaceC11202h112;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1755aV(interfaceC11202h113, f2, j, i);
        }
    }

    /* renamed from: d */
    public static final void m3122d(InterfaceC8796Cr0 interfaceC8796Cr0, InterfaceC10978fh0 interfaceC10978fh0, int i, C0196Cz c0196Cz, InterfaceC1537XB interfaceC1537XB, int i2, int i3) {
        int i4;
        int i5;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(491792371);
        int i6 = (c6548fC.m29349f(interfaceC8796Cr0) ? 4 : 2) | i2 | (c6548fC.m29349f(interfaceC10978fh0) ? 256 : 128);
        int i7 = i3 & 8;
        if (i7 != 0) {
            i4 = i6 | 3072;
        } else {
            i4 = i6 | (c6548fC.m29345d(i) ? 2048 : 1024);
        }
        int i8 = i3 & 16;
        if (i8 != 0) {
            i5 = i4 | 24576;
        } else {
            int i9 = 32768 & i2;
            i5 = i4 | (c6548fC.m29349f(c0196Cz) ? 16384 : 8192);
        }
        if ((i5 & 9363) == 9362 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            if (i7 != 0) {
                i = 1;
            }
            if (i8 != 0) {
                c0196Cz = null;
            }
            c6548fC.m29338Z(135631275);
            c6548fC.m29367p(false);
            C12149mr0 c12149mr0 = C12149mr0.f52791b;
            c6548fC.m29338Z(-1115894518);
            c6548fC.m29338Z(1886828752);
            if (!(c6548fC.f44765a instanceof C8453xh)) {
                AbstractC12937rh0.m33894B();
                throw null;
            }
            c6548fC.m29335W();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(new C7684ma((InterfaceC13254te0) c12149mr0, 12));
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC8796Cr0, C12312nr0.f53564j);
            C90.m1074Z(c6548fC, interfaceC10978fh0, C12312nr0.f53565k);
            C90.m1074Z(c6548fC, new C1940bF(i), C12312nr0.f53566l);
            C90.m1074Z(c6548fC, c0196Cz, C12312nr0.f53567m);
            c6548fC.m29367p(true);
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
        }
        int i10 = i;
        C0196Cz c0196Cz2 = c0196Cz;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12478or0(interfaceC8796Cr0, interfaceC10978fh0, i10, c0196Cz2, i2, i3);
        }
    }

    /* renamed from: e */
    public static final void m3123e(XN0 xn0, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1408314671);
        int i2 = i | 16 | (c6548fC.m29353h(function1) ? 256 : 128);
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                xn0 = (XN0) c6548fC.m29357j(AQ0.f216a);
            } else {
                c6548fC.m29330R();
            }
            int i3 = i2 & (-113);
            c6548fC.m29368q();
            boolean m29349f = c6548fC.m29349f(Ti2.f14964a) | c6548fC.m29349f(xn0);
            Object m29325L = c6548fC.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new C10933fO0(xn0.getLifecycle());
                c6548fC.m29358j0(m29325L);
            }
            m3124f(xn0, (C10933fO0) m29325L, function1, c6548fC, i3 & 896);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6719hq(xn0, function1, i, 11);
        }
    }

    /* renamed from: f */
    public static final void m3124f(XN0 xn0, C10933fO0 c10933fO0, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(228371534);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(xn0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c10933fO0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 256 : 128;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            boolean m29353h = c6548fC.m29353h(c10933fO0) | ((i2 & 896) == 256) | c6548fC.m29353h(xn0);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                m29325L = new C0567Ib(xn0, c10933fO0, function1, 6);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC9028Gz0.m2875d(xn0, c10933fO0, (Function1) m29325L, c6548fC);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(xn0, c10933fO0, function1, i, 8);
        }
    }

    /* renamed from: g */
    public static final WritableMap m3125g(Context context, String str) {
        C7485jg m34100i = AbstractC13019s81.m34100i(context, 128, str);
        if (m34100i == null) {
            Log.i("ActivityUtils", "Package added, but no app info");
            return null;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("name", m34100i.f50186a);
        createMap.putString("package", m34100i.f50188c);
        createMap.putString(C5126m4.i.f35933K0, m34100i.f50187b);
        return createMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01d0 A[LOOP:0: B:42:0x01ce->B:43:0x01d0, LOOP_END] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m3126i(float r26, float r27, float r28, boolean r29, boolean r30, float r31, float r32) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0492HP.m3126i(float, float, float, boolean, boolean, float, float):void");
    }

    /* renamed from: j */
    public static final String m3127j(String str) {
        char charAt;
        AbstractC10379bz0.m10865q(str, "<this>");
        if (str.length() == 0 || 'a' > (charAt = str.charAt(0)) || charAt >= '{') {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(Character.toUpperCase(charAt));
        sb.append((CharSequence) str, 1, str.length());
        return sb.toString();
    }

    /* renamed from: l */
    public static void m3128l(String str, long j) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    /* renamed from: m */
    public static C11701k42 m3129m(InterfaceC1537XB interfaceC1537XB) {
        C0737Kz c0737Kz = (C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(AbstractC0868Mz.f9806a);
        C11701k42 c11701k42 = c0737Kz.f8324O;
        long j = c0737Kz.f8342p;
        if (c11701k42 != null) {
            return c11701k42;
        }
        float f = AbstractC12682q42.f55299a;
        long m4875b = AbstractC0868Mz.m4875b(c0737Kz, 10);
        long m4875b2 = AbstractC0868Mz.m4875b(c0737Kz, 26);
        long j2 = C8604zz.f62153f;
        C11701k42 c11701k422 = new C11701k42(m4875b, m4875b2, j2, AbstractC0868Mz.m4875b(c0737Kz, 11), AbstractC0868Mz.m4875b(c0737Kz, 24), AbstractC0868Mz.m4875b(c0737Kz, 39), AbstractC0868Mz.m4875b(c0737Kz, 24), AbstractC0868Mz.m4875b(c0737Kz, 39), AbstractC14007yB2.m36036m(C8604zz.m36408b(1.0f, AbstractC0868Mz.m4875b(c0737Kz, 35)), j), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.12f, AbstractC0868Mz.m4875b(c0737Kz, 18)), j), j2, AbstractC14007yB2.m36036m(C8604zz.m36408b(0.38f, AbstractC0868Mz.m4875b(c0737Kz, 18)), j), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.38f, AbstractC0868Mz.m4875b(c0737Kz, 18)), j), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.12f, AbstractC0868Mz.m4875b(c0737Kz, 39)), j), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.12f, AbstractC0868Mz.m4875b(c0737Kz, 18)), j), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.38f, AbstractC0868Mz.m4875b(c0737Kz, 39)), j));
        c0737Kz.f8324O = c11701k422;
        return c11701k422;
    }

    /* renamed from: n */
    public static C9896Xa2 m3130n(InterfaceC1537XB interfaceC1537XB) {
        C0737Kz c0737Kz = (C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(AbstractC0868Mz.f9806a);
        C9896Xa2 c9896Xa2 = c0737Kz.f8326Q;
        if (c9896Xa2 != null) {
            return c9896Xa2;
        }
        float f = AbstractC8657Ab2.f342a;
        C9896Xa2 c9896Xa22 = new C9896Xa2(AbstractC0868Mz.m4875b(c0737Kz, 39), AbstractC0868Mz.m4875b(c0737Kz, 26), AbstractC0868Mz.m4875b(c0737Kz, 38), AbstractC0868Mz.m4875b(c0737Kz, AbstractC8657Ab2.f354m), AbstractC0868Mz.m4875b(c0737Kz, 10), AbstractC0868Mz.m4875b(c0737Kz, 18), AbstractC0868Mz.m4875b(c0737Kz, AbstractC8657Ab2.f355n), C8604zz.f62153f, AbstractC0868Mz.m4875b(c0737Kz, AbstractC8657Ab2.f356o), AbstractC0868Mz.m4875b(c0737Kz, AbstractC8657Ab2.f357p), AbstractC0868Mz.m4875b(c0737Kz, AbstractC8657Ab2.f360s), AbstractC0868Mz.m4875b(c0737Kz, AbstractC8657Ab2.f362u), AbstractC0868Mz.m4875b(c0737Kz, AbstractC8657Ab2.f361t), AbstractC0868Mz.m4875b(c0737Kz, AbstractC8657Ab2.f363v));
        c0737Kz.f8326Q = c9896Xa22;
        return c9896Xa22;
    }

    /* renamed from: o */
    public static C11701k42 m3131o(long j, long j2, long j3, long j4, long j5, long j6, InterfaceC1537XB interfaceC1537XB, int i) {
        long j7;
        long j8;
        int i2;
        if ((i & 1) != 0) {
            float f = AbstractC12682q42.f55299a;
            j7 = AbstractC0868Mz.m4876c(interfaceC1537XB, 10);
        } else {
            j7 = j;
        }
        long j9 = C8604zz.f62153f;
        float f2 = AbstractC12682q42.f55299a;
        long m4876c = AbstractC0868Mz.m4876c(interfaceC1537XB, 11);
        long m4876c2 = (i & 16) != 0 ? AbstractC0868Mz.m4876c(interfaceC1537XB, 24) : j3;
        long m4876c3 = (i & 32) != 0 ? AbstractC0868Mz.m4876c(interfaceC1537XB, 39) : j4;
        long m4876c4 = (i & 64) != 0 ? AbstractC0868Mz.m4876c(interfaceC1537XB, 24) : j5;
        long m4876c5 = AbstractC0868Mz.m4876c(interfaceC1537XB, 39);
        long m36408b = C8604zz.m36408b(1.0f, AbstractC0868Mz.m4876c(interfaceC1537XB, 35));
        D02 d02 = AbstractC0868Mz.f9806a;
        long j10 = j7;
        long m36036m = AbstractC14007yB2.m36036m(m36408b, ((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(d02)).f8342p);
        if ((i & 512) != 0) {
            j8 = AbstractC14007yB2.m36036m(C8604zz.m36408b(0.12f, AbstractC0868Mz.m4876c(interfaceC1537XB, 18)), ((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(d02)).f8342p);
            i2 = 18;
        } else {
            j8 = j6;
            i2 = 18;
        }
        return new C11701k42(j10, j2, j9, m4876c, m4876c2, m4876c3, m4876c4, m4876c5, m36036m, j8, j9, AbstractC14007yB2.m36036m(C8604zz.m36408b(0.38f, AbstractC0868Mz.m4876c(interfaceC1537XB, i2)), ((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(d02)).f8342p), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.38f, AbstractC0868Mz.m4876c(interfaceC1537XB, i2)), ((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(d02)).f8342p), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.12f, AbstractC0868Mz.m4876c(interfaceC1537XB, 39)), ((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(d02)).f8342p), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.12f, AbstractC0868Mz.m4876c(interfaceC1537XB, 18)), ((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(d02)).f8342p), AbstractC14007yB2.m36036m(C8604zz.m36408b(0.38f, AbstractC0868Mz.m4876c(interfaceC1537XB, 39)), ((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(d02)).f8342p));
    }

    /* renamed from: p */
    public static C0880NA m3132p(Function1... function1Arr) {
        if (function1Arr.length > 0) {
            return new C0880NA(function1Arr, 0);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* renamed from: q */
    public static int m3133q(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* renamed from: r */
    public static final InterfaceC1368Ud m3134r(InterfaceC1368Ud interfaceC1368Ud, InterfaceC1368Ud interfaceC1368Ud2) {
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "first");
        AbstractC10379bz0.m10865q(interfaceC1368Ud2, "second");
        return interfaceC1368Ud.isEmpty() ? interfaceC1368Ud2 : interfaceC1368Ud2.isEmpty() ? interfaceC1368Ud : new C1501Wd(new InterfaceC1368Ud[]{interfaceC1368Ud, interfaceC1368Ud2});
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        if (r4 == 0) goto L19;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.C1760aa m3135s(p000.InterfaceC13999y90 r7, int r8) {
        /*
            sv r0 = p000.InterfaceC8203tv.f58068R8
            r0.getClass()
            int r0 = p000.C8134sv.f57361b
            if (r8 >= r0) goto La
            goto Lb
        La:
            r0 = r8
        Lb:
            int r0 = r0 - r8
            boolean r1 = r7 instanceof p000.AbstractC8398wv
            if (r1 == 0) goto L3b
            r1 = r7
            wv r1 = (p000.AbstractC8398wv) r1
            y90 r2 = r1.mo2030g()
            cr r3 = r1.f60017c
            if (r2 == 0) goto L3b
            aa r7 = new aa
            int r4 = r1.f60016b
            r5 = -3
            if (r4 == r5) goto L29
            r5 = -2
            if (r4 == r5) goto L29
            if (r4 == 0) goto L29
            r0 = r4
            goto L35
        L29:
            cr r5 = p000.EnumC6392cr.f42842a
            r6 = 0
            if (r3 != r5) goto L32
            if (r4 != 0) goto L35
        L30:
            r0 = r6
            goto L35
        L32:
            if (r8 != 0) goto L30
            r0 = 1
        L35:
            HG r8 = r1.f60015a
            r7.<init>(r0, r3, r8, r2)
            return r7
        L3b:
            aa r8 = new aa
            cr r1 = p000.EnumC6392cr.f42842a
            p00 r2 = p000.C12505p00.f54523a
            r8.<init>(r0, r1, r2, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0492HP.m3135s(y90, int):aa");
    }

    /* renamed from: t */
    public static C10918fG1 m3136t(ComponentCallbacks2C2920a componentCallbacks2C2920a, ArrayList arrayList) {
        NH1 c8260uo;
        NH1 nh1;
        InterfaceC0655Jo interfaceC0655Jo;
        int i;
        String str;
        Class cls;
        InterfaceC0655Jo interfaceC0655Jo2 = componentCallbacks2C2920a.f26585a;
        C13210tK0 c13210tK0 = componentCallbacks2C2920a.f26588d;
        C13589vh0 c13589vh0 = componentCallbacks2C2920a.f26587c;
        Context applicationContext = c13589vh0.getApplicationContext();
        C8668Ah0 c8668Ah0 = c13589vh0.f59280h;
        C10918fG1 c10918fG1 = new C10918fG1();
        Class<InputStream> cls2 = InputStream.class;
        C0353FO c0353fo = new C0353FO();
        C1473WC c1473wc = c10918fG1.f44854g;
        synchronized (c1473wc) {
            c1473wc.f16786a.add(c0353fo);
        }
        int i2 = Build.VERSION.SDK_INT;
        C10718e30 c10718e30 = new C10718e30();
        C1473WC c1473wc2 = c10918fG1.f44854g;
        synchronized (c1473wc2) {
            c1473wc2.f16786a.add(c10718e30);
        }
        Resources resources = applicationContext.getResources();
        ArrayList m29411e = c10918fG1.m29411e();
        C6459ds c6459ds = new C6459ds(applicationContext, m29411e, interfaceC0655Jo2, c13210tK0);
        Pm2 pm2 = new Pm2(interfaceC0655Jo2, new C10737e91());
        C0295EV c0295ev = new C0295EV(c10918fG1.m29411e(), resources.getDisplayMetrics(), interfaceC0655Jo2, c13210tK0);
        if (i2 < 28 || !c8668Ah0.f452a.containsKey(AbstractC12937rh0.class)) {
            C1915as c1915as = new C1915as(c0295ev, 0);
            c8260uo = new C8260uo(2, c0295ev, c13210tK0);
            nh1 = c1915as;
        } else {
            NH1 c1979bs = new C1979bs(1);
            nh1 = new C1979bs(0);
            c8260uo = c1979bs;
        }
        if (i2 >= 28) {
            i = i2;
            interfaceC0655Jo = interfaceC0655Jo2;
            c10918fG1.m29410d("Animation", InputStream.class, Drawable.class, new C0040Ac(new C9076Hw0(3, m29411e, c13210tK0), 1));
            c10918fG1.m29410d("Animation", ByteBuffer.class, Drawable.class, new C0040Ac(new C9076Hw0(3, m29411e, c13210tK0), 0));
        } else {
            interfaceC0655Jo = interfaceC0655Jo2;
            i = i2;
        }
        QH1 qh1 = new QH1(applicationContext);
        C8327vo c8327vo = new C8327vo(c13210tK0);
        C6454dm c6454dm = new C6454dm(1);
        C6505eZ c6505eZ = new C6505eZ(25);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        c10918fG1.m29407a(ByteBuffer.class, new C6505eZ(14));
        c10918fG1.m29407a(InputStream.class, new C14213zX1(c13210tK0));
        c10918fG1.m29410d("Bitmap", ByteBuffer.class, Bitmap.class, nh1);
        c10918fG1.m29410d("Bitmap", InputStream.class, Bitmap.class, c8260uo);
        String str2 = Build.FINGERPRINT;
        if ("robolectric".equals(str2)) {
            str = str2;
            cls = ParcelFileDescriptor.class;
        } else {
            str = str2;
            cls = ParcelFileDescriptor.class;
            c10918fG1.m29410d("Bitmap", cls, Bitmap.class, new C1915as(c0295ev, 1));
        }
        InterfaceC0655Jo interfaceC0655Jo3 = interfaceC0655Jo;
        c10918fG1.m29410d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new Pm2(interfaceC0655Jo3, new C14084yj1(9)));
        c10918fG1.m29410d("Bitmap", cls, Bitmap.class, pm2);
        W81 w81 = W81.f16760l;
        c10918fG1.m29409c(Bitmap.class, Bitmap.class, w81);
        c10918fG1.m29410d("Bitmap", Bitmap.class, Bitmap.class, new U60(1));
        c10918fG1.m29408b(Bitmap.class, c8327vo);
        c10918fG1.m29410d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C8260uo(resources, nh1));
        c10918fG1.m29410d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C8260uo(resources, c8260uo));
        c10918fG1.m29410d("BitmapDrawable", cls, BitmapDrawable.class, new C8260uo(resources, pm2));
        c10918fG1.m29408b(BitmapDrawable.class, new C9076Hw0(6, interfaceC0655Jo3, c8327vo));
        c10918fG1.m29410d("Animation", InputStream.class, C13260tg0.class, new C10387c12(m29411e, c6459ds, c13210tK0));
        c10918fG1.m29410d("Animation", ByteBuffer.class, C13260tg0.class, c6459ds);
        c10918fG1.m29408b(C13260tg0.class, new C14046yV0(25));
        c10918fG1.m29409c(DZ1.class, DZ1.class, w81);
        c10918fG1.m29410d("Bitmap", DZ1.class, Bitmap.class, new C0054Ao(interfaceC0655Jo3));
        c10918fG1.m29410d("legacy_append", Uri.class, Drawable.class, qh1);
        c10918fG1.m29410d("legacy_append", Uri.class, Bitmap.class, new C8260uo(1, qh1, interfaceC0655Jo3));
        c10918fG1.m29414h(new C6524es(0));
        c10918fG1.m29409c(File.class, ByteBuffer.class, new C14046yV0(14));
        c10918fG1.m29409c(File.class, InputStream.class, new C10077a70(new C8364wN(24), 6));
        c10918fG1.m29410d("legacy_append", File.class, File.class, new U60(0));
        c10918fG1.m29409c(File.class, cls, new C10077a70(new C10381bz2(23), 6));
        c10918fG1.m29409c(File.class, File.class, w81);
        c10918fG1.m29414h(new C9400Nw0(c13210tK0));
        if (!"robolectric".equals(str)) {
            c10918fG1.m29414h(new C6524es(2));
        }
        C11034fz2 c11034fz2 = new C11034fz2();
        c11034fz2.f45325a = applicationContext;
        Dz2 dz2 = new Dz2(applicationContext, 2);
        C0077B9 c0077b9 = new C0077B9(applicationContext, 1);
        Class cls3 = Integer.TYPE;
        c10918fG1.m29409c(cls3, InputStream.class, c11034fz2);
        c10918fG1.m29409c(Integer.class, InputStream.class, c11034fz2);
        c10918fG1.m29409c(cls3, AssetFileDescriptor.class, dz2);
        c10918fG1.m29409c(Integer.class, AssetFileDescriptor.class, dz2);
        c10918fG1.m29409c(cls3, Drawable.class, c0077b9);
        c10918fG1.m29409c(Integer.class, Drawable.class, c0077b9);
        int i3 = 3;
        c10918fG1.m29409c(Uri.class, InputStream.class, new C0077B9(applicationContext, i3));
        c10918fG1.m29409c(Uri.class, AssetFileDescriptor.class, new Dz2(applicationContext, i3));
        C13316ty2 c13316ty2 = new C13316ty2(resources);
        C13132sr2 c13132sr2 = new C13132sr2(resources, 28);
        Ow2 ow2 = new Ow2(resources);
        c10918fG1.m29409c(Integer.class, Uri.class, c13316ty2);
        c10918fG1.m29409c(cls3, Uri.class, c13316ty2);
        c10918fG1.m29409c(Integer.class, AssetFileDescriptor.class, c13132sr2);
        c10918fG1.m29409c(cls3, AssetFileDescriptor.class, c13132sr2);
        c10918fG1.m29409c(Integer.class, InputStream.class, ow2);
        c10918fG1.m29409c(cls3, InputStream.class, ow2);
        c10918fG1.m29409c(String.class, InputStream.class, new C13893xZ1(12));
        c10918fG1.m29409c(Uri.class, InputStream.class, new C13893xZ1(12));
        int i4 = 6;
        c10918fG1.m29409c(String.class, InputStream.class, new C14084yj1(i4));
        c10918fG1.m29409c(String.class, cls, new C10021Zi1(i4));
        c10918fG1.m29409c(String.class, AssetFileDescriptor.class, new C9695Th1());
        c10918fG1.m29409c(Uri.class, InputStream.class, new T41(applicationContext.getAssets(), 5));
        c10918fG1.m29409c(Uri.class, AssetFileDescriptor.class, new C0941O5(applicationContext.getAssets(), 6));
        c10918fG1.m29409c(Uri.class, InputStream.class, new C7437iw(applicationContext));
        c10918fG1.m29409c(Uri.class, InputStream.class, new C12825qy0(applicationContext));
        if (i >= 29) {
            c10918fG1.m29409c(Uri.class, InputStream.class, new C9075Hv1(applicationContext, cls2));
            c10918fG1.m29409c(Uri.class, cls, new C9075Hv1(applicationContext, cls));
        }
        boolean containsKey = c8668Ah0.f452a.containsKey(AbstractC13426uh0.class);
        c10918fG1.m29409c(Uri.class, InputStream.class, new Ak2(contentResolver, containsKey, 2));
        c10918fG1.m29409c(Uri.class, cls, new Ak2(contentResolver, containsKey, 1));
        c10918fG1.m29409c(Uri.class, AssetFileDescriptor.class, new Ak2(contentResolver, containsKey, 0));
        c10918fG1.m29409c(Uri.class, InputStream.class, new C13750wg1());
        c10918fG1.m29409c(URL.class, InputStream.class, new C13252td1(9));
        c10918fG1.m29409c(Uri.class, File.class, new C13893xZ1(applicationContext, 22));
        c10918fG1.m29409c(C8776Ch0.class, InputStream.class, new Q71(16));
        c10918fG1.m29409c(byte[].class, ByteBuffer.class, new TA1(13));
        c10918fG1.m29409c(byte[].class, InputStream.class, new C8364wN(14));
        c10918fG1.m29409c(Uri.class, Uri.class, w81);
        c10918fG1.m29409c(Drawable.class, Drawable.class, w81);
        c10918fG1.m29410d("legacy_append", Drawable.class, Drawable.class, new U60(2));
        c10918fG1.m29415i(Bitmap.class, BitmapDrawable.class, new K71(resources, 7));
        c10918fG1.m29415i(Bitmap.class, byte[].class, c6454dm);
        c10918fG1.m29415i(Drawable.class, byte[].class, new C7473jU(interfaceC0655Jo3, c6454dm, c6505eZ, 1));
        c10918fG1.m29415i(C13260tg0.class, byte[].class, c6505eZ);
        Pm2 pm22 = new Pm2(interfaceC0655Jo3, new C9701Tk1(9));
        c10918fG1.m29410d("legacy_append", ByteBuffer.class, Bitmap.class, pm22);
        c10918fG1.m29410d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C8260uo(resources, pm22));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        return c10918fG1;
    }

    /* renamed from: u */
    public static void m3137u(float f, float f2, float f3, float f4, float f5, float f6) {
        m3112P();
        f5760t = f5;
        f5761u = f6;
        Path path = f5758r;
        float f7 = f5754n;
        path.cubicTo(f * f7, f2 * f7, f3 * f7, f4 * f7, f5 * f7, f7 * f6);
        f5759s.add(new C12464om1(1, new C9063Hp1[]{new C9063Hp1(f, f2), new C9063Hp1(f3, f4), new C9063Hp1(f5, f6)}));
    }

    /* renamed from: v */
    public static final void m3138v(InterfaceC0562IW interfaceC0562IW, C12940ri0 c12940ri0) {
        boolean z;
        boolean z2;
        Canvas canvas;
        boolean z3;
        float f;
        InterfaceC8202tu m3155B = interfaceC0562IW.mo3594h0().m3155B();
        C12940ri0 c12940ri02 = (C12940ri0) interfaceC0562IW.mo3594h0().f5794b;
        InterfaceC13266ti0 interfaceC13266ti0 = c12940ri0.f56356a;
        if (c12940ri0.f56374s) {
            return;
        }
        c12940ri0.m33936a();
        if (!interfaceC13266ti0.mo34735i()) {
            try {
                c12940ri0.f56356a.mo750s(c12940ri0.f56357b, c12940ri0.f56358c, c12940ri0, c12940ri0.f56360e);
            } catch (Throwable unused) {
            }
        }
        boolean z4 = interfaceC13266ti0.mo729L() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z4) {
            m3155B.mo28757j();
        }
        Canvas m29000a = AbstractC6476e8.m29000a(m3155B);
        boolean isHardwareAccelerated = m29000a.isHardwareAccelerated();
        if (!isHardwareAccelerated) {
            long j = c12940ri0.f56375t;
            float f2 = (int) (j >> 32);
            float f3 = (int) (j & 4294967295L);
            long j2 = c12940ri0.f56376u;
            float f4 = ((int) (j2 >> 32)) + f2;
            float f5 = ((int) (j2 & 4294967295L)) + f3;
            float mo733a = interfaceC13266ti0.mo733a();
            AbstractC0262Dz mo738f = interfaceC13266ti0.mo738f();
            int mo755x = interfaceC13266ti0.mo755x();
            if (mo733a < 1.0f || mo755x != 3 || mo738f != null || interfaceC13266ti0.mo737e() == 1) {
                C1760aa c1760aa = c12940ri0.f56371p;
                if (c1760aa == null) {
                    c1760aa = H02.m2933e();
                    c12940ri0.f56371p = c1760aa;
                }
                c1760aa.m9291e(mo733a);
                c1760aa.m9292f(mo755x);
                c1760aa.m9294h(mo738f);
                m29000a = m29000a;
                f = f2;
                m29000a.saveLayer(f, f3, f4, f5, (Paint) c1760aa.f20129b);
            } else {
                m29000a.save();
                m29000a = m29000a;
                f = f2;
            }
            m29000a.translate(f, f3);
            m29000a.concat(interfaceC13266ti0.mo752u());
        }
        boolean z5 = !isHardwareAccelerated && c12940ri0.f56378w;
        if (z5) {
            m3155B.mo28761n();
            AbstractC13590vh1 m33939d = c12940ri0.m33939d();
            if (m33939d instanceof C13264th1) {
                InterfaceC8202tu.m34762s(m3155B, ((C13264th1) m33939d).f57930a);
            } else if (m33939d instanceof C13427uh1) {
                C6768ia c6768ia = c12940ri0.f56368m;
                if (c6768ia != null) {
                    c6768ia.f47186a.rewind();
                } else {
                    c6768ia = AbstractC7544ka.m32011a();
                    c12940ri0.f56368m = c6768ia;
                }
                InterfaceC11809km1.m32044c(c6768ia, ((C13427uh1) m33939d).f58592a);
                m3155B.mo28749b(c6768ia);
            } else {
                if (!(m33939d instanceof C13101sh1)) {
                    throw new NoWhenBranchMatchedException();
                }
                m3155B.mo28749b(((C13101sh1) m33939d).f57148a);
            }
        }
        if (c12940ri02 != null) {
            C8112sc c8112sc = c12940ri02.f56373r;
            if (!c8112sc.f57087a) {
                AbstractC12982rw0.m34006a("Only add dependencies during a tracking");
            }
            P31 p31 = (P31) c8112sc.f57090d;
            if (p31 != null) {
                p31.m5519a(c12940ri0);
            } else if (((C12940ri0) c8112sc.f57088b) != null) {
                P31 p312 = YL1.f18506a;
                P31 p313 = new P31();
                C12940ri0 c12940ri03 = (C12940ri0) c8112sc.f57088b;
                AbstractC10379bz0.m10862n(c12940ri03);
                p313.m5519a(c12940ri03);
                p313.m5519a(c12940ri0);
                c8112sc.f57090d = p313;
                c8112sc.f57088b = null;
            } else {
                c8112sc.f57088b = c12940ri0;
            }
            P31 p314 = (P31) c8112sc.f57091e;
            if (p314 != null) {
                z3 = !p314.m5530l(c12940ri0);
            } else if (((C12940ri0) c8112sc.f57089c) != c12940ri0) {
                z3 = true;
            } else {
                c8112sc.f57089c = null;
                z3 = false;
            }
            if (z3) {
                c12940ri0.f56372q++;
            }
        }
        if (AbstractC6476e8.m29000a(m3155B).isHardwareAccelerated()) {
            z = z4;
            z2 = z5;
            canvas = m29000a;
            interfaceC13266ti0.mo720C(m3155B);
        } else {
            C8333vu c8333vu = c12940ri0.f56370o;
            if (c8333vu == null) {
                c8333vu = new C8333vu();
                c12940ri0.f56370o = c8333vu;
            }
            C0495HS c0495hs = c8333vu.f59386b;
            InterfaceC2015cR interfaceC2015cR = c12940ri0.f56357b;
            EnumC10270bJ0 enumC10270bJ0 = c12940ri0.f56358c;
            long m2931c0 = H02.m2931c0(c12940ri0.f56376u);
            C8266uu c8266uu = ((C8333vu) c0495hs.f5795c).f59385a;
            InterfaceC2015cR interfaceC2015cR2 = c8266uu.f58705a;
            EnumC10270bJ0 enumC10270bJ02 = c8266uu.f58706b;
            InterfaceC8202tu m3155B2 = c0495hs.m3155B();
            z2 = z5;
            canvas = m29000a;
            long m3158G = c0495hs.m3158G();
            z = z4;
            C12940ri0 c12940ri04 = (C12940ri0) c0495hs.f5794b;
            c0495hs.m3170T(interfaceC2015cR);
            c0495hs.m3171U(enumC10270bJ0);
            c0495hs.m3169S(m3155B);
            c0495hs.m3172V(m2931c0);
            c0495hs.f5794b = c12940ri0;
            m3155B.mo28761n();
            try {
                c12940ri0.m33938c(c8333vu);
            } finally {
                m3155B.mo28755h();
                c0495hs.m3170T(interfaceC2015cR2);
                c0495hs.m3171U(enumC10270bJ02);
                c0495hs.m3169S(m3155B2);
                c0495hs.m3172V(m3158G);
                c0495hs.f5794b = c12940ri04;
            }
        }
        if (z2) {
            m3155B.mo28755h();
        }
        if (z) {
            m3155B.mo28762o();
        }
        if (isHardwareAccelerated) {
            return;
        }
        canvas.restore();
    }

    /* renamed from: w */
    public static boolean m3139w(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: x */
    public static final Object m3140x(InterfaceC11440iX0 interfaceC11440iX0) {
        Object mo3081t = interfaceC11440iX0.mo3081t();
        C11412iJ0 c11412iJ0 = mo3081t instanceof C11412iJ0 ? (C11412iJ0) mo3081t : null;
        if (c11412iJ0 != null) {
            return c11412iJ0.f47044a;
        }
        return null;
    }

    /* renamed from: y */
    public static final String m3141y(AppCompatActivity appCompatActivity) {
        return YD0.m8480a(IF1.f6249a.mo3768b(appCompatActivity.getClass())) + '@' + appCompatActivity.hashCode();
    }

    /* renamed from: z */
    public static final AbstractC10446cP1 m3142z(Object obj) {
        if (obj != AbstractC13032sC2.f56798b) {
            return (AbstractC10446cP1) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    /* renamed from: h */
    public abstract int mo3143h(int i, int i2, EnumC10270bJ0 enumC10270bJ0);

    /* renamed from: k */
    public abstract void mo3144k();
}
