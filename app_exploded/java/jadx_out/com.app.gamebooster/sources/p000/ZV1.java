package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZV1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f19306f;

    /* renamed from: g */
    public final /* synthetic */ C10297bW1 f19307g;

    /* renamed from: h */
    public final /* synthetic */ C8373wW f19308h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZV1(C10297bW1 c10297bW1, C8373wW c8373wW, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        Z31 z31 = Z31.f18970a;
        this.f19307g = c10297bW1;
        this.f19308h = c8373wW;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Z31 z31 = Z31.f18970a;
        return new ZV1(this.f19307g, this.f19308h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ZV1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f19306f;
        C10297bW1 c10297bW1 = this.f19307g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            c10297bW1.f21844j.setValue(Boolean.TRUE);
            C11048g41 c11048g41 = c10297bW1.f21849o;
            C10134aW1 c10134aW1 = c10297bW1.f21848n;
            Z31 z31 = Z31.f18971b;
            this.f19306f = 1;
            c11048g41.getClass();
            if (AbstractC1676ZI.m8934m(new C10885f41(z31, c11048g41, this.f19308h, c10134aW1, null), this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        c10297bW1.f21844j.setValue(Boolean.FALSE);
        return Ti2.f14964a;
    }
}
