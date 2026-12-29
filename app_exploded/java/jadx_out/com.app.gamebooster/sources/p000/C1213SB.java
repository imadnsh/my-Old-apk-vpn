package p000;

/* renamed from: SB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1213SB {

    /* renamed from: a */
    public final int f13731a;

    /* renamed from: b */
    public final Integer f13732b;

    public C1213SB(int i, AbstractC13426uh0 abstractC13426uh0, Integer num) {
        this.f13731a = i;
        this.f13732b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1213SB)) {
            return false;
        }
        C1213SB c1213sb = (C1213SB) obj;
        return this.f13731a == c1213sb.f13731a && AbstractC10379bz0.m10859k(null, null) && AbstractC10379bz0.m10859k(this.f13732b, c1213sb.f13732b);
    }

    public final int hashCode() {
        int hashCode = ((Integer.hashCode(this.f13731a) * 31) + 0) * 31;
        Integer num = this.f13732b;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.f13731a + ", sourceInfo=" + ((Object) null) + ", groupOffset=" + this.f13732b + ')';
    }
}
