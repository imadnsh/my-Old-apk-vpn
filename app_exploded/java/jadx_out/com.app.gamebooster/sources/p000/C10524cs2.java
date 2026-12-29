package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: cs2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10524cs2 extends P32 implements Function1 {

    /* renamed from: f */
    public int f42863f;

    /* renamed from: g */
    public final /* synthetic */ Vr2 f42864g;

    /* renamed from: h */
    public final /* synthetic */ int f42865h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10524cs2(Vr2 vr2, int i, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f42864g = vr2;
        this.f42865h = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10524cs2(this.f42864g, this.f42865h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10524cs2) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f42863f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Integer num = new Integer(this.f42865h);
            this.f42863f = 1;
            int i2 = Vr2.f16518r;
            if (this.f42864g.m7763j(num, this) == enumC1281TG) {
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
