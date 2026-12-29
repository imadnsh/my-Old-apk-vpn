package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* renamed from: cI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2006cI extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f22369f;

    /* renamed from: g */
    public final /* synthetic */ C6423dI f22370g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2006cI(C6423dI c6423dI, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f22370g = c6423dI;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C2006cI c2006cI = new C2006cI(this.f22370g, interfaceC8489yF);
        c2006cI.f22369f = obj;
        return c2006cI;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2006cI) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        boolean z;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f22369f;
        C6423dI c6423dI = this.f22370g;
        ZA0 za0 = (ZA0) c6423dI.f43301b.getAndSet(null);
        AtomicReference atomicReference = c6423dI.f43301b;
        C14217zZ1 m34687G = AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C1943bI(za0, c6423dI, null), 3);
        while (true) {
            if (atomicReference.compareAndSet(null, m34687G)) {
                z = true;
                break;
            }
            if (atomicReference.get() != null) {
                z = false;
                break;
            }
        }
        return Boolean.valueOf(z);
    }
}
