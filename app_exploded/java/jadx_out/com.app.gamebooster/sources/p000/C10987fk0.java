package p000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.Spanned;
import android.util.Base64;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.media3.common.C1848C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import com.facebook.hermes.intl.JSRangeErrorException;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.Constants;
import com.google.protobuf.C3088g;
import com.google.protobuf.C3093l;
import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.services.UnityAdsConstants;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.JsonEncodingException;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: fk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10987fk0 {

    /* renamed from: b */
    public static final float[][] f45159b = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: c */
    public static final float[][] f45160c = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: d */
    public static final float[] f45161d = {95.047f, 100.0f, 108.883f};

    /* renamed from: e */
    public static final float[][] f45162e = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* renamed from: f */
    public static final C7894pV f45163f = new C7894pV("REMOVED_TASK", 2);

    /* renamed from: g */
    public static final C7894pV f45164g = new C7894pV("CLOSED_EMPTY", 2);

    /* renamed from: h */
    public static final byte[] f45165h = {0, 0, 0, 1};

    /* renamed from: i */
    public static final float[] f45166i = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: j */
    public static final Object f45167j = new Object();

    /* renamed from: k */
    public static int[] f45168k = new int[10];

    /* renamed from: l */
    public static final C10021Zi1 f45169l = new C10021Zi1(4);

    /* renamed from: a */
    public final /* synthetic */ int f45170a;

    /* renamed from: A */
    public static int m29528A(int i, byte[] bArr, int i2, int i3, C3093l c3093l, C1114Qh c1114Qh) {
        if ((i >>> 3) == 0) {
            throw InvalidProtocolBufferException.m16642a();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int m29532E = m29532E(bArr, i2, c1114Qh);
            c3093l.m16820f(i, Long.valueOf(c1114Qh.f12595a));
            return m29532E;
        }
        if (i4 == 1) {
            c3093l.m16820f(i, Long.valueOf(m29599x(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int m29530C = m29530C(bArr, i2, c1114Qh);
            int i5 = c1114Qh.f12596b;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.m16646e();
            }
            if (i5 > bArr.length - m29530C) {
                throw InvalidProtocolBufferException.m16648g();
            }
            if (i5 == 0) {
                c3093l.m16820f(i, AbstractC8264us.f58684b);
            } else {
                c3093l.m16820f(i, AbstractC8264us.m34999f(m29530C, bArr, i5));
            }
            return m29530C + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw InvalidProtocolBufferException.m16642a();
            }
            c3093l.m16820f(i, Integer.valueOf(m29597w(i2, bArr)));
            return i2 + 4;
        }
        C3093l c3093l2 = new C3093l();
        int i6 = (i & (-8)) | 4;
        int i7 = c1114Qh.f12597c + 1;
        c1114Qh.f12597c = i7;
        if (i7 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int m29530C2 = m29530C(bArr, i2, c1114Qh);
            i8 = c1114Qh.f12596b;
            if (i8 == i6) {
                i2 = m29530C2;
                break;
            }
            i2 = m29528A(i8, bArr, m29530C2, i3, c3093l2, c1114Qh);
        }
        c1114Qh.f12597c--;
        if (i2 > i3 || i8 != i6) {
            throw InvalidProtocolBufferException.m16647f();
        }
        c3093l.m16820f(i, c3093l2);
        return i2;
    }

    /* renamed from: B */
    public static int m29529B(int i, byte[] bArr, int i2, C1114Qh c1114Qh) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            c1114Qh.f12596b = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            c1114Qh.f12596b = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            c1114Qh.f12596b = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            c1114Qh.f12596b = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                c1114Qh.f12596b = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* renamed from: C */
    public static int m29530C(byte[] bArr, int i, C1114Qh c1114Qh) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m29529B(b, bArr, i2, c1114Qh);
        }
        c1114Qh.f12596b = b;
        return i2;
    }

    /* renamed from: D */
    public static int m29531D(int i, byte[] bArr, int i2, int i3, InterfaceC11844ky0 interfaceC11844ky0, C1114Qh c1114Qh) {
        C12659px0 c12659px0 = (C12659px0) interfaceC11844ky0;
        int m29530C = m29530C(bArr, i2, c1114Qh);
        c12659px0.m33453b(c1114Qh.f12596b);
        while (m29530C < i3) {
            int m29530C2 = m29530C(bArr, m29530C, c1114Qh);
            if (i != c1114Qh.f12596b) {
                break;
            }
            m29530C = m29530C(bArr, m29530C2, c1114Qh);
            c12659px0.m33453b(c1114Qh.f12596b);
        }
        return m29530C;
    }

    /* renamed from: E */
    public static int m29532E(byte[] bArr, int i, C1114Qh c1114Qh) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            c1114Qh.f12595a = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        c1114Qh.f12595a = j2;
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        r4 = r4.getValue("android:text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r4 = r4.getText();
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m29533F(p000.ViewOnAttachStateChangeListenerC1210S8 r6, android.util.LongSparseArray r7) {
        /*
            int r0 = r7.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L5b
            long r2 = r7.keyAt(r1)
            java.lang.Object r4 = r7.get(r2)
            android.view.translation.ViewTranslationResponse r4 = p000.AbstractC6740i8.m30239n(r4)
            if (r4 == 0) goto L58
            android.view.translation.TranslationResponseValue r4 = p000.AbstractC6740i8.m30236k(r4)
            if (r4 == 0) goto L58
            java.lang.CharSequence r4 = p000.AbstractC6740i8.m30240o(r4)
            if (r4 == 0) goto L58
            wx0 r5 = r6.m6652d()
            int r2 = (int) r2
            java.lang.Object r2 = r5.m35548b(r2)
            SP1 r2 = (p000.SP1) r2
            if (r2 == 0) goto L58
            QP1 r2 = r2.f13869a
            if (r2 == 0) goto L58
            KP1 r2 = r2.f12459d
            XP1 r3 = p000.JP1.f7116l
            O31 r2 = r2.f7900a
            java.lang.Object r2 = r2.m5135g(r3)
            if (r2 != 0) goto L3f
            r2 = 0
        L3f:
            z2 r2 = (p000.C8543z2) r2
            if (r2 == 0) goto L58
            Ge0 r2 = r2.f61603b
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            if (r2 == 0) goto L58
            wd r3 = new wd
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            java.lang.Object r2 = r2.invoke(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L58:
            int r1 = r1 + 1
            goto L5
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10987fk0.m29533F(S8, android.util.LongSparseArray):void");
    }

    /* renamed from: G */
    public static final WritableMap m29534G(C1363UY c1363uy) {
        AbstractC10379bz0.m10865q(c1363uy, "insets");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putDouble("top", AbstractC13263th0.m34702W(c1363uy.f15550a));
        createMap.putDouble("right", AbstractC13263th0.m34702W(c1363uy.f15551b));
        createMap.putDouble("bottom", AbstractC13263th0.m34702W(c1363uy.f15552c));
        createMap.putDouble("left", AbstractC13263th0.m34702W(c1363uy.f15553d));
        return createMap;
    }

    /* renamed from: H */
    public static int m29535H(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        Assertions.checkState(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            m29573k(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            m29573k(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            m29573k(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    m29573k(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    /* renamed from: I */
    public static ExpectedType m29536I(EnumC6422dH enumC6422dH) {
        AbstractC10379bz0.m10865q(enumC6422dH, "parameterType");
        return new ExpectedType(new SingleType(EnumC6422dH.f43285o, new ExpectedType[]{new ExpectedType(enumC6422dH)}));
    }

    /* renamed from: J */
    public static C7576kx m29537J(String str, boolean z) {
        String m1732s0;
        AbstractC10379bz0.m10865q(str, "string");
        int m35596H0 = AbstractC13814x12.m35596H0(str, '`', 0, 6);
        if (m35596H0 == -1) {
            m35596H0 = str.length();
        }
        int m35602N0 = AbstractC13814x12.m35602N0(str, "/", m35596H0, 4);
        String str2 = "";
        if (m35602N0 == -1) {
            m1732s0 = E12.m1732s0(str, "`", "");
        } else {
            String substring = str.substring(0, m35602N0);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            String m1731r0 = E12.m1731r0(substring, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
            String substring2 = str.substring(m35602N0 + 1);
            AbstractC10379bz0.m10864p(substring2, "substring(...)");
            m1732s0 = E12.m1732s0(substring2, "`", "");
            str2 = m1731r0;
        }
        return new C7576kx(new C9576Rc0(str2), new C9576Rc0(m1732s0), z);
    }

    /* renamed from: K */
    public static ColorStateList m29538K(Drawable drawable) {
        ColorStateList colorStateList;
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !AbstractC8423xD.m35698v(drawable)) {
            return null;
        }
        colorStateList = AbstractC8423xD.m35680d(drawable).getColorStateList();
        return colorStateList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: L */
    public static final DJ1 m29539L(View view) {
        AbstractC10379bz0.m10865q(view, "reactView");
        View view2 = view;
        while (!(view2 instanceof DJ1)) {
            Object parent = view2.getParent();
            if (parent == null) {
                return null;
            }
            R81.m6234k(parent instanceof View);
            view2 = (View) parent;
        }
        return (DJ1) view2;
    }

    /* renamed from: N */
    public static final Point m29540N(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }

    /* renamed from: O */
    public static final boolean m29541O(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    /* renamed from: P */
    public static final InterfaceC11202h11 m29542P(InterfaceC11202h11 interfaceC11202h11) {
        return interfaceC11202h11.then(new L42(new Yt2(0)));
    }

    /* renamed from: Q */
    public static C13883xU1 m29543Q(Exception exc) {
        C13883xU1 c13883xU1 = new C13883xU1();
        exc.getClass();
        c13883xU1.m34535h(exc, null);
        return c13883xU1;
    }

    /* renamed from: R */
    public static int m29544R(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f45161d;
        return AbstractC1459Vz.m7800a(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    /* renamed from: S */
    public static final void m29545S(AbstractC1989c1 abstractC1989c1, String str) {
        abstractC1989c1.m10918p(abstractC1989c1.f22216b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    /* renamed from: T */
    public static void m29546T(String str) {
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unknown library: ", str));
    }

    /* renamed from: U */
    public static boolean m29547U(String str) {
        if (str == null) {
            return false;
        }
        int hashCode = str.hashCode();
        return hashCode != -1780335505 ? hashCode != -1065042973 ? hashCode == 1343400710 && str.equals("topPointerOut") : str.equals("topPointerUp") : str.equals("topPointerLeave");
    }

    /* renamed from: V */
    public static final boolean m29548V(View view, EnumC9333Mp1 enumC9333Mp1) {
        int ordinal;
        if (view != null && (ordinal = enumC9333Mp1.ordinal()) != 0 && ordinal != 1 && ordinal != 2 && ordinal != 3 && ordinal != 4 && ordinal != 5 && ordinal != 12 && ordinal != 13) {
            Object tag = view.getTag(2131362445);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num == null || (num.intValue() & (1 << enumC9333Mp1.ordinal())) == 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: W */
    public static float m29549W(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [expo.modules.kotlin.jni.SingleType] */
    /* renamed from: X */
    public static ExpectedType m29550X(ExpectedType... expectedTypeArr) {
        ArrayList arrayList = new ArrayList();
        for (ExpectedType expectedType : expectedTypeArr) {
            AbstractC8539yz.m36252x0(AbstractC7626li.m32281Z(expectedType.f44513a), arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            EnumC6422dH enumC6422dH = ((SingleType) next).f44524a;
            Object obj = linkedHashMap.get(enumC6422dH);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(enumC6422dH, obj);
            }
            ((List) obj).add(next);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) ((Map.Entry) it2.next()).getValue()).iterator();
            if (!it3.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next2 = it3.next();
            while (it3.hasNext()) {
                SingleType singleType = (SingleType) it3.next();
                next2 = (SingleType) next2;
                AbstractC10379bz0.m10865q(next2, "first");
                AbstractC10379bz0.m10865q(singleType, "second");
                EnumC6422dH enumC6422dH2 = next2.f44524a;
                EnumC6422dH enumC6422dH3 = singleType.f44524a;
                if (enumC6422dH2 != enumC6422dH3) {
                    throw new IllegalArgumentException("Cannot merge types with different CppType: " + enumC6422dH2 + " and " + enumC6422dH3);
                }
                ExpectedType[] expectedTypeArr2 = next2.f44525b;
                ExpectedType[] expectedTypeArr3 = singleType.f44525b;
                if (expectedTypeArr2 != null && expectedTypeArr3 != null) {
                    if (expectedTypeArr2.length != expectedTypeArr3.length) {
                        throw new IllegalArgumentException(GD0.m2524f(expectedTypeArr2.length, "Cannot merge types with different number of parameters: ", expectedTypeArr3.length, " and ").toString());
                    }
                    C8754Bx0 m29598w0 = m29598w0(0, expectedTypeArr2.length);
                    ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(m29598w0, 10));
                    C8700Ax0 it4 = m29598w0.iterator();
                    while (it4.f700c) {
                        int nextInt = it4.nextInt();
                        arrayList3.add(m29550X(expectedTypeArr2[nextInt], expectedTypeArr3[nextInt]));
                    }
                    next2 = new SingleType(enumC6422dH2, (ExpectedType[]) arrayList3.toArray(new ExpectedType[0]));
                }
            }
            arrayList2.add((SingleType) next2);
        }
        SingleType[] singleTypeArr = (SingleType[]) arrayList2.toArray(new SingleType[0]);
        return new ExpectedType((SingleType[]) Arrays.copyOf(singleTypeArr, singleTypeArr.length));
    }

    /* renamed from: Y */
    public static int m29551Y(Object obj, InterfaceC12399oM1 interfaceC12399oM1, byte[] bArr, int i, int i2, int i3, C1114Qh c1114Qh) {
        C3088g c3088g = (C3088g) interfaceC12399oM1;
        int i4 = c1114Qh.f12597c + 1;
        c1114Qh.f12597c = i4;
        if (i4 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int m16744H = c3088g.m16744H(obj, bArr, i, i2, i3, c1114Qh);
        c1114Qh.f12597c--;
        c1114Qh.f12598d = obj;
        return m16744H;
    }

    /* renamed from: Z */
    public static int m29552Z(Object obj, InterfaceC12399oM1 interfaceC12399oM1, byte[] bArr, int i, int i2, C1114Qh c1114Qh) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = m29529B(i4, bArr, i3, c1114Qh);
            i4 = c1114Qh.f12596b;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw InvalidProtocolBufferException.m16648g();
        }
        int i6 = c1114Qh.f12597c + 1;
        c1114Qh.f12597c = i6;
        if (i6 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i7 = i5 + i4;
        interfaceC12399oM1.mo16767j(obj, bArr, i5, i7, c1114Qh);
        c1114Qh.f12597c--;
        c1114Qh.f12598d = obj;
        return i7;
    }

    /* renamed from: a */
    public static Object m29553a(String str, Object obj, Object obj2, Double d, Object obj3) {
        if (obj instanceof C9514Pz0) {
            return obj3;
        }
        if (!(obj instanceof Double)) {
            throw new JSRangeErrorException(str.concat(" value is invalid."));
        }
        double doubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(doubleValue) || doubleValue > d.doubleValue() || doubleValue < ((Double) obj2).doubleValue()) {
            throw new JSRangeErrorException(str.concat(" value is invalid."));
        }
        return obj;
    }

    /* renamed from: a0 */
    public static final CharSequence m29554a0(int i, CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder m35205p = AbstractC8323vk.m35205p(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                m35205p.append(charSequence.subSequence(i2, i3).toString());
                m35205p.append(str2);
                return m35205p.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* renamed from: b */
    public static Object m29555b(Map map, String str, int i, Object obj, Object obj2) {
        Object m34175b = AbstractC13032sC2.m34175b(map, str);
        if (m34175b instanceof C9514Pz0) {
            return obj2;
        }
        if (m34175b instanceof C9460Oz0) {
            m34175b = "";
        }
        if (i == 1 && !(m34175b instanceof Boolean)) {
            throw new JSRangeErrorException("Boolean option expected but not found");
        }
        if (i == 2 && !(m34175b instanceof String)) {
            throw new JSRangeErrorException("String option expected but not found");
        }
        if ((obj instanceof C9514Pz0) || Arrays.asList((Object[]) obj).contains(m34175b)) {
            return m34175b;
        }
        throw new JSRangeErrorException("String option expected but not found");
    }

    /* renamed from: b0 */
    public static void m29556b0(B82 b82, C13995y72 c13995y72, C10738e92 c10738e92, YI0 yi0, R82 r82, boolean z, InterfaceC13578vd1 interfaceC13578vd1) {
        long m3999a;
        C11403iE1 c11403iE1;
        if (z) {
            int mo238N = interfaceC13578vd1.mo238N(C13512v92.m35090e(b82.f883b));
            String str = K72.f7671a;
            if (mo238N < c10738e92.f43865a.f19049a.f59823b.length()) {
                c11403iE1 = c10738e92.m29011b(mo238N);
            } else if (mo238N != 0) {
                c11403iE1 = c10738e92.m29011b(mo238N - 1);
            } else {
                m3999a = K72.m3999a(c13995y72.f60921b, c13995y72.f60926g, c13995y72.f60927h, K72.f7671a, 1);
                c11403iE1 = new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, (int) (m3999a & 4294967295L));
            }
            float f = c11403iE1.f47006b;
            float f2 = c11403iE1.f47005a;
            long mo8551W = yi0.mo8551W((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
            float intBitsToFloat = Float.intBitsToFloat((int) (mo8551W >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (mo8551W & 4294967295L));
            long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
            float f3 = c11403iE1.f47007c - f2;
            float f4 = c11403iE1.f47008d - f;
            C11403iE1 m7504g = Uv2.m7504g(floatToRawIntBits, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L));
            if (AbstractC10379bz0.m10859k((R82) r82.f12914a.f10686b.get(), r82)) {
                r82.f12915b.mo5920f(m7504g);
            }
        }
    }

    /* renamed from: c */
    public static final JsonEncodingException m29557c(Number number, String str) {
        return new JsonEncodingException("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m29554a0(-1, str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.InterfaceC10147ac0 m29558c0(android.content.res.XmlResourceParser r25, android.content.res.Resources r26) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10987fk0.m29558c0(android.content.res.XmlResourceParser, android.content.res.Resources):ac0");
    }

    /* renamed from: d */
    public static final JsonEncodingException m29559d(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "keyDescriptor");
        return new JsonEncodingException("Value of type '" + aq1.mo113i() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + aq1.mo106b() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* renamed from: d0 */
    public static C11863l41 m29560d0(int i, byte[] bArr, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        C1583Xu c1583Xu = new C1583Xu(bArr, i + 2, i2);
        int i11 = 4;
        c1583Xu.m8302j(4);
        int m8297e = c1583Xu.m8297e(3);
        c1583Xu.m8301i();
        int m8297e2 = c1583Xu.m8297e(2);
        boolean m8296d = c1583Xu.m8296d();
        int m8297e3 = c1583Xu.m8297e(5);
        int i12 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            if (c1583Xu.m8296d()) {
                i12 |= 1 << i13;
            }
        }
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = c1583Xu.m8297e(8);
        }
        int m8297e4 = c1583Xu.m8297e(8);
        int i15 = 0;
        for (int i16 = 0; i16 < m8297e; i16++) {
            if (c1583Xu.m8296d()) {
                i15 += 89;
            }
            if (c1583Xu.m8296d()) {
                i15 += 8;
            }
        }
        c1583Xu.m8302j(i15);
        if (m8297e > 0) {
            c1583Xu.m8302j((8 - m8297e) * 2);
        }
        c1583Xu.m8298f();
        int m8298f = c1583Xu.m8298f();
        if (m8298f == 3) {
            c1583Xu.m8301i();
        }
        int m8298f2 = c1583Xu.m8298f();
        int m8298f3 = c1583Xu.m8298f();
        if (c1583Xu.m8296d()) {
            int m8298f4 = c1583Xu.m8298f();
            int m8298f5 = c1583Xu.m8298f();
            int m8298f6 = c1583Xu.m8298f();
            int m8298f7 = c1583Xu.m8298f();
            m8298f2 -= (m8298f4 + m8298f5) * ((m8298f == 1 || m8298f == 2) ? 2 : 1);
            m8298f3 -= (m8298f6 + m8298f7) * (m8298f == 1 ? 2 : 1);
        }
        int m8298f8 = c1583Xu.m8298f();
        int i17 = m8298f2;
        int i18 = i12;
        int m8298f9 = c1583Xu.m8298f();
        int m8298f10 = c1583Xu.m8298f();
        int i19 = -1;
        int i20 = -1;
        for (int i21 = c1583Xu.m8296d() ? 0 : m8297e; i21 <= m8297e; i21++) {
            c1583Xu.m8298f();
            i20 = Math.max(c1583Xu.m8298f(), i20);
            c1583Xu.m8298f();
        }
        c1583Xu.m8298f();
        c1583Xu.m8298f();
        c1583Xu.m8298f();
        c1583Xu.m8298f();
        c1583Xu.m8298f();
        c1583Xu.m8298f();
        if (c1583Xu.m8296d() && c1583Xu.m8296d()) {
            int i22 = 0;
            while (i22 < i11) {
                int i23 = 0;
                while (i23 < 6) {
                    if (c1583Xu.m8296d()) {
                        int min = Math.min(64, 1 << ((i22 << 1) + i11));
                        if (i22 > 1) {
                            c1583Xu.m8299g();
                        }
                        for (int i24 = 0; i24 < min; i24++) {
                            c1583Xu.m8299g();
                        }
                    } else {
                        c1583Xu.m8298f();
                    }
                    i23 += i22 == 3 ? 3 : 1;
                    i11 = 4;
                }
                i22++;
                i11 = 4;
            }
        }
        c1583Xu.m8302j(2);
        if (c1583Xu.m8296d()) {
            c1583Xu.m8302j(8);
            c1583Xu.m8298f();
            c1583Xu.m8298f();
            c1583Xu.m8301i();
        }
        int m8298f11 = c1583Xu.m8298f();
        int[] iArr2 = new int[0];
        int[] iArr3 = new int[0];
        int i25 = 0;
        int i26 = -1;
        int i27 = -1;
        while (i25 < m8298f11) {
            if (i25 == 0 || !c1583Xu.m8296d()) {
                i8 = i20;
                i9 = m8298f11;
                i10 = m8298f8;
                int m8298f12 = c1583Xu.m8298f();
                int m8298f13 = c1583Xu.m8298f();
                int[] iArr4 = new int[m8298f12];
                int i28 = 0;
                while (i28 < m8298f12) {
                    iArr4[i28] = (i28 > 0 ? iArr4[i28 - 1] : 0) - (c1583Xu.m8298f() + 1);
                    c1583Xu.m8301i();
                    i28++;
                }
                int[] iArr5 = new int[m8298f13];
                int i29 = 0;
                while (i29 < m8298f13) {
                    iArr5[i29] = c1583Xu.m8298f() + 1 + (i29 > 0 ? iArr5[i29 - 1] : 0);
                    c1583Xu.m8301i();
                    i29++;
                }
                i27 = m8298f13;
                iArr3 = iArr5;
                iArr2 = iArr4;
                i26 = m8298f12;
            } else {
                i8 = i20;
                int i30 = i26 + i27;
                int m8298f14 = (1 - ((c1583Xu.m8296d() ? 1 : 0) * 2)) * (c1583Xu.m8298f() + 1);
                i9 = m8298f11;
                int i31 = i30 + 1;
                int[] iArr6 = iArr2;
                boolean[] zArr = new boolean[i31];
                for (int i32 = 0; i32 <= i30; i32++) {
                    if (c1583Xu.m8296d()) {
                        zArr[i32] = true;
                    } else {
                        zArr[i32] = c1583Xu.m8296d();
                    }
                }
                int[] iArr7 = new int[i31];
                int[] iArr8 = new int[i31];
                int i33 = 0;
                for (int i34 = i27 - 1; i34 >= 0; i34--) {
                    int i35 = iArr3[i34] + m8298f14;
                    if (i35 < 0 && zArr[i26 + i34]) {
                        iArr7[i33] = i35;
                        i33++;
                    }
                }
                if (m8298f14 < 0 && zArr[i30]) {
                    iArr7[i33] = m8298f14;
                    i33++;
                }
                int i36 = i33;
                i10 = m8298f8;
                for (int i37 = 0; i37 < i26; i37++) {
                    int i38 = iArr6[i37] + m8298f14;
                    if (i38 < 0 && zArr[i37]) {
                        iArr7[i36] = i38;
                        i36++;
                    }
                }
                iArr2 = Arrays.copyOf(iArr7, i36);
                int i39 = 0;
                for (int i40 = i26 - 1; i40 >= 0; i40--) {
                    int i41 = iArr6[i40] + m8298f14;
                    if (i41 > 0 && zArr[i40]) {
                        iArr8[i39] = i41;
                        i39++;
                    }
                }
                if (m8298f14 > 0 && zArr[i30]) {
                    iArr8[i39] = m8298f14;
                    i39++;
                }
                int i42 = i36;
                int i43 = i39;
                for (int i44 = 0; i44 < i27; i44++) {
                    int i45 = iArr3[i44] + m8298f14;
                    if (i45 > 0 && zArr[i26 + i44]) {
                        iArr8[i43] = i45;
                        i43++;
                    }
                }
                iArr3 = Arrays.copyOf(iArr8, i43);
                i27 = i43;
                i26 = i42;
            }
            i25++;
            i20 = i8;
            m8298f11 = i9;
            m8298f8 = i10;
        }
        int i46 = i20;
        int i47 = m8298f8;
        if (c1583Xu.m8296d()) {
            int m8298f15 = c1583Xu.m8298f();
            for (int i48 = 0; i48 < m8298f15; i48++) {
                c1583Xu.m8302j(m8298f10 + 5);
            }
        }
        c1583Xu.m8302j(2);
        float f = 1.0f;
        if (c1583Xu.m8296d()) {
            if (c1583Xu.m8296d()) {
                int m8297e5 = c1583Xu.m8297e(8);
                if (m8297e5 == 255) {
                    int m8297e6 = c1583Xu.m8297e(16);
                    int m8297e7 = c1583Xu.m8297e(16);
                    if (m8297e6 != 0 && m8297e7 != 0) {
                        f = m8297e6 / m8297e7;
                    }
                } else if (m8297e5 < 17) {
                    f = f45166i[m8297e5];
                } else {
                    GD0.m2535q(m8297e5, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            if (c1583Xu.m8296d()) {
                c1583Xu.m8301i();
            }
            if (c1583Xu.m8296d()) {
                c1583Xu.m8302j(3);
                i6 = c1583Xu.m8296d() ? 1 : 2;
                if (c1583Xu.m8296d()) {
                    int m8297e8 = c1583Xu.m8297e(8);
                    int m8297e9 = c1583Xu.m8297e(8);
                    c1583Xu.m8302j(8);
                    i19 = ColorInfo.isoColorPrimariesToColorSpace(m8297e8);
                    i7 = ColorInfo.isoTransferCharacteristicsToColorTransfer(m8297e9);
                } else {
                    i7 = -1;
                }
            } else {
                i6 = -1;
                i7 = -1;
            }
            if (c1583Xu.m8296d()) {
                c1583Xu.m8298f();
                c1583Xu.m8298f();
            }
            c1583Xu.m8301i();
            if (c1583Xu.m8296d()) {
                m8298f3 *= 2;
            }
            i5 = i6;
            i3 = m8298f3;
            i4 = i19;
            i19 = i7;
        } else {
            i3 = m8298f3;
            i4 = -1;
            i5 = -1;
        }
        return new C11863l41(m8297e2, m8296d, m8297e3, i18, i47, m8298f9, iArr, m8297e4, i17, i3, f, i46, i4, i5, i19);
    }

    /* renamed from: e */
    public static final JsonDecodingException m29561e(int i, String str) {
        AbstractC10379bz0.m10865q(str, "message");
        if (i >= 0) {
            str = AbstractC8432xM.m35717c(i, "Unexpected JSON token at offset ", ": ", str);
        }
        AbstractC10379bz0.m10865q(str, "message");
        return new JsonDecodingException(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ff  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C12189n41 m29562e0(int r30, byte[] r31, int r32) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10987fk0.m29562e0(int, byte[], int):n41");
    }

    /* renamed from: f */
    public static final JsonDecodingException m29563f(CharSequence charSequence, String str, int i) {
        AbstractC10379bz0.m10865q(str, "message");
        AbstractC10379bz0.m10865q(charSequence, "input");
        return m29561e(i, str + "\nJSON input: " + ((Object) m29554a0(i, charSequence)));
    }

    /* renamed from: f0 */
    public static List m29564f0(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < obtainTypedArray.length(); i2++) {
                    int resourceId = obtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0267, code lost:
    
        if (r14.m29351g(false) != false) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0322  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29565g(p000.InterfaceC11202h11 r37, p000.HK0 r38, p000.C9102Ii0 r39, p000.InterfaceC12947rk1 r40, p000.InterfaceC10083a90 r41, boolean r42, p000.C8083s9 r43, p000.InterfaceC0719Kh r44, p000.InterfaceC0573Ih r45, kotlin.jvm.functions.Function1 r46, p000.InterfaceC1537XB r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10987fk0.m29565g(h11, HK0, Ii0, rk1, a90, boolean, s9, Kh, Ih, kotlin.jvm.functions.Function1, XB, int, int):void");
    }

    /* renamed from: g0 */
    public static long m29566g0(ParsableByteArray parsableByteArray, int i, int i2) {
        parsableByteArray.setPosition(i);
        if (parsableByteArray.bytesLeft() < 5) {
            return C1848C.TIME_UNSET;
        }
        int readInt = parsableByteArray.readInt();
        if ((8388608 & readInt) != 0 || ((2096896 & readInt) >> 8) != i2 || (readInt & 32) == 0 || parsableByteArray.readUnsignedByte() < 7 || parsableByteArray.bytesLeft() < 7 || (parsableByteArray.readUnsignedByte() & 16) != 16) {
            return C1848C.TIME_UNSET;
        }
        parsableByteArray.readBytes(new byte[6], 0, 6);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }

    /* renamed from: h */
    public static final ExecutorService m29567h(boolean z) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC8157tD(z));
        AbstractC10379bz0.m10864p(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    /* renamed from: h0 */
    public static final void m29568h0(C14046yV0 c14046yV0, InterfaceC10945fU0 interfaceC10945fU0, InterfaceC9753Uj1 interfaceC9753Uj1, C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c14046yV0, "<this>");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, Constants.MessagePayloadKeys.FROM);
        AbstractC10379bz0.m10865q(interfaceC9753Uj1, "scopeOwner");
        AbstractC10379bz0.m10865q(c12352o41, "name");
        String str = ((AbstractC9807Vj1) interfaceC9753Uj1).f16453f.f13237a.f14001a;
        AbstractC10379bz0.m10864p(c12352o41.m32911b(), "asString(...)");
        AbstractC10379bz0.m10865q(str, "packageFqName");
    }

    /* renamed from: i */
    public static final Bundle m29569i(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.f51157a;
            Object obj = pair.f51158b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                AbstractC10379bz0.m10862n(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    /* renamed from: i0 */
    public static final boolean m29570i0(AbstractC13206tI0 abstractC13206tI0) {
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        if (mo1043c != null && ((AbstractC13960xw0.m35929b(mo1043c) && AbstractC13960xw0.m35933f(mo1043c) && !AbstractC0557IR.m3546g((InterfaceC6464dx) mo1043c).equals(GZ1.f5078h)) || AbstractC13960xw0.m35935h(abstractC13206tI0))) {
            return true;
        }
        InterfaceC8602zx mo1043c2 = abstractC13206tI0.mo362r0().mo1043c();
        Eg2 eg2 = mo1043c2 instanceof Eg2 ? (Eg2) mo1043c2 : null;
        return eg2 != null && m29570i0(Uv2.m7477J(eg2));
    }

    /* renamed from: j */
    public static final void m29571j(boolean z, Number number) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.HashMap, java.util.Map] */
    /* renamed from: j0 */
    public static HashMap m29572j0(List list, HashMap hashMap, List list2) {
        C10251bA2 m2843A;
        C9460Oz0 c9460Oz0;
        HashMap hashMap2 = new HashMap();
        if (((String) AbstractC13032sC2.m34175b(hashMap, "localeMatcher")).equals("lookup")) {
            String[] strArr = (String[]) list.toArray(new String[list.size()]);
            String[] m2854L = AbstractC9028Gz0.m2854L();
            m2843A = new C10251bA2(20);
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    m2843A.f21692b = new NQ0(ULocale.getDefault(ULocale.Category.FORMAT));
                    break;
                }
                NQ0 m5990v = QF0.m5990v(strArr[i]);
                m5990v.m4976b();
                ULocale.Builder builder = new ULocale.Builder();
                builder.setLocale(m5990v.f10121a);
                builder.clearExtensions();
                String m2869a = AbstractC9028Gz0.m2869a(builder.build().toLanguageTag(), m2854L);
                if (!m2869a.isEmpty()) {
                    m2843A.f21692b = QF0.m5990v(m2869a);
                    m2843A.f21691a = m5990v.m4978d();
                    break;
                }
                i++;
            }
        } else {
            m2843A = AbstractC9028Gz0.m2843A((String[]) list.toArray(new String[list.size()]));
        }
        HashSet hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C9460Oz0 c9460Oz02 = AbstractC13032sC2.f56800d;
            if (((HashMap) m2843A.f21691a).isEmpty() || !((HashMap) m2843A.f21691a).containsKey(str)) {
                c9460Oz0 = c9460Oz02;
            } else {
                ?? r4 = (String) ((HashMap) m2843A.f21691a).get(str);
                boolean isEmpty = r4.isEmpty();
                C9460Oz0 c9460Oz03 = r4;
                if (isEmpty) {
                    c9460Oz03 = "true";
                }
                hashSet.add(str);
                c9460Oz0 = c9460Oz03;
            }
            C9460Oz0 c9460Oz04 = c9460Oz0;
            if (hashMap.containsKey(str)) {
                ?? m34175b = AbstractC13032sC2.m34175b(hashMap, str);
                boolean z = m34175b instanceof String;
                C9460Oz0 c9460Oz05 = m34175b;
                if (z) {
                    boolean isEmpty2 = ((String) m34175b).isEmpty();
                    c9460Oz05 = m34175b;
                    if (isEmpty2) {
                        c9460Oz05 = Boolean.TRUE;
                    }
                }
                c9460Oz04 = c9460Oz0;
                if (!(c9460Oz05 instanceof C9514Pz0)) {
                    boolean equals = c9460Oz05.equals(c9460Oz0);
                    c9460Oz04 = c9460Oz0;
                    if (!equals) {
                        hashSet.remove(str);
                        c9460Oz04 = c9460Oz05;
                    }
                }
            }
            boolean z2 = c9460Oz04 instanceof C9460Oz0;
            C9460Oz0 c9460Oz06 = c9460Oz04;
            if (!z2) {
                c9460Oz06 = Pi2.m5679c(c9460Oz04, str);
            }
            if (!(c9460Oz06 instanceof String) || Pi2.m5677a(str, (String) c9460Oz06, (NQ0) m2843A.f21692b)) {
                hashMap2.put(str, c9460Oz06);
            } else {
                hashMap2.put(str, c9460Oz02);
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            ArrayList arrayList = new ArrayList();
            String str3 = (String) Pi2.m5679c((String) ((HashMap) m2843A.f21691a).get(str2), str2);
            if (str3 == null || Pi2.m5677a(str2, str3, (NQ0) m2843A.f21692b)) {
                arrayList.add(str3);
                ((NQ0) m2843A.f21692b).m4979e(str2, arrayList);
            }
        }
        hashMap2.put("locale", (NQ0) m2843A.f21692b);
        return hashMap2;
    }

    /* renamed from: k */
    public static void m29573k(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* renamed from: k0 */
    public static int m29574k0(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    /* renamed from: l */
    public static float m29575l(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    /* renamed from: l0 */
    public static int m29576l0(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    /* renamed from: m */
    public static int m29577m(int i) {
        if (i < 16) {
            return 16;
        }
        return i;
    }

    /* renamed from: m0 */
    public static long m29578m0(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d);
    }

    /* renamed from: n */
    public static Comparable m29579n(Comparable comparable, Comparable comparable2) {
        AbstractC10379bz0.m10865q(comparable, "<this>");
        AbstractC10379bz0.m10865q(comparable2, "minimumValue");
        return comparable.compareTo(comparable2) < 0 ? comparable2 : comparable;
    }

    /* renamed from: n0 */
    public static Enum m29580n0(Class cls, Object obj) {
        if (obj instanceof C9514Pz0) {
            return Enum.valueOf(cls, "UNDEFINED");
        }
        if (obj instanceof C9460Oz0) {
            return null;
        }
        String str = (String) obj;
        if (str.equals("2-digit")) {
            return Enum.valueOf(cls, "DIGIT2");
        }
        for (Enum r3 : (Enum[]) cls.getEnumConstants()) {
            if (r3.name().compareToIgnoreCase(str) == 0) {
                return r3;
            }
        }
        return null;
    }

    /* renamed from: o */
    public static Comparable m29581o(C0432GV c0432gv, C0432GV c0432gv2) {
        return c0432gv.compareTo(c0432gv2) > 0 ? c0432gv2 : c0432gv;
    }

    /* renamed from: o0 */
    public static void m29582o0(XmlPullParser xmlPullParser) {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    /* renamed from: p */
    public static double m29583p(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* renamed from: p0 */
    public static int m29584p0(int i, byte[] bArr, int i2, int i3, C1114Qh c1114Qh) {
        if ((i >>> 3) == 0) {
            throw InvalidProtocolBufferException.m16642a();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m29532E(bArr, i2, c1114Qh);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return m29530C(bArr, i2, c1114Qh) + c1114Qh.f12596b;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw InvalidProtocolBufferException.m16642a();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = m29530C(bArr, i2, c1114Qh);
            i6 = c1114Qh.f12596b;
            if (i6 == i5) {
                break;
            }
            i2 = m29584p0(i6, bArr, i2, i3, c1114Qh);
        }
        if (i2 > i3 || i6 != i5) {
            throw InvalidProtocolBufferException.m16647f();
        }
        return i2;
    }

    /* renamed from: q */
    public static float m29585q(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* renamed from: q0 */
    public static void m29586q0(C1583Xu c1583Xu) {
        int m8298f = c1583Xu.m8298f() + 1;
        c1583Xu.m8302j(8);
        for (int i = 0; i < m8298f; i++) {
            c1583Xu.m8298f();
            c1583Xu.m8298f();
            c1583Xu.m8301i();
        }
        c1583Xu.m8302j(20);
    }

    /* renamed from: r */
    public static int m29587r(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* renamed from: r0 */
    public static C14287zx0 m29588r0(C8754Bx0 c8754Bx0, int i) {
        AbstractC10379bz0.m10865q(c8754Bx0, "<this>");
        m29571j(i > 0, Integer.valueOf(i));
        int i2 = c8754Bx0.f62137a;
        int i3 = c8754Bx0.f62138b;
        if (c8754Bx0.f62139c <= 0) {
            i = -i;
        }
        return new C14287zx0(i2, i3, i);
    }

    /* renamed from: s */
    public static long m29589s(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException(AbstractC8432xM.m35721g(AbstractC9327Mm1.m4815v(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum "), j2, FilenameUtils.EXTENSION_SEPARATOR));
    }

    /* renamed from: s0 */
    public static final void m29590s0(AbstractC1989c1 abstractC1989c1, Number number) {
        AbstractC1989c1.m10894q(abstractC1989c1, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    /* renamed from: t */
    public static long m29591t(long j, PT0 pt0) {
        long j2 = pt0.f10146b;
        long j3 = pt0.f10145a;
        if (!pt0.isEmpty()) {
            return j < Long.valueOf(j3).longValue() ? Long.valueOf(j3).longValue() : j > Long.valueOf(j2).longValue() ? Long.valueOf(j2).longValue() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + pt0 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* renamed from: t0 */
    public static C7576kx m29592t0(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "topLevelFqName");
        return new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f());
    }

    /* renamed from: u */
    public static Comparable m29593u(Comparable comparable, C1986bz c1986bz) {
        float f = c1986bz.f22178b;
        float f2 = c1986bz.f22177a;
        if (!c1986bz.m10817c()) {
            return (!C1986bz.m10814d(comparable, Float.valueOf(f2)) || C1986bz.m10814d(Float.valueOf(f2), comparable)) ? (!C1986bz.m10814d(Float.valueOf(f), comparable) || C1986bz.m10814d(comparable, Float.valueOf(f))) ? comparable : Float.valueOf(f) : Float.valueOf(f2);
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + c1986bz + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* renamed from: u0 */
    public static int m29594u0(int i, byte[] bArr) {
        int i2;
        synchronized (f45167j) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = f45168k;
                    if (iArr.length <= i4) {
                        f45168k = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f45168k[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = f45168k[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    /* renamed from: v */
    public static int m29595v(byte[] bArr, int i, C1114Qh c1114Qh) {
        int m29530C = m29530C(bArr, i, c1114Qh);
        int i2 = c1114Qh.f12596b;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.m16646e();
        }
        if (i2 > bArr.length - m29530C) {
            throw InvalidProtocolBufferException.m16648g();
        }
        if (i2 == 0) {
            c1114Qh.f12598d = AbstractC8264us.f58684b;
            return m29530C;
        }
        c1114Qh.f12598d = AbstractC8264us.m34999f(m29530C, bArr, i2);
        return m29530C + i2;
    }

    /* renamed from: v0 */
    public static final String m29596v0(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m29554a0(-1, str2));
    }

    /* renamed from: w */
    public static int m29597w(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: w0 */
    public static C8754Bx0 m29598w0(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new C8754Bx0(i, i2 - 1, 1);
        }
        C8754Bx0 c8754Bx0 = C8754Bx0.f1443d;
        return C8754Bx0.f1443d;
    }

    /* renamed from: x */
    public static long m29599x(int i, byte[] bArr) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    /* renamed from: x0 */
    public static float m29600x0() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    /* renamed from: y */
    public static int m29601y(InterfaceC12399oM1 interfaceC12399oM1, byte[] bArr, int i, int i2, int i3, C1114Qh c1114Qh) {
        Object mo16758a = interfaceC12399oM1.mo16758a();
        int m29551Y = m29551Y(mo16758a, interfaceC12399oM1, bArr, i, i2, i3, c1114Qh);
        interfaceC12399oM1.mo16760c(mo16758a);
        c1114Qh.f12598d = mo16758a;
        return m29551Y;
    }

    /* renamed from: z */
    public static int m29602z(InterfaceC12399oM1 interfaceC12399oM1, int i, byte[] bArr, int i2, int i3, InterfaceC11844ky0 interfaceC11844ky0, C1114Qh c1114Qh) {
        Object mo16758a = interfaceC12399oM1.mo16758a();
        InterfaceC12399oM1 interfaceC12399oM12 = interfaceC12399oM1;
        byte[] bArr2 = bArr;
        int i4 = i3;
        C1114Qh c1114Qh2 = c1114Qh;
        int m29552Z = m29552Z(mo16758a, interfaceC12399oM12, bArr2, i2, i4, c1114Qh2);
        interfaceC12399oM12.mo16760c(mo16758a);
        c1114Qh2.f12598d = mo16758a;
        interfaceC11844ky0.add(mo16758a);
        while (m29552Z < i4) {
            C1114Qh c1114Qh3 = c1114Qh2;
            int i5 = i4;
            int m29530C = m29530C(bArr2, m29552Z, c1114Qh3);
            if (i != c1114Qh3.f12596b) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC12399oM1 interfaceC12399oM13 = interfaceC12399oM12;
            Object mo16758a2 = interfaceC12399oM13.mo16758a();
            m29552Z = m29552Z(mo16758a2, interfaceC12399oM13, bArr3, m29530C, i5, c1114Qh3);
            interfaceC12399oM12 = interfaceC12399oM13;
            bArr2 = bArr3;
            i4 = i5;
            c1114Qh2 = c1114Qh3;
            interfaceC12399oM12.mo16760c(mo16758a2);
            c1114Qh2.f12598d = mo16758a2;
            interfaceC11844ky0.add(mo16758a2);
        }
        return m29552Z;
    }

    /* renamed from: M */
    public final ViewPropertyAnimator m29603M(int i, View view) {
        switch (this.f45170a) {
            case 0:
                return view.animate().translationY(i);
            case 1:
                return view.animate().translationX(-i);
            default:
                return view.animate().translationX(i);
        }
    }
}
