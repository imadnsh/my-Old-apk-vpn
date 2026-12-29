package p000;

/* renamed from: Gu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9018Gu0 {

    /* renamed from: a */
    public final int f5343a;

    /* renamed from: b */
    public final Object f5344b;

    public C9018Gu0(int i, Object obj) {
        this.f5343a = i;
        this.f5344b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9018Gu0)) {
            return false;
        }
        C9018Gu0 c9018Gu0 = (C9018Gu0) obj;
        return this.f5343a == c9018Gu0.f5343a && AbstractC10379bz0.m10859k(this.f5344b, c9018Gu0.f5344b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f5343a) * 31;
        Object obj = this.f5344b;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f5343a + ", value=" + this.f5344b + ')';
    }
}
