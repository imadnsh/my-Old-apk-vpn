package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class KY1 {

    /* renamed from: a */
    public double f8032a;

    /* renamed from: b */
    public double f8033b;

    /* renamed from: c */
    public boolean f8034c;

    /* renamed from: d */
    public double f8035d;

    /* renamed from: e */
    public double f8036e;

    /* renamed from: f */
    public double f8037f;

    /* renamed from: g */
    public double f8038g;

    /* renamed from: h */
    public double f8039h;

    /* renamed from: i */
    public double f8040i;

    /* renamed from: j */
    public final C7897pY f8041j;

    public KY1() {
        this.f8032a = Math.sqrt(1500.0d);
        this.f8033b = 0.5d;
        this.f8034c = false;
        this.f8040i = Double.MAX_VALUE;
        this.f8041j = new C7897pY();
    }

    /* renamed from: a */
    public final void m4149a(float f) {
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f8033b = f;
        this.f8034c = false;
    }

    /* renamed from: b */
    public final void m4150b(float f) {
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f8032a = Math.sqrt(f);
        this.f8034c = false;
    }

    /* renamed from: c */
    public final C7897pY m4151c(double d, double d2, long j) {
        double sin;
        double cos;
        if (!this.f8034c) {
            if (this.f8040i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d3 = this.f8033b;
            if (d3 > 1.0d) {
                double d4 = this.f8032a;
                this.f8037f = (Math.sqrt((d3 * d3) - 1.0d) * d4) + ((-d3) * d4);
                double d5 = this.f8033b;
                double d6 = this.f8032a;
                this.f8038g = ((-d5) * d6) - (Math.sqrt((d5 * d5) - 1.0d) * d6);
            } else if (d3 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d3 < 1.0d) {
                this.f8039h = Math.sqrt(1.0d - (d3 * d3)) * this.f8032a;
            }
            this.f8034c = true;
        }
        double d7 = j / 1000.0d;
        double d8 = d - this.f8040i;
        double d9 = this.f8033b;
        if (d9 > 1.0d) {
            double d10 = this.f8038g;
            double d11 = ((d10 * d8) - d2) / (d10 - this.f8037f);
            double d12 = d8 - d11;
            sin = (Math.pow(2.718281828459045d, this.f8037f * d7) * d11) + (Math.pow(2.718281828459045d, d10 * d7) * d12);
            double d13 = this.f8038g;
            double pow = Math.pow(2.718281828459045d, d13 * d7) * d12 * d13;
            double d14 = this.f8037f;
            cos = (Math.pow(2.718281828459045d, d14 * d7) * d11 * d14) + pow;
        } else if (d9 == 1.0d) {
            double d15 = this.f8032a;
            double d16 = (d15 * d8) + d2;
            double d17 = (d16 * d7) + d8;
            double pow2 = Math.pow(2.718281828459045d, (-d15) * d7) * d17;
            double pow3 = Math.pow(2.718281828459045d, (-this.f8032a) * d7) * d17;
            double d18 = -this.f8032a;
            cos = (Math.pow(2.718281828459045d, d18 * d7) * d16) + (pow3 * d18);
            sin = pow2;
        } else {
            double d19 = 1.0d / this.f8039h;
            double d20 = this.f8032a;
            double d21 = ((d9 * d20 * d8) + d2) * d19;
            sin = ((Math.sin(this.f8039h * d7) * d21) + (Math.cos(this.f8039h * d7) * d8)) * Math.pow(2.718281828459045d, (-d9) * d20 * d7);
            double d22 = this.f8032a;
            double d23 = this.f8033b;
            double d24 = (-d22) * sin * d23;
            double pow4 = Math.pow(2.718281828459045d, (-d23) * d22 * d7);
            double d25 = this.f8039h;
            double sin2 = Math.sin(d25 * d7) * (-d25) * d8;
            double d26 = this.f8039h;
            cos = (((Math.cos(d26 * d7) * d21 * d26) + sin2) * pow4) + d24;
        }
        float f = (float) (sin + this.f8040i);
        C7897pY c7897pY = this.f8041j;
        c7897pY.f54868a = f;
        c7897pY.f54869b = (float) cos;
        return c7897pY;
    }

    public KY1(float f) {
        this.f8032a = Math.sqrt(1500.0d);
        this.f8033b = 0.5d;
        this.f8034c = false;
        this.f8041j = new C7897pY();
        this.f8040i = f;
    }
}
