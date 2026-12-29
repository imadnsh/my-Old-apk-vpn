package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Zp2 implements InterfaceC10354bq2 {

    /* renamed from: a */
    public final Yp2 f19608a;

    public Zp2(Yp2 yp2) {
        this.f19608a = yp2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Zp2) && AbstractC10379bz0.m10859k(this.f19608a, ((Zp2) obj).f19608a);
    }

    public final int hashCode() {
        return this.f19608a.hashCode();
    }

    public final String toString() {
        return "Cmd(command=" + this.f19608a + ")";
    }
}
