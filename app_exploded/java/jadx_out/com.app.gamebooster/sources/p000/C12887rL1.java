package p000;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: rL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12887rL1 implements InterfaceC12724qL1 {

    /* renamed from: e */
    public static final PH1 f56080e = new PH1(new C0546IG(20, 0), new C13855xG1(1));

    /* renamed from: a */
    public final Map f56081a;

    /* renamed from: b */
    public final O31 f56082b;

    /* renamed from: c */
    public InterfaceC13213tL1 f56083c;

    /* renamed from: d */
    public final C11599jV0 f56084d;

    public C12887rL1(Map map) {
        this.f56081a = map;
        long[] jArr = XL1.f17624a;
        this.f56082b = new O31();
        this.f56084d = new C11599jV0(this, 23);
    }

    @Override // p000.InterfaceC12724qL1
    /* renamed from: b */
    public final void mo1165b(Object obj, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(533563200);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(this) ? 256 : 128;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            c6548fC.m29342b0(obj);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                C11599jV0 c11599jV0 = this.f56084d;
                if (!((Boolean) c11599jV0.invoke(obj)).booleanValue()) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4810q(obj, "Type of the key ", " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                Map map = (Map) this.f56081a.get(obj);
                D02 d02 = AbstractC13539vL1.f58995a;
                C13702wL1 c13702wL1 = new C13702wL1(new C13376uL1(map, c11599jV0));
                c6548fC.m29358j0(c13702wL1);
                m29325L = c13702wL1;
            }
            C13702wL1 c13702wL12 = (C13702wL1) m29325L;
            AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC13539vL1.f58995a.mo1432a(c13702wL12), DQ0.f2662a.mo1432a(c13702wL12)}, c8352wB, c6548fC, (i2 & 112) | 8);
            boolean m29353h = c6548fC.m29353h(this) | c6548fC.m29353h(obj) | c6548fC.m29353h(c13702wL12);
            Object m29325L2 = c6548fC.m29325L();
            if (m29353h || m29325L2 == z81) {
                m29325L2 = new C0567Ib(this, obj, c13702wL12, 9);
                c6548fC.m29358j0(m29325L2);
            }
            AbstractC9028Gz0.m2877e(Ti2.f14964a, (Function1) m29325L2, c6548fC);
            if (c6548fC.f44789y && c6548fC.f44750G.f45021i == c6548fC.f44790z) {
                c6548fC.f44790z = -1;
                c6548fC.f44789y = false;
            }
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(this, obj, c8352wB, i, 10);
        }
    }
}
