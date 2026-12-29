package p000;

/* renamed from: zm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14255zm1 extends AbstractC9219Km1 {

    /* renamed from: c */
    public final float f62025c;

    /* renamed from: d */
    public final float f62026d;

    public C14255zm1(float f, float f2) {
        super(1);
        this.f62025c = f;
        this.f62026d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14255zm1)) {
            return false;
        }
        C14255zm1 c14255zm1 = (C14255zm1) obj;
        return Float.compare(this.f62025c, c14255zm1.f62025c) == 0 && Float.compare(this.f62026d, c14255zm1.f62026d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f62026d) + (Float.hashCode(this.f62025c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReflectiveQuadTo(x=");
        sb.append(this.f62025c);
        sb.append(", y=");
        return AbstractC0804Lz.m4596m(sb, this.f62026d, ')');
    }
}
