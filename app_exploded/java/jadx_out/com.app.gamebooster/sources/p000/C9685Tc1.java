package p000;

import java.security.MessageDigest;

/* renamed from: Tc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9685Tc1 implements KF0 {

    /* renamed from: b */
    public final Object f14845b;

    public C9685Tc1(Object obj) {
        H02.m2941p(obj, "Argument must not be null");
        this.f14845b = obj;
    }

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        if (obj instanceof C9685Tc1) {
            return this.f14845b.equals(((C9685Tc1) obj).f14845b);
        }
        return false;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return this.f14845b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f14845b + '}';
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f14845b.toString().getBytes(KF0.f7801a));
    }
}
