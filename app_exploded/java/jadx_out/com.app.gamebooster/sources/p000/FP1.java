package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FP1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f4210f;

    /* renamed from: g */
    public /* synthetic */ Object f4211g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC10548d02 f4212h;

    /* renamed from: i */
    public final /* synthetic */ C0844Mb f4213i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FP1(InterfaceC10548d02 interfaceC10548d02, C0844Mb c0844Mb, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4212h = interfaceC10548d02;
        this.f4213i = c0844Mb;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        FP1 fp1 = new FP1(this.f4212h, this.f4213i, interfaceC8489yF);
        fp1.f4211g = obj;
        return fp1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FP1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4210f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f4211g;
            C6556fK m31659T = AbstractC11621je0.m31659T(new DP1(this.f4212h, 1));
            Q90 q90 = new Q90(9, this.f4213i, interfaceC1218SG);
            this.f4210f = 1;
            if (m31659T.collect(q90, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
