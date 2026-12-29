package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: jL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7464jL extends P32 implements Function2 {

    /* renamed from: f */
    public int f49942f;

    /* renamed from: g */
    public final /* synthetic */ C13866xM0 f49943g;

    /* renamed from: h */
    public final /* synthetic */ int f49944h;

    /* renamed from: i */
    public final /* synthetic */ C8754Bx0 f49945i;

    /* renamed from: j */
    public final /* synthetic */ C7498jt f49946j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7464jL(C13866xM0 c13866xM0, int i, C8754Bx0 c8754Bx0, C7498jt c7498jt, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f49943g = c13866xM0;
        this.f49944h = i;
        this.f49945i = c8754Bx0;
        this.f49946j = c7498jt;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C7464jL(this.f49943g, this.f49944h, this.f49945i, this.f49946j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7464jL) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f49942f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            int i2 = (((this.f49944h - this.f49945i.f62137a) * 12) + this.f49946j.f50447b) - 1;
            this.f49942f = 1;
            if (C13866xM0.m35741j(this.f49943g, i2, this) == enumC1281TG) {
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
