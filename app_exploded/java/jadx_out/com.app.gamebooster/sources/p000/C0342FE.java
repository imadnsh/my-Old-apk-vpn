package p000;

/* renamed from: FE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0342FE {

    /* renamed from: a */
    public final int f4113a;

    /* renamed from: b */
    public final long f4114b;

    /* renamed from: c */
    public final EnumC0407GE f4115c;

    /* renamed from: d */
    public final Q22 f4116d;

    public C0342FE(int i, long j, EnumC0407GE enumC0407GE, Q22 q22) {
        this.f4113a = i;
        this.f4114b = j;
        this.f4115c = enumC0407GE;
        this.f4116d = q22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0342FE)) {
            return false;
        }
        C0342FE c0342fe = (C0342FE) obj;
        return this.f4113a == c0342fe.f4113a && this.f4114b == c0342fe.f4114b && this.f4115c == c0342fe.f4115c && AbstractC10379bz0.m10859k(this.f4116d, c0342fe.f4116d);
    }

    public final int hashCode() {
        int hashCode = (this.f4115c.hashCode() + AbstractC9327Mm1.m4799f(Integer.hashCode(this.f4113a) * 31, 31, this.f4114b)) * 31;
        Q22 q22 = this.f4116d;
        return hashCode + (q22 == null ? 0 : q22.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.f4113a + ", timestamp=" + this.f4114b + ", type=" + this.f4115c + ", structureCompat=" + this.f4116d + ')';
    }
}
