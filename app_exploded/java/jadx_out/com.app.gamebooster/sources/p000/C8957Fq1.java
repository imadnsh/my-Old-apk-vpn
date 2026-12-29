package p000;

import java.util.List;

/* renamed from: Fq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8957Fq1 {

    /* renamed from: a */
    public final boolean f4547a;

    /* renamed from: b */
    public final List f4548b = C12994s00.f56619a;

    public C8957Fq1(boolean z) {
        this.f4547a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8957Fq1)) {
            return false;
        }
        C8957Fq1 c8957Fq1 = (C8957Fq1) obj;
        return this.f4547a == c8957Fq1.f4547a && AbstractC10379bz0.m10859k(this.f4548b, c8957Fq1.f4548b);
    }

    public final int hashCode() {
        return this.f4548b.hashCode() + (Boolean.hashCode(this.f4547a) * 31);
    }

    public final String toString() {
        return "PreReleaseInfo(isInvisible=" + this.f4547a + ", poisoningFeatures=" + this.f4548b + ')';
    }
}
