package p000;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Se2 implements InterfaceC0278EE, InterfaceC8258um {

    /* renamed from: a */
    public final boolean f14045a;

    /* renamed from: b */
    public final ArrayList f14046b = new ArrayList();

    /* renamed from: c */
    public final int f14047c;

    /* renamed from: d */
    public final C13021s90 f14048d;

    /* renamed from: e */
    public final C13021s90 f14049e;

    /* renamed from: f */
    public final C13021s90 f14050f;

    public Se2(AbstractC8526ym abstractC8526ym, C10454cT1 c10454cT1) {
        this.f14045a = c10454cT1.f22534e;
        this.f14047c = c10454cT1.f22530a;
        C13021s90 mo5012l0 = c10454cT1.f22531b.mo5012l0();
        this.f14048d = mo5012l0;
        C13021s90 mo5012l02 = c10454cT1.f22532c.mo5012l0();
        this.f14049e = mo5012l02;
        C13021s90 mo5012l03 = c10454cT1.f22533d.mo5012l0();
        this.f14050f = mo5012l03;
        abstractC8526ym.m36208f(mo5012l0);
        abstractC8526ym.m36208f(mo5012l02);
        abstractC8526ym.m36208f(mo5012l03);
        mo5012l0.m35837a(this);
        mo5012l02.m35837a(this);
        mo5012l03.m35837a(this);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f14046b;
            if (i >= arrayList.size()) {
                return;
            }
            ((InterfaceC8258um) arrayList.get(i)).mo1932a();
            i++;
        }
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
    }

    /* renamed from: c */
    public final void m6765c(InterfaceC8258um interfaceC8258um) {
        this.f14046b.add(interfaceC8258um);
    }
}
