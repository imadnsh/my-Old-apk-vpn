package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: vq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8329vq extends P32 implements Function2 {

    /* renamed from: f */
    public int f59361f;

    /* renamed from: g */
    public final /* synthetic */ C8393wq f59362g;

    /* renamed from: h */
    public final /* synthetic */ C11403iE1 f59363h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8329vq(C8393wq c8393wq, C11403iE1 c11403iE1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59362g = c8393wq;
        this.f59363h = c11403iE1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8329vq(this.f59362g, this.f59363h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8329vq) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59361f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C7684ma c7684ma = new C7684ma(this.f59363h, 4);
            this.f59361f = 1;
            if (AbstractC13100sh0.m34368p(this.f59362g, c7684ma, this) == enumC1281TG) {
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
