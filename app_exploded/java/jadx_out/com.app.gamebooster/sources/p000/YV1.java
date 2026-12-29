package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class YV1 {

    /* renamed from: a */
    public static final float f18598a = AbstractC10460cW1.f22568d;

    /* renamed from: b */
    public static final float f18599b;

    static {
        float f = AbstractC10460cW1.f22567c;
        f18599b = f;
        AbstractC12937rh0.m33908b(f, AbstractC10460cW1.f22566b);
        float f2 = AbstractC10460cW1.f22565a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0179 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0138  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8628a(float r23, kotlin.jvm.functions.Function1 r24, p000.InterfaceC11202h11 r25, boolean r26, p000.PV1 r27, p000.InterfaceC13004s31 r28, int r29, p000.C8352wB r30, p000.C8352wB r31, p000.C1986bz r32, p000.InterfaceC1537XB r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YV1.m8628a(float, kotlin.jvm.functions.Function1, h11, boolean, PV1, s31, int, wB, wB, bz, XB, int, int):void");
    }

    /* renamed from: b */
    public static final void m8629b(C10297bW1 c10297bW1, InterfaceC11202h11 interfaceC11202h11, boolean z, PV1 pv1, InterfaceC13004s31 interfaceC13004s31, C8352wB c8352wB, C8352wB c8352wB2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        int i3;
        PV1 m6400a;
        PV1 pv12;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1303883986);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(c10297bW1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29351g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29349f(interfaceC13004s31) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= c6548fC.m29353h(c8352wB2) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            pv12 = pv1;
        } else {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                int i4 = RV1.f13161a;
                i3 = i2 & (-7169);
                m6400a = RV1.m6400a(c6548fC);
            } else {
                c6548fC.m29330R();
                i3 = i2 & (-7169);
                m6400a = pv1;
            }
            c6548fC.m29368q();
            if (c10297bW1.f21835a < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            int i5 = i3 >> 3;
            m8630c(interfaceC11202h11, c10297bW1, z, interfaceC13004s31, c8352wB, c8352wB2, c6548fC, (i3 & 896) | (i5 & 14) | ((i3 << 3) & 112) | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
            pv12 = m6400a;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1057Pr(c10297bW1, interfaceC11202h11, z, pv12, interfaceC13004s31, c8352wB, c8352wB2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.lang.Object, wB] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.Object, wB] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r9v6, types: [Q32] */
    /* renamed from: c */
    public static final void m8630c(InterfaceC11202h11 interfaceC11202h11, C10297bW1 c10297bW1, boolean z, InterfaceC13004s31 interfaceC13004s31, C8352wB c8352wB, C8352wB c8352wB2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C10713e11 c10713e11;
        boolean z2;
        C10297bW1 c10297bW12 = c10297bW1;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1390990089);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c10297bW12) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29351g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29349f(interfaceC13004s31) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29353h(c8352wB2) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i3 = i2;
        if ((74899 & i3) == 74898 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            c10297bW12.f21841g = c6548fC.m29357j(AbstractC1277TC.f14557n) == EnumC10270bJ0.f21743b;
            C10713e11 c10713e112 = C10713e11.f43760a;
            if (z) {
                XV1 xv1 = new XV1(c10297bW12, null);
                C9279Lp1 c9279Lp1 = S32.f13612a;
                c10713e11 = new Q32(c10297bW12, interfaceC13004s31, new R32(xv1), 4);
            } else {
                c10713e11 = c10713e112;
            }
            EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
            boolean z3 = c10297bW12.f21841g;
            boolean booleanValue = ((Boolean) c10297bW12.f21844j.getValue()).booleanValue();
            boolean m29353h = c6548fC.m29353h(c10297bW12);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29353h || m29325L == z81) {
                m29325L = new WV1(c10297bW12, null);
                c6548fC.m29358j0(m29325L);
            }
            C8177tW c8177tW = new C8177tW(c10297bW1, z, interfaceC13004s31, booleanValue, AbstractC8307vW.f59088a, (InterfaceC9040He0) m29325L, z3);
            c10297bW12 = c10297bW1;
            D02 d02 = AbstractC9726Tx0.f15097a;
            InterfaceC11202h11 then = NP1.m4973c(AbstractC1783b.m9431j(interfaceC11202h11.then(C13810x01.f60064a), f18599b, f18598a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12), false, new C11201h10(z, c10297bW12, 1)).then(AbstractC7445j3.f49726b);
            final float m4181h = c10297bW12.f21837c.m4181h();
            C1986bz c1986bz = c10297bW12.f21836b;
            final C1986bz c1986bz2 = new C1986bz(c1986bz.f22177a, c1986bz.f22178b);
            final int i4 = c10297bW12.f21835a;
            InterfaceC11202h11 then2 = IK1.m3477b0(NP1.m4973c(then, true, new Function1() { // from class: Ts1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Float valueOf = Float.valueOf(m4181h);
                    C1986bz c1986bz3 = c1986bz2;
                    C9123Is1 c9123Is1 = new C9123Is1(((Number) C10987fk0.m29593u(valueOf, c1986bz3)).floatValue(), i4, c1986bz3);
                    InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
                    XP1 xp1 = UP1.f15411c;
                    InterfaceC12711qF0 interfaceC12711qF0 = WP1.f16935a[1];
                    ((YP1) obj).mo100a(xp1, c9123Is1);
                    return Ti2.f14964a;
                }
            }), z, interfaceC13004s31).then(c10713e11).then(c8177tW);
            boolean m29353h2 = c6548fC.m29353h(c10297bW12);
            Object m29325L2 = c6548fC.m29325L();
            if (m29353h2 || m29325L2 == z81) {
                m29325L2 = new UO0(c10297bW12, 1);
                c6548fC.m29358j0(m29325L2);
            }
            InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) m29325L2;
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, then2);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, interfaceC12255nX0, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab3);
            }
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            InterfaceC11202h11 m9442u = AbstractC1783b.m9442u(AbstractC0492HP.m3101E(c10713e112, QV1.f12504a), C14046yV0.f61204o, false);
            boolean m29353h3 = c6548fC.m29353h(c10297bW12);
            Object m29325L3 = c6548fC.m29325L();
            if (m29353h3 || m29325L3 == z81) {
                z2 = false;
                m29325L3 = new TV1(c10297bW12, 0 == true ? 1 : 0);
                c6548fC.m29358j0(m29325L3);
            } else {
                z2 = false;
            }
            InterfaceC11202h11 m2165o0 = FB1.m2165o0(m9442u, (Function1) m29325L3);
            C0250Dn c0250Dn = C14046yV0.f61191b;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(z2, c0250Dn);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m2165o0);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode2))) {
                AbstractC0804Lz.m4602s(hashCode2, c6548fC, hashCode2, c0039Ab3);
            }
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            int i5 = (i3 >> 3) & 14;
            c8352wB.invoke(c10297bW12, c6548fC, Integer.valueOf(((i3 >> 9) & 112) | i5));
            c6548fC.m29367p(true);
            InterfaceC11202h11 m3101E = AbstractC0492HP.m3101E(c10713e112, QV1.f12505b);
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode3 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l3 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC, m3101E);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d2, c0039Ab);
            C90.m1074Z(c6548fC, m29361l3, c0039Ab2);
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode3))) {
                AbstractC0804Lz.m4602s(hashCode3, c6548fC, hashCode3, c0039Ab3);
            }
            C90.m1074Z(c6548fC, m34941E3, c0039Ab4);
            c8352wB2.invoke(c10297bW12, c6548fC, Integer.valueOf(i5 | ((i3 >> 12) & 112)));
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new VV1(interfaceC11202h11, c10297bW12, z, interfaceC13004s31, c8352wB, c8352wB2, i);
        }
    }

    /* renamed from: d */
    public static final float m8631d(float f, float[] fArr, float f2, float f3) {
        Float valueOf;
        if (fArr.length == 0) {
            valueOf = null;
        } else {
            float f4 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                valueOf = Float.valueOf(f4);
            } else {
                float abs = Math.abs(AbstractC6490eM.m29056a0(f2, f3, f4) - f);
                C8700Ax0 it = new C8754Bx0(1, length, 1).iterator();
                while (it.f700c) {
                    float f5 = fArr[it.nextInt()];
                    float abs2 = Math.abs(AbstractC6490eM.m29056a0(f2, f3, f5) - f);
                    if (Float.compare(abs, abs2) > 0) {
                        f4 = f5;
                        abs = abs2;
                    }
                }
                valueOf = Float.valueOf(f4);
            }
        }
        return valueOf != null ? AbstractC6490eM.m29056a0(f2, f3, valueOf.floatValue()) : f;
    }
}
