package p000;

/* renamed from: zs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14272zs0 implements DD1 {

    /* renamed from: a */
    public final InterfaceC6464dx f62090a;

    public C14272zs0(InterfaceC6464dx interfaceC6464dx) {
        this.f62090a = interfaceC6464dx;
    }

    public final boolean equals(Object obj) {
        C14272zs0 c14272zs0 = obj instanceof C14272zs0 ? (C14272zs0) obj : null;
        return AbstractC10379bz0.m10859k(this.f62090a, c14272zs0 != null ? c14272zs0.f62090a : null);
    }

    @Override // p000.DD1
    public final AbstractC13206tI0 getType() {
        KU1 mo2810h = this.f62090a.mo2810h();
        AbstractC10379bz0.m10864p(mo2810h, "getDefaultType(...)");
        return mo2810h;
    }

    public final int hashCode() {
        return this.f62090a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Class{");
        KU1 mo2810h = this.f62090a.mo2810h();
        AbstractC10379bz0.m10864p(mo2810h, "getDefaultType(...)");
        sb.append(mo2810h);
        sb.append('}');
        return sb.toString();
    }
}
