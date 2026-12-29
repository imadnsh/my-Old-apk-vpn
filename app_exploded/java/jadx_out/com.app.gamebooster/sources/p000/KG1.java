package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KG1 extends AbstractC0565IZ {

    /* renamed from: c */
    public final int f7804c;

    /* renamed from: d */
    public InterfaceC10978fh0 f7805d;

    public KG1(int i) {
        super(i, 2);
        this.f7804c = i;
        this.f7805d = C10652dh0.f43526a;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: a */
    public final void mo207a(InterfaceC10978fh0 interfaceC10978fh0) {
        this.f7805d = interfaceC10978fh0;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: b */
    public final InterfaceC10978fh0 mo208b() {
        return this.f7805d;
    }

    @Override // p000.InterfaceC8578zZ
    public final InterfaceC8578zZ copy() {
        KG1 kg1 = new KG1(this.f7804c);
        kg1.f7805d = this.f7805d;
        ArrayList arrayList = this.f6464b;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((InterfaceC8578zZ) it.next()).copy());
        }
        kg1.f6464b.addAll(arrayList2);
        return kg1;
    }

    public final String toString() {
        return "RemoteViewsRoot(modifier=" + this.f7805d + ", children=[\n" + m3605c() + "\n])";
    }
}
