package p000;

import java.util.Iterator;

/* renamed from: Vj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9806Vj0 extends Ws2 {
    @Override // p000.InterfaceC6628gR
    /* renamed from: a */
    public final void mo4183a(InterfaceC6628gR interfaceC6628gR) {
        C2040cm c2040cm = (C2040cm) this.f17223b;
        int i = c2040cm.f22763s0;
        C7534kR c7534kR = this.f17229h;
        Iterator it = c7534kR.f50848l.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((C7534kR) it.next()).f50843g;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            c7534kR.mo5207d(i3 + c2040cm.f22765u0);
        } else {
            c7534kR.mo5207d(i2 + c2040cm.f22765u0);
        }
    }

    @Override // p000.Ws2
    /* renamed from: d */
    public final void mo4184d() {
        C7662mE c7662mE = this.f17223b;
        if (c7662mE instanceof C2040cm) {
            C7534kR c7534kR = this.f17229h;
            c7534kR.f50838b = true;
            C2040cm c2040cm = (C2040cm) c7662mE;
            int i = c2040cm.f22763s0;
            boolean z = c2040cm.f22764t0;
            int i2 = 0;
            if (i == 0) {
                c7534kR.f50841e = 4;
                while (i2 < c2040cm.f17154r0) {
                    C7662mE c7662mE2 = c2040cm.f17153q0[i2];
                    if (z || c7662mE2.f52249g0 != 8) {
                        C7534kR c7534kR2 = c7662mE2.f52242d.f17229h;
                        c7534kR2.f50847k.add(c7534kR);
                        c7534kR.f50848l.add(c7534kR2);
                    }
                    i2++;
                }
                m7731m(this.f17223b.f52242d.f17229h);
                m7731m(this.f17223b.f52242d.f17230i);
                return;
            }
            if (i == 1) {
                c7534kR.f50841e = 5;
                while (i2 < c2040cm.f17154r0) {
                    C7662mE c7662mE3 = c2040cm.f17153q0[i2];
                    if (z || c7662mE3.f52249g0 != 8) {
                        C7534kR c7534kR3 = c7662mE3.f52242d.f17230i;
                        c7534kR3.f50847k.add(c7534kR);
                        c7534kR.f50848l.add(c7534kR3);
                    }
                    i2++;
                }
                m7731m(this.f17223b.f52242d.f17229h);
                m7731m(this.f17223b.f52242d.f17230i);
                return;
            }
            if (i == 2) {
                c7534kR.f50841e = 6;
                while (i2 < c2040cm.f17154r0) {
                    C7662mE c7662mE4 = c2040cm.f17153q0[i2];
                    if (z || c7662mE4.f52249g0 != 8) {
                        C7534kR c7534kR4 = c7662mE4.f52244e.f17229h;
                        c7534kR4.f50847k.add(c7534kR);
                        c7534kR.f50848l.add(c7534kR4);
                    }
                    i2++;
                }
                m7731m(this.f17223b.f52244e.f17229h);
                m7731m(this.f17223b.f52244e.f17230i);
                return;
            }
            if (i != 3) {
                return;
            }
            c7534kR.f50841e = 7;
            while (i2 < c2040cm.f17154r0) {
                C7662mE c7662mE5 = c2040cm.f17153q0[i2];
                if (z || c7662mE5.f52249g0 != 8) {
                    C7534kR c7534kR5 = c7662mE5.f52244e.f17230i;
                    c7534kR5.f50847k.add(c7534kR);
                    c7534kR.f50848l.add(c7534kR5);
                }
                i2++;
            }
            m7731m(this.f17223b.f52244e.f17229h);
            m7731m(this.f17223b.f52244e.f17230i);
        }
    }

    @Override // p000.Ws2
    /* renamed from: e */
    public final void mo4185e() {
        C7662mE c7662mE = this.f17223b;
        if (c7662mE instanceof C2040cm) {
            int i = ((C2040cm) c7662mE).f22763s0;
            C7534kR c7534kR = this.f17229h;
            if (i == 0 || i == 1) {
                c7662mE.f52234Y = c7534kR.f50843g;
            } else {
                c7662mE.f52235Z = c7534kR.f50843g;
            }
        }
    }

    @Override // p000.Ws2
    /* renamed from: f */
    public final void mo4186f() {
        this.f17224c = null;
        this.f17229h.m31920c();
    }

    @Override // p000.Ws2
    /* renamed from: k */
    public final boolean mo4187k() {
        return false;
    }

    /* renamed from: m */
    public final void m7731m(C7534kR c7534kR) {
        C7534kR c7534kR2 = this.f17229h;
        c7534kR2.f50847k.add(c7534kR);
        c7534kR.f50848l.add(c7534kR2);
    }
}
