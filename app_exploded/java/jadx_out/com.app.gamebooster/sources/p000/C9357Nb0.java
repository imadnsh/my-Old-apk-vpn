package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Nb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9357Nb0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10276f;

    /* renamed from: g */
    public final /* synthetic */ C0179Ci f10277g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9357Nb0(C0179Ci c0179Ci, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10277g = c0179Ci;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9357Nb0(this.f10277g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9357Nb0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f10276f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f10276f = 1;
            if (this.f10277g.m1372b(this) == enumC1281TG) {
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
