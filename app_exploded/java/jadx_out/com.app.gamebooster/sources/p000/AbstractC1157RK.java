package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* renamed from: RK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1157RK {

    /* renamed from: a */
    public static final C13273tk1 f13043a;

    /* renamed from: b */
    public static final float f13044b = 16;

    static {
        float f = 24;
        f13043a = H02.m2932d(f, 10, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8);
    }

    /* renamed from: a */
    public static final void m6340a(Long l, Function1 function1, AbstractC6657gt abstractC6657gt, C8754Bx0 c8754Bx0, C1946bL c1946bL, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk, InterfaceC1537XB interfaceC1537XB, int i) {
        Object c0827mk;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(643325609);
        int i2 = i | (c6548fC.m29349f(l) ? 4 : 2) | (c6548fC.m29353h(function1) ? 32 : 16) | (c6548fC.m29353h(abstractC6657gt) ? 256 : 128) | (c6548fC.m29353h(c8754Bx0) ? 2048 : 1024) | (c6548fC.m29349f(c1946bL) ? 16384 : 8192) | (c6548fC.m29349f(interfaceC11588jP1) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC.m29349f(c1285tk) ? 1048576 : 524288);
        if ((599187 & i2) == 599186 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            Locale m10798t = AbstractC10369bv2.m10798t(c6548fC);
            boolean m29349f = c6548fC.m29349f(m10798t);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29349f || m29325L == z81) {
                ((C6722ht) abstractC6657gt).getClass();
                String localizedDateTimePattern = DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(m10798t), m10798t);
                Pattern compile = Pattern.compile("[^dMy/\\-.]");
                AbstractC10379bz0.m10864p(compile, "compile(...)");
                AbstractC10379bz0.m10865q(localizedDateTimePattern, "input");
                String replaceAll = compile.matcher(localizedDateTimePattern).replaceAll("");
                AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
                Pattern compile2 = Pattern.compile("d{1,2}");
                AbstractC10379bz0.m10864p(compile2, "compile(...)");
                String replaceAll2 = compile2.matcher(replaceAll).replaceAll("dd");
                AbstractC10379bz0.m10864p(replaceAll2, "replaceAll(...)");
                Pattern compile3 = Pattern.compile("M{1,2}");
                AbstractC10379bz0.m10864p(compile3, "compile(...)");
                String replaceAll3 = compile3.matcher(replaceAll2).replaceAll("MM");
                AbstractC10379bz0.m10864p(replaceAll3, "replaceAll(...)");
                Pattern compile4 = Pattern.compile("y{1,4}");
                AbstractC10379bz0.m10864p(compile4, "compile(...)");
                String replaceAll4 = compile4.matcher(replaceAll3).replaceAll("yyyy");
                AbstractC10379bz0.m10864p(replaceAll4, "replaceAll(...)");
                String m35607S0 = AbstractC13814x12.m35607S0(E12.m1732s0(replaceAll4, "My", "M/y"), ".");
                Pattern compile5 = Pattern.compile("[/\\-.]");
                AbstractC10379bz0.m10864p(compile5, "compile(...)");
                Matcher matcher = compile5.matcher(m35607S0);
                AbstractC10379bz0.m10864p(matcher, "matcher(...)");
                C13071sW0 c13071sW0 = !matcher.find(0) ? null : new C13071sW0(matcher, m35607S0);
                AbstractC10379bz0.m10862n(c13071sW0);
                C12418oW0 m33829a = c13071sW0.f57041c.m33829a(0);
                AbstractC10379bz0.m10862n(m33829a);
                int i3 = m33829a.f54035b.f62137a;
                String substring = m35607S0.substring(i3, i3 + 1);
                AbstractC10379bz0.m10864p(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                c0827mk = new C0827MK(m35607S0, substring.charAt(0));
                c6548fC.m29358j0(c0827mk);
            } else {
                c0827mk = m29325L;
            }
            C0827MK c0827mk2 = (C0827MK) c0827mk;
            String m4019N = AbstractC0677K8.m4019N(c6548fC, 2131951959);
            String m4019N2 = AbstractC0677K8.m4019N(c6548fC, 2131951961);
            String m4019N3 = AbstractC0677K8.m4019N(c6548fC, 2131951960);
            boolean m29349f2 = c6548fC.m29349f(c0827mk2) | ((57344 & i2) == 16384);
            Object m29325L2 = c6548fC.m29325L();
            if (m29349f2 || m29325L2 == z81) {
                C1222SK c1222sk = new C1222SK(c8754Bx0, interfaceC11588jP1, c0827mk2, c1946bL, m4019N, m4019N2, m4019N3);
                c6548fC.m29358j0(c1222sk);
                m29325L2 = c1222sk;
            }
            C1222SK c1222sk2 = (C1222SK) m29325L2;
            String upperCase = c0827mk2.f9285a.toUpperCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            String m4019N4 = AbstractC0677K8.m4019N(c6548fC, 2131951962);
            InterfaceC11202h11 m2908G = H02.m2908G(AbstractC1783b.m9425d(C10713e11.f43760a, 1.0f), f13043a);
            c1222sk2.getClass();
            int i4 = i2 << 3;
            m6341b(m2908G, l, function1, abstractC6657gt, FB1.m2174x0(-1819015125, new C1931b7(4, m4019N4, upperCase), c6548fC), FB1.m2174x0(-564233108, new C0891NK(upperCase, 0), c6548fC), c1222sk2, c0827mk2, m10798t, c1285tk, c6548fC, (i4 & 7168) | (i4 & 112) | 1794054 | (i4 & 896), (i2 >> 18) & 14);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0956OK(l, function1, abstractC6657gt, c8754Bx0, c1946bL, interfaceC11588jP1, c1285tk, i);
        }
    }

    /* renamed from: b */
    public static final void m6341b(InterfaceC11202h11 interfaceC11202h11, Long l, Function1 function1, AbstractC6657gt abstractC6657gt, C8352wB c8352wB, C8352wB c8352wB2, C1222SK c1222sk, C0827MK c0827mk, Locale locale, C1285TK c1285tk, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        Function1 function12;
        int i4;
        int i5;
        int i6;
        V31 v31;
        int i7;
        int i8;
        C6548fC c6548fC;
        C0827MK c0827mk2;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-857008589);
        if ((i & 6) == 0) {
            i3 = (c6548fC2.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c6548fC2.m29349f(l) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function12 = function1;
            i3 |= c6548fC2.m29353h(function12) ? 256 : 128;
        } else {
            function12 = function1;
        }
        if ((i & 3072) == 0) {
            i3 |= c6548fC2.m29353h(abstractC6657gt) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c6548fC2.m29353h(c8352wB) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= c6548fC2.m29353h(c8352wB2) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i & 1572864) == 0) {
            i3 |= c6548fC2.m29345d(0) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= c6548fC2.m29349f(c1222sk) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= c6548fC2.m29349f(c0827mk) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c6548fC2.m29353h(locale) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c6548fC2.m29349f(c1285tk) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 3) == 2 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            c0827mk2 = c0827mk;
        } else {
            V31 v312 = (V31) C90.m1072X(new Object[0], null, C1081QC.f12293A, c6548fC2, 3072, 6);
            Object[] objArr = new Object[0];
            int i9 = 234881024 & i3;
            boolean m29353h = ((i3 & 112) == 32) | c6548fC2.m29353h(abstractC6657gt) | (i9 == 67108864) | c6548fC2.m29353h(locale);
            Object m29325L = c6548fC2.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29353h || m29325L == z81) {
                i5 = i9;
                i6 = i3;
                C1205S3 c1205s3 = new C1205S3(l, abstractC6657gt, c0827mk, locale, 2);
                c6548fC2.m29358j0(c1205s3);
                m29325L = c1205s3;
            } else {
                i6 = i3;
                i5 = i9;
            }
            V31 v313 = (V31) C90.m1072X(Arrays.copyOf(objArr, 0), new PH1(new C0546IG(18, (byte) 0), new C13855xG1(0)), (InterfaceC13254te0) m29325L, c6548fC2, 0, 0);
            B82 b82 = (B82) v313.getValue();
            boolean m29349f = (i5 == 67108864) | c6548fC2.m29349f(v313) | c6548fC2.m29349f(v312) | ((i6 & 896) == 256) | c6548fC2.m29353h(abstractC6657gt) | ((29360128 & i6) == 8388608) | ((3670016 & i6) == 1048576) | c6548fC2.m29353h(locale);
            Object m29325L2 = c6548fC2.m29325L();
            if (m29349f || m29325L2 == z81) {
                Function1 function13 = function12;
                v31 = v312;
                i7 = 3;
                i8 = i6;
                c6548fC = c6548fC2;
                c0827mk2 = c0827mk;
                C1022PK c1022pk = new C1022PK(c0827mk2, v31, function13, abstractC6657gt, c1222sk, locale, v313);
                c6548fC.m29358j0(c1022pk);
                m29325L2 = c1022pk;
            } else {
                c6548fC = c6548fC2;
                i8 = i6;
                v31 = v312;
                i7 = 3;
                c0827mk2 = c0827mk;
            }
            Function1 function14 = (Function1) m29325L2;
            InterfaceC11202h11 m2913L = H02.m2913L(interfaceC11202h11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, !AbstractC13814x12.m35599K0((CharSequence) v31.getValue()) ? 0 : f13044b, 7);
            boolean m29349f2 = c6548fC.m29349f(v31);
            Object m29325L3 = c6548fC.m29325L();
            if (m29349f2 || m29325L3 == z81) {
                m29325L3 = new C8150t7(v31, 16);
                c6548fC.m29358j0(m29325L3);
            }
            C6548fC c6548fC3 = c6548fC;
            AbstractC9101Ih1.m3649a(b82, function14, NP1.m4973c(m2913L, false, (Function1) m29325L3), false, null, c8352wB, c8352wB2, FB1.m2174x0(-591991974, new C6610g9(v31, 1), c6548fC), !AbstractC13814x12.m35599K0((CharSequence) v31.getValue()), new C1350UL(c0827mk2), new DG0(0, i7, 7, 113), null, true, 0, 0, null, c1285tk.f14652y, c6548fC3, (i8 << 6) & 33030144);
            c6548fC2 = c6548fC3;
        }
        ND1 m29369r = c6548fC2.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1089QK(interfaceC11202h11, l, function1, abstractC6657gt, c8352wB, c8352wB2, c1222sk, c0827mk2, locale, c1285tk, i, i2);
        }
    }
}
