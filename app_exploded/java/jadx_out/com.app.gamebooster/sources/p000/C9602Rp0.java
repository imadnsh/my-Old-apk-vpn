package p000;

import java.net.InetAddress;

/* renamed from: Rp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9602Rp0 {

    /* renamed from: a */
    public final InetAddress f13375a;

    /* renamed from: b */
    public long f13376b;

    /* renamed from: c */
    public long f13377c;

    /* renamed from: d */
    public long f13378d;

    /* renamed from: e */
    public int f13379e;

    /* renamed from: f */
    public int f13380f;

    public C9602Rp0(InetAddress inetAddress) {
        AbstractC10379bz0.m10865q(inetAddress, "ip");
        this.f13375a = inetAddress;
        this.f13377c = Long.MAX_VALUE;
        this.f13378d = Long.MIN_VALUE;
    }

    /* renamed from: a */
    public final C8792Cp0 m6477a(Cg2 cg2) {
        boolean z = cg2 instanceof C8738Bp0;
        if (z) {
            long j = this.f13376b;
            long j2 = ((C8738Bp0) cg2).f1310i;
            this.f13376b = j + j2;
            if (this.f13377c > j2) {
                this.f13377c = j2;
            }
            if (this.f13378d < j2) {
                this.f13378d = j2;
            }
        }
        int i = this.f13379e + 1;
        this.f13379e = i;
        if (z) {
            this.f13380f++;
        }
        int i2 = this.f13380f;
        return new C8792Cp0(this.f13375a, i, i2, i != 0 ? 1.0f - (i2 / i) : 1.0f, i2 > 0 ? new C13613vp0(this.f13377c, C10987fk0.m29578m0(this.f13376b / i2), this.f13378d) : null, cg2);
    }
}
