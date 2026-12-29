package p000;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: mL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12068mL0 extends AbstractC13426uh0 {

    /* renamed from: f */
    public final /* synthetic */ InterfaceC6464dx f52355f;

    /* renamed from: g */
    public final /* synthetic */ Set f52356g;

    /* renamed from: h */
    public final /* synthetic */ Function1 f52357h;

    public C12068mL0(InterfaceC6464dx interfaceC6464dx, Set set, Function1 function1) {
        this.f52355f = interfaceC6464dx;
        this.f52356g = set;
        this.f52357h = function1;
    }

    @Override // p000.AbstractC13426uh0
    /* renamed from: O */
    public final /* bridge */ /* synthetic */ Object mo11021O() {
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC13426uh0
    /* renamed from: i */
    public final boolean mo11023i(Object obj) {
        InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) obj;
        AbstractC10379bz0.m10865q(interfaceC6464dx, "current");
        if (interfaceC6464dx == this.f52355f) {
            return true;
        }
        InterfaceC10139aZ0 mo4956a0 = interfaceC6464dx.mo4956a0();
        AbstractC10379bz0.m10864p(mo4956a0, "getStaticScope(...)");
        if (!(mo4956a0 instanceof AbstractC12396oL0)) {
            return true;
        }
        this.f52356g.addAll((Collection) this.f52357h.invoke(mo4956a0));
        return false;
    }
}
