package p000;

/* renamed from: gq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6654gq {

    /* renamed from: a */
    public final float f45860a;

    /* renamed from: b */
    public final float f45861b;

    /* renamed from: c */
    public final Integer f45862c;

    /* renamed from: d */
    public final Float f45863d;

    /* renamed from: e */
    public final Float f45864e;

    /* renamed from: f */
    public final Boolean f45865f;

    public C6654gq(float f, float f2, Integer num, Float f3, Float f4, Boolean bool) {
        this.f45860a = f;
        this.f45861b = f2;
        this.f45862c = num;
        this.f45863d = f3;
        this.f45864e = f4;
        this.f45865f = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6654gq)) {
            return false;
        }
        C6654gq c6654gq = (C6654gq) obj;
        return Float.compare(this.f45860a, c6654gq.f45860a) == 0 && Float.compare(this.f45861b, c6654gq.f45861b) == 0 && AbstractC10379bz0.m10859k(this.f45862c, c6654gq.f45862c) && AbstractC10379bz0.m10859k(this.f45863d, c6654gq.f45863d) && AbstractC10379bz0.m10859k(this.f45864e, c6654gq.f45864e) && AbstractC10379bz0.m10859k(this.f45865f, c6654gq.f45865f);
    }

    public final int hashCode() {
        int m35716b = AbstractC8432xM.m35716b(this.f45861b, Float.hashCode(this.f45860a) * 31, 31);
        Integer num = this.f45862c;
        int hashCode = (m35716b + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.f45863d;
        int hashCode2 = (hashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.f45864e;
        int hashCode3 = (hashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Boolean bool = this.f45865f;
        return hashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "BoxShadow(offsetX=" + this.f45860a + ", offsetY=" + this.f45861b + ", color=" + this.f45862c + ", blurRadius=" + this.f45863d + ", spreadDistance=" + this.f45864e + ", inset=" + this.f45865f + ")";
    }
}
