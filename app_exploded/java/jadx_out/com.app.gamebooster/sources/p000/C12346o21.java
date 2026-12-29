package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: o21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12346o21 extends P32 implements Function2 {

    /* renamed from: f */
    public int f53710f;

    /* renamed from: g */
    public final /* synthetic */ C2018cT f53711g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12346o21(C2018cT c2018cT, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53711g = c2018cT;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12346o21(this.f53711g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12346o21) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53710f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        C7496jr c7496jr = (C7496jr) this.f53711g.f22512f;
        this.f53710f = 1;
        Object m8934m = AbstractC1676ZI.m8934m(new C11694k21(c7496jr, null), this);
        return m8934m == enumC1281TG ? enumC1281TG : m8934m;
    }
}
