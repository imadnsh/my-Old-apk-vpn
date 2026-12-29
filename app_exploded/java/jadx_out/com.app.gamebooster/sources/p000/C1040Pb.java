package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Pb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1040Pb implements InterfaceC1429Vb {

    /* renamed from: a */
    public final ArrayList f11669a;

    public C1040Pb() {
        this.f11669a = new ArrayList();
    }

    /* renamed from: a */
    public synchronized ArrayList m5656a(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator it = this.f11669a.iterator();
        while (it.hasNext()) {
            C13253td2 c13253td2 = (C13253td2) it.next();
            if ((c13253td2.f57872a.isAssignableFrom(cls) && cls2.isAssignableFrom(c13253td2.f57873b)) && !arrayList.contains(c13253td2.f57873b)) {
                arrayList.add(c13253td2.f57873b);
            }
        }
        return arrayList;
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: l0 */
    public AbstractC8458xm mo5012l0() {
        ArrayList arrayList = this.f11669a;
        return ((RG0) arrayList.get(0)).m6320c() ? new C11307hi0(arrayList, 1) : new C12790qm1(arrayList);
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: o0 */
    public List mo11o0() {
        return this.f11669a;
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: r0 */
    public boolean mo12r0() {
        ArrayList arrayList = this.f11669a;
        return arrayList.size() == 1 && ((RG0) arrayList.get(0)).m6320c();
    }

    public C1040Pb(ArrayList arrayList) {
        this.f11669a = arrayList;
    }
}
