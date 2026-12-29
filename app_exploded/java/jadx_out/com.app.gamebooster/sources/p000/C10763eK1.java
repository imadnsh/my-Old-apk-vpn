package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: eK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10763eK1 {

    /* renamed from: a */
    public float f44019a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: b */
    public boolean f44020b = true;

    /* renamed from: c */
    public AbstractC0492HP f44021c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10763eK1)) {
            return false;
        }
        C10763eK1 c10763eK1 = (C10763eK1) obj;
        return Float.compare(this.f44019a, c10763eK1.f44019a) == 0 && this.f44020b == c10763eK1.f44020b && AbstractC10379bz0.m10859k(this.f44021c, c10763eK1.f44021c);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e(Float.hashCode(this.f44019a) * 31, 31, this.f44020b);
        AbstractC0492HP abstractC0492HP = this.f44021c;
        return (m34587e + (abstractC0492HP == null ? 0 : abstractC0492HP.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f44019a + ", fill=" + this.f44020b + ", crossAxisAlignment=" + this.f44021c + ", flowLayoutData=null)";
    }
}
