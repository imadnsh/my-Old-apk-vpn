package p000;

/* renamed from: Xi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9912Xi0 extends Ws2 {
    @Override // p000.InterfaceC6628gR
    /* renamed from: a */
    public final void mo4183a(InterfaceC6628gR interfaceC6628gR) {
        C7534kR c7534kR = this.f17229h;
        if (c7534kR.f50839c && !c7534kR.f50846j) {
            c7534kR.mo5207d((int) ((((C7534kR) c7534kR.f50848l.get(0)).f50843g * ((C9858Wi0) this.f17223b).f17140q0) + 0.5f));
        }
    }

    @Override // p000.Ws2
    /* renamed from: d */
    public final void mo4184d() {
        C7662mE c7662mE = this.f17223b;
        C9858Wi0 c9858Wi0 = (C9858Wi0) c7662mE;
        int i = c9858Wi0.f17141r0;
        int i2 = c9858Wi0.f17142s0;
        int i3 = c9858Wi0.f17144u0;
        C7534kR c7534kR = this.f17229h;
        if (i3 == 1) {
            if (i != -1) {
                c7534kR.f50848l.add(c7662mE.f52229T.f52242d.f17229h);
                this.f17223b.f52229T.f52242d.f17229h.f50847k.add(c7534kR);
                c7534kR.f50842f = i;
            } else if (i2 != -1) {
                c7534kR.f50848l.add(c7662mE.f52229T.f52242d.f17230i);
                this.f17223b.f52229T.f52242d.f17230i.f50847k.add(c7534kR);
                c7534kR.f50842f = -i2;
            } else {
                c7534kR.f50838b = true;
                c7534kR.f50848l.add(c7662mE.f52229T.f52242d.f17230i);
                this.f17223b.f52229T.f52242d.f17230i.f50847k.add(c7534kR);
            }
            m8236m(this.f17223b.f52242d.f17229h);
            m8236m(this.f17223b.f52242d.f17230i);
            return;
        }
        if (i != -1) {
            c7534kR.f50848l.add(c7662mE.f52229T.f52244e.f17229h);
            this.f17223b.f52229T.f52244e.f17229h.f50847k.add(c7534kR);
            c7534kR.f50842f = i;
        } else if (i2 != -1) {
            c7534kR.f50848l.add(c7662mE.f52229T.f52244e.f17230i);
            this.f17223b.f52229T.f52244e.f17230i.f50847k.add(c7534kR);
            c7534kR.f50842f = -i2;
        } else {
            c7534kR.f50838b = true;
            c7534kR.f50848l.add(c7662mE.f52229T.f52244e.f17230i);
            this.f17223b.f52229T.f52244e.f17230i.f50847k.add(c7534kR);
        }
        m8236m(this.f17223b.f52244e.f17229h);
        m8236m(this.f17223b.f52244e.f17230i);
    }

    @Override // p000.Ws2
    /* renamed from: e */
    public final void mo4185e() {
        C7662mE c7662mE = this.f17223b;
        int i = ((C9858Wi0) c7662mE).f17144u0;
        C7534kR c7534kR = this.f17229h;
        if (i == 1) {
            c7662mE.f52234Y = c7534kR.f50843g;
        } else {
            c7662mE.f52235Z = c7534kR.f50843g;
        }
    }

    @Override // p000.Ws2
    /* renamed from: f */
    public final void mo4186f() {
        this.f17229h.m31920c();
    }

    @Override // p000.Ws2
    /* renamed from: k */
    public final boolean mo4187k() {
        return false;
    }

    /* renamed from: m */
    public final void m8236m(C7534kR c7534kR) {
        C7534kR c7534kR2 = this.f17229h;
        c7534kR2.f50847k.add(c7534kR);
        c7534kR.f50848l.add(c7534kR2);
    }
}
