package p000;

/* renamed from: Wc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9847Wc1 {

    /* renamed from: a */
    public final int f17066a;

    /* renamed from: b */
    public final Integer f17067b;

    public C9847Wc1(int i, Integer num) {
        this.f17066a = i;
        this.f17067b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9847Wc1)) {
            return false;
        }
        C9847Wc1 c9847Wc1 = (C9847Wc1) obj;
        return this.f17066a == c9847Wc1.f17066a && AbstractC10379bz0.m10859k(this.f17067b, c9847Wc1.f17067b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f17066a) * 31;
        Integer num = this.f17067b;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ObjectLocation(group=" + this.f17066a + ", dataOffset=" + this.f17067b + ')';
    }
}
