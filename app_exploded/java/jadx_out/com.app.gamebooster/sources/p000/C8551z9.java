package p000;

/* renamed from: z9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8551z9 {

    /* renamed from: a */
    public final float f61657a;

    /* renamed from: b */
    public final float f61658b;

    public C8551z9(float f, float f2) {
        this.f61657a = f;
        this.f61658b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8551z9)) {
            return false;
        }
        C8551z9 c8551z9 = (C8551z9) obj;
        return Float.compare(this.f61657a, c8551z9.f61657a) == 0 && Float.compare(this.f61658b, c8551z9.f61658b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f61658b) + (Float.hashCode(this.f61657a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
        sb.append(this.f61657a);
        sb.append(", velocityCoefficient=");
        return AbstractC0804Lz.m4596m(sb, this.f61658b, ')');
    }
}
