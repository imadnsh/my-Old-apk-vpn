package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: lc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11942lc1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f51665f;

    /* renamed from: g */
    public final /* synthetic */ C11127gc1 f51666g;

    /* renamed from: h */
    public final /* synthetic */ boolean f51667h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11942lc1(C11127gc1 c11127gc1, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51666g = c11127gc1;
        this.f51667h = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11942lc1(this.f51666g, this.f51667h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11942lc1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f51665f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC9274Ln0 interfaceC9274Ln0 = this.f51666g.f45690b;
        this.f51665f = 1;
        Object m11069g = ((C10471cb1) interfaceC9274Ln0).m11069g(this.f51667h, this);
        return m11069g == enumC1281TG ? enumC1281TG : m11069g;
    }
}
