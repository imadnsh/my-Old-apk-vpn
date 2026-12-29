package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G72 extends P32 implements Function2 {

    /* renamed from: f */
    public int f4785f;

    /* renamed from: g */
    public final /* synthetic */ C6423dI f4786g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G72(C6423dI c6423dI, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4786g = c6423dI;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new G72(this.f4786g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((G72) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4785f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f4785f = 1;
        C6423dI c6423dI = this.f4786g;
        c6423dI.getClass();
        Object m8934m = AbstractC1676ZI.m8934m(new C2006cI(c6423dI, null), this);
        if (m8934m != enumC1281TG) {
            m8934m = ti2;
        }
        return m8934m == enumC1281TG ? enumC1281TG : ti2;
    }
}
