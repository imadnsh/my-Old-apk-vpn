package p000;

import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Qw2 implements InterfaceC12172my2 {

    /* renamed from: f */
    public static final Qw2 f12798f;

    /* renamed from: a */
    public C10737e91 f12799a;

    /* renamed from: b */
    public Date f12800b;

    /* renamed from: c */
    public boolean f12801c;

    /* renamed from: d */
    public C14130yy2 f12802d;

    /* renamed from: e */
    public boolean f12803e;

    static {
        C14130yy2 c14130yy2 = new C14130yy2(0);
        Qw2 qw2 = new Qw2();
        qw2.f12799a = new C10737e91();
        qw2.f12802d = c14130yy2;
        f12798f = qw2;
    }

    @Override // p000.InterfaceC12172my2
    /* renamed from: a */
    public final void mo6120a(boolean z) {
        if (!this.f12803e && z) {
            this.f12799a.getClass();
            Date date = new Date();
            Date date2 = this.f12800b;
            if (date2 == null || date.after(date2)) {
                this.f12800b = date;
                if (this.f12801c) {
                    Iterator it = Collections.unmodifiableCollection(Px2.f12065c.f12067b).iterator();
                    while (it.hasNext()) {
                        AbstractC0535I5 abstractC0535I5 = ((Xw2) it.next()).f18140e;
                        Date date3 = this.f12800b;
                        abstractC0535I5.m3420e(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.f12803e = z;
    }
}
