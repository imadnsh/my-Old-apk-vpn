package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: oR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12409oR1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f53992f;

    /* renamed from: g */
    public final /* synthetic */ C12736qR1 f53993g;

    /* renamed from: h */
    public final /* synthetic */ String f53994h;

    /* renamed from: i */
    public final /* synthetic */ float f53995i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12409oR1(C12736qR1 c12736qR1, String str, float f, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f53993g = c12736qR1;
        this.f53994h = str;
        this.f53995i = f;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C12409oR1(this.f53993g, this.f53994h, this.f53995i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C12409oR1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53992f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC10183ao0 interfaceC10183ao0 = this.f53993g.f55524a;
            this.f53992f = 1;
            C10326bh1 c10326bh1 = (C10326bh1) interfaceC10183ao0;
            if (c10326bh1.m10694d(this.f53994h, this.f53995i, 0L, ((C12324nv0) c10326bh1.f21934a).m32874d(), this) == enumC1281TG) {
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
