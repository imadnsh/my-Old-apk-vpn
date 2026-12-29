package p000;

import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Am2 {

    /* renamed from: d */
    public static final Am2 f509d = new Am2(256, 256, 256);

    /* renamed from: a */
    public final int f510a;

    /* renamed from: b */
    public final int f511b;

    /* renamed from: c */
    public final int f512c;

    public Am2(int i, int i2, int i3) {
        this.f510a = i;
        this.f511b = i2;
        this.f512c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Am2)) {
            return false;
        }
        Am2 am2 = (Am2) obj;
        return this.f510a == am2.f510a && this.f511b == am2.f511b && this.f512c == am2.f512c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f512c) + GD0.m2519a(this.f511b, Integer.hashCode(this.f510a) * 31, 31);
    }

    public final String toString() {
        int i = this.f511b;
        int i2 = this.f510a;
        int i3 = this.f512c;
        if (i3 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(i2);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            sb.append(i);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i2);
        sb2.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb2.append(i);
        sb2.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb2.append(i3);
        return sb2.toString();
    }
}
