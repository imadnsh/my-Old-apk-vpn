package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ZN1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f19241f;

    /* renamed from: g */
    public final /* synthetic */ C10444cO1 f19242g;

    /* renamed from: h */
    public final /* synthetic */ long f19243h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZN1(C10444cO1 c10444cO1, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f19242g = c10444cO1;
        this.f19243h = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new ZN1(this.f19242g, this.f19243h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ZN1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f19241f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C11912lO1 c11912lO1 = this.f19242g.f22491z;
            this.f19241f = 1;
            if (c11912lO1.m32203b(this.f19243h, true, this) == enumC1281TG) {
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
