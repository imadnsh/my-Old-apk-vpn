package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: lk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11966lk1 {

    /* renamed from: a */
    public final float f51774a;

    /* renamed from: b */
    public final List f51775b;

    static {
        new C11966lk1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3);
    }

    public C11966lk1(List list, float f) {
        this.f51774a = f;
        this.f51775b = list;
    }

    /* renamed from: a */
    public final C11966lk1 m32317a(C11966lk1 c11966lk1) {
        return new C11966lk1(AbstractC8207tz.m34810f1(c11966lk1.f51775b, this.f51775b), this.f51774a + c11966lk1.f51774a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11966lk1)) {
            return false;
        }
        C11966lk1 c11966lk1 = (C11966lk1) obj;
        return C0432GV.m2636b(this.f51774a, c11966lk1.f51774a) && AbstractC10379bz0.m10859k(this.f51775b, c11966lk1.f51775b);
    }

    public final int hashCode() {
        return this.f51775b.hashCode() + (Float.hashCode(this.f51774a) * 31);
    }

    public final String toString() {
        return "PaddingDimension(dp=" + ((Object) C0432GV.m2637c(this.f51774a)) + ", resourceIds=" + this.f51775b + ')';
    }

    public C11966lk1(float f, int i) {
        this(C12994s00.f56619a, (i & 1) != 0 ? 0 : f);
    }
}
