package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Xf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9907Xf1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f17836f;

    /* renamed from: g */
    public final /* synthetic */ C9799Vf1 f17837g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9907Xf1(C9799Vf1 c9799Vf1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17837g = c9799Vf1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9907Xf1(this.f17837g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9907Xf1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17836f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        Uq2 uq2 = this.f17837g.f16403j;
        this.f17836f = 1;
        Object mo129d = uq2.f15767a.mo129d(this);
        return mo129d == enumC1281TG ? enumC1281TG : mo129d;
    }
}
