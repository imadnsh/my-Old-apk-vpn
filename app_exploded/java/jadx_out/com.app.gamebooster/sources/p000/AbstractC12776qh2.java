package p000;

import android.content.res.Resources;
import android.text.Spanned;
import android.util.Base64;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.Dynamic;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;

/* renamed from: qh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12776qh2 {

    /* renamed from: a */
    public static final C8352wB f55714a = new C8352wB(new C1665Z8(2), false, 1834255684);

    /* renamed from: b */
    public static final StackTraceElement[] f55715b = new StackTraceElement[0];

    /* renamed from: c */
    public static final C8488yE f55716c = new C8488yE("StdlibClassFinder", 1);

    /* renamed from: A */
    public static C11251hK0 m33608A(InterfaceC7564kt interfaceC7564kt, AbstractC13206tI0 abstractC13206tI0, InterfaceC1368Ud interfaceC1368Ud) {
        if (abstractC13206tI0 == null) {
            return null;
        }
        return new C11251hK0(interfaceC7564kt, new Q40(interfaceC7564kt, abstractC13206tI0), interfaceC1368Ud);
    }

    /* renamed from: B */
    public static C8801Ct1 m33609B(InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud, boolean z, IX1 ix1) {
        if (interfaceC1368Ud == null) {
            m33631a(18);
            throw null;
        }
        if (ix1 != null) {
            return new C8801Ct1(interfaceC14276zt1, interfaceC1368Ud, interfaceC14276zt1.mo916k(), interfaceC14276zt1.getVisibility(), z, false, false, 1, null, ix1);
        }
        m33631a(19);
        throw null;
    }

    /* renamed from: C */
    public static final C13602vl1 m33610C(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m33624R((GF0) it.next()));
            }
            return new C13602vl1(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m33624R((GF0) it2.next()));
            }
            return new C13602vl1(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        C13602vl1 m33610C = m33610C(declaringClass, list.subList(length, list.size()));
        List subList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(subList, 10));
        Iterator it3 = subList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m33624R((GF0) it3.next()));
        }
        return new C13602vl1(cls, m33610C, arrayList3);
    }

    /* renamed from: D */
    public static C9125It1 m33611D(InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud, InterfaceC1368Ud interfaceC1368Ud2, boolean z, C0621JR c0621jr, IX1 ix1) {
        if (interfaceC1368Ud == null) {
            m33631a(8);
            throw null;
        }
        if (interfaceC1368Ud2 == null) {
            m33631a(9);
            throw null;
        }
        if (c0621jr == null) {
            m33631a(10);
            throw null;
        }
        if (ix1 == null) {
            m33631a(11);
            throw null;
        }
        C9125It1 c9125It1 = new C9125It1(interfaceC14276zt1, interfaceC1368Ud, interfaceC14276zt1.mo916k(), c0621jr, z, false, false, 1, null, ix1);
        c9125It1.f6671n = C9125It1.m3689J0(c9125It1, interfaceC14276zt1.getType(), interfaceC1368Ud2);
        return c9125It1;
    }

    /* renamed from: F */
    public static final boolean m33612F(long j, long j2) {
        return j == j2;
    }

    /* renamed from: G */
    public static int m33613G(float f, int i, int i2) {
        if (i == i2 || f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float f3 = ((i2 >> 24) & 255) / 255.0f;
        float m33632b = m33632b(((i >> 16) & 255) / 255.0f);
        float m33632b2 = m33632b(((i >> 8) & 255) / 255.0f);
        float m33632b3 = m33632b((i & 255) / 255.0f);
        float m33632b4 = m33632b(((i2 >> 16) & 255) / 255.0f);
        float m33632b5 = m33632b(((i2 >> 8) & 255) / 255.0f);
        float m33632b6 = m33632b((i2 & 255) / 255.0f);
        float m4586c = AbstractC0804Lz.m4586c(f3, f2, f, f2);
        float m4586c2 = AbstractC0804Lz.m4586c(m33632b4, m33632b, f, m33632b);
        float m4586c3 = AbstractC0804Lz.m4586c(m33632b5, m33632b2, f, m33632b2);
        float m4586c4 = AbstractC0804Lz.m4586c(m33632b6, m33632b3, f, m33632b3);
        float m33634d = m33634d(m4586c2) * 255.0f;
        float m33634d2 = m33634d(m4586c3) * 255.0f;
        return Math.round(m33634d(m4586c4) * 255.0f) | (Math.round(m33634d) << 16) | (Math.round(m4586c * 255.0f) << 24) | (Math.round(m33634d2) << 8);
    }

    /* renamed from: H */
    public static final InterfaceC6464dx m33614H(InterfaceC12998s11 interfaceC12998s11, C7576kx c7576kx) {
        AbstractC10379bz0.m10865q(interfaceC12998s11, "<this>");
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        InterfaceC8602zx m33615I = m33615I(interfaceC12998s11, c7576kx);
        if (m33615I instanceof InterfaceC6464dx) {
            return (InterfaceC6464dx) m33615I;
        }
        return null;
    }

    /* renamed from: I */
    public static final InterfaceC8602zx m33615I(InterfaceC12998s11 interfaceC12998s11, C7576kx c7576kx) {
        AbstractC10379bz0.m10865q(interfaceC12998s11, "<this>");
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        if (interfaceC12998s11.mo3723n0(AbstractC0492HP.f5748h) != null) {
            throw new ClassCastException();
        }
        InterfaceC10498ck1 mo3719L = interfaceC12998s11.mo3719L(c7576kx.f51275a);
        C9630Sc0 c9630Sc0 = c7576kx.f51276b.f13237a;
        c9630Sc0.getClass();
        List m6757e = C9630Sc0.m6757e(c9630Sc0);
        InterfaceC8602zx mo388e = ((BM0) mo3719L).f1004h.mo388e((C12352o41) AbstractC8207tz.m34795Q0(m6757e), T81.f14497g);
        if (mo388e != null) {
            for (C12352o41 c12352o41 : m6757e.subList(1, m6757e.size())) {
                if (mo388e instanceof InterfaceC6464dx) {
                    InterfaceC8602zx mo388e2 = ((InterfaceC6464dx) mo388e).mo4949M().mo388e(c12352o41, T81.f14497g);
                    mo388e = mo388e2 instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo388e2 : null;
                    if (mo388e != null) {
                    }
                }
            }
            return mo388e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J */
    public static final int m33616J(int i, String str) {
        String str2;
        int i2;
        C0972OZ m33623Q = m33623Q();
        Integer num = null;
        if (m33623Q != null) {
            if (!(m33623Q.m5264c() == 1)) {
                throw new IllegalStateException("Not initialized yet");
            }
            m33656q(str, "charSequence cannot be null");
            C7473jU c7473jU = m33623Q.f10960e.f8043b;
            c7473jU.getClass();
            if (i < 0 || i >= str.length()) {
                str2 = str;
                i2 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    C11469ih2[] c11469ih2Arr = (C11469ih2[]) spanned.getSpans(i, i + 1, C11469ih2.class);
                    if (c11469ih2Arr.length > 0) {
                        i2 = spanned.getSpanEnd(c11469ih2Arr[0]);
                        str2 = str;
                    }
                }
                str2 = str;
                i2 = ((C10056a00) c7473jU.m31536u(str2, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new C10056a00(i))).f19751c;
            }
            Integer valueOf = Integer.valueOf(i2);
            if (i2 != -1) {
                num = valueOf;
            }
        } else {
            str2 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str2);
        return characterInstance.following(i);
    }

    /* renamed from: K */
    public static final InterfaceC6464dx m33617K(InterfaceC12998s11 interfaceC12998s11, C7576kx c7576kx, C1320Ts c1320Ts) {
        AbstractC10379bz0.m10865q(interfaceC12998s11, "<this>");
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        AbstractC10379bz0.m10865q(c1320Ts, "notFoundClasses");
        InterfaceC6464dx m33614H = m33614H(interfaceC12998s11, c7576kx);
        return m33614H != null ? m33614H : c1320Ts.m7121W(c7576kx, AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34898o0(AbstractC13386uQ1.m34896m0(c7576kx, Y70.f18267b), C10.f1513c)));
    }

    /* renamed from: L */
    public static final int m33618L(int i, List list) {
        int i2;
        int i3 = ((C12132ml1) AbstractC8207tz.m34804Z0(list)).f52692c;
        if (i > ((C12132ml1) AbstractC8207tz.m34804Z0(list)).f52692c) {
            AbstractC13308tw0.m34767a("Index " + i + " should be less or equal than last line's end " + i3);
        }
        int size = list.size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 > size) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + size) >>> 1;
            C12132ml1 c12132ml1 = (C12132ml1) list.get(i2);
            char c = c12132ml1.f52691b > i ? (char) 1 : c12132ml1.f52692c <= i ? (char) 65535 : (char) 0;
            if (c >= 0) {
                if (c <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i2, "Found paragraph index ", " should be in range [0, ");
        m4814u.append(list.size());
        m4814u.append(").\nDebug info: index=");
        m4814u.append(i);
        m4814u.append(", paragraphs=[");
        m4814u.append(AbstractC13220tP0.m34641a(list, null, new SB0(14), 31));
        m4814u.append(']');
        AbstractC13308tw0.m34767a(m4814u.toString());
        return i2;
    }

    /* renamed from: M */
    public static final int m33619M(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            C12132ml1 c12132ml1 = (C12132ml1) list.get(i3);
            char c = c12132ml1.f52693d > i ? (char) 1 : c12132ml1.f52694e <= i ? (char) 65535 : (char) 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else {
                if (c <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* renamed from: N */
    public static final int m33620N(ArrayList arrayList, float f) {
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0;
        }
        if (f >= ((C12132ml1) AbstractC8207tz.m34804Z0(arrayList)).f52696g) {
            return Uv2.m7475H(arrayList);
        }
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i2);
            char c = c12132ml1.f52695f > f ? (char) 1 : c12132ml1.f52696g <= f ? (char) 65535 : (char) 0;
            if (c < 0) {
                i = i2 + 1;
            } else {
                if (c <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: O */
    public static final void m33621O(ArrayList arrayList, long j, Function1 function1) {
        int size = arrayList.size();
        for (int m33618L = m33618L(C13512v92.m35091f(j), arrayList); m33618L < size; m33618L++) {
            C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(m33618L);
            if (c12132ml1.f52691b >= C13512v92.m35090e(j)) {
                return;
            }
            if (c12132ml1.f52691b != c12132ml1.f52692c) {
                function1.invoke(c12132ml1);
            }
        }
    }

    /* renamed from: P */
    public static final int m33622P(int i, String str) {
        C0972OZ m33623Q = m33623Q();
        Integer num = null;
        if (m33623Q != null) {
            Integer valueOf = Integer.valueOf(m33623Q.m5263b(Math.max(0, i - 1), str));
            if (valueOf.intValue() != -1) {
                num = valueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    /* renamed from: Q */
    public static final C0972OZ m33623Q() {
        if (!C0972OZ.m5262d()) {
            return null;
        }
        C0972OZ m5261a = C0972OZ.m5261a();
        if (m5261a.m5264c() == 1) {
            return m5261a;
        }
        return null;
    }

    /* renamed from: R */
    public static final Type m33624R(GF0 gf0) {
        IF0 if0 = gf0.f4864a;
        if (if0 == null) {
            return C10200at2.f21562c;
        }
        InterfaceC14176zF0 interfaceC14176zF0 = gf0.f4865b;
        AbstractC10379bz0.m10862n(interfaceC14176zF0);
        int ordinal = if0.ordinal();
        if (ordinal == 0) {
            return m33660t(interfaceC14176zF0, true);
        }
        if (ordinal == 1) {
            return new C10200at2(null, m33660t(interfaceC14176zF0, true));
        }
        if (ordinal == 2) {
            return new C10200at2(m33660t(interfaceC14176zF0, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: S */
    public static final ArrayList m33625S(InterfaceC0993Os interfaceC0993Os) {
        AbstractC10379bz0.m10865q(interfaceC0993Os, "key");
        try {
            if (!(interfaceC0993Os instanceof F21)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(interfaceC0993Os.mo2005c() ? interfaceC0993Os.mo2003a() : m33648l0(interfaceC0993Os));
                return arrayList;
            }
            ArrayList arrayList2 = ((F21) interfaceC0993Os).f3924a;
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                Object obj = arrayList2.get(i);
                AbstractC10379bz0.m10864p(obj, "get(...)");
                arrayList3.add(m33648l0((InterfaceC0993Os) obj));
            }
            return arrayList3;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: V */
    public static InterfaceC11202h11 m33626V(InterfaceC11202h11 interfaceC11202h11, InterfaceC13004s31 interfaceC13004s31) {
        return interfaceC11202h11.then(new C11805kl0(interfaceC13004s31));
    }

    /* renamed from: W */
    public static boolean m33627W(int i, int i2, CharSequence charSequence, int i3, int i4) {
        int i5;
        if (i2 >= charSequence.length() || (i5 = (i2 - i) + 1) < i3 || i5 > i4) {
            return false;
        }
        while (i <= i2) {
            char charAt = charSequence.charAt(i);
            if (!((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) && (charAt < '0' || charAt > '9')) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: X */
    public static boolean m33628X(InterfaceC9850We0 interfaceC9850We0) {
        if (interfaceC9850We0.mo908b() != 4) {
            return false;
        }
        InterfaceC7602lM mo521f = interfaceC9850We0.mo521f();
        int i = AbstractC0420GR.f4973a;
        return AbstractC0420GR.m2611m(mo521f, EnumC7707mx.f52835c);
    }

    /* renamed from: Y */
    public static final int[] m33629Y(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = AbstractC14007yB2.m36023a0(((C8604zz) list.get(i)).f62156a);
        }
        return iArr;
    }

    /* renamed from: Z */
    public static final float[] m33630Z(List list, List list2) {
        if (list != null) {
            return AbstractC8207tz.m34823s1(list);
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m33631a(int i) {
        String str = (i == 12 || i == 23 || i == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 12 || i == 23 || i == 25) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i == 12) {
            objArr[1] = "createSetter";
        } else if (i == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 12 && i != 23 && i != 25) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: b */
    public static float m33632b(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* renamed from: c */
    public static final void m33633c(Object obj, int i, PL0 pl0, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i2) {
        int i3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(872548579);
        if ((i2 & 6) == 0) {
            i3 = (c6548fC.m29353h(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= c6548fC.m29345d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c6548fC.m29353h(pl0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= c6548fC.m29353h(c8352wB) ? 2048 : 1024;
        }
        if (c6548fC.m29327O(i3 & 1, (i3 & 1171) != 1170)) {
            boolean m29349f = c6548fC.m29349f(obj) | c6548fC.m29349f(pl0);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29349f || m29325L == z81) {
                m29325L = new OL0(obj, pl0);
                c6548fC.m29358j0(m29325L);
            }
            OL0 ol0 = (OL0) m29325L;
            ol0.f10853c = i;
            C9433Ol1 c9433Ol1 = ol0.f10857g;
            C1602YC c1602yc = AbstractC10031Zn1.f19595a;
            OL0 ol02 = (OL0) c6548fC.m29357j(c1602yc);
            OW1 m29041J = AbstractC6490eM.m29041J();
            Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
            OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
            try {
                if (ol02 != ((OL0) c9433Ol1.getValue())) {
                    c9433Ol1.setValue(ol02);
                    if (ol0.f10854d > 0) {
                        OL0 ol03 = ol0.f10855e;
                        if (ol03 != null) {
                            ol03.m5196b();
                        }
                        if (ol02 != null) {
                            ol02.m5195a();
                        } else {
                            ol02 = null;
                        }
                        ol0.f10855e = ol02;
                    }
                }
                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                boolean m29349f2 = c6548fC.m29349f(ol0);
                Object m29325L2 = c6548fC.m29325L();
                if (m29349f2 || m29325L2 == z81) {
                    m29325L2 = new C7507k0(ol0, 24);
                    c6548fC.m29358j0(m29325L2);
                }
                AbstractC9028Gz0.m2877e(ol0, (Function1) m29325L2, c6548fC);
                AbstractC9028Gz0.m2871b(c1602yc.mo1432a(ol0), c8352wB, c6548fC, ((i3 >> 6) & 112) | 8);
            } catch (Throwable th) {
                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                throw th;
            }
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7431iq(obj, i, pl0, c8352wB, i2);
        }
    }

    /* renamed from: d */
    public static float m33634d(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* renamed from: e */
    public static final void m33635e(InterfaceC11202h11 interfaceC11202h11, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1854833411);
        int i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = C6741i9.f46941i;
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) m29325L;
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC12255nX0, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c8352wB.invoke(c6548fC, 6);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6719hq(interfaceC11202h11, c8352wB, i, 14);
        }
    }

    /* renamed from: f */
    public static final ArrayList m33636f(Object obj, C6709hg c6709hg, List list, List list2) {
        R81 r81;
        Object obj2;
        List<Pair> list3 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
        boolean z = false;
        for (Pair pair : list3) {
            ExpectedType expectedType = (ExpectedType) pair.f51157a;
            InterfaceC11955lg2 interfaceC11955lg2 = (InterfaceC11955lg2) pair.f51158b;
            SingleType[] f44513a = expectedType.getF44513a();
            int length = f44513a.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    r81 = C13465uu0.f58709c;
                    break;
                }
                SingleType singleType = f44513a[i];
                if (z) {
                    r81 = new Ji2(obj, interfaceC11955lg2, c6709hg);
                    break;
                }
                if (singleType.f44524a.f43296a.mo8166g(obj) || (obj instanceof Dynamic)) {
                    try {
                        obj2 = (!interfaceC11955lg2.mo57b() || (obj instanceof Dynamic)) ? interfaceC11955lg2.mo1262a(obj, c6709hg, true) : obj;
                    } catch (Throwable unused) {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        r81 = new C0609JF(obj2);
                        break;
                    }
                }
                i++;
            }
            if (r81 instanceof C0609JF) {
                z = true;
            }
            arrayList.add(r81);
        }
        if (z) {
            return arrayList;
        }
        throw new TypeCastException("Cannot cast '" + obj + "' to 'Either<" + AbstractC8207tz.m34802X0(list2, ", ", null, null, new C0301Eb(21), 30) + ">'");
    }

    /* renamed from: g */
    public static final float m33637g(List list, Resources resources) {
        float f = 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f += resources.getDimension(((Number) it.next()).intValue()) / resources.getDisplayMetrics().density;
        }
        return f;
    }

    /* renamed from: g0 */
    public static final InterfaceC10978fh0 m33638g0(InterfaceC10978fh0 interfaceC10978fh0, float f) {
        C11966lk1 m33658r0 = m33658r0(f);
        return interfaceC10978fh0.mo28858b(new C12621pk1(m33658r0, m33658r0, m33658r0, m33658r0));
    }

    /* renamed from: h */
    public static final ExtractedText m33639h(B82 b82) {
        ExtractedText extractedText = new ExtractedText();
        String str = b82.f882a.f59823b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = b82.f883b;
        extractedText.selectionStart = C13512v92.m35091f(j);
        extractedText.selectionEnd = C13512v92.m35090e(j);
        extractedText.flags = !AbstractC13814x12.m35632z0(b82.f882a.f59823b, '\n') ? 1 : 0;
        return extractedText;
    }

    /* renamed from: h0 */
    public static void m33640h0(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException(AbstractC8323vk.m35201l(cls.getDeclaredConstructor(null).newInstance(null), "Expected instanceof GlideModule, but found: "));
            } catch (IllegalAccessException e) {
                m33657q0(cls, e);
                throw null;
            } catch (InstantiationException e2) {
                m33657q0(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                m33657q0(cls, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                m33657q0(cls, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    /* renamed from: i */
    public static final String m33641i(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        InterfaceC12571pQ1 m34896m0 = AbstractC13386uQ1.m34896m0(type, C12613ph2.f54980b);
        StringBuilder sb = new StringBuilder();
        Iterator it = m34896m0.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        sb.append(((Class) next).getName());
        sb.append(E12.m1730q0(AbstractC13386uQ1.m34890g0(m34896m0), "[]"));
        return sb.toString();
    }

    /* renamed from: i0 */
    public static final KU1 m33642i0(KU1 ku1, List list, C10651dg2 c10651dg2) {
        AbstractC10379bz0.m10865q(ku1, "<this>");
        AbstractC10379bz0.m10865q(list, "newArguments");
        AbstractC10379bz0.m10865q(c10651dg2, "newAttributes");
        if (list.isEmpty() && c10651dg2 == ku1.mo361o0()) {
            return ku1;
        }
        if (list.isEmpty()) {
            return ku1.mo1476y0(c10651dg2);
        }
        if (!(ku1 instanceof T10)) {
            return AbstractC11621je0.m31656Q(c10651dg2, ku1.mo362r0(), list, ku1.mo363t0());
        }
        T10 t10 = (T10) ku1;
        InterfaceC11466ig2 interfaceC11466ig2 = t10.f14316b;
        Q10 q10 = t10.f14317c;
        W10 w10 = t10.f14318d;
        boolean z = t10.f14320f;
        String[] strArr = t10.f14321g;
        return new T10(interfaceC11466ig2, q10, w10, list, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0140  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m33643j(android.view.View r10, com.facebook.react.bridge.ReadableArray r11, java.lang.Boolean r12) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12776qh2.m33643j(android.view.View, com.facebook.react.bridge.ReadableArray, java.lang.Boolean):void");
    }

    /* renamed from: j0 */
    public static AbstractC13206tI0 m33644j0(AbstractC13206tI0 abstractC13206tI0, List list, InterfaceC1368Ud interfaceC1368Ud, int i) {
        if ((i & 2) != 0) {
            interfaceC1368Ud = abstractC13206tI0.getAnnotations();
        }
        if ((list.isEmpty() || list == abstractC13206tI0.mo360l0()) && interfaceC1368Ud == abstractC13206tI0.getAnnotations()) {
            return abstractC13206tI0;
        }
        C10651dg2 mo361o0 = abstractC13206tI0.mo361o0();
        if ((interfaceC1368Ud instanceof Q70) && ((Q70) interfaceC1368Ud).isEmpty()) {
            interfaceC1368Ud = W81.f16751c;
        }
        C10651dg2 m34091d0 = AbstractC13019s81.m34091d0(mo361o0, interfaceC1368Ud);
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        if (mo6344v0 instanceof W80) {
            W80 w80 = (W80) mo6344v0;
            return AbstractC11621je0.m31696y(m33642i0(w80.f16748b, list, m34091d0), m33642i0(w80.f16749c, list, m34091d0));
        }
        if (mo6344v0 instanceof KU1) {
            return m33642i0((KU1) mo6344v0, list, m34091d0);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: k */
    public static final KU1 m33645k(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        KU1 ku1 = mo6344v0 instanceof KU1 ? (KU1) mo6344v0 : null;
        if (ku1 != null) {
            return ku1;
        }
        throw new IllegalStateException(("This is should be simple type: " + abstractC13206tI0).toString());
    }

    /* renamed from: k0 */
    public static /* synthetic */ KU1 m33646k0(KU1 ku1, List list, C10651dg2 c10651dg2, int i) {
        if ((i & 1) != 0) {
            list = ku1.mo360l0();
        }
        if ((i & 2) != 0) {
            c10651dg2 = ku1.mo361o0();
        }
        return m33642i0(ku1, list, c10651dg2);
    }

    /* renamed from: l */
    public static final boolean m33647l(ArrayList arrayList) {
        List list;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = C12994s00.f56619a;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int m7475H = Uv2.m7475H(arrayList);
                int i = 0;
                while (i < m7475H) {
                    i++;
                    Object obj2 = arrayList.get(i);
                    QP1 qp1 = (QP1) obj2;
                    QP1 qp12 = (QP1) obj;
                    float abs = Math.abs(Float.intBitsToFloat((int) (qp12.m6022g().m30267b() >> 32)) - Float.intBitsToFloat((int) (qp1.m6022g().m30267b() >> 32)));
                    float abs2 = Math.abs(Float.intBitsToFloat((int) (qp12.m6022g().m30267b() & 4294967295L)) - Float.intBitsToFloat((int) (qp1.m6022g().m30267b() & 4294967295L)));
                    arrayList2.add(new C13089sd1((Float.floatToRawIntBits(abs) << 32) | (Float.floatToRawIntBits(abs2) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j = ((C13089sd1) AbstractC8207tz.m34795Q0(list)).f57104a;
            } else {
                if (list.isEmpty()) {
                    AbstractC13220tP0.m34642b("Empty collection can't be reduced.");
                }
                Object m34795Q0 = AbstractC8207tz.m34795Q0(list);
                int m7475H2 = Uv2.m7475H(list);
                if (1 <= m7475H2) {
                    int i2 = 1;
                    while (true) {
                        m34795Q0 = new C13089sd1(C13089sd1.m34282g(((C13089sd1) m34795Q0).f57104a, ((C13089sd1) list.get(i2)).f57104a));
                        if (i2 == m7475H2) {
                            break;
                        }
                        i2++;
                    }
                }
                j = ((C13089sd1) m34795Q0).f57104a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j)) >= Float.intBitsToFloat((int) (j >> 32))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l0 */
    public static String m33648l0(InterfaceC0993Os interfaceC0993Os) {
        String mo2003a = interfaceC0993Os.mo2003a();
        AbstractC10379bz0.m10864p(mo2003a, "getUriString(...)");
        Charset forName = Charset.forName(Constants.ENCODING);
        AbstractC10379bz0.m10864p(forName, "forName(...)");
        byte[] bytes = mo2003a.getBytes(forName);
        AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            messageDigest.update(bytes, 0, bytes.length);
            String encodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            AbstractC10379bz0.m10864p(encodeToString, "makeSHA1HashBase64(...)");
            return encodeToString;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: m */
    public static final void m33649m(XD0 xd0, Object obj) {
        if (xd0.mo8166g(obj)) {
            return;
        }
        throw new ClassCastException("Value cannot be cast to " + xd0.mo8167h());
    }

    /* renamed from: m0 */
    public static ByteBuffer m33650m0(byte[] bArr, byte b, short s, short s2, byte[] bArr2) {
        AbstractC10379bz0.m10865q(bArr, "buffer");
        AbstractC10379bz0.m10865q(bArr2, "datagram");
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.put(b);
        wrap.put((byte) 0);
        wrap.putShort((short) 0);
        wrap.putShort(s);
        wrap.putShort(s2);
        wrap.put(bArr2);
        wrap.flip();
        return wrap;
    }

    /* renamed from: n */
    public static void m33651n(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: o */
    public static void m33652o(int i, int i2, int i3, String str) {
        if (i < i2) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too low)");
        }
        if (i <= i3) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too high)");
    }

    /* renamed from: o0 */
    public static final void m33653o0(C1592Y2 c1592y2, QP1 qp1) {
        Object m5135g = qp1.m6025k().f7900a.m5135g(UP1.f15414f);
        if (m5135g == null) {
            m5135g = null;
        }
        C7929pz c7929pz = (C7929pz) m5135g;
        if (c7929pz != null) {
            c1592y2.m8373p(C13132sr2.m34438Q(c7929pz.f55240a, c7929pz.f55241b, 0));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object m5135g2 = qp1.m6025k().f7900a.m5135g(UP1.f15413e);
        if ((m5135g2 != null ? m5135g2 : null) != null) {
            List m6015j = QP1.m6015j(4, qp1);
            int size = m6015j.size();
            for (int i = 0; i < size; i++) {
                QP1 qp12 = (QP1) m6015j.get(i);
                if (qp12.m6025k().f7900a.m5131c(UP1.f15401I)) {
                    arrayList.add(qp12);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean m33647l = m33647l(arrayList);
        c1592y2.m8373p(C13132sr2.m34438Q(m33647l ? 1 : arrayList.size(), m33647l ? arrayList.size() : 1, 0));
    }

    /* renamed from: p */
    public static void m33654p(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: p0 */
    public static final void m33655p0(C1592Y2 c1592y2, QP1 qp1) {
        Object m5135g = qp1.m6025k().f7900a.m5135g(UP1.f15415g);
        if (m5135g == null) {
            m5135g = null;
        }
        if (m5135g != null) {
            throw new ClassCastException();
        }
        QP1 m6026l = qp1.m6026l();
        if (m6026l == null) {
            return;
        }
        Object m5135g2 = m6026l.m6025k().f7900a.m5135g(UP1.f15413e);
        if (m5135g2 == null) {
            m5135g2 = null;
        }
        if (m5135g2 != null) {
            Object m5135g3 = m6026l.m6025k().f7900a.m5135g(UP1.f15414f);
            C7929pz c7929pz = (C7929pz) (m5135g3 != null ? m5135g3 : null);
            if (c7929pz == null || (c7929pz.f55240a >= 0 && c7929pz.f55241b >= 0)) {
                if (qp1.m6025k().f7900a.m5131c(UP1.f15401I)) {
                    ArrayList arrayList = new ArrayList();
                    List m6015j = QP1.m6015j(4, m6026l);
                    int size = m6015j.size();
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        QP1 qp12 = (QP1) m6015j.get(i2);
                        if (qp12.m6025k().f7900a.m5131c(UP1.f15401I)) {
                            arrayList.add(qp12);
                            if (qp12.f12458c.m9510x() < qp1.f12458c.m9510x()) {
                                i++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean m33647l = m33647l(arrayList);
                    int i3 = m33647l ? 0 : i;
                    int i4 = m33647l ? i : 0;
                    Object m5135g4 = qp1.m6025k().f7900a.m5135g(UP1.f15401I);
                    if (m5135g4 == null) {
                        m5135g4 = Boolean.FALSE;
                    }
                    c1592y2.m8374q(Ow2.m5453v(i3, 1, i4, 1, ((Boolean) m5135g4).booleanValue()));
                }
            }
        }
    }

    /* renamed from: q */
    public static void m33656q(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: q0 */
    public static void m33657q0(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }

    /* renamed from: r0 */
    public static final C11966lk1 m33658r0(float f) {
        return new C11966lk1(f, 2);
    }

    /* renamed from: s0 */
    public static String m33659s0(int i) {
        return i == 1 ? "Clip" : i == 2 ? "Ellipsis" : i == 5 ? "MiddleEllipsis" : i == 3 ? "Visible" : i == 4 ? "StartEllipsis" : "Invalid";
    }

    /* renamed from: t */
    public static final Type m33660t(InterfaceC14176zF0 interfaceC14176zF0, boolean z) {
        InterfaceC11728kE0 mo492f = interfaceC14176zF0.mo492f();
        if (mo492f instanceof CF0) {
            return new Vg2((CF0) mo492f);
        }
        if (!(mo492f instanceof XD0)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC14176zF0);
        }
        XD0 xd0 = (XD0) mo492f;
        Class m34066I = z ? AbstractC13019s81.m34066I(xd0) : AbstractC13019s81.m34065H(xd0);
        List mo493j = interfaceC14176zF0.mo493j();
        if (mo493j.isEmpty()) {
            return m34066I;
        }
        if (!m34066I.isArray()) {
            return m33610C(m34066I, mo493j);
        }
        if (m34066I.getComponentType().isPrimitive()) {
            return m34066I;
        }
        GF0 gf0 = (GF0) AbstractC8207tz.m34816l1(mo493j);
        if (gf0 == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + interfaceC14176zF0);
        }
        IF0 if0 = gf0.f4864a;
        InterfaceC14176zF0 interfaceC14176zF02 = gf0.f4865b;
        int i = if0 == null ? -1 : AbstractC12449oh2.f54211a[if0.ordinal()];
        if (i == -1 || i == 1) {
            return m34066I;
        }
        if (i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC10379bz0.m10862n(interfaceC14176zF02);
        Type m33660t = m33660t(interfaceC14176zF02, false);
        return m33660t instanceof Class ? m34066I : new C9906Xf0(m33660t);
    }

    /* renamed from: t0 */
    public static String m33661t0(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            return "CornerRadius.circular(" + Uv2.m7529s0(Float.intBitsToFloat(i)) + ')';
        }
        return "CornerRadius.elliptical(" + Uv2.m7529s0(Float.intBitsToFloat(i)) + ", " + Uv2.m7529s0(Float.intBitsToFloat(i2)) + ')';
    }

    /* renamed from: u */
    public static C11251hK0 m33662u(InterfaceC7564kt interfaceC7564kt, AbstractC13206tI0 abstractC13206tI0, C12352o41 c12352o41, InterfaceC1368Ud interfaceC1368Ud, int i) {
        if (interfaceC1368Ud == null) {
            m33631a(33);
            throw null;
        }
        if (abstractC13206tI0 == null) {
            return null;
        }
        C7522kF c7522kF = new C7522kF(interfaceC7564kt, abstractC13206tI0, c12352o41);
        C10428cG1 c10428cG1 = AbstractC12844r41.f55930a;
        return new C11251hK0(interfaceC7564kt, c7522kF, interfaceC1368Ud, C12352o41.m32908e(AbstractC12844r41.f55931b + '_' + i));
    }

    /* renamed from: v */
    public static C8801Ct1 m33663v(InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud) {
        return m33609B(interfaceC14276zt1, interfaceC1368Ud, true, interfaceC14276zt1.getSource());
    }

    /* renamed from: v0 */
    public static final void m33664v0(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    /* renamed from: w */
    public static C9125It1 m33665w(InterfaceC14276zt1 interfaceC14276zt1, InterfaceC1368Ud interfaceC1368Ud) {
        C1305Td c1305Td = W81.f16751c;
        IX1 source = interfaceC14276zt1.getSource();
        if (source != null) {
            return m33611D(interfaceC14276zt1, interfaceC1368Ud, c1305Td, true, interfaceC14276zt1.getVisibility(), source);
        }
        m33631a(6);
        throw null;
    }

    /* renamed from: x */
    public static C8747Bt1 m33666x(AbstractC0935O abstractC0935O) {
        if (abstractC0935O == null) {
            m33631a(26);
            throw null;
        }
        InterfaceC12998s11 m2602d = AbstractC0420GR.m2602d(abstractC0935O);
        AbstractC10379bz0.m10865q(m2602d, "<this>");
        InterfaceC6464dx m33614H = m33614H(m2602d, CZ1.f2043A);
        if (m33614H == null) {
            return null;
        }
        C1305Td c1305Td = W81.f16751c;
        N01 n01 = N01.f9825b;
        C0621JR c0621jr = AbstractC0696KR.f7910e;
        C8747Bt1 m892I0 = C8747Bt1.m892I0(abstractC0935O, n01, c0621jr, false, GZ1.f5072b, 4, abstractC0935O.getSource());
        C8801Ct1 c8801Ct1 = new C8801Ct1(m892I0, c1305Td, n01, c0621jr, false, false, false, 4, null, abstractC0935O.getSource());
        m892I0.m902L0(c8801Ct1, null, null, null);
        C10651dg2.f43522b.getClass();
        C10651dg2 c10651dg2 = C10651dg2.f43523c;
        InterfaceC11466ig2 mo2811o = m33614H.mo2811o();
        List singletonList = Collections.singletonList(new IZ1(abstractC0935O.mo2810h()));
        AbstractC10379bz0.m10865q(c10651dg2, "attributes");
        AbstractC10379bz0.m10865q(mo2811o, "constructor");
        AbstractC10379bz0.m10865q(singletonList, "arguments");
        KU1 m31656Q = AbstractC11621je0.m31656Q(c10651dg2, mo2811o, singletonList, false);
        List list = Collections.EMPTY_LIST;
        m892I0.m905O0(m31656Q, list, null, null, list);
        c8801Ct1.m1412K0(m892I0.getReturnType());
        return m892I0;
    }

    /* renamed from: y */
    public static AU1 m33667y(AbstractC0935O abstractC0935O) {
        if (abstractC0935O == null) {
            m33631a(24);
            throw null;
        }
        C1305Td c1305Td = W81.f16751c;
        AU1 m183S0 = AU1.m183S0(abstractC0935O, GZ1.f5073c, 4, abstractC0935O.getSource());
        Ml2 ml2 = new Ml2(m183S0, null, 0, c1305Td, C12352o41.m32908e("value"), AbstractC0557IR.m3544e(abstractC0935O).m30022v(), false, false, false, null, abstractC0935O.getSource());
        List list = Collections.EMPTY_LIST;
        return m183S0.mo187M0(null, null, list, list, Collections.singletonList(ml2), abstractC0935O.mo2810h(), N01.f9825b, AbstractC0696KR.f7910e);
    }

    /* renamed from: z */
    public static AU1 m33668z(AbstractC0935O abstractC0935O) {
        if (abstractC0935O == null) {
            m33631a(22);
            throw null;
        }
        AU1 m183S0 = AU1.m183S0(abstractC0935O, GZ1.f5071a, 4, abstractC0935O.getSource());
        List list = Collections.EMPTY_LIST;
        AbstractC11247hI0 m3544e = AbstractC0557IR.m3544e(abstractC0935O);
        Rl2 rl2 = Rl2.f13333c;
        return m183S0.mo187M0(null, null, list, list, list, m3544e.m30012h(abstractC0935O.mo2810h()), N01.f9825b, AbstractC0696KR.f7910e);
    }

    /* renamed from: E */
    public abstract Object mo28920E(C9332Mp0 c9332Mp0, ByteBuffer byteBuffer);

    /* renamed from: T */
    public int mo5707T(View view) {
        return 0;
    }

    /* renamed from: U */
    public int mo5708U() {
        return 0;
    }

    /* renamed from: a0 */
    public void mo31586a0(int i, int i2) {
    }

    /* renamed from: b0 */
    public void mo31587b0() {
    }

    /* renamed from: c0 */
    public void mo10542c0(int i, View view) {
    }

    /* renamed from: d0 */
    public void mo5709d0(int i) {
    }

    /* renamed from: e0 */
    public void mo5710e0(View view, int i, int i2) {
    }

    /* renamed from: f0 */
    public abstract void mo1217f0(View view, float f, float f2);

    /* renamed from: n0 */
    public abstract ByteBuffer mo28921n0(Object obj, byte[] bArr, byte[] bArr2);

    /* renamed from: r */
    public abstract int mo1218r(int i, View view);

    /* renamed from: s */
    public abstract int mo1219s(int i, View view);

    /* renamed from: u0 */
    public abstract boolean mo1220u0(int i, View view);
}
