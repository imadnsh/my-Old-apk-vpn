package p000;

/* renamed from: Cm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8787Cm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f2214c;

    public C8787Cm1(float f) {
        super(3);
        this.f2214c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8787Cm1) && Float.compare(this.f2214c, ((C8787Cm1) obj).f2214c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2214c);
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("RelativeHorizontalTo(dx="), this.f2214c, ')');
    }
}
