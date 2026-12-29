package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WN1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16914f;

    /* renamed from: g */
    public final /* synthetic */ C1557XV f16915g;

    /* renamed from: h */
    public final /* synthetic */ C10444cO1 f16916h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WN1(C1557XV c1557xv, C10444cO1 c10444cO1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16915g = c1557xv;
        this.f16916h = c10444cO1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new WN1(this.f16915g, this.f16916h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WN1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f16914f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1557XV c1557xv = this.f16915g;
            float f = c1557xv.f17707b ? -1.0f : 1.0f;
            C11912lO1 c11912lO1 = this.f16916h.f22491z;
            long m34752f = C13280tm2.m34752f(f, c1557xv.f17706a);
            this.f16914f = 1;
            if (c11912lO1.m32203b(m34752f, false, this) == enumC1281TG) {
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
