package p000;

/* renamed from: Ur0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9768Ur0 {

    /* renamed from: a */
    public final C9714Tr0 f15768a;

    /* renamed from: b */
    public final int f15769b;

    public C9768Ur0(C9714Tr0 c9714Tr0, int i) {
        this.f15768a = c9714Tr0;
        this.f15769b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9768Ur0)) {
            return false;
        }
        C9768Ur0 c9768Ur0 = (C9768Ur0) obj;
        return AbstractC10379bz0.m10859k(this.f15768a, c9768Ur0.f15768a) && this.f15769b == c9768Ur0.f15769b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f15769b) + (this.f15768a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.f15768a);
        sb.append(", configFlags=");
        return AbstractC8323vk.m35204o(sb, this.f15769b, ')');
    }
}
