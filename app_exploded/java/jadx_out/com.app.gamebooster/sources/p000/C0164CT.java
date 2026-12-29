package p000;

/* renamed from: CT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0164CT {

    /* renamed from: a */
    public final boolean f1912a;

    /* renamed from: b */
    public final boolean f1913b;

    /* renamed from: c */
    public final KO1 f1914c;

    /* renamed from: d */
    public final boolean f1915d;

    /* renamed from: e */
    public final boolean f1916e;

    /* renamed from: f */
    public final String f1917f;

    public C0164CT(int i) {
        boolean z = (i & 4) != 0;
        KO1 ko1 = KO1.f7891a;
        this.f1912a = true;
        this.f1913b = true;
        this.f1914c = ko1;
        this.f1915d = z;
        this.f1916e = true;
        this.f1917f = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0164CT)) {
            return false;
        }
        C0164CT c0164ct = (C0164CT) obj;
        return this.f1912a == c0164ct.f1912a && this.f1913b == c0164ct.f1913b && this.f1914c == c0164ct.f1914c && this.f1915d == c0164ct.f1915d && this.f1916e == c0164ct.f1916e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f1916e) + AbstractC13186t92.m34587e((this.f1914c.hashCode() + AbstractC13186t92.m34587e(Boolean.hashCode(this.f1912a) * 31, 31, this.f1913b)) * 31, 31, this.f1915d);
    }
}
