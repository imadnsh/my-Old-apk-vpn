package p000;

import android.graphics.Color;
import android.graphics.Matrix;

/* renamed from: KX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0709KX implements InterfaceC8258um {

    /* renamed from: a */
    public final AbstractC8526ym f8016a;

    /* renamed from: b */
    public final AbstractC8526ym f8017b;

    /* renamed from: c */
    public final C0326Ez f8018c;

    /* renamed from: d */
    public final C13021s90 f8019d;

    /* renamed from: e */
    public final C13021s90 f8020e;

    /* renamed from: f */
    public final C13021s90 f8021f;

    /* renamed from: g */
    public final C13021s90 f8022g;

    /* renamed from: h */
    public Matrix f8023h;

    public C0709KX(AbstractC8526ym abstractC8526ym, AbstractC8526ym abstractC8526ym2, C8097sN c8097sN) {
        this.f8017b = abstractC8526ym;
        this.f8016a = abstractC8526ym2;
        AbstractC8458xm mo5012l0 = ((C0909Nb) c8097sN.f56938b).mo5012l0();
        this.f8018c = (C0326Ez) mo5012l0;
        mo5012l0.m35837a(this);
        abstractC8526ym2.m36208f(mo5012l0);
        C13021s90 mo5012l02 = ((C0974Ob) c8097sN.f56939c).mo5012l0();
        this.f8019d = mo5012l02;
        mo5012l02.m35837a(this);
        abstractC8526ym2.m36208f(mo5012l02);
        C13021s90 mo5012l03 = ((C0974Ob) c8097sN.f56940d).mo5012l0();
        this.f8020e = mo5012l03;
        mo5012l03.m35837a(this);
        abstractC8526ym2.m36208f(mo5012l03);
        C13021s90 mo5012l04 = ((C0974Ob) c8097sN.f56941e).mo5012l0();
        this.f8021f = mo5012l04;
        mo5012l04.m35837a(this);
        abstractC8526ym2.m36208f(mo5012l04);
        C13021s90 mo5012l05 = ((C0974Ob) c8097sN.f56942f).mo5012l0();
        this.f8022g = mo5012l05;
        mo5012l05.m35837a(this);
        abstractC8526ym2.m36208f(mo5012l05);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f8017b.mo1932a();
    }

    /* renamed from: b */
    public final C0500HX m4145b(Matrix matrix, int i) {
        float m34135l = this.f8020e.m34135l() * 0.017453292f;
        float floatValue = ((Float) this.f8021f.mo1903e()).floatValue();
        double d = m34135l;
        float sin = ((float) Math.sin(d)) * floatValue;
        float cos = ((float) Math.cos(d + 3.141592653589793d)) * floatValue;
        float floatValue2 = ((Float) this.f8022g.mo1903e()).floatValue();
        int intValue = ((Integer) this.f8018c.mo1903e()).intValue();
        int argb = Color.argb(Math.round((((Float) this.f8019d.mo1903e()).floatValue() * i) / 255.0f), Color.red(intValue), Color.green(intValue), Color.blue(intValue));
        C0500HX c0500hx = new C0500HX();
        c0500hx.f5831a = floatValue2 * 0.33f;
        c0500hx.f5832b = sin;
        c0500hx.f5833c = cos;
        c0500hx.f5834d = argb;
        c0500hx.f5835e = null;
        c0500hx.m3223c(matrix);
        if (this.f8023h == null) {
            this.f8023h = new Matrix();
        }
        this.f8016a.f61408w.m2323e().invert(this.f8023h);
        c0500hx.m3223c(this.f8023h);
        return c0500hx;
    }

    /* renamed from: c */
    public final void m4146c(C9076Hw0 c9076Hw0) {
        this.f8019d.m35840j(new C0627JX(c9076Hw0));
    }
}
