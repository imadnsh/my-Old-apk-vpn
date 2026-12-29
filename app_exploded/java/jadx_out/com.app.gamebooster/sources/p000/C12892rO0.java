package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: rO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12892rO0 {

    /* renamed from: d */
    public static final C12892rO0 f56107d = new C12892rO0(C12402oO0.f53964c, 17, 0);

    /* renamed from: a */
    public final float f56108a;

    /* renamed from: b */
    public final int f56109b;

    /* renamed from: c */
    public final int f56110c;

    public C12892rO0(float f, int i, int i2) {
        this.f56108a = f;
        this.f56109b = i;
        this.f56110c = i2;
    }

    /* renamed from: a */
    public static C12892rO0 m33809a(C12892rO0 c12892rO0) {
        int i = c12892rO0.f56109b;
        int i2 = c12892rO0.f56110c;
        c12892rO0.getClass();
        return new C12892rO0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12892rO0)) {
            return false;
        }
        C12892rO0 c12892rO0 = (C12892rO0) obj;
        float f = c12892rO0.f56108a;
        float f2 = C12402oO0.f53963b;
        return Float.compare(this.f56108a, f) == 0 && this.f56109b == c12892rO0.f56109b && this.f56110c == c12892rO0.f56110c;
    }

    public final int hashCode() {
        float f = C12402oO0.f53963b;
        return Integer.hashCode(this.f56110c) + GD0.m2519a(this.f56109b, Float.hashCode(this.f56108a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        sb.append((Object) C12402oO0.m32983b(this.f56108a));
        sb.append(", trim=");
        String str = "Invalid";
        int i = this.f56109b;
        sb.append((Object) (i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid"));
        sb.append(",mode=");
        int i2 = this.f56110c;
        if (i2 == 0) {
            str = "LineHeightStyle.Mode.Fixed";
        } else if (i2 == 1) {
            str = "LineHeightStyle.Mode.Minimum";
        } else if (i2 == 2) {
            str = "LineHeightStyle.Mode.Tight";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
