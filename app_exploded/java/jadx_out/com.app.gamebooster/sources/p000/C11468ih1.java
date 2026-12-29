package p000;

import java.util.List;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;

/* renamed from: ih1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11468ih1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C12448oh1 f47255f;

    /* renamed from: g */
    public final /* synthetic */ List f47256g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11468ih1(C12448oh1 c12448oh1, List<C9531Qg1> list, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f47255f = c12448oh1;
        this.f47256g = list;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11468ih1(this.f47255f, this.f47256g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C11468ih1 c11468ih1 = (C11468ih1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c11468ih1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        MG1 mg1 = MG1.f9259a;
        C12448oh1 c12448oh1 = this.f47255f;
        InterfaceC11808km0 interfaceC11808km0 = c12448oh1.f54210a;
        mg1.getClass();
        ((C0760LK) interfaceC11808km0).m4331a().m1925c("outcome", null, "name = \"os__session_duration\" AND (session_time = 0 OR session_time IS NULL)");
        R81.m6217O(((C0760LK) c12448oh1.f54210a).m4331a(), "outcome", null, null, null, null, null, new C11305hh1(c12448oh1, this.f47256g), TelnetCommand.DONT);
        return Ti2.f14964a;
    }
}
