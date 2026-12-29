package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RA0 {

    /* renamed from: e */
    public static final RA0 f12930e = new RA0(null, false);

    /* renamed from: a */
    public final EnumC13901xc1 f12931a;

    /* renamed from: b */
    public final EnumC11208h31 f12932b;

    /* renamed from: c */
    public final boolean f12933c;

    /* renamed from: d */
    public final boolean f12934d;

    public RA0(EnumC13901xc1 enumC13901xc1, EnumC11208h31 enumC11208h31, boolean z, boolean z2) {
        this.f12931a = enumC13901xc1;
        this.f12932b = enumC11208h31;
        this.f12933c = z;
        this.f12934d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RA0)) {
            return false;
        }
        RA0 ra0 = (RA0) obj;
        return this.f12931a == ra0.f12931a && this.f12932b == ra0.f12932b && this.f12933c == ra0.f12933c && this.f12934d == ra0.f12934d;
    }

    public final int hashCode() {
        EnumC13901xc1 enumC13901xc1 = this.f12931a;
        int hashCode = (enumC13901xc1 == null ? 0 : enumC13901xc1.hashCode()) * 31;
        EnumC11208h31 enumC11208h31 = this.f12932b;
        return Boolean.hashCode(this.f12934d) + AbstractC13186t92.m34587e((hashCode + (enumC11208h31 != null ? enumC11208h31.hashCode() : 0)) * 31, 31, this.f12933c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JavaTypeQualifiers(nullability=");
        sb.append(this.f12931a);
        sb.append(", mutability=");
        sb.append(this.f12932b);
        sb.append(", definitelyNotNull=");
        sb.append(this.f12933c);
        sb.append(", isNullabilityQualifierForWarning=");
        return GD0.m2532n(sb, this.f12934d, ')');
    }

    public /* synthetic */ RA0(EnumC13901xc1 enumC13901xc1, boolean z) {
        this(enumC13901xc1, null, z, false);
    }
}
