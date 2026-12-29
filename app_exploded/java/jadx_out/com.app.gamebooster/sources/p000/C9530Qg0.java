package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: Qg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9530Qg0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f12586f;

    /* renamed from: g */
    public final /* synthetic */ ArrayList f12587g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9530Qg0(ArrayList arrayList, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12587g = arrayList;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9530Qg0 c9530Qg0 = new C9530Qg0(this.f12587g, interfaceC8489yF);
        c9530Qg0.f12586f = obj;
        return c9530Qg0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9530Qg0) create((AbstractC10356br1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        I31 m10744c = ((AbstractC10356br1) this.f12586f).m10744c();
        C10037Zq1 c10037Zq1 = C9800Vg0.f16430g;
        ArrayList<AbstractC10488ch0> arrayList = this.f12587g;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AbstractC10488ch0) it.next()).getClass().getName());
        }
        m10744c.m3413g(c10037Zq1, AbstractC8207tz.m34829y1(arrayList2));
        for (AbstractC10488ch0 abstractC10488ch0 : arrayList) {
            C9422Og0 c9422Og0 = C9800Vg0.f16427d;
            c9422Og0.getClass();
            String canonicalName = abstractC10488ch0.getClass().getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("no receiver name");
            }
            C10037Zq1 m5313a = C9422Og0.m5313a(c9422Og0, canonicalName);
            String canonicalName2 = abstractC10488ch0.mo11123b().getClass().getCanonicalName();
            if (canonicalName2 == null) {
                throw new IllegalArgumentException("no provider name");
            }
            m10744c.m3414h(m5313a, canonicalName2);
        }
        return m10744c.m10745d();
    }
}
