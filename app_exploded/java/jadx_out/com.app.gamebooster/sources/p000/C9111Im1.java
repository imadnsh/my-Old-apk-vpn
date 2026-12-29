package p000;

/* renamed from: Im1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9111Im1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f6598c;

    public C9111Im1(float f) {
        super(3);
        this.f6598c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9111Im1) && Float.compare(this.f6598c, ((C9111Im1) obj).f6598c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6598c);
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("RelativeVerticalTo(dy="), this.f6598c, ')');
    }
}
