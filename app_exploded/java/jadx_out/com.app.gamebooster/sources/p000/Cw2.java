package p000;

import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Cw2 implements InterfaceC12335ny2 {

    /* renamed from: f */
    public static final Cw2 f2313f;

    /* renamed from: a */
    public C10900f91 f2314a;

    /* renamed from: b */
    public Date f2315b;

    /* renamed from: c */
    public boolean f2316c;

    /* renamed from: d */
    public C14130yy2 f2317d;

    /* renamed from: e */
    public boolean f2318e;

    static {
        C14130yy2 c14130yy2 = new C14130yy2(1);
        Cw2 cw2 = new Cw2();
        cw2.f2314a = new C10900f91();
        cw2.f2317d = c14130yy2;
        f2313f = cw2;
    }

    @Override // p000.InterfaceC12335ny2
    /* renamed from: a */
    public final void mo1424a(boolean z) {
        if (!this.f2318e && z) {
            this.f2314a.getClass();
            Date date = new Date();
            Date date2 = this.f2315b;
            if (date2 == null || date.after(date2)) {
                this.f2315b = date;
                if (this.f2316c) {
                    Iterator it = Collections.unmodifiableCollection(Vx2.f16595c.f16597b).iterator();
                    while (it.hasNext()) {
                        AbstractC0535I5 abstractC0535I5 = ((Ww2) it.next()).f17308e;
                        Date date3 = this.f2315b;
                        abstractC0535I5.m3420e(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.f2318e = z;
    }
}
