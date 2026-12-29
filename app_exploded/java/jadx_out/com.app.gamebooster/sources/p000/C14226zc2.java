package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: zc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14226zc2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f61908f;

    /* renamed from: g */
    public final /* synthetic */ Ac2 f61909g;

    /* renamed from: h */
    public final /* synthetic */ C12608pg0 f61910h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14226zc2(Ac2 ac2, C12608pg0 c12608pg0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61909g = ac2;
        this.f61910h = c12608pg0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C14226zc2(this.f61909g, this.f61910h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C14226zc2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f61908f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        Cc2 cc2 = this.f61909g.f367a;
        this.f61908f = 1;
        Object m1266c = cc2.m1266c(this.f61910h, this);
        return m1266c == enumC1281TG ? enumC1281TG : m1266c;
    }
}
