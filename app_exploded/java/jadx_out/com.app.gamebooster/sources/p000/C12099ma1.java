package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ma1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12099ma1 extends P32 implements Function1 {

    /* renamed from: f */
    public TE1 f52579f;

    /* renamed from: g */
    public int f52580g;

    /* renamed from: h */
    public final /* synthetic */ C12754qa1 f52581h;

    /* renamed from: i */
    public final /* synthetic */ C10964fc1 f52582i;

    /* renamed from: j */
    public final /* synthetic */ TE1 f52583j;

    /* renamed from: k */
    public final /* synthetic */ H91 f52584k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12099ma1(C12754qa1 c12754qa1, C10964fc1 c10964fc1, TE1 te1, H91 h91, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f52581h = c12754qa1;
        this.f52582i = c10964fc1;
        this.f52583j = te1;
        this.f52584k = h91;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C12099ma1(this.f52581h, this.f52582i, this.f52583j, this.f52584k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C12099ma1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        TE1 te1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f52580g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13569va1 c13569va1 = (C13569va1) this.f52581h.f55671f;
            C10964fc1 c10964fc1 = this.f52582i;
            AbstractC10379bz0.m10865q(c10964fc1, "willDisplayEvent");
            c13569va1.f59167l.m2065a(new C8761Ca1(c10964fc1));
            if (c10964fc1.f45075b) {
                TE1 te12 = this.f52583j;
                te12.f14597a = false;
                Uq2 uq2 = this.f52584k.f5509a;
                this.f52579f = te12;
                this.f52580g = 1;
                Object mo129d = uq2.f15767a.mo129d(this);
                if (mo129d == enumC1281TG) {
                    return enumC1281TG;
                }
                te1 = te12;
                obj = mo129d;
            }
            return Ti2.f14964a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        te1 = this.f52579f;
        AbstractC13426uh0.m34954S(obj);
        te1.f14597a = ((Boolean) obj).booleanValue();
        return Ti2.f14964a;
    }
}
