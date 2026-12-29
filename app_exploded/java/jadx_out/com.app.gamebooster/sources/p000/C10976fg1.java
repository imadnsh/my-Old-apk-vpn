package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import p000.C9799Vf1;

/* renamed from: fg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10976fg1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45116f;

    /* renamed from: g */
    public final /* synthetic */ C9799Vf1 f45117g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10976fg1(C9799Vf1 c9799Vf1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45117g = c9799Vf1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10976fg1(this.f45117g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10976fg1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45116f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C9799Vf1 c9799Vf1 = this.f45117g;
        C9745Uf1 c9745Uf1 = c9799Vf1.f16394a;
        c9745Uf1.m10932g();
        Iterator it = AbstractC8207tz.m34812h1(c9745Uf1.m10931f()).iterator();
        while (it.hasNext()) {
            c9799Vf1.m7717i(new C9799Vf1.C1435b((AbstractC9637Sf1) it.next(), null, c9799Vf1.f16406m, 0, 10, null), false, false, 0);
        }
        c9799Vf1.f16405l.m32623T(ti2);
        this.f45116f = 1;
        return C9799Vf1.m7709a(c9799Vf1, this) == enumC1281TG ? enumC1281TG : ti2;
    }
}
