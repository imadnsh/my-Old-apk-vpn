package p000;

import java.util.List;

/* renamed from: vj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13596vj1 {

    /* renamed from: a */
    public final Integer f59295a;

    /* renamed from: b */
    public final Integer f59296b;

    /* renamed from: c */
    public final String f59297c;

    /* renamed from: d */
    public final String f59298d;

    /* renamed from: e */
    public final String f59299e;

    /* renamed from: f */
    public final List f59300f;

    /* renamed from: g */
    public final Integer f59301g;

    public C13596vj1(Integer num, Integer num2, String str, String str2, String str3, List list, Integer num3, int i) {
        num = (i & 1) != 0 ? null : num;
        num2 = (i & 2) != 0 ? null : num2;
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        list = (i & 32) != 0 ? C12994s00.f56619a : list;
        num3 = (i & 64) != 0 ? null : num3;
        this.f59295a = num;
        this.f59296b = num2;
        this.f59297c = str;
        this.f59298d = str2;
        this.f59299e = str3;
        this.f59300f = list;
        this.f59301g = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13596vj1)) {
            return false;
        }
        C13596vj1 c13596vj1 = (C13596vj1) obj;
        return AbstractC10379bz0.m10859k(this.f59295a, c13596vj1.f59295a) && AbstractC10379bz0.m10859k(this.f59296b, c13596vj1.f59296b) && AbstractC10379bz0.m10859k(this.f59297c, c13596vj1.f59297c) && AbstractC10379bz0.m10859k(this.f59298d, c13596vj1.f59298d) && AbstractC10379bz0.m10859k(this.f59299e, c13596vj1.f59299e) && AbstractC10379bz0.m10859k(this.f59300f, c13596vj1.f59300f) && AbstractC10379bz0.m10859k(this.f59301g, c13596vj1.f59301g);
    }

    public final int hashCode() {
        Integer num = this.f59295a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f59296b;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f59297c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f59298d;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f59299e;
        int m34586d = AbstractC13186t92.m34586d((hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f59300f);
        Integer num3 = this.f59301g;
        return m34586d + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayState(startIcon=");
        sb.append(this.f59295a);
        sb.append(", startIconColor=");
        sb.append(this.f59296b);
        sb.append(", labelText=");
        AbstractC8323vk.m35210u(sb, this.f59297c, ", expandedLabelText=", this.f59298d, ", measureText=");
        sb.append(this.f59299e);
        sb.append(", connectionHealth=");
        sb.append(this.f59300f);
        sb.append(", colorRes=");
        sb.append(this.f59301g);
        sb.append(")");
        return sb.toString();
    }
}
