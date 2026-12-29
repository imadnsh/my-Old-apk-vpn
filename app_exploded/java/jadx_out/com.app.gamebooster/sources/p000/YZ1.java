package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class YZ1 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ ZZ1 f18668f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YZ1(ZZ1 zz1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f18668f = zz1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new YZ1(this.f18668f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        YZ1 yz1 = (YZ1) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        yz1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Iterator it = this.f18668f.f19403a.m29111b(InterfaceC10839ep0.class).iterator();
        while (it.hasNext()) {
            InterfaceC10839ep0 interfaceC10839ep0 = (InterfaceC10839ep0) it.next();
            try {
                interfaceC10839ep0.start();
            } catch (Throwable th) {
                PS0.m5635b("OneSignal: Startable service failed: ".concat(interfaceC10839ep0.getClass().getSimpleName()), th);
            }
        }
        return Ti2.f14964a;
    }
}
