package p000;

import java.util.List;

/* renamed from: c52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10399c52 {

    /* renamed from: a */
    public final String f22253a;

    /* renamed from: b */
    public final String f22254b;

    /* renamed from: c */
    public final String f22255c;

    /* renamed from: d */
    public final List f22256d;

    /* renamed from: e */
    public final List f22257e;

    public C10399c52(String str, String str2, String str3, List list, List list2) {
        AbstractC10379bz0.m10865q(list, "columnNames");
        AbstractC10379bz0.m10865q(list2, "referenceColumnNames");
        this.f22253a = str;
        this.f22254b = str2;
        this.f22255c = str3;
        this.f22256d = list;
        this.f22257e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10399c52)) {
            return false;
        }
        C10399c52 c10399c52 = (C10399c52) obj;
        if (AbstractC10379bz0.m10859k(this.f22253a, c10399c52.f22253a) && AbstractC10379bz0.m10859k(this.f22254b, c10399c52.f22254b) && AbstractC10379bz0.m10859k(this.f22255c, c10399c52.f22255c) && AbstractC10379bz0.m10859k(this.f22256d, c10399c52.f22256d)) {
            return AbstractC10379bz0.m10859k(this.f22257e, c10399c52.f22257e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22257e.hashCode() + AbstractC13186t92.m34586d(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f22253a.hashCode() * 31, 31, this.f22254b), 31, this.f22255c), 31, this.f22256d);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f22253a + "', onDelete='" + this.f22254b + " +', onUpdate='" + this.f22255c + "', columnNames=" + this.f22256d + ", referenceColumnNames=" + this.f22257e + '}';
    }
}
