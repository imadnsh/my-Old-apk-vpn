package p000;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D20 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ F20 f2364f;

    /* renamed from: g */
    public final /* synthetic */ Function1 f2365g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D20(F20 f20, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f2364f = f20;
        this.f2365g = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new D20(this.f2364f, this.f2365g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        D20 d20 = (D20) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        d20.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        List m34825u1;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        F20 f20 = this.f2364f;
        synchronized (f20.f3923a) {
            m34825u1 = AbstractC8207tz.m34825u1(f20.f3923a);
        }
        Iterator it = m34825u1.iterator();
        while (it.hasNext()) {
            this.f2365g.invoke(it.next());
        }
        return Ti2.f14964a;
    }
}
