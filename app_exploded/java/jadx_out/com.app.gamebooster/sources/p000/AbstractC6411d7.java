package p000;

import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: d7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6411d7 {

    /* renamed from: a */
    public static final float f43092a = 280;

    /* renamed from: b */
    public static final float f43093b = 560;

    /* renamed from: c */
    public static final float f43094c = 8;

    /* renamed from: d */
    public static final float f43095d = 12;

    /* renamed from: e */
    public static final C13273tk1 f43096e;

    /* renamed from: f */
    public static final C13273tk1 f43097f;

    /* renamed from: g */
    public static final C13273tk1 f43098g;

    static {
        float f = 24;
        f43096e = new C13273tk1(f, f, f, f);
        float f2 = 16;
        H02.m2932d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, 7);
        f43097f = H02.m2932d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, 7);
        f43098g = H02.m2932d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, 7);
    }

    /* renamed from: a */
    public static final void m28726a(C8352wB c8352wB, InterfaceC11202h11 interfaceC11202h11, Function2 function2, Function2 function22, AS1 as1, long j, float f, long j2, long j3, long j4, long j5, InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC11202h11 interfaceC11202h112;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1522575799);
        int i2 = i | 48 | (c6548fC.m29353h(null) ? 256 : 128) | (c6548fC.m29353h(function2) ? 2048 : 1024) | (c6548fC.m29353h(function22) ? 16384 : 8192) | (c6548fC.m29349f(as1) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC.m29347e(j) ? 1048576 : 524288) | (c6548fC.m29343c(f) ? 8388608 : 4194304) | (c6548fC.m29347e(j2) ? 67108864 : 33554432) | (c6548fC.m29347e(j3) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456);
        int i3 = (c6548fC.m29347e(j4) ? (char) 4 : (char) 2) | (c6548fC.m29347e(j5) ? ' ' : (char) 16);
        if ((306783379 & i2) == 306783378 && (i3 & 19) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
        } else {
            C8352wB m2174x0 = FB1.m2174x0(-2126308228, new C1208S6(function2, function22, j3, j4, j5, j2, c8352wB), c6548fC);
            int i4 = i2 >> 12;
            int i5 = ((i2 >> 9) & 57344) | (i4 & 896) | (i4 & 112) | 12582918;
            C10713e11 c10713e11 = C10713e11.f43760a;
            G32.m2477a(c10713e11, as1, j, f, m2174x0, c6548fC, i5);
            interfaceC11202h112 = c10713e11;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1271T6(c8352wB, interfaceC11202h112, function2, function22, as1, j, f, j2, j3, j4, j5, i);
        }
    }

    /* renamed from: b */
    public static final void m28727b(float f, float f2, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(586821353);
        if ((i & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = new C1398V6(f, f2);
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) m29325L;
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, C10713e11.f43760a);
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
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c8352wB.invoke(c6548fC, 6);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1467W6(f, f2, c8352wB, i);
        }
    }

    /* renamed from: c */
    public static final void m28728c(InterfaceC13254te0 interfaceC13254te0, C8352wB c8352wB, InterfaceC11202h11 interfaceC11202h11, Function2 function2, Function2 function22, Function2 function23, AS1 as1, long j, long j2, long j3, long j4, float f, C0164CT c0164ct, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        C8352wB c8352wB2;
        Function2 function24;
        int i4;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-919826268);
        if ((i & 6) == 0) {
            i3 = (c6548fC.m29353h(interfaceC13254te0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            c8352wB2 = c8352wB;
            i3 |= c6548fC.m29353h(c8352wB2) ? 32 : 16;
        } else {
            c8352wB2 = c8352wB;
        }
        if ((i & 384) == 0) {
            i3 |= c6548fC.m29349f(interfaceC11202h11) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function24 = function2;
            i3 |= c6548fC.m29353h(function24) ? 2048 : 1024;
        } else {
            function24 = function2;
        }
        if ((i & 24576) == 0) {
            i3 |= c6548fC.m29353h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= c6548fC.m29353h(function22) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i & 1572864) == 0) {
            i3 |= c6548fC.m29353h(function23) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= c6548fC.m29349f(as1) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= c6548fC.m29347e(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c6548fC.m29347e(j2) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c6548fC.m29347e(j3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c6548fC.m29347e(j4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= c6548fC.m29343c(f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= c6548fC.m29349f(c0164ct) ? 2048 : 1024;
        }
        int i5 = i4;
        if ((i3 & 306783379) == 306783378 && (i5 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            m28729d(interfaceC13254te0, interfaceC11202h11, c0164ct, FB1.m2174x0(-1852840226, new C1596Y6(function22, function23, as1, j, f, j2, j3, j4, function24, c8352wB2), c6548fC), c6548fC, (i3 & 14) | 3072 | ((i3 >> 3) & 112) | ((i5 >> 3) & 896));
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1663Z6(interfaceC13254te0, c8352wB, interfaceC11202h11, function2, function22, function23, as1, j, j2, j3, j4, f, c0164ct, i, i2);
        }
    }

    /* renamed from: d */
    public static final void m28729d(InterfaceC13254te0 interfaceC13254te0, InterfaceC11202h11 interfaceC11202h11, C0164CT c0164ct, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        InterfaceC13254te0 interfaceC13254te02;
        C0164CT c0164ct2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1922902937);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(interfaceC13254te0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(c0164ct) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            interfaceC13254te02 = interfaceC13254te0;
            c0164ct2 = c0164ct;
        } else {
            interfaceC13254te02 = interfaceC13254te0;
            c0164ct2 = c0164ct;
            U51.m7243b(interfaceC13254te02, c0164ct2, FB1.m2174x0(905289008, new C1931b7(0, interfaceC11202h11, c8352wB), c6548fC), c6548fC, (i2 & 14) | 384 | ((i2 >> 3) & 112), 0);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1995c7(interfaceC13254te02, interfaceC11202h11, c0164ct2, c8352wB, i);
        }
    }
}
