package p000;

import com.ironsource.C5126m4;
import java.util.Objects;

/* renamed from: in2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11487in2 {

    /* renamed from: c */
    public static final C8579za f47331c = new C8579za(24);

    /* renamed from: a */
    public final int f47332a;

    /* renamed from: b */
    public final int f47333b;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public C11487in2(int i, int i2) {
        this.f47332a = i;
        this.f47333b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(C11487in2.class)) {
            C11487in2 c11487in2 = (C11487in2) obj;
            if (this.f47333b == c11487in2.f47333b && this.f47332a == c11487in2.f47332a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f47332a), Integer.valueOf(this.f47333b));
    }

    public final String toString() {
        return GD0.m2525g(this.f47332a, C5126m4.j.f36037d, this.f47333b, ", ", C5126m4.j.f36039e);
    }
}
