package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: DP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0226DP extends P32 implements Function2 {

    /* renamed from: f */
    public int f2653f;

    /* renamed from: g */
    public final /* synthetic */ C0354FP f2654g;

    /* renamed from: h */
    public final /* synthetic */ Z31 f2655h;

    /* renamed from: i */
    public final /* synthetic */ Function2 f2656i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0226DP(C0354FP c0354fp, Z31 z31, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2654g = c0354fp;
        this.f2655h = z31;
        this.f2656i = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0226DP(this.f2654g, this.f2655h, this.f2656i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0226DP) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f2653f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0354FP c0354fp = this.f2654g;
            C11048g41 c11048g41 = c0354fp.f4203c;
            C0289EP c0289ep = c0354fp.f4202b;
            C0159CP c0159cp = new C0159CP(c0354fp, this.f2656i, null);
            this.f2653f = 1;
            c11048g41.getClass();
            if (AbstractC1676ZI.m8934m(new C10885f41(this.f2655h, c11048g41, c0159cp, c0289ep, null), this) == enumC1281TG) {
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
