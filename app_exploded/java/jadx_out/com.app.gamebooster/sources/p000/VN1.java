package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VN1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16227f;

    /* renamed from: g */
    public /* synthetic */ Object f16228g;

    /* renamed from: h */
    public final /* synthetic */ C7614lW f16229h;

    /* renamed from: i */
    public final /* synthetic */ C11912lO1 f16230i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VN1(C7614lW c7614lW, C11912lO1 c11912lO1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16229h = c7614lW;
        this.f16230i = c11912lO1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        VN1 vn1 = new VN1(this.f16229h, this.f16230i, interfaceC8489yF);
        vn1.f16228g = obj;
        return vn1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VN1) create((C11423iO1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16227f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            UN1 un1 = new UN1(0, (C11423iO1) this.f16228g, this.f16230i);
            this.f16227f = 1;
            if (this.f16229h.invoke(un1, this) == enumC1281TG) {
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
