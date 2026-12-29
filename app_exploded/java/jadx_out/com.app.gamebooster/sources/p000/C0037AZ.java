package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: AZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0037AZ extends AbstractC0565IZ {

    /* renamed from: c */
    public InterfaceC10978fh0 f287c;

    /* renamed from: d */
    public C7785o7 f288d;

    public C0037AZ() {
        super(0, 3);
        this.f287c = C10652dh0.f43526a;
        this.f288d = C7785o7.f53753c;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: a */
    public final void mo207a(InterfaceC10978fh0 interfaceC10978fh0) {
        this.f287c = interfaceC10978fh0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: b */
    public final InterfaceC10978fh0 mo208b() {
        return this.f287c;
    }

    @Override // p000.InterfaceC8578zZ
    public final InterfaceC8578zZ copy() {
        C0037AZ c0037az = new C0037AZ();
        c0037az.f287c = this.f287c;
        c0037az.f288d = this.f288d;
        ArrayList arrayList = this.f6464b;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((InterfaceC8578zZ) it.next()).copy());
        }
        c0037az.f6464b.addAll(arrayList2);
        return c0037az;
    }

    public final String toString() {
        return "EmittableBox(modifier=" + this.f287c + ", contentAlignment=" + this.f288d + "children=[\n" + m3605c() + "\n])";
    }
}
