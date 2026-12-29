package p000;

import androidx.media3.common.C1848C;

/* renamed from: v90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13510v90 implements InterfaceC11877l90 {

    /* renamed from: a */
    public final int f58870a;

    /* renamed from: b */
    public final InterfaceC0905NY f58871b;

    /* renamed from: c */
    public final long f58872c;

    /* renamed from: d */
    public final long f58873d;

    public C13510v90(int i, int i2, InterfaceC0905NY interfaceC0905NY) {
        this.f58870a = i;
        this.f58871b = interfaceC0905NY;
        this.f58872c = i * C1848C.MICROS_PER_SECOND;
        this.f58873d = i2 * C1848C.MICROS_PER_SECOND;
    }

    @Override // p000.InterfaceC11877l90
    /* renamed from: c */
    public final float mo32151c(long j, float f, float f2, float f3) {
        long j2 = j - this.f58873d;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.f58872c;
        if (j2 > j3) {
            j2 = j3;
        }
        float mo3196c = this.f58871b.mo3196c(this.f58870a == 0 ? 1.0f : j2 / j3);
        return (f2 * mo3196c) + ((1 - mo3196c) * f);
    }

    @Override // p000.InterfaceC11877l90
    /* renamed from: d */
    public final float mo32152d(long j, float f, float f2, float f3) {
        long j2 = j - this.f58873d;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.f58872c;
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 == 0) {
            return f3;
        }
        return (mo32151c(j4, f, f2, f3) - mo32151c(j4 - C1848C.MICROS_PER_SECOND, f, f2, f3)) * 1000.0f;
    }

    @Override // p000.InterfaceC11877l90
    /* renamed from: e */
    public final long mo32153e(float f, float f2, float f3) {
        return this.f58873d + this.f58872c;
    }
}
