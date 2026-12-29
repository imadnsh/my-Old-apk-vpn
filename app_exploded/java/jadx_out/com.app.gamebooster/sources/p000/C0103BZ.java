package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: BZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0103BZ extends AbstractC0565IZ {

    /* renamed from: c */
    public InterfaceC10978fh0 f1140c;

    /* renamed from: d */
    public int f1141d;

    /* renamed from: e */
    public int f1142e;

    public C0103BZ() {
        super(0, 3);
        this.f1140c = C10652dh0.f43526a;
        this.f1141d = 0;
        this.f1142e = 0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: a */
    public final void mo207a(InterfaceC10978fh0 interfaceC10978fh0) {
        this.f1140c = interfaceC10978fh0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: b */
    public final InterfaceC10978fh0 mo208b() {
        return this.f1140c;
    }

    @Override // p000.InterfaceC8578zZ
    public final InterfaceC8578zZ copy() {
        C0103BZ c0103bz = new C0103BZ();
        c0103bz.f1140c = this.f1140c;
        c0103bz.f1141d = this.f1141d;
        c0103bz.f1142e = this.f1142e;
        ArrayList arrayList = this.f6464b;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((InterfaceC8578zZ) it.next()).copy());
        }
        c0103bz.f6464b.addAll(arrayList2);
        return c0103bz;
    }

    public final String toString() {
        return "EmittableColumn(modifier=" + this.f1140c + ", verticalAlignment=" + ((Object) C7655m7.m32389b(this.f1141d)) + ", horizontalAlignment=" + ((Object) C7514k7.m31848b(this.f1142e)) + ", children=[\n" + m3605c() + "\n])";
    }
}
