package p000;

import com.app.gamebooster.turbomodule.icmpping.NativeIcmpPingModule;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class S51 extends P32 implements Function2 {

    /* renamed from: f */
    public int f13637f;

    /* renamed from: g */
    public final /* synthetic */ C9548Qp0 f13638g;

    /* renamed from: h */
    public final /* synthetic */ NativeIcmpPingModule f13639h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S51(C9548Qp0 c9548Qp0, NativeIcmpPingModule nativeIcmpPingModule, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f13638g = c9548Qp0;
        this.f13639h = nativeIcmpPingModule;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new S51(this.f13638g, this.f13639h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((S51) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f13637f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13034sD1 c13034sD1 = this.f13638g.f12699b;
            R51 r51 = new R51(this.f13639h, null);
            this.f13637f = 1;
            if (C90.m1106s(c13034sD1, r51, this) == enumC1281TG) {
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
