package p000;

import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D61 {

    /* renamed from: a */
    public final ArrayList f2430a;

    /* renamed from: b */
    public final int f2431b;

    /* renamed from: c */
    public final String f2432c;

    /* renamed from: d */
    public final String f2433d;

    /* renamed from: e */
    public final boolean f2434e;

    public D61(ArrayList arrayList, int i, String str, String str2, boolean z) {
        AbstractC10379bz0.m10865q(str, "statusText");
        AbstractC10379bz0.m10865q(str2, "url");
        this.f2430a = arrayList;
        this.f2431b = i;
        this.f2432c = str;
        this.f2433d = str2;
        this.f2434e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D61)) {
            return false;
        }
        D61 d61 = (D61) obj;
        return this.f2430a.equals(d61.f2430a) && this.f2431b == d61.f2431b && AbstractC10379bz0.m10859k(this.f2432c, d61.f2432c) && AbstractC10379bz0.m10859k(this.f2433d, d61.f2433d) && this.f2434e == d61.f2434e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2434e) + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(GD0.m2519a(this.f2431b, this.f2430a.hashCode() * 31, 31), 31, this.f2432c), 31, this.f2433d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NativeResponseInit(headers=");
        sb.append(this.f2430a);
        sb.append(", status=");
        sb.append(this.f2431b);
        sb.append(", statusText=");
        AbstractC8323vk.m35210u(sb, this.f2432c, ", url=", this.f2433d, ", redirected=");
        sb.append(this.f2434e);
        sb.append(")");
        return sb.toString();
    }
}
