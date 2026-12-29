package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: de2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10645de2 {

    /* renamed from: a */
    public final C9568Qz0 f43501a;

    /* renamed from: b */
    public final C10645de2 f43502b;

    /* renamed from: c */
    public final String f43503c;

    /* renamed from: d */
    public final C9433Ol1 f43504d = AbstractC11621je0.m31648I(m28847c());

    /* renamed from: e */
    public final C9433Ol1 f43505e = AbstractC11621je0.m31648I(new Yd2(m28847c(), m28847c()));

    /* renamed from: f */
    public final C9325Ml1 f43506f = new C9325Ml1(0);

    /* renamed from: g */
    public final C9325Ml1 f43507g = new C9325Ml1(Long.MIN_VALUE);

    /* renamed from: h */
    public final C9433Ol1 f43508h;

    /* renamed from: i */
    public final C11930lX1 f43509i;

    /* renamed from: j */
    public final C11930lX1 f43510j;

    /* renamed from: k */
    public final C9433Ol1 f43511k;

    public C10645de2(C9568Qz0 c9568Qz0, C10645de2 c10645de2, String str) {
        this.f43501a = c9568Qz0;
        this.f43502b = c10645de2;
        this.f43503c = str;
        Boolean bool = Boolean.FALSE;
        this.f43508h = AbstractC11621je0.m31648I(bool);
        this.f43509i = new C11930lX1();
        this.f43510j = new C11930lX1();
        this.f43511k = AbstractC11621je0.m31648I(bool);
        AbstractC11621je0.m31691t(new Rd2(this, 1));
    }

    /* renamed from: a */
    public final void m28845a(Object obj, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c6548fC.m29349f(obj) : c6548fC.m29353h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(this) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            if (m28851g()) {
                c6548fC.m29337Y(416369985);
            } else {
                c6548fC.m29337Y(466062241);
                m28855k(obj);
                int i3 = i2 & 112;
                boolean z = i3 == 32;
                Object m29325L = c6548fC.m29325L();
                Z81 z81 = C1472WB.f16785a;
                if (z || m29325L == z81) {
                    m29325L = AbstractC11621je0.m31691t(new Rd2(this, 0));
                    c6548fC.m29358j0(m29325L);
                }
                if (((Boolean) ((InterfaceC10548d02) m29325L).getValue()).booleanValue()) {
                    c6548fC.m29337Y(466470356);
                    Object m29325L2 = c6548fC.m29325L();
                    if (m29325L2 == z81) {
                        m29325L2 = AbstractC9028Gz0.m2850H(c6548fC);
                        c6548fC.m29358j0(m29325L2);
                    }
                    InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) m29325L2;
                    boolean m29353h = c6548fC.m29353h(interfaceC1218SG) | (i3 == 32);
                    Object m29325L3 = c6548fC.m29325L();
                    if (m29353h || m29325L3 == z81) {
                        m29325L3 = new UN1(7, interfaceC1218SG, this);
                        c6548fC.m29358j0(m29325L3);
                    }
                    AbstractC9028Gz0.m2875d(interfaceC1218SG, this, (Function1) m29325L3, c6548fC);
                } else {
                    c6548fC.m29337Y(416369985);
                }
                c6548fC.m29367p(false);
            }
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8517yd(this, obj, i, 10);
        }
    }

    /* renamed from: b */
    public final long m28846b() {
        C11930lX1 c11930lX1 = this.f43509i;
        int size = c11930lX1.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = Math.max(j, ((Zd2) c11930lX1.get(i)).f19460j.m4778h());
        }
        C11930lX1 c11930lX12 = this.f43510j;
        int size2 = c11930lX12.size();
        for (int i2 = 0; i2 < size2; i2++) {
            j = Math.max(j, ((C10645de2) c11930lX12.get(i2)).m28846b());
        }
        return j;
    }

    /* renamed from: c */
    public final Object m28847c() {
        return ((C9433Ol1) this.f43501a.f12838b).getValue();
    }

    /* renamed from: d */
    public final boolean m28848d() {
        C11930lX1 c11930lX1 = this.f43509i;
        int size = c11930lX1.size();
        for (int i = 0; i < size; i++) {
            ((Zd2) c11930lX1.get(i)).getClass();
        }
        C11930lX1 c11930lX12 = this.f43510j;
        int size2 = c11930lX12.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((C10645de2) c11930lX12.get(i2)).m28848d()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final long m28849e() {
        C10645de2 c10645de2 = this.f43502b;
        return c10645de2 != null ? c10645de2.m28849e() : this.f43506f.m4778h();
    }

    /* renamed from: f */
    public final Xd2 m28850f() {
        return (Xd2) this.f43505e.getValue();
    }

    /* renamed from: g */
    public final boolean m28851g() {
        return ((Boolean) this.f43511k.getValue()).booleanValue();
    }

    /* renamed from: h */
    public final void m28852h(long j, boolean z) {
        C9568Qz0 c9568Qz0 = this.f43501a;
        C9433Ol1 c9433Ol1 = (C9433Ol1) c9568Qz0.f12837a;
        C9325Ml1 c9325Ml1 = this.f43507g;
        if (c9325Ml1.m4778h() == Long.MIN_VALUE) {
            c9325Ml1.m4779i(j);
            ((C9433Ol1) c9568Qz0.f12837a).setValue(Boolean.TRUE);
        } else if (!((Boolean) c9433Ol1.getValue()).booleanValue()) {
            c9433Ol1.setValue(Boolean.TRUE);
        }
        this.f43508h.setValue(Boolean.FALSE);
        C11930lX1 c11930lX1 = this.f43509i;
        int size = c11930lX1.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            Zd2 zd2 = (Zd2) c11930lX1.get(i);
            C9433Ol1 c9433Ol12 = zd2.f19455e;
            C9433Ol1 c9433Ol13 = zd2.f19455e;
            if (!((Boolean) c9433Ol12.getValue()).booleanValue()) {
                long mo6753d = z ? zd2.m9019b().mo6753d() : j;
                zd2.f19458h.setValue(zd2.m9019b().mo6755f(mo6753d));
                zd2.f19459i = zd2.m9019b().mo6751b(mo6753d);
                if (zd2.m9019b().m6752c(mo6753d)) {
                    c9433Ol13.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c9433Ol13.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        C11930lX1 c11930lX12 = this.f43510j;
        int size2 = c11930lX12.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C10645de2 c10645de2 = (C10645de2) c11930lX12.get(i2);
            if (!AbstractC10379bz0.m10859k(c10645de2.f43504d.getValue(), c10645de2.m28847c())) {
                c10645de2.m28852h(j, z);
            }
            if (!AbstractC10379bz0.m10859k(c10645de2.f43504d.getValue(), c10645de2.m28847c())) {
                z2 = false;
            }
        }
        if (z2) {
            m28853i();
        }
    }

    /* renamed from: i */
    public final void m28853i() {
        this.f43507g.m4779i(Long.MIN_VALUE);
        Object value = this.f43504d.getValue();
        C9568Qz0 c9568Qz0 = this.f43501a;
        ((C9433Ol1) c9568Qz0.f12838b).setValue(value);
        if (this.f43502b == null) {
            this.f43506f.m4779i(0L);
        }
        ((C9433Ol1) c9568Qz0.f12837a).setValue(Boolean.FALSE);
        C11930lX1 c11930lX1 = this.f43510j;
        int size = c11930lX1.size();
        for (int i = 0; i < size; i++) {
            ((C10645de2) c11930lX1.get(i)).m28853i();
        }
    }

    /* renamed from: j */
    public final void m28854j(Object obj, Object obj2) {
        this.f43507g.m4779i(Long.MIN_VALUE);
        C9568Qz0 c9568Qz0 = this.f43501a;
        ((C9433Ol1) c9568Qz0.f12837a).setValue(Boolean.FALSE);
        boolean m28851g = m28851g();
        C9433Ol1 c9433Ol1 = this.f43504d;
        if (!m28851g || !AbstractC10379bz0.m10859k(m28847c(), obj) || !AbstractC10379bz0.m10859k(c9433Ol1.getValue(), obj2)) {
            if (!AbstractC10379bz0.m10859k(m28847c(), obj)) {
                ((C9433Ol1) c9568Qz0.f12838b).setValue(obj);
            }
            c9433Ol1.setValue(obj2);
            this.f43511k.setValue(Boolean.TRUE);
            this.f43505e.setValue(new Yd2(obj, obj2));
        }
        C11930lX1 c11930lX1 = this.f43510j;
        int size = c11930lX1.size();
        for (int i = 0; i < size; i++) {
            C10645de2 c10645de2 = (C10645de2) c11930lX1.get(i);
            AbstractC10379bz0.m10863o(c10645de2, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (c10645de2.m28851g()) {
                c10645de2.m28854j(c10645de2.m28847c(), c10645de2.f43504d.getValue());
            }
        }
        C11930lX1 c11930lX12 = this.f43509i;
        int size2 = c11930lX12.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((Zd2) c11930lX12.get(i2)).m9020d();
        }
    }

    /* renamed from: k */
    public final void m28855k(Object obj) {
        C9433Ol1 c9433Ol1 = this.f43504d;
        if (AbstractC10379bz0.m10859k(c9433Ol1.getValue(), obj)) {
            return;
        }
        this.f43505e.setValue(new Yd2(c9433Ol1.getValue(), obj));
        if (!AbstractC10379bz0.m10859k(m28847c(), c9433Ol1.getValue())) {
            ((C9433Ol1) this.f43501a.f12838b).setValue(c9433Ol1.getValue());
        }
        c9433Ol1.setValue(obj);
        if (this.f43507g.m4778h() == Long.MIN_VALUE) {
            this.f43508h.setValue(Boolean.TRUE);
        }
        C11930lX1 c11930lX1 = this.f43509i;
        int size = c11930lX1.size();
        for (int i = 0; i < size; i++) {
            ((Zd2) c11930lX1.get(i)).f19456f.m4182i(-2.0f);
        }
    }

    public final String toString() {
        C11930lX1 c11930lX1 = this.f43509i;
        int size = c11930lX1.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((Zd2) c11930lX1.get(i)) + ", ";
        }
        return str;
    }
}
