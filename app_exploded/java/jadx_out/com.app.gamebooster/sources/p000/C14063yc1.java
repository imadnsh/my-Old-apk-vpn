package p000;

/* renamed from: yc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14063yc1 {

    /* renamed from: a */
    public final EnumC13901xc1 f61297a;

    /* renamed from: b */
    public final boolean f61298b;

    public C14063yc1(EnumC13901xc1 enumC13901xc1) {
        this.f61297a = enumC13901xc1;
        this.f61298b = false;
    }

    /* renamed from: a */
    public static C14063yc1 m36165a(C14063yc1 c14063yc1, EnumC13901xc1 enumC13901xc1, boolean z, int i) {
        if ((i & 1) != 0) {
            enumC13901xc1 = c14063yc1.f61297a;
        }
        if ((i & 2) != 0) {
            z = c14063yc1.f61298b;
        }
        c14063yc1.getClass();
        AbstractC10379bz0.m10865q(enumC13901xc1, "qualifier");
        return new C14063yc1(enumC13901xc1, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14063yc1)) {
            return false;
        }
        C14063yc1 c14063yc1 = (C14063yc1) obj;
        return this.f61297a == c14063yc1.f61297a && this.f61298b == c14063yc1.f61298b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61298b) + (this.f61297a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NullabilityQualifierWithMigrationStatus(qualifier=");
        sb.append(this.f61297a);
        sb.append(", isForWarningOnly=");
        return GD0.m2532n(sb, this.f61298b, ')');
    }

    public C14063yc1(EnumC13901xc1 enumC13901xc1, boolean z) {
        this.f61297a = enumC13901xc1;
        this.f61298b = z;
    }
}
