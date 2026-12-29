package p000;

import java.util.Iterator;

/* renamed from: OT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C0965OT extends C7534kR {

    /* renamed from: m */
    public int f10906m;

    public C0965OT(Ws2 ws2) {
        super(ws2);
        if (ws2 instanceof C10664dl0) {
            this.f50841e = 2;
        } else {
            this.f50841e = 3;
        }
    }

    @Override // p000.C7534kR
    /* renamed from: d */
    public final void mo5207d(int i) {
        if (this.f50846j) {
            return;
        }
        this.f50846j = true;
        this.f50843g = i;
        Iterator it = this.f50847k.iterator();
        while (it.hasNext()) {
            InterfaceC6628gR interfaceC6628gR = (InterfaceC6628gR) it.next();
            interfaceC6628gR.mo4183a(interfaceC6628gR);
        }
    }
}
