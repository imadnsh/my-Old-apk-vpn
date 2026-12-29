package p000;

/* renamed from: cK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10436cK1 {

    /* renamed from: a */
    public final EnumC10435cK0 f22415a;

    /* renamed from: b */
    public final boolean f22416b;

    /* renamed from: c */
    public final boolean f22417c;

    public C10436cK1(EnumC10435cK0 enumC10435cK0, boolean z, boolean z2) {
        this.f22415a = enumC10435cK0;
        this.f22416b = z;
        this.f22417c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10436cK1)) {
            return false;
        }
        C10436cK1 c10436cK1 = (C10436cK1) obj;
        return this.f22415a == c10436cK1.f22415a && this.f22416b == c10436cK1.f22416b && this.f22417c == c10436cK1.f22417c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f22417c) + AbstractC13186t92.m34587e(this.f22415a.hashCode() * 31, 31, this.f22416b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RowColumnChildSelector(type=");
        sb.append(this.f22415a);
        sb.append(", expandWidth=");
        sb.append(this.f22416b);
        sb.append(", expandHeight=");
        return GD0.m2532n(sb, this.f22417c, ')');
    }
}
