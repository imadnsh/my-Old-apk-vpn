package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: gb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11124gb1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45677f;

    /* renamed from: g */
    public final /* synthetic */ C10471cb1 f45678g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11124gb1(C10471cb1 c10471cb1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45678g = c10471cb1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11124gb1(this.f45678g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11124gb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45677f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        Sq2 sq2 = this.f45678g.f22626g;
        this.f45677f = 1;
        Object mo129d = sq2.f14158a.mo129d(this);
        return mo129d == enumC1281TG ? enumC1281TG : mo129d;
    }
}
