package p000;

import java.security.MessageDigest;

/* renamed from: vJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8294vJ implements KF0 {

    /* renamed from: b */
    public final KF0 f58958b;

    /* renamed from: c */
    public final KF0 f58959c;

    public C8294vJ(KF0 kf0, KF0 kf02) {
        this.f58958b = kf0;
        this.f58959c = kf02;
    }

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        if (obj instanceof C8294vJ) {
            C8294vJ c8294vJ = (C8294vJ) obj;
            if (this.f58958b.equals(c8294vJ.f58958b) && this.f58959c.equals(c8294vJ.f58959c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return this.f58959c.hashCode() + (this.f58958b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f58958b + ", signature=" + this.f58959c + '}';
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f58958b.updateDiskCacheKey(messageDigest);
        this.f58959c.updateDiskCacheKey(messageDigest);
    }
}
