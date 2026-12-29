package p000;

import java.time.Clock;
import java.util.SplittableRandom;
import java.util.function.LongSupplier;

/* renamed from: ZP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1683ZP implements LongSupplier {

    /* renamed from: a */
    public final /* synthetic */ int f19245a;

    /* renamed from: b */
    public final Clock f19246b;

    /* renamed from: c */
    public long f19247c;

    /* renamed from: d */
    public long f19248d;

    /* renamed from: e */
    public long f19249e;

    public C1683ZP(int i) {
        this.f19245a = i;
        switch (i) {
            case 1:
                this.f19247c = -1L;
                long abs = Math.abs(new SplittableRandom().nextLong()) % 160000;
                this.f19248d = abs;
                this.f19249e = abs + 160000;
                this.f19246b = Clock.systemUTC();
                break;
            default:
                this.f19247c = -1L;
                long abs2 = Math.abs(new SplittableRandom().nextLong()) % 10000;
                this.f19248d = abs2;
                this.f19249e = abs2 + 10000;
                this.f19246b = Clock.systemUTC();
                break;
        }
    }

    @Override // java.util.function.LongSupplier
    public final long getAsLong() {
        switch (this.f19245a) {
            case 0:
                this.f19248d++;
                long millis = this.f19246b.millis();
                if (1000 > Math.abs(this.f19247c - millis)) {
                    millis = Math.max(this.f19247c, millis);
                }
                if (millis == this.f19247c) {
                    long j = this.f19248d;
                    if (j >= this.f19249e) {
                        millis++;
                        long j2 = j % 10000;
                        this.f19248d = j2;
                        this.f19249e = j2 + 10000;
                    }
                } else {
                    long j3 = this.f19248d % 10000;
                    this.f19248d = j3;
                    this.f19249e = j3 + 10000;
                }
                this.f19247c = millis;
                return (millis * 10000) + this.f19248d;
            default:
                this.f19248d++;
                long millis2 = this.f19246b.millis();
                long j4 = (millis2 + 16) - (millis2 % 16);
                if (1000 > Math.abs(this.f19247c - j4)) {
                    j4 = Math.max(this.f19247c, j4);
                }
                if (j4 == this.f19247c) {
                    long j5 = this.f19248d;
                    if (j5 >= this.f19249e) {
                        j4 += 16;
                        long j6 = j5 % 160000;
                        this.f19248d = j6;
                        this.f19249e = j6 + 160000;
                    }
                } else {
                    long j7 = this.f19248d % 160000;
                    this.f19248d = j7;
                    this.f19249e = j7 + 160000;
                }
                this.f19247c = j4;
                return (j4 * 10000) + this.f19248d;
        }
    }
}
