package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FH1 {

    /* renamed from: a */
    public final int f4131a;

    /* renamed from: b */
    public final int f4132b;

    public FH1(int i, int i2) {
        this.f4131a = i;
        this.f4132b = i2;
        if (i <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i2 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FH1)) {
            return false;
        }
        FH1 fh1 = (FH1) obj;
        return this.f4131a == fh1.f4131a && this.f4132b == fh1.f4132b;
    }

    public final int hashCode() {
        return ((this.f4131a + 31) * 31) + this.f4132b;
    }

    public final String toString() {
        return String.format(null, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f4131a), Integer.valueOf(this.f4132b)}, 2));
    }
}
