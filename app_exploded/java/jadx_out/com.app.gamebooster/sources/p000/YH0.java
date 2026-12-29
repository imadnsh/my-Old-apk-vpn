package p000;

import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class YH0 {

    /* renamed from: a */
    public final int f18449a;

    /* renamed from: b */
    public final int f18450b;

    /* renamed from: c */
    public final int f18451c;

    public YH0(int i, int i2, int i3) {
        this.f18449a = i;
        this.f18450b = i2;
        this.f18451c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YH0)) {
            return false;
        }
        YH0 yh0 = (YH0) obj;
        return this.f18449a == yh0.f18449a && this.f18450b == yh0.f18450b && this.f18451c == yh0.f18451c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18451c) + GD0.m2519a(this.f18450b, Integer.hashCode(this.f18449a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f18449a);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(this.f18450b);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(this.f18451c);
        return sb.toString();
    }
}
