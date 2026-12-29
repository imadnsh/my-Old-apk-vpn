package p000;

import androidx.media3.common.C1848C;

/* renamed from: pY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7897pY implements InterfaceC12858r90 {

    /* renamed from: a */
    public float f54868a;

    /* renamed from: b */
    public float f54869b;

    public C7897pY(int i) {
        switch (i) {
            case 3:
                break;
            default:
                this.f54868a = Math.max(1.0E-7f, Math.abs(0.1f));
                this.f54869b = Math.max(1.0E-4f, 1.0f) * (-4.2f);
                break;
        }
    }

    /* renamed from: a */
    public C10246b90 m33256a(float f) {
        double m33257b = m33257b(f);
        double d = AbstractC10409c90.f22289a;
        double d2 = d - 1.0d;
        return new C10246b90(f, (float) (Math.exp((d / d2) * m33257b) * this.f54868a * this.f54869b), (long) (Math.exp(m33257b / d2) * 1000.0d));
    }

    /* renamed from: b */
    public double m33257b(float f) {
        float[] fArr = AbstractC0011A9.f87a;
        return Math.log((Math.abs(f) * 0.35f) / (this.f54868a * this.f54869b));
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: d */
    public float mo1240d(float f, long j) {
        return f * ((float) Math.exp(((j / C1848C.MICROS_PER_SECOND) / 1000.0f) * this.f54869b));
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: e */
    public float mo1241e(float f, float f2, long j) {
        long j2 = j / C1848C.MICROS_PER_SECOND;
        float f3 = this.f54869b;
        return ((f2 / f3) * ((float) Math.exp((f3 * j2) / 1000.0f))) + (f - (f2 / f3));
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: g */
    public float mo1243g() {
        return this.f54868a;
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: j */
    public long mo1246j(float f) {
        return ((long) ((((float) Math.log(this.f54868a / Math.abs(f))) * 1000.0f) / this.f54869b)) * C1848C.MICROS_PER_SECOND;
    }

    @Override // p000.InterfaceC12858r90
    /* renamed from: k */
    public float mo1247k(float f, float f2) {
        if (Math.abs(f2) <= this.f54868a) {
            return f;
        }
        double log = Math.log(Math.abs(r1 / f2));
        float f3 = this.f54869b;
        return ((f2 / f3) * ((float) Math.exp((f3 * ((log / f3) * 1000)) / 1000.0f))) + (f - (f2 / f3));
    }
}
