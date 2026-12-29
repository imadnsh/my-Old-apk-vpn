package p000;

/* renamed from: qA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12698qA0 {

    /* renamed from: d */
    public static final C12698qA0 f55370d = new C12698qA0(EnumC11409iH1.f47027d, 6);

    /* renamed from: a */
    public final EnumC11409iH1 f55371a;

    /* renamed from: b */
    public final AI0 f55372b;

    /* renamed from: c */
    public final EnumC11409iH1 f55373c;

    public C12698qA0(EnumC11409iH1 enumC11409iH1, AI0 ai0, EnumC11409iH1 enumC11409iH12) {
        this.f55371a = enumC11409iH1;
        this.f55372b = ai0;
        this.f55373c = enumC11409iH12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12698qA0)) {
            return false;
        }
        C12698qA0 c12698qA0 = (C12698qA0) obj;
        return this.f55371a == c12698qA0.f55371a && AbstractC10379bz0.m10859k(this.f55372b, c12698qA0.f55372b) && this.f55373c == c12698qA0.f55373c;
    }

    public final int hashCode() {
        int hashCode = this.f55371a.hashCode() * 31;
        AI0 ai0 = this.f55372b;
        return this.f55373c.hashCode() + ((hashCode + (ai0 == null ? 0 : ai0.f145d)) * 31);
    }

    public final String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f55371a + ", sinceVersion=" + this.f55372b + ", reportLevelAfter=" + this.f55373c + ')';
    }

    public C12698qA0(EnumC11409iH1 enumC11409iH1, int i) {
        this(enumC11409iH1, (i & 2) != 0 ? new AI0(1, 0, 0) : null, enumC11409iH1);
    }
}
