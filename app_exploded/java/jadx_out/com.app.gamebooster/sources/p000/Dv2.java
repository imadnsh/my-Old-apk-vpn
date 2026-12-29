package p000;

import androidx.compose.p003ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Dv2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f3014f;

    /* renamed from: g */
    public final /* synthetic */ Gv2 f3015g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dv2(Gv2 gv2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3015g = gv2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Dv2(this.f3015g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Dv2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f3014f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        AndroidComposeView androidComposeView = this.f3015g.f5359a;
        this.f3014f = 1;
        Object m1029l = androidComposeView.f20776y.m1029l(this);
        if (m1029l != enumC1281TG) {
            m1029l = ti2;
        }
        return m1029l == enumC1281TG ? enumC1281TG : ti2;
    }
}
