package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F32 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ InterfaceC11202h11 f3942i;

    /* renamed from: j */
    public final /* synthetic */ AS1 f3943j;

    /* renamed from: k */
    public final /* synthetic */ long f3944k;

    /* renamed from: l */
    public final /* synthetic */ float f3945l;

    /* renamed from: m */
    public final /* synthetic */ C0381Fp f3946m;

    /* renamed from: n */
    public final /* synthetic */ boolean f3947n;

    /* renamed from: o */
    public final /* synthetic */ boolean f3948o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC13254te0 f3949p;

    /* renamed from: q */
    public final /* synthetic */ float f3950q;

    /* renamed from: r */
    public final /* synthetic */ C8352wB f3951r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F32(InterfaceC11202h11 interfaceC11202h11, AS1 as1, long j, float f, C0381Fp c0381Fp, boolean z, boolean z2, InterfaceC13254te0 interfaceC13254te0, float f2, C8352wB c8352wB) {
        super(2);
        this.f3942i = interfaceC11202h11;
        this.f3943j = as1;
        this.f3944k = j;
        this.f3945l = f;
        this.f3946m = c0381Fp;
        this.f3947n = z;
        this.f3948o = z2;
        this.f3949p = interfaceC13254te0;
        this.f3950q = f2;
        this.f3951r = c8352wB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        D02 d02 = AbstractC9726Tx0.f15097a;
        InterfaceC11202h11 then = this.f3942i.then(C13810x01.f60064a);
        long m2480d = G32.m2480d(this.f3944k, this.f3945l, interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC11202h11 m2866X = AbstractC9028Gz0.m2866X(G32.m2479c(then, this.f3943j, m2480d, this.f3946m, ((InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h)).mo1656f0(this.f3950q)), this.f3947n, AbstractC11576jJ1.m31480a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c6548fC2, 0, 7), this.f3948o, this.f3949p);
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
        int hashCode = Long.hashCode(c6548fC2.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m2866X);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(c6548fC2, m10735d, C1276TB.f14537f);
        C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
            AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
        }
        C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
        this.f3951r.invoke(c6548fC2, 0);
        c6548fC2.m29367p(true);
        return Ti2.f14964a;
    }
}
