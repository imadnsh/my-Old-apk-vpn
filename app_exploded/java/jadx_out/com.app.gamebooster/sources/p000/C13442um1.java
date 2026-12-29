package p000;

/* renamed from: um1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13442um1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f58647c;

    public C13442um1(float f) {
        super(3);
        this.f58647c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13442um1) && Float.compare(this.f58647c, ((C13442um1) obj).f58647c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f58647c);
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("HorizontalTo(x="), this.f58647c, ')');
    }
}
