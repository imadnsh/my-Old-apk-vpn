package p000;

/* renamed from: pz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7929pz {

    /* renamed from: a */
    public final int f55240a;

    /* renamed from: b */
    public final int f55241b;

    public C7929pz(int i, int i2) {
        this.f55240a = i;
        this.f55241b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7929pz)) {
            return false;
        }
        C7929pz c7929pz = (C7929pz) obj;
        return this.f55240a == c7929pz.f55240a && this.f55241b == c7929pz.f55241b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f55241b) + (Integer.hashCode(this.f55240a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectionInfo(rowCount=");
        sb.append(this.f55240a);
        sb.append(", columnCount=");
        return AbstractC8323vk.m35204o(sb, this.f55241b, ')');
    }
}
