package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: j81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11549j81 extends P32 implements Function2 {

    /* renamed from: f */
    public int f49822f;

    /* renamed from: g */
    public final /* synthetic */ T41 f49823g;

    /* renamed from: h */
    public final /* synthetic */ boolean f49824h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11549j81(T41 t41, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f49823g = t41;
        this.f49824h = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11549j81(this.f49823g, this.f49824h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11549j81) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f49822f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f49822f = 1;
        Object m6912k = T41.m6912k(this.f49823g, "8.8.8.8", this.f49824h, this);
        return m6912k == enumC1281TG ? enumC1281TG : m6912k;
    }
}
