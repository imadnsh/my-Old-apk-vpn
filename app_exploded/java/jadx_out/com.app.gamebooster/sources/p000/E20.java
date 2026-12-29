package p000;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class E20 extends P32 implements Function2 {

    /* renamed from: f */
    public Iterator f3101f;

    /* renamed from: g */
    public int f3102g;

    /* renamed from: h */
    public final /* synthetic */ F20 f3103h;

    /* renamed from: i */
    public final /* synthetic */ Function2 f3104i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E20(F20 f20, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3103h = f20;
        this.f3104i = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new E20(this.f3103h, this.f3104i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((E20) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        List m34825u1;
        Iterator it;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f3102g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            F20 f20 = this.f3103h;
            synchronized (f20.f3923a) {
                m34825u1 = AbstractC8207tz.m34825u1(f20.f3923a);
            }
            it = m34825u1.iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.f3101f;
            AbstractC13426uh0.m34954S(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            Function2 function2 = this.f3104i;
            this.f3101f = it;
            this.f3102g = 1;
            if (function2.invoke(next, this) == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return Ti2.f14964a;
    }
}
