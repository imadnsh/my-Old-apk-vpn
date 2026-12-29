package p000;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: ao1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10184ao1 extends AbstractC8341w0 {

    /* renamed from: t */
    public final C0495HS f21529t;

    /* renamed from: u */
    public final InterfaceC10629dZ0 f21530u;

    /* renamed from: v */
    public C0315Eo f21531v;

    /* renamed from: w */
    public InterfaceC12024m32 f21532w;

    /* renamed from: x */
    public boolean f21533x;

    public C10184ao1(Resources resources, C8500yQ c8500yQ, C7954qN c7954qN, C10084a91 c10084a91, ScheduledExecutorServiceC13920xi2 scheduledExecutorServiceC13920xi2, InterfaceC10629dZ0 interfaceC10629dZ0) {
        super(c8500yQ, scheduledExecutorServiceC13920xi2);
        this.f21529t = new C0495HS(resources, c7954qN, c10084a91);
        this.f21530u = interfaceC10629dZ0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public static TL1 m10464q(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof TL1) {
            return (TL1) drawable;
        }
        if (drawable instanceof InterfaceC1035PW) {
            return m10464q(((InterfaceC1035PW) drawable).mo1919q());
        }
        if (!(drawable instanceof K50)) {
            return null;
        }
        K50 k50 = (K50) drawable;
        int length = k50.f7610c.length;
        for (int i = 0; i < length; i++) {
            TL1 m10464q = m10464q(k50.m3961d(i));
            if (m10464q != null) {
                return m10464q;
            }
        }
        return null;
    }

    @Override // p000.AbstractC8341w0
    /* renamed from: b */
    public final Drawable mo10465b(Object obj) {
        C0025AN c0025an = (C0025AN) obj;
        try {
            AbstractC12602pe0.m33331F();
            AbstractC8978Ga2.m2710o(C0025AN.m160C(c0025an));
            InterfaceC1458Vy interfaceC1458Vy = (InterfaceC1458Vy) c0025an.m169p();
            m10467r(interfaceC1458Vy);
            Drawable mo3179b = this.f21529t.mo3179b(interfaceC1458Vy);
            if (mo3179b != null) {
                return mo3179b;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + interfaceC1458Vy);
        } finally {
            AbstractC12602pe0.m33331F();
        }
    }

    @Override // p000.AbstractC8341w0
    /* renamed from: d */
    public final C11660jr0 mo10466d(Object obj) {
        C0025AN c0025an = (C0025AN) obj;
        AbstractC8978Ga2.m2710o(C0025AN.m160C(c0025an));
        AbstractC6779im abstractC6779im = (AbstractC6779im) ((InterfaceC1458Vy) c0025an.m169p());
        if (abstractC6779im.f47304b == null) {
            int width = abstractC6779im.getWidth();
            int height = abstractC6779im.getHeight();
            abstractC6779im.mo522E();
            abstractC6779im.mo523W();
            abstractC6779im.f47304b = new C11660jr0(width, height, abstractC6779im.f47303a);
        }
        return abstractC6779im.f47304b;
    }

    /* renamed from: r */
    public final void m10467r(InterfaceC1458Vy interfaceC1458Vy) {
        TL1 m10464q;
        if (this.f21533x) {
            if (this.f59450g == null) {
                C1746aM c1746aM = new C1746aM();
                m35261a(new C13619vr0(c1746aM));
                this.f59450g = c1746aM;
                C10014Zf0 c10014Zf0 = this.f59449f;
                if (c10014Zf0 != null) {
                    C14023yJ1 c14023yJ1 = c10014Zf0.f19474d;
                    c14023yJ1.f61023d = c1746aM;
                    c14023yJ1.invalidateSelf();
                }
            }
            C1746aM c1746aM2 = this.f59450g;
            if (c1746aM2 != null) {
                String str = this.f59451h;
                c1746aM2.getClass();
                if (str == null) {
                    str = "none";
                }
                c1746aM2.f19970a = str;
                c1746aM2.invalidateSelf();
                C10014Zf0 c10014Zf02 = this.f59449f;
                c1746aM2.f19974e = (c10014Zf02 == null || (m10464q = m10464q(c10014Zf02.f19474d)) == null) ? null : m10464q.f14661d;
                Object obj = this.f59452i;
                String obj2 = obj != null ? obj.toString() : null;
                if (obj2 != null) {
                    c1746aM2.f19975f.put("cc", obj2);
                }
                if (interfaceC1458Vy == null) {
                    c1746aM2.m9241b();
                    return;
                }
                int width = interfaceC1458Vy.getWidth();
                int height = interfaceC1458Vy.getHeight();
                c1746aM2.f19971b = width;
                c1746aM2.f19972c = height;
                c1746aM2.invalidateSelf();
                c1746aM2.f19973d = interfaceC1458Vy.mo522E();
            }
        }
    }

    /* renamed from: s */
    public final void m10468s(InterfaceC1958bX interfaceC1958bX) {
        if (AbstractC13498v50.f58836a.m7861m(2)) {
            AbstractC13498v50.m35068n(AbstractC8341w0.f59443s, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.f59451h, interfaceC1958bX);
        }
        this.f59444a.m9276a(interfaceC1958bX != null ? EnumC1690ZW.f19309a : EnumC1690ZW.f19310b);
        if (this.f59454k) {
            this.f59445b.m36084b(this);
            m35271m();
        }
        C10014Zf0 c10014Zf0 = this.f59449f;
        if (c10014Zf0 != null) {
            C14023yJ1 c14023yJ1 = c10014Zf0.f19474d;
            c14023yJ1.f61023d = null;
            c14023yJ1.invalidateSelf();
            this.f59449f = null;
        }
        if (interfaceC1958bX != null) {
            if (!(interfaceC1958bX instanceof C10014Zf0)) {
                throw new IllegalArgumentException();
            }
            C10014Zf0 c10014Zf02 = (C10014Zf0) interfaceC1958bX;
            this.f59449f = c10014Zf02;
            C1746aM c1746aM = this.f59450g;
            C14023yJ1 c14023yJ12 = c10014Zf02.f19474d;
            c14023yJ12.f61023d = c1746aM;
            c14023yJ12.invalidateSelf();
        }
        m10467r(null);
    }

    @Override // p000.AbstractC8341w0
    public final String toString() {
        C7473jU m1094j0 = C90.m1094j0(this);
        m1094j0.m31524f(super.toString(), "super");
        m1094j0.m31524f(this.f21532w, "dataSourceSupplier");
        return m1094j0.toString();
    }
}
