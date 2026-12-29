package p000;

import com.ironsource.C5266r2;
import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AI0 implements Comparable {

    /* renamed from: e */
    public static final AI0 f141e = new AI0(2, 2, 10);

    /* renamed from: a */
    public final int f142a;

    /* renamed from: b */
    public final int f143b;

    /* renamed from: c */
    public final int f144c;

    /* renamed from: d */
    public final int f145d;

    public AI0(int i, int i2, int i3) {
        this.f142a = i;
        this.f143b = i2;
        this.f144c = i3;
        if (i >= 0 && i < 256 && i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256) {
            this.f145d = (i << 16) + (i2 << 8) + i3;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + FilenameUtils.EXTENSION_SEPARATOR + i2 + FilenameUtils.EXTENSION_SEPARATOR + i3).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        AI0 ai0 = (AI0) obj;
        AbstractC10379bz0.m10865q(ai0, C5266r2.f37146d);
        return this.f145d - ai0.f145d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AI0 ai0 = obj instanceof AI0 ? (AI0) obj : null;
        return ai0 != null && this.f145d == ai0.f145d;
    }

    public final int hashCode() {
        return this.f145d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f142a);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(this.f143b);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(this.f144c);
        return sb.toString();
    }
}
