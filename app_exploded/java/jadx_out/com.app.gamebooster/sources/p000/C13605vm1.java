package p000;

/* renamed from: vm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13605vm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f59332c;

    /* renamed from: d */
    public final float f59333d;

    public C13605vm1(float f, float f2) {
        super(3);
        this.f59332c = f;
        this.f59333d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13605vm1)) {
            return false;
        }
        C13605vm1 c13605vm1 = (C13605vm1) obj;
        return Float.compare(this.f59332c, c13605vm1.f59332c) == 0 && Float.compare(this.f59333d, c13605vm1.f59333d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f59333d) + (Float.hashCode(this.f59332c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineTo(x=");
        sb.append(this.f59332c);
        sb.append(", y=");
        return AbstractC0804Lz.m4596m(sb, this.f59333d, ')');
    }
}
