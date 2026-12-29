package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: uS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13389uS0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f58450f;

    /* renamed from: g */
    public final /* synthetic */ C12410oS0 f58451g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13389uS0(C12410oS0 c12410oS0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f58451g = c12410oS0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13389uS0(this.f58451g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13389uS0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f58450f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        FR0 fr0 = this.f58451g.f54011l;
        this.f58450f = 1;
        Object m2282a = fr0.m2282a(this);
        if (m2282a != enumC1281TG) {
            m2282a = ti2;
        }
        return m2282a == enumC1281TG ? enumC1281TG : ti2;
    }
}
