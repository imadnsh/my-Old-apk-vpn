package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: gX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11115gX1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45642f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13999y90 f45643g;

    /* renamed from: h */
    public final /* synthetic */ C13297ts1 f45644h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11115gX1(InterfaceC13999y90 interfaceC13999y90, C13297ts1 c13297ts1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45643g = interfaceC13999y90;
        this.f45644h = c13297ts1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11115gX1(this.f45643g, this.f45644h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11115gX1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45642f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C10952fX1 c10952fX1 = new C10952fX1(this.f45644h, 1);
            this.f45642f = 1;
            if (this.f45643g.collect(c10952fX1, this) == enumC1281TG) {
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
