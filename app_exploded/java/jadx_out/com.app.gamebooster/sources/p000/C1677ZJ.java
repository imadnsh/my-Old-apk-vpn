package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ZJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1677ZJ extends P32 implements Function2 {

    /* renamed from: f */
    public int f19152f;

    /* renamed from: g */
    public final /* synthetic */ C0022AK f19153g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1677ZJ(C0022AK c0022ak, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f19153g = c0022ak;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1677ZJ(this.f19153g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1677ZJ) create((A90) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f19152f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f19152f = 1;
            if (C0022AK.m139d(this.f19153g, this) == enumC1281TG) {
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
