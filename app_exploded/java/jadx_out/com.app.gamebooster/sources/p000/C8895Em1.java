package p000;

/* renamed from: Em1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8895Em1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f3687c;

    /* renamed from: d */
    public final float f3688d;

    public C8895Em1(float f, float f2) {
        super(3);
        this.f3687c = f;
        this.f3688d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8895Em1)) {
            return false;
        }
        C8895Em1 c8895Em1 = (C8895Em1) obj;
        return Float.compare(this.f3687c, c8895Em1.f3687c) == 0 && Float.compare(this.f3688d, c8895Em1.f3688d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3688d) + (Float.hashCode(this.f3687c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeMoveTo(dx=");
        sb.append(this.f3687c);
        sb.append(", dy=");
        return AbstractC0804Lz.m4596m(sb, this.f3688d, ')');
    }
}
