package p000;

import androidx.media3.common.C1848C;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: en */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6519en {

    /* renamed from: a */
    public static final /* synthetic */ int f44401a = 0;

    static {
        float f = 40;
        AbstractC12937rh0.m33908b(f, f);
    }

    /* renamed from: a */
    public static final void m29198a(final B82 b82, final Function1 function1, final InterfaceC11202h11 interfaceC11202h11, final boolean z, final F92 f92, final DG0 dg0, final C10591dG0 c10591dG0, final boolean z2, final int i, final int i2, final Pp2 pp2, Function1 function12, InterfaceC13004s31 interfaceC13004s31, final AX1 ax1, final C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, final int i3, final int i4) {
        int i5;
        InterfaceC13004s31 interfaceC13004s312;
        int i6;
        final Function1 function13;
        final InterfaceC13004s31 interfaceC13004s313;
        Function1 function14;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-971111025);
        int i7 = i3 | (c6548fC.m29349f(b82) ? 4 : 2) | (c6548fC.m29353h(function1) ? 32 : 16) | (c6548fC.m29349f(interfaceC11202h11) ? 256 : 128) | (c6548fC.m29351g(z) ? 2048 : 1024);
        if ((i4 & 16) != 0) {
            i5 = i7 | 24576;
        } else {
            i5 = i7 | (c6548fC.m29351g(false) ? 16384 : 8192);
        }
        int i8 = i5 | (c6548fC.m29349f(f92) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC.m29349f(dg0) ? 1048576 : 524288) | (c6548fC.m29349f(c10591dG0) ? 8388608 : 4194304) | (c6548fC.m29351g(z2) ? 67108864 : 33554432) | (c6548fC.m29345d(i) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456);
        int i9 = 196608 | (c6548fC.m29345d(i2) ? 4 : 2) | (c6548fC.m29349f(pp2) ? 32 : 16);
        int i10 = i9 | 384;
        int i11 = i4 & 8192;
        if (i11 != 0) {
            i6 = i9 | 3456;
            interfaceC13004s312 = interfaceC13004s31;
        } else {
            interfaceC13004s312 = interfaceC13004s31;
            i6 = i10 | (c6548fC.m29349f(interfaceC13004s312) ? 2048 : 1024);
        }
        int i12 = i6 | (c6548fC.m29349f(ax1) ? 16384 : 8192);
        if (c6548fC.m29327O(i8 & 1, ((306783379 & i8) == 306783378 && (i12 & 74899) == 74898) ? false : true)) {
            c6548fC.m29332T();
            int i13 = i3 & 1;
            Z81 z81 = C1472WB.f16785a;
            if (i13 == 0 || c6548fC.m29376y()) {
                Object m29325L = c6548fC.m29325L();
                if (m29325L == z81) {
                    m29325L = new C0301Eb(5);
                    c6548fC.m29358j0(m29325L);
                }
                Function1 function15 = (Function1) m29325L;
                if (i11 != 0) {
                    interfaceC13004s312 = null;
                }
                function14 = function15;
            } else {
                c6548fC.m29330R();
                function14 = function12;
            }
            InterfaceC13004s31 interfaceC13004s314 = interfaceC13004s312;
            c6548fC.m29368q();
            int i14 = dg0.f2542a;
            C12221nG0 c12221nG0 = new C12221nG0(i14);
            if (i14 == -1) {
                c12221nG0 = null;
            }
            int i15 = c12221nG0 != null ? c12221nG0.f53086a : 0;
            Boolean bool = dg0.f2543b;
            boolean booleanValue = bool != null ? bool.booleanValue() : true;
            int i16 = dg0.f2544c;
            JG0 jg0 = new JG0(i16);
            if (i16 == 0) {
                jg0 = null;
            }
            int i17 = jg0 != null ? jg0.f6996a : 1;
            int i18 = dg0.f2545d;
            C9984Yr0 c9984Yr0 = i18 == -1 ? null : new C9984Yr0(i18);
            C10038Zr0 c10038Zr0 = new C10038Zr0(z2, i15, booleanValue, i17, c9984Yr0 != null ? c9984Yr0.f18853a : 1, JQ0.f7131c);
            boolean z3 = !z2;
            int i19 = z2 ? 1 : i2;
            int i20 = z2 ? 1 : i;
            boolean z4 = ((i8 & 14) == 4) | ((i8 & 112) == 32);
            Object m29325L2 = c6548fC.m29325L();
            if (z4 || m29325L2 == z81) {
                m29325L2 = new C1201S(2, b82, function1);
                c6548fC.m29358j0(m29325L2);
            }
            int i21 = i12 << 9;
            Function1 function16 = function14;
            Cg2.m1311a(b82, (Function1) m29325L2, interfaceC11202h11, f92, pp2, function16, interfaceC13004s314, ax1, z3, i20, i19, c10038Zr0, c10591dG0, z, c8352wB, c6548fC, (i8 & 910) | ((i8 >> 6) & 7168) | (i21 & 57344) | 196608 | (i21 & 3670016) | (i21 & 29360128), (i8 & 57344) | ((i8 >> 15) & 896) | (i8 & 7168) | 196608);
            function13 = function16;
            interfaceC13004s313 = interfaceC13004s314;
        } else {
            c6548fC.m29330R();
            function13 = function12;
            interfaceC13004s313 = interfaceC13004s312;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(function1, interfaceC11202h11, z, f92, dg0, c10591dG0, z2, i, i2, pp2, function13, interfaceC13004s313, ax1, c8352wB, i3, i4) { // from class: dn

                /* renamed from: b */
                public final /* synthetic */ Function1 f43622b;

                /* renamed from: c */
                public final /* synthetic */ InterfaceC11202h11 f43623c;

                /* renamed from: d */
                public final /* synthetic */ boolean f43624d;

                /* renamed from: e */
                public final /* synthetic */ F92 f43625e;

                /* renamed from: f */
                public final /* synthetic */ DG0 f43626f;

                /* renamed from: g */
                public final /* synthetic */ C10591dG0 f43627g;

                /* renamed from: h */
                public final /* synthetic */ boolean f43628h;

                /* renamed from: i */
                public final /* synthetic */ int f43629i;

                /* renamed from: j */
                public final /* synthetic */ int f43630j;

                /* renamed from: k */
                public final /* synthetic */ Pp2 f43631k;

                /* renamed from: l */
                public final /* synthetic */ Function1 f43632l;

                /* renamed from: m */
                public final /* synthetic */ InterfaceC13004s31 f43633m;

                /* renamed from: n */
                public final /* synthetic */ AX1 f43634n;

                /* renamed from: o */
                public final /* synthetic */ C8352wB f43635o;

                /* renamed from: p */
                public final /* synthetic */ int f43636p;

                {
                    this.f43636p = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(1);
                    AbstractC6519en.m29198a(B82.this, this.f43622b, this.f43623c, this.f43624d, this.f43625e, this.f43626f, this.f43627g, this.f43628h, this.f43629i, this.f43630j, this.f43631k, this.f43632l, this.f43633m, this.f43634n, this.f43635o, (InterfaceC1537XB) obj, m1345r0, this.f43636p);
                    return Ti2.f14964a;
                }
            };
        }
    }
}
