package p000;

import com.unity3d.mediation.LevelPlayAdSize;

/* renamed from: pN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12564pN0 {

    /* renamed from: a */
    public final LevelPlayAdSize f54783a;

    /* renamed from: b */
    public final Double f54784b;

    public C12564pN0(LevelPlayAdSize levelPlayAdSize, Double d) {
        this.f54783a = levelPlayAdSize;
        this.f54784b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12564pN0)) {
            return false;
        }
        C12564pN0 c12564pN0 = (C12564pN0) obj;
        return AbstractC10379bz0.m10859k(this.f54783a, c12564pN0.f54783a) && AbstractC10379bz0.m10859k(this.f54784b, c12564pN0.f54784b);
    }

    public final int hashCode() {
        LevelPlayAdSize levelPlayAdSize = this.f54783a;
        int hashCode = (levelPlayAdSize == null ? 0 : levelPlayAdSize.hashCode()) * 31;
        Double d = this.f54784b;
        return (hashCode + (d != null ? d.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "Config(adSize=" + this.f54783a + ", bidFloor=" + this.f54784b + ", placementName=null)";
    }
}
