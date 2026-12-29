package p000;

/* renamed from: Uk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1375Uk {

    /* renamed from: a */
    public final Integer f15686a;

    public C1375Uk(Integer num) {
        this.f15686a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1375Uk)) {
            return false;
        }
        C1375Uk c1375Uk = (C1375Uk) obj;
        Integer num = this.f15686a;
        return num == null ? c1375Uk.f15686a == null : num.equals(c1375Uk.f15686a);
    }

    public final int hashCode() {
        Integer num = this.f15686a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f15686a + "}";
    }
}
