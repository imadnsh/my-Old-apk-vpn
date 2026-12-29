package p000;

/* renamed from: UQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1355UQ implements InterfaceC6572fZ {

    /* renamed from: a */
    public final int f15435a;

    /* renamed from: b */
    public final int f15436b;

    public C1355UQ(int i, int i2) {
        this.f15435a = i;
        this.f15436b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        AbstractC13308tw0.m34767a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // p000.InterfaceC6572fZ
    /* renamed from: a */
    public final void mo458a(C1970bj c1970bj) {
        int i = c1970bj.f21964c;
        C1774aj c1774aj = (C1774aj) c1970bj.f21967f;
        int i2 = this.f15436b;
        int i3 = i + i2;
        if (((i ^ i3) & (i2 ^ i3)) < 0) {
            i3 = c1774aj.m9337n();
        }
        c1970bj.m10702a(c1970bj.f21964c, Math.min(i3, c1774aj.m9337n()));
        int i4 = c1970bj.f21963b;
        int i5 = this.f15435a;
        int i6 = i4 - i5;
        if (((i4 ^ i6) & (i5 ^ i4)) < 0) {
            i6 = 0;
        }
        c1970bj.m10702a(Math.max(0, i6), c1970bj.f21963b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355UQ)) {
            return false;
        }
        C1355UQ c1355uq = (C1355UQ) obj;
        return this.f15435a == c1355uq.f15435a && this.f15436b == c1355uq.f15436b;
    }

    public final int hashCode() {
        return (this.f15435a * 31) + this.f15436b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.f15435a);
        sb.append(", lengthAfterCursor=");
        return AbstractC8323vk.m35204o(sb, this.f15436b, ')');
    }
}
