package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Zd2 implements InterfaceC10548d02 {

    /* renamed from: a */
    public final InterfaceC12115mf2 f19451a;

    /* renamed from: b */
    public final C9433Ol1 f19452b;

    /* renamed from: c */
    public final C9433Ol1 f19453c;

    /* renamed from: d */
    public final C9433Ol1 f19454d;

    /* renamed from: e */
    public final C9433Ol1 f19455e;

    /* renamed from: f */
    public final C9217Kl1 f19456f;

    /* renamed from: g */
    public boolean f19457g;

    /* renamed from: h */
    public final C9433Ol1 f19458h;

    /* renamed from: i */
    public AbstractC7902pd f19459i;

    /* renamed from: j */
    public final C9325Ml1 f19460j;

    /* renamed from: k */
    public boolean f19461k;

    /* renamed from: l */
    public final MY1 f19462l;

    /* renamed from: m */
    public final /* synthetic */ C10645de2 f19463m;

    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object, java.util.Map] */
    public Zd2(C10645de2 c10645de2, Object obj, AbstractC7902pd abstractC7902pd, InterfaceC12115mf2 interfaceC12115mf2) {
        this.f19463m = c10645de2;
        this.f19451a = interfaceC12115mf2;
        C9433Ol1 m31648I = AbstractC11621je0.m31648I(obj);
        this.f19452b = m31648I;
        Object obj2 = null;
        C9433Ol1 m31648I2 = AbstractC11621je0.m31648I(AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7, null));
        this.f19453c = m31648I2;
        this.f19454d = AbstractC11621je0.m31648I(new C11544j62((InterfaceC10896f80) m31648I2.getValue(), interfaceC12115mf2, obj, m31648I.getValue(), abstractC7902pd));
        this.f19455e = AbstractC11621je0.m31648I(Boolean.TRUE);
        this.f19456f = new C9217Kl1(-1.0f);
        this.f19458h = AbstractC11621je0.m31648I(obj);
        this.f19459i = abstractC7902pd;
        this.f19460j = new C9325Ml1(m9019b().mo6753d());
        Float f = (Float) Op2.f11164a.get(interfaceC12115mf2);
        if (f != null) {
            float floatValue = f.floatValue();
            AbstractC7902pd abstractC7902pd2 = (AbstractC7902pd) ((C12278nf2) interfaceC12115mf2).f53374a.invoke(obj);
            int mo32239b = abstractC7902pd2.mo32239b();
            for (int i = 0; i < mo32239b; i++) {
                abstractC7902pd2.mo32242e(floatValue, i);
            }
            obj2 = ((C12278nf2) this.f19451a).f53375b.invoke(abstractC7902pd2);
        }
        this.f19462l = AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3, obj2);
    }

    /* renamed from: b */
    public final C11544j62 m9019b() {
        return (C11544j62) this.f19454d.getValue();
    }

    /* renamed from: d */
    public final void m9020d() {
        if (this.f19456f.m4181h() == -1.0f) {
            this.f19461k = true;
            boolean m10859k = AbstractC10379bz0.m10859k(m9019b().f49802c, m9019b().f49803d);
            C9433Ol1 c9433Ol1 = this.f19458h;
            if (m10859k) {
                c9433Ol1.setValue(m9019b().f49802c);
            } else {
                c9433Ol1.setValue(m9019b().mo6755f(0L));
                this.f19459i = m9019b().mo6751b(0L);
            }
        }
    }

    /* renamed from: e */
    public final void m9021e(Object obj, boolean z) {
        C10645de2 c10645de2 = this.f19463m;
        C9433Ol1 c9433Ol1 = c10645de2.f43508h;
        C9433Ol1 c9433Ol12 = this.f19452b;
        boolean m10859k = AbstractC10379bz0.m10859k(null, c9433Ol12.getValue());
        C9325Ml1 c9325Ml1 = this.f19460j;
        C9433Ol1 c9433Ol13 = this.f19454d;
        InterfaceC10896f80 interfaceC10896f80 = this.f19462l;
        if (m10859k) {
            c9433Ol13.setValue(new C11544j62(interfaceC10896f80, this.f19451a, obj, obj, this.f19459i.mo32240c()));
            this.f19457g = true;
            c9325Ml1.m4779i(m9019b().mo6753d());
            return;
        }
        C9433Ol1 c9433Ol14 = this.f19453c;
        if (!z || this.f19461k) {
            interfaceC10896f80 = (InterfaceC10896f80) c9433Ol14.getValue();
        } else if (((InterfaceC10896f80) c9433Ol14.getValue()) instanceof MY1) {
            interfaceC10896f80 = (InterfaceC10896f80) c9433Ol14.getValue();
        }
        c9433Ol13.setValue(new C11544j62(c10645de2.m28849e() <= 0 ? interfaceC10896f80 : new MZ1(interfaceC10896f80, c10645de2.m28849e()), this.f19451a, obj, c9433Ol12.getValue(), this.f19459i));
        c9325Ml1.m4779i(m9019b().mo6753d());
        this.f19457g = false;
        c9433Ol1.setValue(Boolean.TRUE);
        if (c10645de2.m28851g()) {
            C11930lX1 c11930lX1 = c10645de2.f43509i;
            int size = c11930lX1.size();
            long j = 0;
            for (int i = 0; i < size; i++) {
                Zd2 zd2 = (Zd2) c11930lX1.get(i);
                j = Math.max(j, zd2.f19460j.m4778h());
                zd2.m9020d();
            }
            c9433Ol1.setValue(Boolean.FALSE);
        }
    }

    /* renamed from: f */
    public final void m9022f(Object obj, Object obj2, InterfaceC10896f80 interfaceC10896f80) {
        this.f19452b.setValue(obj2);
        this.f19453c.setValue(interfaceC10896f80);
        if (AbstractC10379bz0.m10859k(m9019b().f49803d, obj) && AbstractC10379bz0.m10859k(m9019b().f49802c, obj2)) {
            return;
        }
        m9021e(obj, false);
    }

    /* renamed from: g */
    public final void m9023g(Object obj, InterfaceC10896f80 interfaceC10896f80) {
        if (this.f19457g && AbstractC10379bz0.m10859k(obj, null)) {
            return;
        }
        C9433Ol1 c9433Ol1 = this.f19452b;
        boolean m10859k = AbstractC10379bz0.m10859k(c9433Ol1.getValue(), obj);
        C9217Kl1 c9217Kl1 = this.f19456f;
        if (m10859k && c9217Kl1.m4181h() == -1.0f) {
            return;
        }
        c9433Ol1.setValue(obj);
        this.f19453c.setValue(interfaceC10896f80);
        float m4181h = c9217Kl1.m4181h();
        C9433Ol1 c9433Ol12 = this.f19458h;
        Object value = m4181h == -3.0f ? obj : c9433Ol12.getValue();
        C9433Ol1 c9433Ol13 = this.f19455e;
        m9021e(value, !((Boolean) c9433Ol13.getValue()).booleanValue());
        c9433Ol13.setValue(Boolean.valueOf(c9217Kl1.m4181h() == -3.0f));
        if (c9217Kl1.m4181h() >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            c9433Ol12.setValue(m9019b().mo6755f((long) (c9217Kl1.m4181h() * m9019b().mo6753d())));
        } else if (c9217Kl1.m4181h() == -3.0f) {
            c9433Ol12.setValue(obj);
        }
        this.f19457g = false;
        c9217Kl1.m4182i(-1.0f);
    }

    @Override // p000.InterfaceC10548d02
    public final Object getValue() {
        return this.f19458h.getValue();
    }

    public final String toString() {
        return "current value: " + this.f19458h.getValue() + ", target: " + this.f19452b.getValue() + ", spec: " + ((InterfaceC10896f80) this.f19453c.getValue());
    }
}
