package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: EZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0299EZ extends AbstractC0565IZ {

    /* renamed from: c */
    public InterfaceC10978fh0 f3468c;

    /* renamed from: d */
    public int f3469d;

    /* renamed from: e */
    public int f3470e;

    public C0299EZ() {
        super(0, 3);
        this.f3468c = C10652dh0.f43526a;
        this.f3469d = 0;
        this.f3470e = 0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: a */
    public final void mo207a(InterfaceC10978fh0 interfaceC10978fh0) {
        this.f3468c = interfaceC10978fh0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: b */
    public final InterfaceC10978fh0 mo208b() {
        return this.f3468c;
    }

    @Override // p000.InterfaceC8578zZ
    public final InterfaceC8578zZ copy() {
        C0299EZ c0299ez = new C0299EZ();
        c0299ez.f3468c = this.f3468c;
        c0299ez.f3469d = this.f3469d;
        c0299ez.f3470e = this.f3470e;
        ArrayList arrayList = this.f6464b;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((InterfaceC8578zZ) it.next()).copy());
        }
        c0299ez.f6464b.addAll(arrayList2);
        return c0299ez;
    }

    public final String toString() {
        return "EmittableRow(modifier=" + this.f3468c + ", horizontalAlignment=" + ((Object) C7514k7.m31848b(this.f3469d)) + ", verticalAlignment=" + ((Object) C7655m7.m32389b(this.f3470e)) + ", children=[\n" + m3605c() + "\n])";
    }
}
