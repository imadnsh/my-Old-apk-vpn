package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Md2 {

    /* renamed from: a */
    public final C8380wd f9460a;

    /* renamed from: b */
    public final InterfaceC13578vd1 f9461b;

    public Md2(C8380wd c8380wd, InterfaceC13578vd1 interfaceC13578vd1) {
        this.f9460a = c8380wd;
        this.f9461b = interfaceC13578vd1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Md2)) {
            return false;
        }
        Md2 md2 = (Md2) obj;
        return AbstractC10379bz0.m10859k(this.f9460a, md2.f9460a) && AbstractC10379bz0.m10859k(this.f9461b, md2.f9461b);
    }

    public final int hashCode() {
        return this.f9461b.hashCode() + (this.f9460a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f9460a) + ", offsetMapping=" + this.f9461b + ')';
    }
}
