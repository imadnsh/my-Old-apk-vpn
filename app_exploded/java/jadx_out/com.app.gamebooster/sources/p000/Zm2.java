package p000;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Zm2 {

    /* renamed from: a */
    public final C13670w80 f19578a;

    /* renamed from: b */
    public final Xm2 f19579b;

    /* renamed from: c */
    public final Ym2 f19580c;

    /* renamed from: d */
    public boolean f19581d;

    /* renamed from: e */
    public Surface f19582e;

    /* renamed from: f */
    public float f19583f;

    /* renamed from: g */
    public float f19584g;

    /* renamed from: h */
    public float f19585h;

    /* renamed from: i */
    public float f19586i;

    /* renamed from: j */
    public int f19587j;

    /* renamed from: k */
    public long f19588k;

    /* renamed from: l */
    public long f19589l;

    /* renamed from: m */
    public long f19590m;

    /* renamed from: n */
    public long f19591n;

    /* renamed from: o */
    public long f19592o;

    /* renamed from: p */
    public long f19593p;

    /* renamed from: q */
    public long f19594q;

    public Zm2(Context context) {
        DisplayManager displayManager;
        C13670w80 c13670w80 = new C13670w80();
        c13670w80.f59547a = new C13507v80();
        c13670w80.f59548b = new C13507v80();
        c13670w80.f59550d = C1848C.TIME_UNSET;
        this.f19578a = c13670w80;
        Xm2 xm2 = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new Xm2(this, displayManager);
        this.f19579b = xm2;
        this.f19580c = xm2 != null ? Ym2.f18812e : null;
        this.f19588k = C1848C.TIME_UNSET;
        this.f19589l = C1848C.TIME_UNSET;
        this.f19583f = -1.0f;
        this.f19586i = 1.0f;
        this.f19587j = 0;
    }

    /* renamed from: a */
    public static void m9050a(Zm2 zm2, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            zm2.f19588k = refreshRate;
            zm2.f19589l = (refreshRate * 80) / 100;
        } else {
            Log.m10132w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            zm2.f19588k = C1848C.TIME_UNSET;
            zm2.f19589l = C1848C.TIME_UNSET;
        }
    }

    /* renamed from: b */
    public final void m9051b() {
        Surface surface;
        if (Util.SDK_INT < 30 || (surface = this.f19582e) == null || this.f19587j == Integer.MIN_VALUE || this.f19585h == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.f19585h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Wm2.m8014a(surface, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9052c() {
        /*
            r9 = this;
            int r0 = androidx.media3.common.util.Util.SDK_INT
            r1 = 30
            if (r0 < r1) goto L8d
            android.view.Surface r0 = r9.f19582e
            if (r0 != 0) goto Lc
            goto L8d
        Lc:
            w80 r0 = r9.f19578a
            v80 r2 = r0.f59547a
            boolean r2 = r2.m35083a()
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 == 0) goto L39
            v80 r2 = r0.f59547a
            boolean r2 = r2.m35083a()
            if (r2 == 0) goto L37
            v80 r2 = r0.f59547a
            long r4 = r2.f58864e
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L2b
            goto L2e
        L2b:
            long r6 = r2.f58865f
            long r6 = r6 / r4
        L2e:
            double r4 = (double) r6
            r6 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r6 = r6 / r4
            float r2 = (float) r6
            goto L3b
        L37:
            r2 = r3
            goto L3b
        L39:
            float r2 = r9.f19583f
        L3b:
            float r4 = r9.f19584g
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 != 0) goto L42
            goto L8d
        L42:
            int r5 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r5 == 0) goto L80
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 == 0) goto L80
            v80 r1 = r0.f59547a
            boolean r1 = r1.m35083a()
            if (r1 == 0) goto L71
            v80 r1 = r0.f59547a
            boolean r1 = r1.m35083a()
            if (r1 == 0) goto L5f
            v80 r0 = r0.f59547a
            long r0 = r0.f58865f
            goto L64
        L5f:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L64:
            r3 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L71
            r0 = 1017370378(0x3ca3d70a, float:0.02)
            goto L73
        L71:
            r0 = 1065353216(0x3f800000, float:1.0)
        L73:
            float r1 = r9.f19584g
            float r1 = r2 - r1
            float r1 = java.lang.Math.abs(r1)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L8d
            goto L87
        L80:
            if (r5 == 0) goto L83
            goto L87
        L83:
            int r0 = r0.f59551e
            if (r0 < r1) goto L8d
        L87:
            r9.f19584g = r2
            r0 = 0
            r9.m9053d(r0)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Zm2.m9052c():void");
    }

    /* renamed from: d */
    public final void m9053d(boolean z) {
        Surface surface;
        float f;
        if (Util.SDK_INT < 30 || (surface = this.f19582e) == null || this.f19587j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f19581d) {
            float f2 = this.f19584g;
            if (f2 != -1.0f) {
                f = f2 * this.f19586i;
                if (z && this.f19585h == f) {
                    return;
                }
                this.f19585h = f;
                Wm2.m8014a(surface, f);
            }
        }
        f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z) {
        }
        this.f19585h = f;
        Wm2.m8014a(surface, f);
    }
}
