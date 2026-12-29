package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: gv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6660gv extends Ws2 {

    /* renamed from: k */
    public final ArrayList f45916k;

    /* renamed from: l */
    public int f45917l;

    public C6660gv(C7662mE c7662mE, int i) {
        super(c7662mE);
        C7662mE c7662mE2;
        ArrayList arrayList = new ArrayList();
        this.f45916k = arrayList;
        this.f17227f = i;
        C7662mE c7662mE3 = this.f17223b;
        C7662mE m32429m = c7662mE3.m32429m(i);
        while (true) {
            c7662mE2 = c7662mE3;
            c7662mE3 = m32429m;
            if (c7662mE3 == null) {
                break;
            } else {
                m32429m = c7662mE3.m32429m(this.f17227f);
            }
        }
        this.f17223b = c7662mE2;
        int i2 = this.f17227f;
        arrayList.add(i2 == 0 ? c7662mE2.f52242d : i2 == 1 ? c7662mE2.f52244e : null);
        C7662mE m32428l = c7662mE2.m32428l(this.f17227f);
        while (m32428l != null) {
            int i3 = this.f17227f;
            arrayList.add(i3 == 0 ? m32428l.f52242d : i3 == 1 ? m32428l.f52244e : null);
            m32428l = m32428l.m32428l(this.f17227f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Ws2 ws2 = (Ws2) it.next();
            int i4 = this.f17227f;
            if (i4 == 0) {
                ws2.f17223b.f52238b = this;
            } else if (i4 == 1) {
                ws2.f17223b.f52240c = this;
            }
        }
        if (this.f17227f == 0 && ((C7725nE) this.f17223b.f52229T).f53066v0 && arrayList.size() > 1) {
            this.f17223b = ((Ws2) AbstractC8323vk.m35196g(1, arrayList)).f17223b;
        }
        this.f45917l = this.f17227f == 0 ? this.f17223b.f52253i0 : this.f17223b.f52255j0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:288:0x0392, code lost:
    
        r2 = r2 - r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    @Override // p000.InterfaceC6628gR
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo4183a(p000.InterfaceC6628gR r28) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6660gv.mo4183a(gR):void");
    }

    @Override // p000.Ws2
    /* renamed from: d */
    public final void mo4184d() {
        ArrayList arrayList = this.f45916k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Ws2) it.next()).mo4184d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C7662mE c7662mE = ((Ws2) arrayList.get(0)).f17223b;
        C7662mE c7662mE2 = ((Ws2) arrayList.get(size - 1)).f17223b;
        int i = this.f17227f;
        C7534kR c7534kR = this.f17230i;
        C7534kR c7534kR2 = this.f17229h;
        if (i == 0) {
            C1150RD c1150rd = c7662mE.f52218I;
            C1150RD c1150rd2 = c7662mE2.f52220K;
            C7534kR m8022i = Ws2.m8022i(c1150rd, 0);
            int m6273e = c1150rd.m6273e();
            C7662mE m29862m = m29862m();
            if (m29862m != null) {
                m6273e = m29862m.f52218I.m6273e();
            }
            if (m8022i != null) {
                Ws2.m8020b(c7534kR2, m8022i, m6273e);
            }
            C7534kR m8022i2 = Ws2.m8022i(c1150rd2, 0);
            int m6273e2 = c1150rd2.m6273e();
            C7662mE m29863n = m29863n();
            if (m29863n != null) {
                m6273e2 = m29863n.f52220K.m6273e();
            }
            if (m8022i2 != null) {
                Ws2.m8020b(c7534kR, m8022i2, -m6273e2);
            }
        } else {
            C1150RD c1150rd3 = c7662mE.f52219J;
            C1150RD c1150rd4 = c7662mE2.f52221L;
            C7534kR m8022i3 = Ws2.m8022i(c1150rd3, 1);
            int m6273e3 = c1150rd3.m6273e();
            C7662mE m29862m2 = m29862m();
            if (m29862m2 != null) {
                m6273e3 = m29862m2.f52219J.m6273e();
            }
            if (m8022i3 != null) {
                Ws2.m8020b(c7534kR2, m8022i3, m6273e3);
            }
            C7534kR m8022i4 = Ws2.m8022i(c1150rd4, 1);
            int m6273e4 = c1150rd4.m6273e();
            C7662mE m29863n2 = m29863n();
            if (m29863n2 != null) {
                m6273e4 = m29863n2.f52221L.m6273e();
            }
            if (m8022i4 != null) {
                Ws2.m8020b(c7534kR, m8022i4, -m6273e4);
            }
        }
        c7534kR2.f50837a = this;
        c7534kR.f50837a = this;
    }

    @Override // p000.Ws2
    /* renamed from: e */
    public final void mo4185e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f45916k;
            if (i >= arrayList.size()) {
                return;
            }
            ((Ws2) arrayList.get(i)).mo4185e();
            i++;
        }
    }

    @Override // p000.Ws2
    /* renamed from: f */
    public final void mo4186f() {
        this.f17224c = null;
        Iterator it = this.f45916k.iterator();
        while (it.hasNext()) {
            ((Ws2) it.next()).mo4186f();
        }
    }

    @Override // p000.Ws2
    /* renamed from: j */
    public final long mo8025j() {
        ArrayList arrayList = this.f45916k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = r5.f17230i.f50842f + ((Ws2) arrayList.get(i)).mo8025j() + j + r5.f17229h.f50842f;
        }
        return j;
    }

    @Override // p000.Ws2
    /* renamed from: k */
    public final boolean mo4187k() {
        ArrayList arrayList = this.f45916k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((Ws2) arrayList.get(i)).mo4187k()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public final C7662mE m29862m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f45916k;
            if (i >= arrayList.size()) {
                return null;
            }
            C7662mE c7662mE = ((Ws2) arrayList.get(i)).f17223b;
            if (c7662mE.f52249g0 != 8) {
                return c7662mE;
            }
            i++;
        }
    }

    /* renamed from: n */
    public final C7662mE m29863n() {
        ArrayList arrayList = this.f45916k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C7662mE c7662mE = ((Ws2) arrayList.get(size)).f17223b;
            if (c7662mE.f52249g0 != 8) {
                return c7662mE;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f17227f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.f45916k.iterator();
        while (it.hasNext()) {
            Ws2 ws2 = (Ws2) it.next();
            sb.append("<");
            sb.append(ws2);
            sb.append("> ");
        }
        return sb.toString();
    }
}
