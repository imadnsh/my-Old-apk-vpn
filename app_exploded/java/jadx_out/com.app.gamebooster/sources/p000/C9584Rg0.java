package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: Rg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9584Rg0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f13282f;

    /* renamed from: g */
    public final /* synthetic */ Set f13283g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9584Rg0(Set set, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f13283g = set;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9584Rg0 c9584Rg0 = new C9584Rg0(this.f13283g, interfaceC8489yF);
        c9584Rg0.f13282f = obj;
        return c9584Rg0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9584Rg0) create((AbstractC10356br1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        AbstractC10356br1 abstractC10356br1 = (AbstractC10356br1) this.f13282f;
        Set set = (Set) abstractC10356br1.mo3410b(C9800Vg0.f16430g);
        if (set != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : set) {
                if (!this.f13283g.contains((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                I31 m10744c = abstractC10356br1.m10744c();
                m10744c.m3413g(C9800Vg0.f16430g, AbstractC11920lS1.m32219s0(set, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m10744c.m3412f(C9422Og0.m5313a(C9800Vg0.f16427d, (String) it.next()));
                }
                return m10744c.m10745d();
            }
        }
        return abstractC10356br1;
    }
}
