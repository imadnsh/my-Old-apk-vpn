package p000;

/* renamed from: nl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12295nl1 {

    /* renamed from: a */
    public final C6703ha f53436a;

    /* renamed from: b */
    public final int f53437b;

    /* renamed from: c */
    public final int f53438c;

    public C12295nl1(C6703ha c6703ha, int i, int i2) {
        this.f53436a = c6703ha;
        this.f53437b = i;
        this.f53438c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12295nl1)) {
            return false;
        }
        C12295nl1 c12295nl1 = (C12295nl1) obj;
        return this.f53436a.equals(c12295nl1.f53436a) && this.f53437b == c12295nl1.f53437b && this.f53438c == c12295nl1.f53438c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53438c) + GD0.m2519a(this.f53437b, this.f53436a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f53436a);
        sb.append(", startIndex=");
        sb.append(this.f53437b);
        sb.append(", endIndex=");
        return AbstractC8323vk.m35204o(sb, this.f53438c, ')');
    }
}
