package p000;

import java.util.Collection;

/* renamed from: hA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11228hA0 {

    /* renamed from: a */
    public final C14063yc1 f46143a;

    /* renamed from: b */
    public final Collection f46144b;

    /* renamed from: c */
    public final boolean f46145c;

    public C11228hA0(C14063yc1 c14063yc1, Collection collection) {
        this(c14063yc1, collection, c14063yc1.f61297a == EnumC13901xc1.f60469c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11228hA0)) {
            return false;
        }
        C11228hA0 c11228hA0 = (C11228hA0) obj;
        return AbstractC10379bz0.m10859k(this.f46143a, c11228hA0.f46143a) && AbstractC10379bz0.m10859k(this.f46144b, c11228hA0.f46144b) && this.f46145c == c11228hA0.f46145c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f46145c) + ((this.f46144b.hashCode() + (this.f46143a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JavaDefaultQualifiers(nullabilityQualifier=");
        sb.append(this.f46143a);
        sb.append(", qualifierApplicabilityTypes=");
        sb.append(this.f46144b);
        sb.append(", definitelyNotNull=");
        return GD0.m2532n(sb, this.f46145c, ')');
    }

    public C11228hA0(C14063yc1 c14063yc1, Collection collection, boolean z) {
        AbstractC10379bz0.m10865q(collection, "qualifierApplicabilityTypes");
        this.f46143a = c14063yc1;
        this.f46144b = collection;
        this.f46145c = z;
    }
}
