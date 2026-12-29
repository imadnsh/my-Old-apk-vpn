package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;
import com.adapty.p007ui.internal.utils.ConstsKt;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5216o9;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.Reader;
import java.io.StringWriter;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.SerializationException;
import org.apache.commons.p027io.FileUtils;
import org.apache.commons.p027io.FilenameUtils;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Uv2 implements WL1 {

    /* renamed from: a */
    public static volatile Integer f15869a = null;

    /* renamed from: b */
    public static final C8352wB f15870b = new C8352wB(new C0307Eg(27), false, -766842706);

    /* renamed from: c */
    public static final float[] f15871c = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};

    /* renamed from: d */
    public static final AQ1[] f15872d = new AQ1[0];

    /* renamed from: e */
    public static final C1088QJ f15873e = new C1088QJ(1);

    /* renamed from: f */
    public static boolean f15874f = true;

    /* renamed from: A */
    public static String m7469A(long j, String str, Locale locale, Map map) {
        String str2 = "P:" + str + locale.toLanguageTag();
        Object obj = map.get(str2);
        if (obj == null) {
            obj = DateTimeFormatter.ofPattern(str, locale).withDecimalStyle(DecimalStyle.of(locale));
            map.put(str2, obj);
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type java.time.format.DateTimeFormatter");
        return Instant.ofEpochMilli(j).atZone(C6722ht.f46639d).toLocalDate().format((DateTimeFormatter) obj);
    }

    /* renamed from: B */
    public static int m7470B(byte[] bArr) {
        boolean z = bArr.length >= 4;
        int length = bArr.length;
        if (!z) {
            throw new IllegalArgumentException(AbstractC14007yB2.m36007K("array too small: %s < %s", Integer.valueOf(length), 4));
        }
        return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    /* renamed from: C */
    public static Ml2 m7471C(C12352o41 c12352o41, InterfaceC6464dx interfaceC6464dx) {
        if (c12352o41 == null) {
            m7492a(19);
            throw null;
        }
        if (interfaceC6464dx == null) {
            m7492a(20);
            throw null;
        }
        Collection mo4958d = interfaceC6464dx.mo4958d();
        if (mo4958d.size() != 1) {
            return null;
        }
        for (Ml2 ml2 : ((C1652Yw) mo4958d.iterator().next()).mo1413z()) {
            if (ml2.getName().equals(c12352o41)) {
                return ml2;
            }
        }
        return null;
    }

    /* renamed from: D */
    public static final Object m7472D(AbstractC13037sF0 abstractC13037sF0) {
        AbstractC13852xF0 mo2253u = abstractC13037sF0.mo2253u();
        return AbstractC13019s81.m34118s(mo2253u.f60243j, mo2253u.mo7883p());
    }

    /* renamed from: E */
    public static final AbstractC11247hI0 m7473E(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        AbstractC11247hI0 mo1045e = abstractC13206tI0.mo362r0().mo1045e();
        AbstractC10379bz0.m10864p(mo1045e, "getBuiltIns(...)");
        return mo1045e;
    }

    /* renamed from: G */
    public static Set m7474G() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    /* renamed from: H */
    public static int m7475H(List list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        return list.size() - 1;
    }

    /* renamed from: I */
    public static final int m7476I(C9215Kk1 c9215Kk1) {
        return (int) (c9215Kk1.f8162e == EnumC8937Fg1.f4454a ? c9215Kk1.m4172e() & 4294967295L : c9215Kk1.m4172e() >> 32);
    }

    /* renamed from: J */
    public static final AbstractC13206tI0 m7477J(Eg2 eg2) {
        Object obj;
        List upperBounds = eg2.getUpperBounds();
        AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = eg2.getUpperBounds();
        AbstractC10379bz0.m10864p(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC8602zx mo1043c = ((AbstractC13206tI0) next).mo362r0().mo1043c();
            InterfaceC6464dx interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
            if (interfaceC6464dx != null && interfaceC6464dx.mo4957b() != EnumC7707mx.f52834b && interfaceC6464dx.mo4957b() != EnumC7707mx.f52837e) {
                obj = next;
                break;
            }
        }
        AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) obj;
        if (abstractC13206tI0 != null) {
            return abstractC13206tI0;
        }
        List upperBounds3 = eg2.getUpperBounds();
        AbstractC10379bz0.m10864p(upperBounds3, "getUpperBounds(...)");
        Object m34795Q0 = AbstractC8207tz.m34795Q0(upperBounds3);
        AbstractC10379bz0.m10864p(m34795Q0, "first(...)");
        return (AbstractC13206tI0) m34795Q0;
    }

    /* renamed from: M */
    public static final boolean m7478M(Eg2 eg2, InterfaceC11466ig2 interfaceC11466ig2, Set set) {
        AbstractC10379bz0.m10865q(eg2, "typeParameter");
        List upperBounds = eg2.getUpperBounds();
        AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
        List<AbstractC13206tI0> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AbstractC13206tI0 abstractC13206tI0 : list) {
            AbstractC10379bz0.m10862n(abstractC13206tI0);
            if (m7531u(abstractC13206tI0, eg2.mo2810h().mo362r0(), set) && (interfaceC11466ig2 == null || AbstractC10379bz0.m10859k(abstractC13206tI0.mo362r0(), interfaceC11466ig2))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: N */
    public static /* synthetic */ boolean m7479N(Eg2 eg2, InterfaceC11466ig2 interfaceC11466ig2, int i) {
        if ((i & 2) != 0) {
            interfaceC11466ig2 = null;
        }
        return m7478M(eg2, interfaceC11466ig2, null);
    }

    /* renamed from: O */
    public static int m7480O(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* renamed from: P */
    public static final XD0 m7481P(InterfaceC14176zF0 interfaceC14176zF0) {
        InterfaceC11728kE0 mo492f = interfaceC14176zF0.mo492f();
        if (mo492f instanceof XD0) {
            return (XD0) mo492f;
        }
        if (!(mo492f instanceof CF0)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + mo492f);
        }
        throw new IllegalArgumentException("Captured type parameter " + mo492f + " from generic non-reified function. Such functionality cannot be supported because " + mo492f + " is erased, either specify serializer explicitly or make calling function inline with reified " + mo492f + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* renamed from: Q */
    public static final InterfaceC12571pQ1 m7482Q(BufferedReader bufferedReader) {
        return new C1082QD(new C7826oi(bufferedReader, 2));
    }

    /* renamed from: R */
    public static List m7483R(Object obj) {
        List singletonList = Collections.singletonList(obj);
        AbstractC10379bz0.m10864p(singletonList, "singletonList(...)");
        return singletonList;
    }

    /* renamed from: S */
    public static List m7484S(Object... objArr) {
        AbstractC10379bz0.m10865q(objArr, "elements");
        return objArr.length > 0 ? AbstractC7626li.m32282a0(objArr) : C12994s00.f56619a;
    }

    /* renamed from: T */
    public static List m7485T(Object obj) {
        return obj != null ? m7483R(obj) : C12994s00.f56619a;
    }

    /* renamed from: U */
    public static final AbstractC11967lk2 m7486U(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        AbstractC11967lk2 m7394g = Ug2.m7394g(abstractC13206tI0, true);
        AbstractC10379bz0.m10864p(m7394g, "makeNullable(...)");
        return m7394g;
    }

    /* renamed from: V */
    public static ArrayList m7487V(Object... objArr) {
        AbstractC10379bz0.m10865q(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C0850Mh(objArr, true));
    }

    /* renamed from: W */
    public static final void m7488W(ViewGroup viewGroup, MotionEvent motionEvent) {
        DJ1 m29539L = C10987fk0.m29539L(viewGroup);
        if (m29539L != null) {
            m29539L.mo1492b(viewGroup, motionEvent);
        }
    }

    /* renamed from: X */
    public static final void m7489X(ViewGroup viewGroup, MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        DJ1 m29539L = C10987fk0.m29539L(viewGroup);
        if (m29539L != null) {
            m29539L.mo1491a(viewGroup, motionEvent);
        }
    }

    /* renamed from: Y */
    public static final List m7490Y(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : m7483R(list.get(0)) : C12994s00.f56619a;
    }

    /* renamed from: Z */
    public static JU1 m7491Z(String str) {
        AbstractC10379bz0.m10865q(str, "json");
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString(C5216o9.f36910i, "");
        AbstractC10379bz0.m10864p(optString, "optString(...)");
        String optString2 = jSONObject.optString("city", "");
        AbstractC10379bz0.m10864p(optString2, "optString(...)");
        return new JU1(optString, optString2, jSONObject.optInt(SafeDKWebAppInterface.f40850j, 0), jSONObject.optInt("port", 0), jSONObject.optInt("protocol", 0), jSONObject.optInt("fs_id", -1), jSONObject.optInt("session_time", 0), jSONObject.optInt("last_rtt", 0), jSONObject.optInt("jitter", 0), jSONObject.optInt("estimated_ping", 0), jSONObject.optLong("last_fs_activity", 0L), jSONObject.isNull("estimated_packet_loss") ? null : Double.valueOf(jSONObject.optDouble("estimated_packet_loss")), jSONObject.optInt("estimated_packet_loss_confidence", 0));
    }

    /* renamed from: a */
    public static /* synthetic */ void m7492a(int i) {
        String str = i != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 18 ? 3 : 2];
        switch (i) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String format = String.format(str, objArr);
        if (i == 18) {
            throw new IllegalStateException(format);
        }
    }

    /* renamed from: a0 */
    public static final File m7493a0(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "<this>");
        AbstractC10379bz0.m10865q(str, "name");
        return AbstractC12586pY0.m33285m(context, str.concat(".preferences_pb"));
    }

    /* renamed from: b */
    public static final void m7494b(final C8380wd c8380wd, final InterfaceC11202h11 interfaceC11202h11, final F92 f92, final Function1 function1, final int i, boolean z, final int i2, int i3, Map map, final W62 w62, InterfaceC1537XB interfaceC1537XB, final int i4, final int i5) {
        Map map2;
        int i6;
        final boolean z2;
        final int i7;
        boolean z3;
        boolean z4;
        int i8;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1343466571);
        int i9 = i4 | (c6548fC.m29349f(c8380wd) ? 4 : 2) | (c6548fC.m29349f(interfaceC11202h11) ? 32 : 16) | (c6548fC.m29349f(f92) ? 256 : 128) | (c6548fC.m29353h(function1) ? 2048 : 1024) | 196608 | (c6548fC.m29345d(i2) ? 1048576 : 524288);
        int i10 = 12582912 | i9;
        int i11 = i5 & 256;
        if (i11 != 0) {
            i6 = i9 | 113246208;
            map2 = map;
        } else {
            map2 = map;
            i6 = i10 | (c6548fC.m29353h(map2) ? 67108864 : 33554432);
        }
        int i12 = i6 | 805306368;
        int i13 = (c6548fC.m29353h(w62) ? 4 : 2) | 8;
        int i14 = 306783379 & i12;
        boolean z5 = false;
        if (c6548fC.m29327O(i12 & 1, (i14 == 306783378 && (i13 & 3) == 2) ? false : true)) {
            if (i11 != 0) {
                map2 = C13157t00.f57499a;
            }
            Map map3 = map2;
            AbstractC9028Gz0.m2880f0(1, i2);
            if (c6548fC.m29357j(HP1.f5767a) != null) {
                throw new ClassCastException();
            }
            c6548fC.m29337Y(1588759409);
            c6548fC.m29367p(false);
            Pair pair = AbstractC0041Ad.f368a;
            int length = c8380wd.f59823b.length();
            List list = c8380wd.f59822a;
            if (list != null) {
                int size = list.size();
                for (int i15 = 0; i15 < size; i15++) {
                    C8315vd c8315vd = (C8315vd) list.get(i15);
                    if ((c8315vd.f59219a instanceof C12673q12) && "androidx.compose.foundation.text.inlineContent".equals(c8315vd.f59222d)) {
                        z5 = false;
                        if (AbstractC8449xd.m35811b(0, length, c8315vd.f59220b, c8315vd.f59221c)) {
                            z3 = true;
                            break;
                        }
                    } else {
                        z5 = false;
                    }
                }
            }
            z3 = z5;
            boolean m34937A = AbstractC13426uh0.m34937A(c8380wd);
            InterfaceC9033Hb0 interfaceC9033Hb0 = (InterfaceC9033Hb0) c6548fC.m29357j(AbstractC1277TC.f14554k);
            if (z3 || m34937A) {
                z4 = true;
                i8 = 1;
                c6548fC.m29337Y(1590022070);
                boolean z6 = (i12 & 14) == 4;
                Object m29325L = c6548fC.m29325L();
                Object obj = C1472WB.f16785a;
                if (z6 || m29325L == obj) {
                    m29325L = AbstractC11621je0.m31648I(c8380wd);
                    c6548fC.m29358j0(m29325L);
                }
                V31 v31 = (V31) m29325L;
                C8380wd c8380wd2 = (C8380wd) v31.getValue();
                boolean m29349f = c6548fC.m29349f(v31);
                Object m29325L2 = c6548fC.m29325L();
                if (m29349f || m29325L2 == obj) {
                    m29325L2 = new C2026cb(v31, 2);
                    c6548fC.m29358j0(m29325L2);
                }
                m7500e(interfaceC11202h11, c8380wd2, function1, z3, map3, f92, i, i2, interfaceC9033Hb0, (Function1) m29325L2, w62, c6548fC, ((i12 >> 3) & 910) | ((i12 >> 12) & 57344) | ((i12 << 9) & 458752) | 14155776 | ((i12 << 6) & 234881024) | 805306368, 384 | ((i13 << 12) & 57344));
                map2 = map3;
                c6548fC = c6548fC;
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(1589006262);
                AbstractC7697mn.m32536a(c8380wd, f92, interfaceC9033Hb0, null, c6548fC, (i12 & 14) | 3072 | ((i12 >> 3) & 112));
                InterfaceC11202h11 m7519n0 = m7519n0(interfaceC11202h11, c8380wd, f92, function1, i, true, i2, 1, interfaceC9033Hb0, null, null, null, null, w62);
                z4 = true;
                i8 = 1;
                C6741i9 c6741i9 = C6741i9.f46938f;
                int hashCode = Long.hashCode(c6548fC.f44763T);
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m7519n0);
                InterfaceC13119sn1 m29361l = c6548fC.m29361l();
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, c6741i9, C1276TB.f14537f);
                C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
                C90.m1070V(c6548fC, C1276TB.f14539h);
                C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
                C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
                c6548fC.m29367p(true);
                c6548fC.m29367p(false);
                map2 = map3;
                c6548fC = c6548fC;
            }
            z2 = z4;
            i7 = i8;
        } else {
            c6548fC.m29330R();
            z2 = z;
            i7 = i3;
        }
        final Map map4 = map2;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: in
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    Uv2.m7494b(C8380wd.this, interfaceC11202h11, f92, function1, i, z2, i2, i7, map4, w62, (InterfaceC1537XB) obj2, Cg2.m1345r0(i4 | 1), i5);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: b0 */
    public static C9568Qz0 m7495b0(ParsableByteArray parsableByteArray) {
        parsableByteArray.skipBytes(1);
        int readUnsignedInt24 = parsableByteArray.readUnsignedInt24();
        long position = parsableByteArray.getPosition() + readUnsignedInt24;
        int i = readUnsignedInt24 / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long readLong = parsableByteArray.readLong();
            if (readLong == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = readLong;
            jArr2[i2] = parsableByteArray.readLong();
            parsableByteArray.skipBytes(2);
            i2++;
        }
        parsableByteArray.skipBytes((int) (position - parsableByteArray.getPosition()));
        return new C9568Qz0(jArr, jArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x01b4, code lost:
    
        if (r9.m29349f(r24) == false) goto L133;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e0  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7496c(final java.lang.String r22, p000.InterfaceC11202h11 r23, final p000.F92 r24, kotlin.jvm.functions.Function1 r25, int r26, boolean r27, final int r28, int r29, p000.W62 r30, p000.InterfaceC1537XB r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Uv2.m7496c(java.lang.String, h11, F92, kotlin.jvm.functions.Function1, int, boolean, int, int, W62, XB, int, int):void");
    }

    /* renamed from: c0 */
    public static final String m7497c0(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = reader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = reader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        AbstractC10379bz0.m10864p(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    /* renamed from: d */
    public static final void m7498d(final String str, final InterfaceC11202h11 interfaceC11202h11, final F92 f92, final int i, final boolean z, final int i2, final int i3, InterfaceC1537XB interfaceC1537XB, final int i4) {
        int i5;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-1186827822);
        if ((i4 & 6) == 0) {
            i5 = (c6548fC2.m29349f(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c6548fC2.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= c6548fC2.m29349f(f92) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c6548fC2.m29353h(null) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c6548fC2.m29345d(i) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c6548fC2.m29351g(z) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i5 |= c6548fC2.m29345d(i2) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= c6548fC2.m29345d(i3) ? 8388608 : 4194304;
        }
        int i6 = i5 | 100663296;
        if (c6548fC2.m29327O(i6 & 1, (38347923 & i6) != 38347922)) {
            c6548fC = c6548fC2;
            m7496c(str, interfaceC11202h11, f92, null, i, z, i2, i3, null, c6548fC, i6 & 268435454, 512);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: hn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    Uv2.m7498d(str, interfaceC11202h11, f92, i, z, i2, i3, (InterfaceC1537XB) obj, Cg2.m1345r0(i4 | 1));
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: d0 */
    public static final AbstractC13206tI0 m7499d0(AbstractC13206tI0 abstractC13206tI0, InterfaceC1368Ud interfaceC1368Ud) {
        return (abstractC13206tI0.getAnnotations().isEmpty() && interfaceC1368Ud.isEmpty()) ? abstractC13206tI0 : abstractC13206tI0.mo6344v0().mo1476y0(AbstractC13019s81.m34091d0(abstractC13206tI0.mo361o0(), interfaceC1368Ud));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v22, types: [s00] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [XB, fC] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, k92] */
    /* renamed from: e */
    public static final void m7500e(final InterfaceC11202h11 interfaceC11202h11, C8380wd c8380wd, final Function1 function1, final boolean z, final Map map, final F92 f92, final int i, final int i2, final InterfaceC9033Hb0 interfaceC9033Hb0, final Function1 function12, final W62 w62, InterfaceC1537XB interfaceC1537XB, final int i3, final int i4) {
        int i5;
        int i6;
        ?? r7;
        C1401V9 c1401v9;
        Pair pair;
        V31 v31;
        V31 v312;
        ?? r19;
        Object c8311va;
        boolean z2;
        ?? r5;
        Object obj;
        Collection collection;
        int i7;
        final C8380wd c8380wd2 = c8380wd;
        Map map2 = map;
        ?? r4 = (C6548fC) interfaceC1537XB;
        r4.m29340a0(-2118572703);
        if ((i3 & 6) == 0) {
            i5 = (r4.m29349f(interfaceC11202h11) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= r4.m29349f(c8380wd2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= r4.m29353h(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= r4.m29351g(z) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= r4.m29353h(map2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= r4.m29349f(f92) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= r4.m29345d(i) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= r4.m29351g(true) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= r4.m29345d(i2) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= r4.m29345d(1) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (r4.m29353h(interfaceC9033Hb0) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= r4.m29353h(null) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= r4.m29353h(null) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= r4.m29353h(function12) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= (32768 & i4) == 0 ? r4.m29349f(w62) : r4.m29353h(w62) ? 16384 : 8192;
        }
        int i8 = i6;
        int i9 = i5;
        if (r4.m29327O(i9 & 1, ((i9 & 306783379) == 306783378 && (i8 & 9363) == 9362) ? false : true)) {
            boolean m34937A = AbstractC13426uh0.m34937A(c8380wd2);
            Z81 z81 = C1472WB.f16785a;
            if (m34937A) {
                r4.m29337Y(145641571);
                boolean z3 = (i9 & 112) == 32;
                Object m29325L = r4.m29325L();
                Object obj2 = m29325L;
                if (z3 || m29325L == z81) {
                    C11716k92 c11716k92 = new C11716k92(c8380wd2);
                    r4.m29358j0(c11716k92);
                    obj2 = c11716k92;
                }
                r4.m29367p(false);
                r7 = (C11716k92) obj2;
            } else {
                r4.m29337Y(145707228);
                r4.m29367p(false);
                r7 = 0;
            }
            if (AbstractC13426uh0.m34937A(c8380wd2)) {
                r4.m29337Y(145905443);
                boolean m29349f = ((i9 & 112) == 32) | r4.m29349f(r7);
                ?? m29325L2 = r4.m29325L();
                C1401V9 c1401v92 = m29325L2;
                if (m29349f || m29325L2 == z81) {
                    C1401V9 c1401v93 = new C1401V9(4, r7, c8380wd2);
                    r4.m29358j0(c1401v93);
                    c1401v92 = c1401v93;
                }
                c1401v9 = c1401v92;
                r4.m29367p(false);
            } else {
                r4.m29337Y(146002721);
                boolean z4 = (i9 & 112) == 32;
                Object m29325L3 = r4.m29325L();
                Object obj3 = m29325L3;
                if (z4 || m29325L3 == z81) {
                    C1399V7 c1399v7 = new C1399V7(c8380wd2, 21);
                    r4.m29358j0(c1399v7);
                    obj3 = c1399v7;
                }
                c1401v9 = (InterfaceC13254te0) obj3;
                r4.m29367p(false);
            }
            InterfaceC13254te0 interfaceC13254te0 = c1401v9;
            if (z) {
                if (map2 != null) {
                    Pair pair2 = AbstractC0041Ad.f368a;
                    if (!map2.isEmpty()) {
                        int length = c8380wd2.f59823b.length();
                        List list = c8380wd2.f59822a;
                        if (list != null) {
                            collection = new ArrayList(list.size());
                            int size = list.size();
                            int i10 = 0;
                            while (i10 < size) {
                                List list2 = list;
                                C8315vd c8315vd = (C8315vd) list.get(i10);
                                int i11 = size;
                                Object obj4 = c8315vd.f59219a;
                                int i12 = i10;
                                int i13 = c8315vd.f59221c;
                                int i14 = c8315vd.f59220b;
                                String str = c8315vd.f59222d;
                                if ((obj4 instanceof C12673q12) && "androidx.compose.foundation.text.inlineContent".equals(str) && AbstractC8449xd.m35811b(0, length, i14, i13)) {
                                    Object obj5 = c8315vd.f59219a;
                                    i7 = length;
                                    AbstractC10379bz0.m10863o(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                                    collection.add(new C8315vd(str, i14, i13, ((C12673q12) obj5).f55271a));
                                } else {
                                    i7 = length;
                                }
                                i10 = i12 + 1;
                                size = i11;
                                list = list2;
                                length = i7;
                            }
                        } else {
                            collection = C12994s00.f56619a;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = collection.size();
                        int i15 = 0;
                        List list3 = collection;
                        while (i15 < size2) {
                            C8315vd c8315vd2 = (C8315vd) list3.get(i15);
                            Object obj6 = c8315vd2.f59219a;
                            List list4 = list3;
                            int i16 = c8315vd2.f59221c;
                            int i17 = c8315vd2.f59220b;
                            C14284zw0 c14284zw0 = (C14284zw0) map2.get(obj6);
                            int i18 = size2;
                            if (c14284zw0 != null) {
                                arrayList.add(new C8315vd(c14284zw0.f62132a, i17, i16));
                                arrayList2.add(new C8315vd(c14284zw0.f62133b, i17, i16));
                            }
                            i15++;
                            map2 = map;
                            list3 = list4;
                            size2 = i18;
                        }
                        pair = new Pair(arrayList, arrayList2);
                        v31 = null;
                    }
                }
                pair = AbstractC0041Ad.f368a;
                v31 = null;
            } else {
                v31 = null;
                pair = new Pair(null, null);
            }
            List list5 = (List) pair.f51157a;
            List list6 = (List) pair.f51158b;
            if (z) {
                r4.m29337Y(146318828);
                ?? m29325L4 = r4.m29325L();
                C9433Ol1 c9433Ol1 = m29325L4;
                if (m29325L4 == z81) {
                    C9433Ol1 m31648I = AbstractC11621je0.m31648I(v31);
                    r4.m29358j0(m31648I);
                    c9433Ol1 = m31648I;
                }
                r4.m29367p(false);
                v312 = c9433Ol1;
            } else {
                r4.m29337Y(146406588);
                r4.m29367p(false);
                v312 = v31;
            }
            if (z) {
                r4.m29337Y(146499837);
                boolean m29349f2 = r4.m29349f(v312);
                Object m29325L5 = r4.m29325L();
                Object obj7 = m29325L5;
                if (m29349f2 || m29325L5 == z81) {
                    C2026cb c2026cb = new C2026cb(v312, 3);
                    r4.m29358j0(c2026cb);
                    obj7 = c2026cb;
                }
                r4.m29367p(false);
                r19 = (Function1) obj7;
            } else {
                r4.m29337Y(146571260);
                r4.m29367p(false);
                r19 = v31;
            }
            int i19 = (i9 >> 3) & 14;
            AbstractC7697mn.m32536a(c8380wd, f92, interfaceC9033Hb0, list5, r4, ((i9 >> 12) & 112) | i19 | ((i8 << 6) & 896));
            c8380wd2 = c8380wd;
            C8380wd c8380wd3 = (C8380wd) interfaceC13254te0.invoke();
            boolean m29353h = r4.m29353h(r7) | ((i9 & 896) == 256);
            Object m29325L6 = r4.m29325L();
            Object obj8 = m29325L6;
            if (m29353h || m29325L6 == z81) {
                C7492jn c7492jn = new C7492jn(r7, function1, 0);
                r4.m29358j0(c7492jn);
                obj8 = c7492jn;
            }
            Function1 function13 = (Function1) obj8;
            V31 v313 = v312;
            int i20 = 2;
            InterfaceC11202h11 m7519n0 = m7519n0(interfaceC11202h11, c8380wd3, f92, function13, i, true, i2, 1, interfaceC9033Hb0, list5, r19, null, function12, w62);
            if (z) {
                r4.m29337Y(147927697);
                boolean m29353h2 = r4.m29353h(r7);
                Object m29325L7 = r4.m29325L();
                Object obj9 = m29325L7;
                if (m29353h2 || m29325L7 == z81) {
                    C7557kn c7557kn = new C7557kn(r7, 1);
                    r4.m29358j0(c7557kn);
                    obj9 = c7557kn;
                }
                InterfaceC13254te0 interfaceC13254te02 = (InterfaceC13254te0) obj9;
                boolean m29349f3 = r4.m29349f(v313);
                Object m29325L8 = r4.m29325L();
                Object obj10 = m29325L8;
                if (m29349f3 || m29325L8 == z81) {
                    C1761ab c1761ab = new C1761ab(v313, i20);
                    r4.m29358j0(c1761ab);
                    obj10 = c1761ab;
                }
                c8311va = new C8311va(1, interfaceC13254te02, (InterfaceC13254te0) obj10);
                r4.m29367p(false);
            } else {
                r4.m29337Y(147750935);
                boolean m29353h3 = r4.m29353h(r7);
                Object m29325L9 = r4.m29325L();
                if (m29353h3 || m29325L9 == z81) {
                    r5 = 0;
                    C7557kn c7557kn2 = new C7557kn(r7, false ? 1 : 0);
                    r4.m29358j0(c7557kn2);
                    obj = c7557kn2;
                } else {
                    r5 = 0;
                    obj = m29325L9;
                }
                c8311va = new UO0((InterfaceC13254te0) obj, r5);
                r4.m29367p(r5);
            }
            int hashCode = Long.hashCode(r4.f44763T);
            InterfaceC13119sn1 m29361l = r4.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(r4, m7519n0);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            r4.m29344c0();
            if (r4.f44762S) {
                r4.m29359k(c1081qc);
            } else {
                r4.m29364m0();
            }
            C90.m1074Z(r4, c8311va, C1276TB.f14537f);
            C90.m1074Z(r4, m29361l, C1276TB.f14536e);
            C90.m1064P(r4, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(r4, C1276TB.f14539h);
            C90.m1074Z(r4, m34941E, C1276TB.f14535d);
            if (r7 == 0) {
                r4.m29337Y(-433557001);
                z2 = false;
            } else {
                z2 = false;
                r4.m29337Y(-291080374);
                r7.m31884a(r4, 0);
            }
            r4.m29367p(z2);
            if (list6 == null) {
                r4.m29337Y(-433506223);
            } else {
                r4.m29337Y(-433506222);
                AbstractC0041Ad.m235a(c8380wd2, list6, r4, i19);
            }
            r4.m29367p(z2);
            r4.m29367p(true);
        } else {
            r4.m29330R();
        }
        ND1 m29369r = r4.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: gn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    Uv2.m7500e(InterfaceC11202h11.this, c8380wd2, function1, z, map, f92, i, i2, interfaceC9033Hb0, function12, w62, (InterfaceC1537XB) obj11, Cg2.m1345r0(i3 | 1), Cg2.m1345r0(i4));
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [lk2] */
    /* renamed from: e0 */
    public static final AbstractC11967lk2 m7501e0(AbstractC13206tI0 abstractC13206tI0) {
        KU1 ku1;
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        if (mo6344v0 instanceof W80) {
            W80 w80 = (W80) mo6344v0;
            KU1 ku12 = w80.f16748b;
            if (!ku12.mo362r0().getParameters().isEmpty() && ku12.mo362r0().mo1043c() != null) {
                List parameters = ku12.mo362r0().getParameters();
                AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
                List list = parameters;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new IZ1((Eg2) it.next()));
                }
                ku12 = AbstractC12776qh2.m33646k0(ku12, arrayList, null, 2);
            }
            KU1 ku13 = w80.f16749c;
            if (!ku13.mo362r0().getParameters().isEmpty() && ku13.mo362r0().mo1043c() != null) {
                List parameters2 = ku13.mo362r0().getParameters();
                AbstractC10379bz0.m10864p(parameters2, "getParameters(...)");
                List list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new IZ1((Eg2) it2.next()));
                }
                ku13 = AbstractC12776qh2.m33646k0(ku13, arrayList2, null, 2);
            }
            ku1 = AbstractC11621je0.m31696y(ku12, ku13);
        } else {
            if (!(mo6344v0 instanceof KU1)) {
                throw new NoWhenBranchMatchedException();
            }
            KU1 ku14 = (KU1) mo6344v0;
            boolean isEmpty = ku14.mo362r0().getParameters().isEmpty();
            ku1 = ku14;
            if (!isEmpty) {
                InterfaceC8602zx mo1043c = ku14.mo362r0().mo1043c();
                ku1 = ku14;
                if (mo1043c != null) {
                    List parameters3 = ku14.mo362r0().getParameters();
                    AbstractC10379bz0.m10864p(parameters3, "getParameters(...)");
                    List list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new IZ1((Eg2) it3.next()));
                    }
                    ku1 = AbstractC12776qh2.m33646k0(ku14, arrayList3, null, 2);
                }
            }
        }
        return AbstractC11188gw2.m29875H(ku1, mo6344v0);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016d  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m7502f(final p000.InterfaceC11202h11 r36, p000.C13866xM0 r37, final p000.InterfaceC12947rk1 r38, final boolean r39, final p000.InterfaceC10083a90 r40, final boolean r41, final p000.C8083s9 r42, p000.InterfaceC7587l7 r43, p000.InterfaceC0719Kh r44, p000.InterfaceC7718n7 r45, p000.InterfaceC0573Ih r46, final kotlin.jvm.functions.Function1 r47, p000.InterfaceC1537XB r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1167
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Uv2.m7502f(h11, xM0, rk1, boolean, a90, boolean, s9, l7, Kh, n7, Ih, kotlin.jvm.functions.Function1, XB, int, int, int):void");
    }

    /* renamed from: f0 */
    public static LinkedHashSet m7503f0(C12352o41 c12352o41, Collection collection, Collection collection2, InterfaceC6464dx interfaceC6464dx, O10 o10, C8673Aj1 c8673Aj1, boolean z) {
        if (c12352o41 == null) {
            m7492a(12);
            throw null;
        }
        if (collection == null) {
            m7492a(13);
            throw null;
        }
        if (interfaceC6464dx == null) {
            m7492a(15);
            throw null;
        }
        if (o10 == null) {
            m7492a(16);
            throw null;
        }
        if (c8673Aj1 == null) {
            m7492a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c8673Aj1.m290h(c12352o41, collection, collection2, interfaceC6464dx, new C0356FR(o10, linkedHashSet, z));
        return linkedHashSet;
    }

    /* renamed from: g */
    public static final C11403iE1 m7504g(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new C11403iE1(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    /* renamed from: g0 */
    public static LinkedHashSet m7505g0(C12352o41 c12352o41, AbstractCollection abstractCollection, Collection collection, InterfaceC6464dx interfaceC6464dx, O10 o10, C8673Aj1 c8673Aj1) {
        if (c12352o41 == null) {
            m7492a(0);
            throw null;
        }
        if (interfaceC6464dx == null) {
            m7492a(3);
            throw null;
        }
        if (o10 == null) {
            m7492a(4);
            throw null;
        }
        if (c8673Aj1 != null) {
            return m7503f0(c12352o41, abstractCollection, collection, interfaceC6464dx, o10, c8673Aj1, false);
        }
        m7492a(5);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.InterfaceC0059At m7506h(p000.AbstractC13037sF0 r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Uv2.m7506h(sF0, boolean):At");
    }

    /* renamed from: h0 */
    public static LinkedHashSet m7507h0(C12352o41 c12352o41, Collection collection, AbstractCollection abstractCollection, UK0 uk0, O10 o10, C8673Aj1 c8673Aj1) {
        if (c12352o41 == null) {
            m7492a(6);
            throw null;
        }
        if (collection == null) {
            m7492a(7);
            throw null;
        }
        if (uk0 == null) {
            m7492a(9);
            throw null;
        }
        if (o10 == null) {
            m7492a(10);
            throw null;
        }
        if (c8673Aj1 != null) {
            return m7503f0(c12352o41, collection, abstractCollection, uk0, o10, c8673Aj1, true);
        }
        m7492a(11);
        throw null;
    }

    /* renamed from: i */
    public static final ArrayList m7508i(List list, InterfaceC13254te0 interfaceC13254te0) {
        C8661Ad1 c8661Ad1;
        if (!((Boolean) interfaceC13254te0.invoke()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC11440iX0 interfaceC11440iX0 = (InterfaceC11440iX0) list.get(i2);
            Object mo3081t = interfaceC11440iX0.mo3081t();
            AbstractC10379bz0.m10863o(mo3081t, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            C8585zg c8585zg = ((C13675w92) mo3081t).f59558a;
            C11716k92 c11716k92 = (C11716k92) c8585zg.f61926b;
            C8315vd c8315vd = (C8315vd) c8585zg.f61927c;
            C10738e92 c10738e92 = (C10738e92) c11716k92.f50665a.getValue();
            if (c10738e92 == null) {
                c8661Ad1 = new C8661Ad1(i, i, new C11227h92(0));
            } else {
                C8315vd m31883c = C11716k92.m31883c(c8315vd, c10738e92);
                if (m31883c == null) {
                    c8661Ad1 = new C8661Ad1(i, i, new C11227h92(1));
                } else {
                    C8808Cx0 m3496u0 = IK1.m3496u0(c10738e92.m29018i(m31883c.f59220b, m31883c.f59221c).m30345d());
                    c8661Ad1 = new C8661Ad1(m3496u0.f2322c - m3496u0.f2320a, m3496u0.f2323d - m3496u0.f2321b, new KN1(m3496u0, 10));
                }
            }
            int i3 = c8661Ad1.f373a;
            int i4 = c8661Ad1.f374b;
            arrayList.add(new Pair(interfaceC11440iX0.mo936P(Y51.m8394A(i3, i3, i4, i4)), (InterfaceC13254te0) c8661Ad1.f375c));
        }
        return arrayList;
    }

    /* renamed from: i0 */
    public static int m7509i0(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    /* renamed from: j */
    public static ArrayList m7510j(Object... objArr) {
        AbstractC10379bz0.m10865q(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C0850Mh(objArr, true));
    }

    /* renamed from: j0 */
    public static final void m7511j0(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "<this>");
        String mo8168i = xd0.mo8168i();
        if (mo8168i == null) {
            mo8168i = "<local class name not available>";
        }
        throw new SerializationException(AbstractC8323vk.m35203n("Serializer for class '", mo8168i, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    /* renamed from: k */
    public static List m7512k(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new C11521iz0(iArr, 0, iArr.length);
    }

    /* renamed from: k0 */
    public static final void m7513k0(TextPaint textPaint, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        textPaint.setAlpha(Math.round(f * 255));
    }

    /* renamed from: l */
    public static final IZ1 m7514l(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        return new IZ1(abstractC13206tI0);
    }

    /* renamed from: l0 */
    public static final String m7515l0(InterfaceC1537XB interfaceC1537XB, int i) {
        return ((Resources) ((C6548fC) interfaceC1537XB).m29357j(AbstractC1010P8.f11358c)).getString(i);
    }

    /* renamed from: m */
    public static int m7516m(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        AbstractC10379bz0.m10865q(arrayList, "<this>");
        int size2 = arrayList.size();
        if (size < 0) {
            throw new IllegalArgumentException(GD0.m2526h(size, "fromIndex (0) is greater than toIndex (", ")."));
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException(GD0.m2525g(size, "toIndex (", size2, ") is greater than size (", ")."));
        }
        int i = size - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            int m3133q = AbstractC0492HP.m3133q((Comparable) arrayList.get(i3), comparable);
            if (m3133q < 0) {
                i2 = i3 + 1;
            } else {
                if (m3133q <= 0) {
                    return i3;
                }
                i = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* renamed from: m0 */
    public static void m7517m0(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0572Ig.m3622B(viewGroup, z);
        } else if (f15874f) {
            try {
                AbstractC0572Ig.m3622B(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                f15874f = false;
            }
        }
    }

    /* renamed from: n */
    public static XO0 m7518n(XO0 xo0) {
        xo0.m8205l();
        xo0.f17637c = true;
        return xo0.f17636b > 0 ? xo0 : XO0.f17634d;
    }

    /* renamed from: n0 */
    public static final InterfaceC11202h11 m7519n0(InterfaceC11202h11 interfaceC11202h11, C8380wd c8380wd, F92 f92, Function1 function1, int i, boolean z, int i2, int i3, InterfaceC9033Hb0 interfaceC9033Hb0, List list, Function1 function12, InterfaceC0528Hz interfaceC0528Hz, Function1 function13, W62 w62) {
        return interfaceC11202h11.then(C10713e11.f43760a).then(new TextAnnotatedStringElement(c8380wd, f92, interfaceC9033Hb0, function1, i, z, i2, i3, list, function12, interfaceC0528Hz, w62, function13));
    }

    /* renamed from: o */
    public static final Set m7520o(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "<this>");
        if (aq1 instanceof InterfaceC1516Ws) {
            return ((InterfaceC1516Ws) aq1).mo538a();
        }
        HashSet hashSet = new HashSet(aq1.mo109e());
        int mo109e = aq1.mo109e();
        for (int i = 0; i < mo109e; i++) {
            hashSet.add(aq1.mo110f(i));
        }
        return hashSet;
    }

    /* renamed from: o0 */
    public static void m7521o0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* renamed from: p */
    public static int m7522p(ReactApplicationContext reactApplicationContext) {
        long j;
        int i;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) reactApplicationContext.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem;
        int i2 = 2011;
        if (j2 != -1) {
            if (j2 <= 805306368) {
                return C90.m1063O() <= 1 ? 2009 : 2010;
            }
            if (j2 > FileUtils.ONE_GB) {
                if (j2 <= 1610612736) {
                    if (C90.m1058J() < 1800000) {
                    }
                } else if (j2 > ConstsKt.LOADING_BG_COLOR) {
                    if (j2 <= 3221225472L) {
                        return 2014;
                    }
                    return j2 <= 5368709120L ? 2015 : 2016;
                }
                return 2013;
            }
            if (C90.m1058J() < 1300000) {
                return 2011;
            }
            return 2012;
        }
        ArrayList arrayList = new ArrayList();
        int m1063O = C90.m1063O();
        if (m1063O < 1) {
            i = -1;
            j = -1;
        } else if (m1063O == 1) {
            j = -1;
            i = 2008;
        } else {
            j = -1;
            i = m1063O <= 3 ? 2011 : 2012;
        }
        if (i != -1) {
            arrayList.add(Integer.valueOf(i));
        }
        long m1058J = C90.m1058J();
        int i3 = m1058J == j ? -1 : m1058J <= 528000 ? 2008 : m1058J <= 620000 ? 2009 : m1058J <= 1020000 ? 2010 : m1058J <= 1220000 ? 2011 : m1058J <= 1520000 ? 2012 : m1058J <= 2020000 ? 2013 : 2014;
        if (i3 != -1) {
            arrayList.add(Integer.valueOf(i3));
        }
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        ((ActivityManager) reactApplicationContext.getSystemService("activity")).getMemoryInfo(memoryInfo2);
        long j3 = memoryInfo2.totalMem;
        if (j3 <= 0) {
            i2 = -1;
        } else if (j3 <= 201326592) {
            i2 = 2008;
        } else if (j3 <= 304087040) {
            i2 = 2009;
        } else if (j3 <= 536870912) {
            i2 = 2010;
        } else if (j3 > FileUtils.ONE_GB) {
            i2 = j3 <= 1610612736 ? 2012 : j3 <= ConstsKt.LOADING_BG_COLOR ? 2013 : 2014;
        }
        if (i2 != -1) {
            arrayList.add(Integer.valueOf(i2));
        }
        if (arrayList.isEmpty()) {
            return -1;
        }
        Collections.sort(arrayList);
        if ((arrayList.size() & 1) == 1) {
            return ((Integer) arrayList.get(arrayList.size() / 2)).intValue();
        }
        int size = arrayList.size() / 2;
        int i4 = size - 1;
        return ((((Integer) arrayList.get(size)).intValue() - ((Integer) arrayList.get(i4)).intValue()) / 2) + ((Integer) arrayList.get(i4)).intValue();
    }

    /* renamed from: p0 */
    public static void m7523p0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* renamed from: q */
    public static int m7524q(long j) {
        int i = (int) j;
        Cg2.m1346s(j, "Out of range: %s", ((long) i) == j);
        return i;
    }

    /* renamed from: q0 */
    public static final void m7525q0(String str, XD0 xd0) {
        String sb;
        AbstractC10379bz0.m10865q(xd0, "baseClass");
        String str2 = "in the polymorphic scope of '" + xd0.mo8168i() + '\'';
        if (str == null) {
            sb = AbstractC9327Mm1.m4803j(FilenameUtils.EXTENSION_SEPARATOR, "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder m34593k = AbstractC13186t92.m34593k("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            AbstractC8323vk.m35210u(m34593k, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            m34593k.append(xd0.mo8168i());
            m34593k.append("' has to be sealed and '@Serializable'.");
            sb = m34593k.toString();
        }
        throw new SerializationException(sb);
    }

    /* renamed from: r */
    public static final AQ1[] m7526r(List list) {
        AQ1[] aq1Arr;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (aq1Arr = (AQ1[]) list.toArray(new AQ1[0])) == null) ? f15872d : aq1Arr;
    }

    /* renamed from: r0 */
    public static int[] m7527r0(Collection collection) {
        if (collection instanceof C11521iz0) {
            C11521iz0 c11521iz0 = (C11521iz0) collection;
            return Arrays.copyOfRange(c11521iz0.f49672a, c11521iz0.f49673b, c11521iz0.f49674c);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0039, code lost:
    
        if (p000.FD0.m2248d(((p000.C7471jS) r0).f50003B) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002b, code lost:
    
        if (p000.AbstractC0420GR.m2611m(r1, p000.EnumC7707mx.f52837e) == false) goto L16;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.AbstractC1194Rt m7528s(p000.AbstractC13037sF0 r4, boolean r5, java.lang.reflect.Field r6) {
        /*
            xF0 r0 = r4.mo2253u()
            zt1 r0 = r0.mo7883p()
            lM r1 = r0.mo521f()
            java.lang.String r2 = "getContainingDeclaration(...)"
            p000.AbstractC10379bz0.m10864p(r1, r2)
            boolean r2 = p000.AbstractC0420GR.m2610l(r1)
            r3 = 1
            if (r2 != 0) goto L19
            goto L3c
        L19:
            lM r1 = r1.mo521f()
            mx r2 = p000.EnumC7707mx.f52834b
            boolean r2 = p000.AbstractC0420GR.m2611m(r1, r2)
            if (r2 != 0) goto L2d
            mx r2 = p000.EnumC7707mx.f52837e
            boolean r1 = p000.AbstractC0420GR.m2611m(r1, r2)
            if (r1 == 0) goto L46
        L2d:
            boolean r1 = r0 instanceof p000.C7471jS
            if (r1 == 0) goto L3c
            jS r0 = (p000.C7471jS) r0
            su1 r0 = r0.f50003B
            boolean r0 = p000.FD0.m2248d(r0)
            if (r0 == 0) goto L3c
            goto L46
        L3c:
            int r0 = r6.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            if (r0 != 0) goto L86
        L46:
            java.lang.String r0 = "field"
            if (r5 == 0) goto L64
            boolean r5 = r4.mo7886s()
            if (r5 == 0) goto L5a
            Dt r5 = new Dt
            java.lang.Object r4 = m7472D(r4)
            r5.<init>(r6, r4)
            return r5
        L5a:
            Ft r4 = new Ft
            p000.AbstractC10379bz0.m10865q(r6, r0)
            r5 = 0
            r4.<init>(r6, r3, r5)
            return r4
        L64:
            boolean r5 = r4.mo7886s()
            if (r5 == 0) goto L78
            Ht r5 = new Ht
            boolean r0 = m7530t(r4)
            java.lang.Object r4 = m7472D(r4)
            r5.<init>(r6, r0, r4)
            return r5
        L78:
            Jt r5 = new Jt
            boolean r4 = m7530t(r4)
            p000.AbstractC10379bz0.m10865q(r6, r0)
            r0 = 0
            r5.<init>(r6, r4, r3, r0)
            return r5
        L86:
            xF0 r0 = r4.mo2253u()
            zt1 r0 = r0.mo7883p()
            Ud r0 = r0.getAnnotations()
            Rc0 r1 = p000.AbstractC11481il2.f47301a
            boolean r0 = r0.mo4981M(r1)
            r1 = 0
            if (r0 == 0) goto Lcb
            if (r5 == 0) goto Lb0
            boolean r4 = r4.mo7886s()
            if (r4 == 0) goto La9
            Et r4 = new Et
            r4.<init>(r6, r1)
            return r4
        La9:
            Ft r4 = new Ft
            r5 = 1
            r4.<init>(r6, r3, r5)
            return r4
        Lb0:
            boolean r5 = r4.mo7886s()
            if (r5 == 0) goto Lc0
            It r5 = new It
            boolean r4 = m7530t(r4)
            r5.<init>(r6, r4, r1)
            return r5
        Lc0:
            Jt r5 = new Jt
            boolean r4 = m7530t(r4)
            r0 = 1
            r5.<init>(r6, r4, r3, r0)
            return r5
        Lcb:
            if (r5 == 0) goto Ld4
            Ft r4 = new Ft
            r5 = 2
            r4.<init>(r6, r1, r5)
            return r4
        Ld4:
            Jt r5 = new Jt
            boolean r4 = m7530t(r4)
            r0 = 2
            r5.<init>(r6, r4, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Uv2.m7528s(sF0, boolean, java.lang.reflect.Field):Rt");
    }

    /* renamed from: s0 */
    public static final String m7529s0(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? "-Infinity" : "Infinity";
        }
        int max = Math.max(1, 0);
        float pow = (float) Math.pow(10.0f, max);
        float f2 = f * pow;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        float f3 = i / pow;
        return max > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }

    /* renamed from: t */
    public static final boolean m7530t(AbstractC13037sF0 abstractC13037sF0) {
        return !Ug2.m7392e(abstractC13037sF0.mo2253u().mo7883p().getType());
    }

    /* renamed from: u */
    public static final boolean m7531u(AbstractC13206tI0 abstractC13206tI0, InterfaceC11466ig2 interfaceC11466ig2, Set set) {
        boolean m7531u;
        if (AbstractC10379bz0.m10859k(abstractC13206tI0.mo362r0(), interfaceC11466ig2)) {
            return true;
        }
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        InterfaceC0063Ax interfaceC0063Ax = mo1043c instanceof InterfaceC0063Ax ? (InterfaceC0063Ax) mo1043c : null;
        List mo394i = interfaceC0063Ax != null ? interfaceC0063Ax.mo394i() : null;
        Iterable m34830z1 = AbstractC8207tz.m34830z1(abstractC13206tI0.mo360l0());
        if (!(m34830z1 instanceof Collection) || !((Collection) m34830z1).isEmpty()) {
            Iterator it = m34830z1.iterator();
            do {
                C0363FX c0363fx = (C0363FX) it;
                if (c0363fx.f4295b.hasNext()) {
                    C9018Gu0 c9018Gu0 = (C9018Gu0) c0363fx.next();
                    int i = c9018Gu0.f5343a;
                    Ig2 ig2 = (Ig2) c9018Gu0.f5344b;
                    Eg2 eg2 = mo394i != null ? (Eg2) AbstractC8207tz.m34798T0(i, mo394i) : null;
                    if ((eg2 == null || set == null || !set.contains(eg2)) && !ig2.mo3232c()) {
                        AbstractC13206tI0 mo3231b = ig2.mo3231b();
                        AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
                        m7531u = m7531u(mo3231b, interfaceC11466ig2, set);
                    } else {
                        m7531u = false;
                    }
                }
            } while (!m7531u);
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public static WritableArray m7532v(List list) {
        WritableArray createArray = Arguments.createArray();
        for (Object obj : list) {
            if (obj == null) {
                createArray.pushNull();
            } else if (obj instanceof String) {
                createArray.pushString((String) obj);
            } else if (obj instanceof Integer) {
                createArray.pushInt(((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                createArray.pushInt(((Long) obj).intValue());
            } else if (obj instanceof Double) {
                createArray.pushDouble(((Double) obj).doubleValue());
            } else if (obj instanceof Float) {
                createArray.pushDouble(((Float) obj).floatValue());
            } else if (obj instanceof Boolean) {
                createArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Map) {
                createArray.pushMap(m7533w((Map) obj));
            } else if (obj instanceof List) {
                createArray.pushArray(m7532v((List) obj));
            } else {
                createArray.pushString(obj.toString());
            }
        }
        return createArray;
    }

    /* renamed from: w */
    public static WritableMap m7533w(Map map) {
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                createMap.putNull(str);
            } else if (value instanceof String) {
                createMap.putString(str, (String) value);
            } else if (value instanceof Integer) {
                createMap.putInt(str, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                createMap.putLong(str, ((Long) value).longValue());
            } else if (value instanceof Double) {
                createMap.putDouble(str, ((Double) value).doubleValue());
            } else if (value instanceof Float) {
                createMap.putDouble(str, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                createMap.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Map) {
                createMap.putMap(str, m7533w((Map) value));
            } else if (value instanceof List) {
                createMap.putArray(str, m7532v((List) value));
            } else {
                createMap.putString(str, value.toString());
            }
        }
        return createMap;
    }

    /* renamed from: x */
    public static XO0 m7534x() {
        return new XO0(10);
    }

    /* renamed from: y */
    public static final IZ1 m7535y(AbstractC13206tI0 abstractC13206tI0, Rl2 rl2, Eg2 eg2) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        if ((eg2 != null ? eg2.mo1944s() : null) == rl2) {
            rl2 = Rl2.f13333c;
        }
        return new IZ1(abstractC13206tI0, rl2);
    }

    /* renamed from: z */
    public static final void m7536z(AbstractC13206tI0 abstractC13206tI0, KU1 ku1, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        if (mo1043c instanceof Eg2) {
            if (!AbstractC10379bz0.m10859k(abstractC13206tI0.mo362r0(), ku1.mo362r0())) {
                linkedHashSet.add(mo1043c);
                return;
            }
            for (AbstractC13206tI0 abstractC13206tI02 : ((Eg2) mo1043c).getUpperBounds()) {
                AbstractC10379bz0.m10862n(abstractC13206tI02);
                m7536z(abstractC13206tI02, ku1, linkedHashSet, set);
            }
            return;
        }
        InterfaceC8602zx mo1043c2 = abstractC13206tI0.mo362r0().mo1043c();
        InterfaceC0063Ax interfaceC0063Ax = mo1043c2 instanceof InterfaceC0063Ax ? (InterfaceC0063Ax) mo1043c2 : null;
        List mo394i = interfaceC0063Ax != null ? interfaceC0063Ax.mo394i() : null;
        int i = 0;
        for (Ig2 ig2 : abstractC13206tI0.mo360l0()) {
            int i2 = i + 1;
            Eg2 eg2 = mo394i != null ? (Eg2) AbstractC8207tz.m34798T0(i, mo394i) : null;
            if ((eg2 == null || set == null || !set.contains(eg2)) && !ig2.mo3232c() && !AbstractC8207tz.m34790L0(linkedHashSet, ig2.mo3231b().mo362r0().mo1043c()) && !AbstractC10379bz0.m10859k(ig2.mo3231b().mo362r0(), ku1.mo362r0())) {
                AbstractC13206tI0 mo3231b = ig2.mo3231b();
                AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
                m7536z(mo3231b, ku1, linkedHashSet, set);
            }
            i = i2;
        }
    }

    /* renamed from: F */
    public abstract void mo7299F(KU0 ku0, float f, float f2);

    /* renamed from: K */
    public Matrix m7537K(Matrix matrix, Rect rect, int i, int i2, float f, float f2) {
        mo7303L(matrix, rect, i, i2, f, f2, rect.width() / i, rect.height() / i2);
        return matrix;
    }

    /* renamed from: L */
    public abstract void mo7303L(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4);
}
