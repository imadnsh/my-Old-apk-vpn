package p000;

/* renamed from: uK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13374uK1 {

    /* renamed from: a */
    public final String f58368a;

    /* renamed from: b */
    public final Long f58369b;

    public C13374uK1(String str, Long l) {
        AbstractC10379bz0.m10865q(str, "rywToken");
        this.f58368a = str;
        this.f58369b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13374uK1)) {
            return false;
        }
        C13374uK1 c13374uK1 = (C13374uK1) obj;
        return AbstractC10379bz0.m10859k(this.f58368a, c13374uK1.f58368a) && AbstractC10379bz0.m10859k(this.f58369b, c13374uK1.f58369b);
    }

    public final int hashCode() {
        int hashCode = this.f58368a.hashCode() * 31;
        Long l = this.f58369b;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "RywData(rywToken=" + this.f58368a + ", rywDelay=" + this.f58369b + ')';
    }
}
