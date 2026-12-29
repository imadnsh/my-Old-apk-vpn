package p000;

/* renamed from: i21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11368i21 {

    /* renamed from: a */
    public final long f46783a;

    /* renamed from: b */
    public final long f46784b;

    /* renamed from: c */
    public final boolean f46785c;

    public C11368i21(long j, long j2, boolean z) {
        this.f46783a = j;
        this.f46784b = j2;
        this.f46785c = z;
    }

    /* renamed from: a */
    public final C11368i21 m30165a(C11368i21 c11368i21) {
        return new C11368i21(C13089sd1.m34282g(this.f46783a, c11368i21.f46783a), Math.max(this.f46784b, c11368i21.f46784b), this.f46785c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11368i21)) {
            return false;
        }
        C11368i21 c11368i21 = (C11368i21) obj;
        return C13089sd1.m34277b(this.f46783a, c11368i21.f46783a) && this.f46784b == c11368i21.f46784b && this.f46785c == c11368i21.f46785c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f46785c) + AbstractC9327Mm1.m4799f(Long.hashCode(this.f46783a) * 31, 31, this.f46784b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MouseWheelScrollDelta(value=");
        sb.append((Object) C13089sd1.m34284i(this.f46783a));
        sb.append(", timeMillis=");
        sb.append(this.f46784b);
        sb.append(", shouldApplyImmediately=");
        return GD0.m2532n(sb, this.f46785c, ')');
    }
}
