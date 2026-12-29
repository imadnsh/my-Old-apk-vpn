package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.C1848C;
import kotlin.jvm.functions.Function1;

/* renamed from: p42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12519p42 {

    /* renamed from: a */
    public static final float f54554a;

    /* renamed from: b */
    public static final float f54555b;

    /* renamed from: c */
    public static final float f54556c;

    /* renamed from: d */
    public static final float f54557d;

    /* renamed from: e */
    public static final float f54558e;

    /* renamed from: f */
    public static final NW1 f54559f;

    /* renamed from: g */
    public static final C11952lf2 f54560g;

    static {
        float f = AbstractC12682q42.f55300b;
        f54554a = f;
        f54555b = AbstractC12682q42.f55305g;
        f54556c = AbstractC12682q42.f55304f;
        float f2 = AbstractC12682q42.f55302d;
        f54557d = f2;
        f54558e = (f2 - f) / 2;
        f54559f = new NW1();
        f54560g = new C11952lf2(100, (InterfaceC0905NY) null, 6);
    }

    /* renamed from: a */
    public static final void m33138a(boolean z, Function1 function1, InterfaceC11202h11 interfaceC11202h11, boolean z2, C11701k42 c11701k42, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        InterfaceC11202h11 interfaceC11202h112;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1580463220);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29351g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= c6548fC.m29351g(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= c6548fC.m29349f(c11701k42) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i4 = i3 | 1572864;
        if ((599187 & i4) == 599186 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            c6548fC.m29332T();
            if ((i & 1) != 0 && !c6548fC.m29376y()) {
                c6548fC.m29330R();
            }
            c6548fC.m29368q();
            c6548fC.m29337Y(783532531);
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = AbstractC8323vk.m35193d(c6548fC);
            }
            InterfaceC13004s31 interfaceC13004s31 = (InterfaceC13004s31) m29325L;
            c6548fC.m29367p(false);
            if (function1 != null) {
                D02 d02 = AbstractC9726Tx0.f15097a;
                interfaceC11202h112 = AbstractC11621je0.m31665Z(C13810x01.f60064a, z, interfaceC13004s31, z2, new C12720qJ1(2), function1);
            } else {
                interfaceC11202h112 = C10713e11.f43760a;
            }
            InterfaceC11202h11 m9430i = AbstractC1783b.m9430i(AbstractC1783b.m9441t(interfaceC11202h11.then(interfaceC11202h112), 2), f54556c, f54557d);
            float f = AbstractC12682q42.f55299a;
            int i5 = i4 << 3;
            int i6 = i4 >> 6;
            m33139b(m9430i, z, z2, c11701k42, interfaceC13004s31, AbstractC11107gT1.m29776a(c6548fC, 5), c6548fC, (i5 & 112) | (i6 & 896) | (i6 & 7168) | (i5 & 57344));
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12190n42(z, function1, interfaceC11202h11, z2, c11701k42, i);
        }
    }

    /* renamed from: b */
    public static final void m33139b(InterfaceC11202h11 interfaceC11202h11, boolean z, boolean z2, C11701k42 c11701k42, InterfaceC9672Sx0 interfaceC9672Sx0, AS1 as1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1594099146);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29351g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29351g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29349f(c11701k42) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29353h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29349f(interfaceC9672Sx0) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= c6548fC.m29349f(as1) ? 1048576 : 524288;
        }
        if ((i2 & 599187) == 599186 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            long j = z2 ? z ? c11701k42.f50578b : c11701k42.f50582f : z ? c11701k42.f50586j : c11701k42.f50590n;
            long j2 = z2 ? z ? c11701k42.f50577a : c11701k42.f50581e : z ? c11701k42.f50585i : c11701k42.f50589m;
            float f = AbstractC12682q42.f55299a;
            AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC, 5);
            InterfaceC11202h11 m2901z = AbstractC9028Gz0.m2901z(AbstractC1676ZI.m8929h(interfaceC11202h11, AbstractC12682q42.f55303e, z2 ? z ? c11701k42.f50579c : c11701k42.f50583g : z ? c11701k42.f50587k : c11701k42.f50591o, m29776a), j, m29776a);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m2901z);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m10735d, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab3);
            }
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            InterfaceC11202h11 m2901z2 = AbstractC9028Gz0.m2901z(AbstractC9180Ju0.m3926a(TA1.f14520b.m6959e(C14046yV0.f61194e).then(new C13407ua2(interfaceC9672Sx0, z)), interfaceC9672Sx0, AbstractC11576jJ1.m31480a(AbstractC12682q42.f55301c / 2, c6548fC, 54, 4)), j2, as1);
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, C14046yV0.f61195f);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m2901z2);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d2, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode2))) {
                AbstractC0804Lz.m4602s(hashCode2, c6548fC, hashCode2, c0039Ab3);
            }
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            c6548fC.m29337Y(1163457794);
            c6548fC.m29367p(false);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12353o42(interfaceC11202h11, z, z2, c11701k42, interfaceC9672Sx0, as1, i);
        }
    }
}
