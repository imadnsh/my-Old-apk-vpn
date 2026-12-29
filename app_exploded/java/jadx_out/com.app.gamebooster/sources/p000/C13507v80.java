package p000;

import androidx.media3.common.C1848C;
import java.util.Arrays;

/* renamed from: v80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13507v80 {

    /* renamed from: a */
    public long f58860a;

    /* renamed from: b */
    public long f58861b;

    /* renamed from: c */
    public long f58862c;

    /* renamed from: d */
    public long f58863d;

    /* renamed from: e */
    public long f58864e;

    /* renamed from: f */
    public long f58865f;

    /* renamed from: g */
    public final boolean[] f58866g = new boolean[15];

    /* renamed from: h */
    public int f58867h;

    /* renamed from: a */
    public final boolean m35083a() {
        return this.f58863d > 15 && this.f58867h == 0;
    }

    /* renamed from: b */
    public final void m35084b(long j) {
        long j2 = this.f58863d;
        if (j2 == 0) {
            this.f58860a = j;
        } else if (j2 == 1) {
            long j3 = j - this.f58860a;
            this.f58861b = j3;
            this.f58865f = j3;
            this.f58864e = 1L;
        } else {
            long j4 = j - this.f58862c;
            int i = (int) (j2 % 15);
            long abs = Math.abs(j4 - this.f58861b);
            boolean[] zArr = this.f58866g;
            if (abs <= C1848C.MICROS_PER_SECOND) {
                this.f58864e++;
                this.f58865f += j4;
                if (zArr[i]) {
                    zArr[i] = false;
                    this.f58867h--;
                }
            } else if (!zArr[i]) {
                zArr[i] = true;
                this.f58867h++;
            }
        }
        this.f58863d++;
        this.f58862c = j;
    }

    /* renamed from: c */
    public final void m35085c() {
        this.f58863d = 0L;
        this.f58864e = 0L;
        this.f58865f = 0L;
        this.f58867h = 0;
        Arrays.fill(this.f58866g, false);
    }
}
