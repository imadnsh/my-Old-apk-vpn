package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Vn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9815Vn1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16488f;

    /* renamed from: g */
    public final /* synthetic */ C9869Wn1 f16489g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9815Vn1(C9869Wn1 c9869Wn1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16489g = c9869Wn1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9815Vn1(this.f16489g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9815Vn1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16488f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        C9869Wn1 c9869Wn1 = this.f16489g;
        C13034sD1 c13034sD1 = c9869Wn1.f17187b.f50404b;
        C0748L9 c0748l9 = new C0748L9(c9869Wn1, 5);
        this.f16488f = 1;
        c13034sD1.collect(new C6488eK(c0748l9, 3), this);
        return enumC1281TG;
    }
}
