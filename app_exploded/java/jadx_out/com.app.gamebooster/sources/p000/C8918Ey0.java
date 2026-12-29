package p000;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function2;

/* renamed from: Ey0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8918Ey0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f3874f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13254te0 f3875g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8918Ey0(InterfaceC13254te0 interfaceC13254te0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3875g = interfaceC13254te0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8918Ey0 c8918Ey0 = new C8918Ey0(this.f3875g, interfaceC8489yF);
        c8918Ey0.f3874f = obj;
        return c8918Ey0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8918Ey0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InterfaceC0481HG coroutineContext = ((InterfaceC1218SG) this.f3874f).getCoroutineContext();
        InterfaceC13254te0 interfaceC13254te0 = this.f3875g;
        try {
            C10306ba2 c10306ba2 = new C10306ba2();
            c10306ba2.f21869f = AbstractC13426uh0.m34938B(AbstractC13426uh0.m34980y(coroutineContext), true, c10306ba2);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C10306ba2.f21867g;
            try {
                do {
                    i = atomicIntegerFieldUpdater.get(c10306ba2);
                    if (i != 0) {
                        if (i != 2 && i != 3) {
                            C10306ba2.m10671l(i);
                            throw null;
                        }
                    }
                    return interfaceC13254te0.invoke();
                } while (!atomicIntegerFieldUpdater.compareAndSet(c10306ba2, i, 0));
                return interfaceC13254te0.invoke();
            } finally {
                c10306ba2.m10672k();
            }
        } catch (InterruptedException e) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
        }
    }
}
