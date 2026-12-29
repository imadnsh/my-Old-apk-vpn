package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: ml1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12132ml1 {

    /* renamed from: a */
    public final C6441da f52690a;

    /* renamed from: b */
    public final int f52691b;

    /* renamed from: c */
    public final int f52692c;

    /* renamed from: d */
    public final int f52693d;

    /* renamed from: e */
    public final int f52694e;

    /* renamed from: f */
    public final float f52695f;

    /* renamed from: g */
    public final float f52696g;

    public C12132ml1(C6441da c6441da, int i, int i2, int i3, int i4, float f, float f2) {
        this.f52690a = c6441da;
        this.f52691b = i;
        this.f52692c = i2;
        this.f52693d = i3;
        this.f52694e = i4;
        this.f52695f = f;
        this.f52696g = f2;
    }

    /* renamed from: a */
    public final C11403iE1 m32527a(C11403iE1 c11403iE1) {
        return c11403iE1.m30274i((Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(this.f52695f) & 4294967295L));
    }

    /* renamed from: b */
    public final long m32528b(long j, boolean z) {
        if (z) {
            long j2 = C13512v92.f58875b;
            if (C13512v92.m35087b(j, j2)) {
                return j2;
            }
        }
        int i = C13512v92.f58876c;
        int i2 = (int) (j >> 32);
        int i3 = this.f52691b;
        return AbstractC10369bv2.m10785g(i2 + i3, ((int) (j & 4294967295L)) + i3);
    }

    /* renamed from: c */
    public final C11403iE1 m32529c(C11403iE1 c11403iE1) {
        float f = -this.f52695f;
        return c11403iE1.m30274i((Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
    }

    /* renamed from: d */
    public final int m32530d(int i) {
        int i2 = this.f52692c;
        int i3 = this.f52691b;
        return C10987fk0.m29587r(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12132ml1)) {
            return false;
        }
        C12132ml1 c12132ml1 = (C12132ml1) obj;
        return this.f52690a.equals(c12132ml1.f52690a) && this.f52691b == c12132ml1.f52691b && this.f52692c == c12132ml1.f52692c && this.f52693d == c12132ml1.f52693d && this.f52694e == c12132ml1.f52694e && Float.compare(this.f52695f, c12132ml1.f52695f) == 0 && Float.compare(this.f52696g, c12132ml1.f52696g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f52696g) + AbstractC8432xM.m35716b(this.f52695f, GD0.m2519a(this.f52694e, GD0.m2519a(this.f52693d, GD0.m2519a(this.f52692c, GD0.m2519a(this.f52691b, this.f52690a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.f52690a);
        sb.append(", startIndex=");
        sb.append(this.f52691b);
        sb.append(", endIndex=");
        sb.append(this.f52692c);
        sb.append(", startLineIndex=");
        sb.append(this.f52693d);
        sb.append(", endLineIndex=");
        sb.append(this.f52694e);
        sb.append(", top=");
        sb.append(this.f52695f);
        sb.append(", bottom=");
        return AbstractC0804Lz.m4596m(sb, this.f52696g, ')');
    }
}
