package p000;

/* renamed from: nx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7773nx {

    /* renamed from: a */
    public final C7576kx f53643a;

    /* renamed from: b */
    public final int f53644b;

    public C7773nx(C7576kx c7576kx, int i) {
        this.f53643a = c7576kx;
        this.f53644b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7773nx)) {
            return false;
        }
        C7773nx c7773nx = (C7773nx) obj;
        return AbstractC10379bz0.m10859k(this.f53643a, c7773nx.f53643a) && this.f53644b == c7773nx.f53644b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53644b) + (this.f53643a.hashCode() * 31);
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            i = this.f53644b;
            if (i2 >= i) {
                break;
            }
            sb.append("kotlin/Array<");
            i2++;
        }
        sb.append(this.f53643a);
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(">");
        }
        return sb.toString();
    }
}
