package p000;

/* renamed from: Jm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9165Jm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f7418c;

    public C9165Jm1(float f) {
        super(3);
        this.f7418c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9165Jm1) && Float.compare(this.f7418c, ((C9165Jm1) obj).f7418c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7418c);
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("VerticalTo(y="), this.f7418c, ')');
    }
}
