package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class E32 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ InterfaceC11202h11 f3114i;

    /* renamed from: j */
    public final /* synthetic */ AS1 f3115j;

    /* renamed from: k */
    public final /* synthetic */ long f3116k;

    /* renamed from: l */
    public final /* synthetic */ float f3117l;

    /* renamed from: m */
    public final /* synthetic */ InterfaceC13004s31 f3118m;

    /* renamed from: n */
    public final /* synthetic */ boolean f3119n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC13254te0 f3120o;

    /* renamed from: p */
    public final /* synthetic */ float f3121p;

    /* renamed from: q */
    public final /* synthetic */ C8352wB f3122q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E32(InterfaceC11202h11 interfaceC11202h11, AS1 as1, long j, float f, InterfaceC13004s31 interfaceC13004s31, boolean z, InterfaceC13254te0 interfaceC13254te0, float f2, C8352wB c8352wB) {
        super(2);
        this.f3114i = interfaceC11202h11;
        this.f3115j = as1;
        this.f3116k = j;
        this.f3117l = f;
        this.f3118m = interfaceC13004s31;
        this.f3119n = z;
        this.f3120o = interfaceC13254te0;
        this.f3121p = f2;
        this.f3122q = c8352wB;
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
        InterfaceC11202h11 then = this.f3114i.then(C13810x01.f60064a);
        long m2480d = G32.m2480d(this.f3116k, this.f3117l, interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC11202h11 m34114p = AbstractC13019s81.m34114p(G32.m2479c(then, this.f3115j, m2480d, null, ((InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h)).mo1656f0(this.f3121p)), this.f3118m, AbstractC11576jJ1.m31480a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c6548fC2, 0, 7), this.f3119n, null, this.f3120o, 24);
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
        int hashCode = Long.hashCode(c6548fC2.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m34114p);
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
        this.f3122q.invoke(c6548fC2, 0);
        c6548fC2.m29367p(true);
        return Ti2.f14964a;
    }
}
