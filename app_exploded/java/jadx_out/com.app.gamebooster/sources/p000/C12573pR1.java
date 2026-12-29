package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: pR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12573pR1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f54812f;

    /* renamed from: g */
    public final /* synthetic */ C12736qR1 f54813g;

    /* renamed from: h */
    public final /* synthetic */ String f54814h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12573pR1(C12736qR1 c12736qR1, String str, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f54813g = c12736qR1;
        this.f54814h = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C12573pR1(this.f54813g, this.f54814h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C12573pR1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f54812f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC10183ao0 interfaceC10183ao0 = this.f54813g.f55524a;
            this.f54812f = 1;
            C10326bh1 c10326bh1 = (C10326bh1) interfaceC10183ao0;
            if (c10326bh1.m10696h(this.f54814h, ((C12324nv0) c10326bh1.f21934a).m32874d(), this) == enumC1281TG) {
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
