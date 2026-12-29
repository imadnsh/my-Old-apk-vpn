package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Tu2 {

    /* renamed from: a */
    public final String f15078a;

    /* renamed from: b */
    public final int f15079b;

    public Tu2(String str, int i) {
        AbstractC10379bz0.m10865q(str, "workSpecId");
        this.f15078a = str;
        this.f15079b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tu2)) {
            return false;
        }
        Tu2 tu2 = (Tu2) obj;
        return AbstractC10379bz0.m10859k(this.f15078a, tu2.f15078a) && this.f15079b == tu2.f15079b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15079b) + (this.f15078a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb.append(this.f15078a);
        sb.append(", generation=");
        return AbstractC8323vk.m35204o(sb, this.f15079b, ')');
    }
}
