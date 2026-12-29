package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LJ1 {

    /* renamed from: b */
    public static final LJ1 f8622b = new LJ1(-1);

    /* renamed from: a */
    public final int f8623a;

    public LJ1(int i) {
        this.f8623a = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LJ1) {
            return this.f8623a == ((LJ1) obj).f8623a;
        }
        return false;
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f8623a);
        Boolean bool = Boolean.FALSE;
        return ((valueOf.hashCode() + 31) * 31) + bool.hashCode();
    }

    public final String toString() {
        return String.format(null, "%d defer:%b", Arrays.copyOf(new Object[]{Integer.valueOf(this.f8623a), Boolean.FALSE}, 2));
    }
}
