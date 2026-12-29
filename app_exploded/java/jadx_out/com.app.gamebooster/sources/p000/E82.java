package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class E82 {

    /* renamed from: c */
    public static final E82 f3158c = new E82(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: a */
    public final float f3159a;

    /* renamed from: b */
    public final float f3160b;

    public E82(float f, float f2) {
        this.f3159a = f;
        this.f3160b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E82)) {
            return false;
        }
        E82 e82 = (E82) obj;
        return this.f3159a == e82.f3159a && this.f3160b == e82.f3160b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3160b) + (Float.hashCode(this.f3159a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.f3159a);
        sb.append(", skewX=");
        return AbstractC0804Lz.m4596m(sb, this.f3160b, ')');
    }
}
