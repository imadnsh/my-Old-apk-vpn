package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: FZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0365FZ extends AbstractC0565IZ {

    /* renamed from: c */
    public long f4307c;

    /* renamed from: d */
    public InterfaceC13885xV1 f4308d;

    public C0365FZ() {
        super(0, 3);
        this.f4307c = 9205357640488583168L;
        this.f4308d = C13722wV1.f59759a;
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: a */
    public final void mo207a(InterfaceC10978fh0 interfaceC10978fh0) {
        throw new IllegalAccessError("You cannot set the modifier of an EmittableSizeBox");
    }

    @Override // p000.InterfaceC8578zZ
    /* renamed from: b */
    public final InterfaceC10978fh0 mo208b() {
        InterfaceC10978fh0 mo208b;
        InterfaceC8578zZ interfaceC8578zZ = (InterfaceC8578zZ) AbstractC8207tz.m34816l1(this.f6464b);
        return (interfaceC8578zZ == null || (mo208b = interfaceC8578zZ.mo208b()) == null) ? AbstractC13032sC2.m34197u(C10652dh0.f43526a) : mo208b;
    }

    @Override // p000.InterfaceC8578zZ
    public final InterfaceC8578zZ copy() {
        C0365FZ c0365fz = new C0365FZ();
        c0365fz.f4307c = this.f4307c;
        c0365fz.f4308d = this.f4308d;
        ArrayList arrayList = this.f6464b;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((InterfaceC8578zZ) it.next()).copy());
        }
        c0365fz.f6464b.addAll(arrayList2);
        return c0365fz;
    }

    public final String toString() {
        return "EmittableSizeBox(size=" + ((Object) C0625JV.m3803c(this.f4307c)) + ", sizeMode=" + this.f4308d + ", children=[\n" + m3605c() + "\n])";
    }
}
