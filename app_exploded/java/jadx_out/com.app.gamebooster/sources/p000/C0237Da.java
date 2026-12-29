package p000;

import android.view.ViewGroup;
import java.util.LinkedHashMap;

/* renamed from: Da */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0237Da implements InterfaceC13529vG1, InterfaceC11087gJ1, InterfaceC9126Iu0 {

    /* renamed from: a */
    public final boolean f2750a;

    /* renamed from: b */
    public final C8112sc f2751b;

    /* renamed from: c */
    public final boolean f2752c;

    /* renamed from: d */
    public final float f2753d;

    /* renamed from: e */
    public final V31 f2754e;

    /* renamed from: f */
    public final V31 f2755f;

    /* renamed from: g */
    public final ViewGroup f2756g;

    /* renamed from: h */
    public C10924fJ1 f2757h;

    /* renamed from: i */
    public final C9433Ol1 f2758i = AbstractC11621je0.m31648I(null);

    /* renamed from: j */
    public final C9433Ol1 f2759j = AbstractC11621je0.m31648I(Boolean.TRUE);

    /* renamed from: k */
    public long f2760k = 0;

    /* renamed from: l */
    public int f2761l = -1;

    /* renamed from: m */
    public final C1399V7 f2762m = new C1399V7(this, 14);

    public C0237Da(boolean z, float f, V31 v31, V31 v312, ViewGroup viewGroup) {
        this.f2750a = z;
        this.f2751b = new C8112sc(z, new C1761ab(v312, 13));
        this.f2752c = z;
        this.f2753d = f;
        this.f2754e = v31;
        this.f2755f = v312;
        this.f2756g = viewGroup;
    }

    @Override // p000.InterfaceC11087gJ1
    /* renamed from: W */
    public final void mo1532W() {
        this.f2758i.setValue(null);
    }

    @Override // p000.InterfaceC9126Iu0
    /* renamed from: a */
    public final void mo1533a(C13697wJ0 c13697wJ0) {
        C8333vu c8333vu = c13697wJ0.f59631a;
        this.f2760k = c8333vu.mo3592b();
        float f = this.f2753d;
        this.f2761l = Float.isNaN(f) ? C10987fk0.m29576l0(AbstractC10598dJ1.m28802a(c13697wJ0, this.f2752c, c8333vu.mo3592b())) : c8333vu.mo1649G(f);
        long j = ((C8604zz) this.f2754e.getValue()).f62156a;
        float f2 = ((C10434cJ1) this.f2755f.getValue()).f22381d;
        c13697wJ0.m35344a();
        this.f2751b.m34271a(c13697wJ0, Float.isNaN(f) ? AbstractC10598dJ1.m28802a(c13697wJ0, this.f2750a, c8333vu.mo3592b()) : c13697wJ0.mo1656f0(f), j);
        InterfaceC8202tu m3155B = c8333vu.f59386b.m3155B();
        ((Boolean) this.f2759j.getValue()).booleanValue();
        C11413iJ1 c11413iJ1 = (C11413iJ1) this.f2758i.getValue();
        if (c11413iJ1 != null) {
            c11413iJ1.m30280e(f2, this.f2761l, c8333vu.mo3592b(), j);
            c11413iJ1.draw(AbstractC6476e8.m29000a(m3155B));
        }
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: b */
    public final void mo1534b() {
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: d */
    public final void mo1535d() {
        C10924fJ1 c10924fJ1 = this.f2757h;
        if (c10924fJ1 != null) {
            mo1532W();
            C11250hJ1 c11250hJ1 = c10924fJ1.f44890d;
            C11413iJ1 c11413iJ1 = (C11413iJ1) ((LinkedHashMap) c11250hJ1.f46215a).get(this);
            if (c11413iJ1 != null) {
                c11413iJ1.m30278c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c11250hJ1.f46215a;
                C11413iJ1 c11413iJ12 = (C11413iJ1) linkedHashMap.get(this);
                if (c11413iJ12 != null) {
                }
                linkedHashMap.remove(this);
                c10924fJ1.f44889c.add(c11413iJ1);
            }
        }
    }

    @Override // p000.InterfaceC13529vG1
    /* renamed from: f */
    public final void mo1536f() {
        C10924fJ1 c10924fJ1 = this.f2757h;
        if (c10924fJ1 != null) {
            mo1532W();
            C11250hJ1 c11250hJ1 = c10924fJ1.f44890d;
            C11413iJ1 c11413iJ1 = (C11413iJ1) ((LinkedHashMap) c11250hJ1.f46215a).get(this);
            if (c11413iJ1 != null) {
                c11413iJ1.m30278c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c11250hJ1.f46215a;
                C11413iJ1 c11413iJ12 = (C11413iJ1) linkedHashMap.get(this);
                if (c11413iJ12 != null) {
                }
                linkedHashMap.remove(this);
                c10924fJ1.f44889c.add(c11413iJ1);
            }
        }
    }
}
