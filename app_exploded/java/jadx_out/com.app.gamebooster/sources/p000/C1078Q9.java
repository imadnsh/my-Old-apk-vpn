package p000;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: Q9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1078Q9 implements InterfaceC9763Uo1 {

    /* renamed from: a */
    public XM0 f12276a;

    /* renamed from: b */
    public C14217zZ1 f12277b;

    /* renamed from: c */
    public C10931fN0 f12278c;

    /* renamed from: d */
    public C12577pT1 f12279d;

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: a */
    public final void mo5915a(B82 b82, C10038Zr0 c10038Zr0, C0567Ib c0567Ib, C7459jG c7459jG) {
        m5925j(new C0678K9(b82, this, c10038Zr0, c0567Ib, c7459jG, 0));
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: b */
    public final void mo5916b() {
        m5925j(null);
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: c */
    public final void mo5917c() {
        C14217zZ1 c14217zZ1 = this.f12277b;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(null);
        }
        this.f12277b = null;
        S31 m5924i = m5924i();
        if (m5924i != null) {
            ((C12577pT1) m5924i).mo6631c();
        }
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: d */
    public final void mo5918d(B82 b82, B82 b822) {
        C10931fN0 c10931fN0 = this.f12278c;
        if (c10931fN0 != null) {
            boolean z = (C13512v92.m35087b(c10931fN0.f44938h.f883b, b822.f883b) && AbstractC10379bz0.m10859k(c10931fN0.f44938h.f884c, b822.f884c)) ? false : true;
            c10931fN0.f44938h = b822;
            int size = c10931fN0.f44940j.size();
            for (int i = 0; i < size; i++) {
                InputConnectionC10098aE1 inputConnectionC10098aE1 = (InputConnectionC10098aE1) ((WeakReference) c10931fN0.f44940j.get(i)).get();
                if (inputConnectionC10098aE1 != null) {
                    inputConnectionC10098aE1.f19901g = b822;
                }
            }
            ZM0 zm0 = c10931fN0.f44943m;
            synchronized (zm0.f19210c) {
                zm0.f19217j = null;
                zm0.f19219l = null;
                zm0.f19218k = null;
                zm0.f19220m = null;
                zm0.f19221n = null;
            }
            if (AbstractC10379bz0.m10859k(b82, b822)) {
                if (z) {
                    C9076Hw0 c9076Hw0 = c10931fN0.f44932b;
                    int m35091f = C13512v92.m35091f(b822.f883b);
                    int m35090e = C13512v92.m35090e(b822.f883b);
                    C13512v92 c13512v92 = c10931fN0.f44938h.f884c;
                    int m35091f2 = c13512v92 != null ? C13512v92.m35091f(c13512v92.f58877a) : -1;
                    C13512v92 c13512v922 = c10931fN0.f44938h.f884c;
                    c9076Hw0.m3338D().updateSelection((View) c9076Hw0.f6090b, m35091f, m35090e, m35091f2, c13512v922 != null ? C13512v92.m35090e(c13512v922.f58877a) : -1);
                    return;
                }
                return;
            }
            if (b82 != null && (!AbstractC10379bz0.m10859k(b82.f882a.f59823b, b822.f882a.f59823b) || (C13512v92.m35087b(b82.f883b, b822.f883b) && !AbstractC10379bz0.m10859k(b82.f884c, b822.f884c)))) {
                C9076Hw0 c9076Hw02 = c10931fN0.f44932b;
                c9076Hw02.m3338D().restartInput((View) c9076Hw02.f6090b);
                return;
            }
            int size2 = c10931fN0.f44940j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                InputConnectionC10098aE1 inputConnectionC10098aE12 = (InputConnectionC10098aE1) ((WeakReference) c10931fN0.f44940j.get(i2)).get();
                if (inputConnectionC10098aE12 != null) {
                    B82 b823 = c10931fN0.f44938h;
                    C9076Hw0 c9076Hw03 = c10931fN0.f44932b;
                    if (inputConnectionC10098aE12.f19905k) {
                        inputConnectionC10098aE12.f19901g = b823;
                        if (inputConnectionC10098aE12.f19903i) {
                            c9076Hw03.m3338D().updateExtractedText((View) c9076Hw03.f6090b, inputConnectionC10098aE12.f19902h, AbstractC12776qh2.m33639h(b823));
                        }
                        C13512v92 c13512v923 = b823.f884c;
                        long j = b823.f883b;
                        int m35091f3 = c13512v923 != null ? C13512v92.m35091f(c13512v923.f58877a) : -1;
                        C13512v92 c13512v924 = b823.f884c;
                        c9076Hw03.m3338D().updateSelection((View) c9076Hw03.f6090b, C13512v92.m35091f(j), C13512v92.m35090e(j), m35091f3, c13512v924 != null ? C13512v92.m35090e(c13512v924.f58877a) : -1);
                    }
                }
            }
        }
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: e */
    public final void mo5919e() {
        InterfaceC13400uX1 interfaceC13400uX1;
        XM0 xm0 = this.f12276a;
        if (xm0 == null || (interfaceC13400uX1 = (InterfaceC13400uX1) AbstractC10379bz0.m10819B(xm0, AbstractC1277TC.f14559p)) == null) {
            return;
        }
        ((C1028PQ) interfaceC13400uX1).m5618a();
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: f */
    public final void mo5920f(C11403iE1 c11403iE1) {
        Rect rect;
        C10931fN0 c10931fN0 = this.f12278c;
        if (c10931fN0 != null) {
            c10931fN0.f44942l = new Rect(C10987fk0.m29576l0(c11403iE1.f47005a), C10987fk0.m29576l0(c11403iE1.f47006b), C10987fk0.m29576l0(c11403iE1.f47007c), C10987fk0.m29576l0(c11403iE1.f47008d));
            if (!c10931fN0.f44940j.isEmpty() || (rect = c10931fN0.f44942l) == null) {
                return;
            }
            c10931fN0.f44931a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: g */
    public final void mo5921g() {
        InterfaceC13400uX1 interfaceC13400uX1;
        XM0 xm0 = this.f12276a;
        if (xm0 == null || (interfaceC13400uX1 = (InterfaceC13400uX1) AbstractC10379bz0.m10819B(xm0, AbstractC1277TC.f14559p)) == null) {
            return;
        }
        ((C1028PQ) interfaceC13400uX1).m5619b();
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: h */
    public final void mo5922h(B82 b82, InterfaceC13578vd1 interfaceC13578vd1, C10738e92 c10738e92, J72 j72, C11403iE1 c11403iE1, C11403iE1 c11403iE12) {
        C10931fN0 c10931fN0 = this.f12278c;
        if (c10931fN0 != null) {
            ZM0 zm0 = c10931fN0.f44943m;
            synchronized (zm0.f19210c) {
                try {
                    zm0.f19217j = b82;
                    zm0.f19219l = interfaceC13578vd1;
                    zm0.f19218k = c10738e92;
                    zm0.f19220m = c11403iE1;
                    zm0.f19221n = c11403iE12;
                    if (!zm0.f19212e) {
                        if (zm0.f19211d) {
                        }
                    }
                    zm0.m8950a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: i */
    public final S31 m5924i() {
        C12577pT1 c12577pT1 = this.f12279d;
        if (c12577pT1 != null) {
            return c12577pT1;
        }
        if (!P12.f11317a) {
            return null;
        }
        C12577pT1 m7245d = U51.m7245d(1, 0, EnumC6392cr.f42844c, 2);
        this.f12279d = m7245d;
        return m7245d;
    }

    /* renamed from: j */
    public final void m5925j(C0678K9 c0678k9) {
        XM0 xm0 = this.f12276a;
        if (xm0 == null) {
            return;
        }
        this.f12277b = xm0.isAttached() ? AbstractC13263th0.m34687G(xm0.getCoroutineScope(), null, EnumC1408VG.f16170d, new WM0(xm0, new C1011P9(c0678k9, this, xm0, null), null), 1) : null;
    }

    /* renamed from: k */
    public final void m5926k(XM0 xm0) {
        if (this.f12276a != xm0) {
            AbstractC13634vw0.m35246c("Expected textInputModifierNode to be " + xm0 + " but was " + this.f12276a);
        }
        this.f12276a = null;
    }
}
