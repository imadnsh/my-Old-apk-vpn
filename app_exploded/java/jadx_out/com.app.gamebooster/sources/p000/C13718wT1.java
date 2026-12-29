package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: wT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13718wT1 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f59746f;

    /* renamed from: g */
    public final /* synthetic */ Set f59747g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13718wT1(Set set, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59747g = set;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C13718wT1 c13718wT1 = new C13718wT1(this.f59747g, interfaceC8489yF);
        c13718wT1.f59746f = obj;
        return c13718wT1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13718wT1) create((AbstractC10356br1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Set keySet = ((AbstractC10356br1) this.f59746f).mo3409a().keySet();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((C10037Zq1) it.next()).f19626a);
        }
        LinkedHashSet linkedHashSet = AbstractC13881xT1.f60398a;
        boolean z = true;
        Set set = this.f59747g;
        if (set != linkedHashSet) {
            Set set2 = set;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    if (!arrayList.contains((String) it2.next())) {
                        break;
                    }
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
