package p000;

import java.util.List;

/* renamed from: Gu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0457Gu implements Eg2 {

    /* renamed from: a */
    public final Eg2 f5340a;

    /* renamed from: b */
    public final InterfaceC0063Ax f5341b;

    /* renamed from: c */
    public final int f5342c;

    public C0457Gu(Eg2 eg2, InterfaceC0063Ax interfaceC0063Ax, int i) {
        this.f5340a = eg2;
        this.f5341b = interfaceC0063Ax;
        this.f5342c = i;
    }

    @Override // p000.Eg2
    /* renamed from: F */
    public final V02 mo1941F() {
        V02 mo1941F = this.f5340a.mo1941F();
        AbstractC10379bz0.m10864p(mo1941F, "getStorageManager(...)");
        return mo1941F;
    }

    @Override // p000.Eg2
    /* renamed from: K */
    public final boolean mo1942K() {
        return true;
    }

    @Override // p000.InterfaceC8602zx, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC8602zx mo191a() {
        return this.f5340a.mo191a();
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: c0 */
    public final Object mo520c0(InterfaceC7884pM interfaceC7884pM, Object obj) {
        return this.f5340a.mo520c0(interfaceC7884pM, obj);
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC7602lM mo521f() {
        return this.f5341b;
    }

    @Override // p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        return this.f5340a.getAnnotations();
    }

    @Override // p000.Eg2
    public final int getIndex() {
        return this.f5340a.getIndex() + this.f5342c;
    }

    @Override // p000.InterfaceC7602lM
    public final C12352o41 getName() {
        C12352o41 name = this.f5340a.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        return name;
    }

    @Override // p000.InterfaceC7733nM
    public final IX1 getSource() {
        IX1 source = this.f5340a.getSource();
        AbstractC10379bz0.m10864p(source, "getSource(...)");
        return source;
    }

    @Override // p000.Eg2
    public final List getUpperBounds() {
        List upperBounds = this.f5340a.getUpperBounds();
        AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: h */
    public final KU1 mo2810h() {
        KU1 mo2810h = this.f5340a.mo2810h();
        AbstractC10379bz0.m10864p(mo2810h, "getDefaultType(...)");
        return mo2810h;
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        InterfaceC11466ig2 mo2811o = this.f5340a.mo2811o();
        AbstractC10379bz0.m10864p(mo2811o, "getTypeConstructor(...)");
        return mo2811o;
    }

    @Override // p000.Eg2
    /* renamed from: p */
    public final boolean mo1943p() {
        return this.f5340a.mo1943p();
    }

    @Override // p000.Eg2
    /* renamed from: s */
    public final Rl2 mo1944s() {
        Rl2 mo1944s = this.f5340a.mo1944s();
        AbstractC10379bz0.m10864p(mo1944s, "getVariance(...)");
        return mo1944s;
    }

    public final String toString() {
        return this.f5340a + "[inner-copy]";
    }

    @Override // p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final InterfaceC7602lM mo191a() {
        return this.f5340a.mo191a();
    }

    @Override // p000.Eg2, p000.InterfaceC8602zx, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: a */
    public final Eg2 mo191a() {
        return this.f5340a.mo191a();
    }
}
