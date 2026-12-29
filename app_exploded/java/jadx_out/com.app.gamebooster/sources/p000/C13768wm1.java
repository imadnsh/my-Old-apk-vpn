package p000;

/* renamed from: wm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13768wm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f59954c;

    /* renamed from: d */
    public final float f59955d;

    public C13768wm1(float f, float f2) {
        super(3);
        this.f59954c = f;
        this.f59955d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13768wm1)) {
            return false;
        }
        C13768wm1 c13768wm1 = (C13768wm1) obj;
        return Float.compare(this.f59954c, c13768wm1.f59954c) == 0 && Float.compare(this.f59955d, c13768wm1.f59955d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f59955d) + (Float.hashCode(this.f59954c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f59954c);
        sb.append(", y=");
        return AbstractC0804Lz.m4596m(sb, this.f59955d, ')');
    }
}
