package p000;

/* renamed from: hN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11257hN0 {

    /* renamed from: a */
    public final float f46238a;

    /* renamed from: b */
    public final EnumC11420iN0 f46239b;

    public C11257hN0(float f, EnumC11420iN0 enumC11420iN0) {
        this.f46238a = f;
        this.f46239b = enumC11420iN0;
    }

    /* renamed from: a */
    public final float m30050a(float f) {
        EnumC11420iN0 enumC11420iN0 = this.f46239b;
        EnumC11420iN0 enumC11420iN02 = EnumC11420iN0.f47087b;
        float f2 = this.f46238a;
        return enumC11420iN0 == enumC11420iN02 ? (f2 / 100) * f : f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11257hN0)) {
            return false;
        }
        C11257hN0 c11257hN0 = (C11257hN0) obj;
        return Float.compare(this.f46238a, c11257hN0.f46238a) == 0 && this.f46239b == c11257hN0.f46239b;
    }

    public final int hashCode() {
        return this.f46239b.hashCode() + (Float.hashCode(this.f46238a) * 31);
    }

    public final String toString() {
        return "LengthPercentage(value=" + this.f46238a + ", type=" + this.f46239b + ")";
    }
}
