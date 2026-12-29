package p000;

import androidx.compose.p003ui.node.LayoutNode;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GK0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ HK0 f4890f;

    /* renamed from: g */
    public final /* synthetic */ int f4891g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GK0(HK0 hk0, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4890f = hk0;
        this.f4891g = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new GK0(this.f4890f, this.f4891g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GK0 gk0 = (GK0) create((FN1) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        gk0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        HK0 hk0 = this.f4890f;
        C14186zK0 c14186zK0 = hk0.f5634d;
        int m4510h = c14186zK0.f61775b.m4510h();
        int i = this.f4891g;
        if (m4510h != i || c14186zK0.f61776c.m4510h() != 0) {
            BL0 bl0 = hk0.f5643m;
            bl0.m519f();
            bl0.f988b = null;
            C1093QO c1093qo = hk0.f5631a;
        }
        c14186zK0.m36304a(i, 0);
        c14186zK0.f61778e = null;
        LayoutNode layoutNode = hk0.f5640j;
        if (layoutNode != null) {
            layoutNode.m9498l();
        }
        return Ti2.f14964a;
    }
}
