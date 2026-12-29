package p000;

/* renamed from: Tq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1318Tq implements D82 {

    /* renamed from: a */
    public final AbstractC12738qS1 f15008a;

    /* renamed from: b */
    public final float f15009b;

    public C1318Tq(AbstractC12738qS1 abstractC12738qS1, float f) {
        this.f15008a = abstractC12738qS1;
        this.f15009b = f;
    }

    @Override // p000.D82
    /* renamed from: a */
    public final float mo1046a() {
        return this.f15009b;
    }

    @Override // p000.D82
    /* renamed from: b */
    public final long mo1047b() {
        int i = C8604zz.f62155h;
        return C8604zz.f62154g;
    }

    @Override // p000.D82
    /* renamed from: c */
    public final AbstractC1191Rq mo1048c() {
        return this.f15008a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1318Tq)) {
            return false;
        }
        C1318Tq c1318Tq = (C1318Tq) obj;
        return AbstractC10379bz0.m10859k(this.f15008a, c1318Tq.f15008a) && Float.compare(this.f15009b, c1318Tq.f15009b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f15009b) + (this.f15008a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.f15008a);
        sb.append(", alpha=");
        return AbstractC0804Lz.m4596m(sb, this.f15009b, ')');
    }
}
