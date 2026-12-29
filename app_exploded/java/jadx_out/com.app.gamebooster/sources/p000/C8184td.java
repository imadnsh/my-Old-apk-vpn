package p000;

/* renamed from: td */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8184td {

    /* renamed from: a */
    public final Object f57859a;

    /* renamed from: b */
    public final int f57860b;

    /* renamed from: c */
    public int f57861c;

    /* renamed from: d */
    public final String f57862d;

    public C8184td(String str, int i, int i2, Object obj) {
        this.f57859a = obj;
        this.f57860b = i;
        this.f57861c = i2;
        this.f57862d = str;
    }

    /* renamed from: a */
    public final C8315vd m34667a(int i) {
        int i2 = this.f57861c;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (!(i != Integer.MIN_VALUE)) {
            AbstractC13308tw0.m34769c("Item.end should be set first");
        }
        return new C8315vd(this.f57862d, this.f57860b, i, this.f57859a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8184td)) {
            return false;
        }
        C8184td c8184td = (C8184td) obj;
        return AbstractC10379bz0.m10859k(this.f57859a, c8184td.f57859a) && this.f57860b == c8184td.f57860b && this.f57861c == c8184td.f57861c && AbstractC10379bz0.m10859k(this.f57862d, c8184td.f57862d);
    }

    public final int hashCode() {
        Object obj = this.f57859a;
        return this.f57862d.hashCode() + GD0.m2519a(this.f57861c, GD0.m2519a(this.f57860b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.f57859a);
        sb.append(", start=");
        sb.append(this.f57860b);
        sb.append(", end=");
        sb.append(this.f57861c);
        sb.append(", tag=");
        return GD0.m2531m(sb, this.f57862d, ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C8184td(p000.InterfaceC8113sd r2, int r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 4
            if (r0 == 0) goto L6
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
        L6:
            r5 = r5 & 8
            if (r5 == 0) goto Ld
            java.lang.String r5 = ""
            goto Lf
        Ld:
            java.lang.String r5 = "androidx.compose.foundation.text.inlineContent"
        Lf:
            r1.<init>(r5, r3, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8184td.<init>(sd, int, int, int):void");
    }
}
