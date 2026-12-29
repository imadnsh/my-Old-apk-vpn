package p000;

import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: u90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13347u90 implements InterfaceC11877l90 {

    /* renamed from: a */
    public final float f58218a;

    /* renamed from: b */
    public final LY1 f58219b;

    public C13347u90(float f, float f2, float f3) {
        this.f58218a = f3;
        LY1 ly1 = new LY1();
        ly1.f8747a = 1.0f;
        ly1.f8748b = Math.sqrt(50.0d);
        ly1.f8749c = 1.0f;
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC9227Kq1.m4199a("Damping ratio must be non-negative");
        }
        ly1.f8749c = f;
        double d = ly1.f8748b;
        if (((float) (d * d)) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC9227Kq1.m4199a("Spring stiffness constant must be positive.");
        }
        ly1.f8748b = Math.sqrt(f2);
        this.f58219b = ly1;
    }

    @Override // p000.InterfaceC11877l90
    /* renamed from: b */
    public final float mo32150b(float f, float f2, float f3) {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC11877l90
    /* renamed from: c */
    public final float mo32151c(long j, float f, float f2, float f3) {
        long j2 = j / C1848C.MICROS_PER_SECOND;
        LY1 ly1 = this.f58219b;
        ly1.f8747a = f2;
        return Float.intBitsToFloat((int) (ly1.m4440a(f, f3, j2) >> 32));
    }

    @Override // p000.InterfaceC11877l90
    /* renamed from: d */
    public final float mo32152d(long j, float f, float f2, float f3) {
        long j2 = j / C1848C.MICROS_PER_SECOND;
        LY1 ly1 = this.f58219b;
        ly1.f8747a = f2;
        return Float.intBitsToFloat((int) (ly1.m4440a(f, f3, j2) & 4294967295L));
    }

    @Override // p000.InterfaceC11877l90
    /* renamed from: e */
    public final long mo32153e(float f, float f2, float f3) {
        double d;
        int i;
        long j;
        LY1 ly1 = this.f58219b;
        double d2 = ly1.f8748b;
        float f4 = (float) (d2 * d2);
        float f5 = ly1.f8749c;
        float f6 = this.f58218a;
        float f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            j = 9223372036854L;
        } else {
            double d3 = f4;
            double d4 = f5;
            double d5 = f8;
            double d6 = f7;
            double d7 = 1.0f;
            double sqrt = d4 * 2.0d * Math.sqrt(d3);
            double d8 = (sqrt * sqrt) - (d3 * 4.0d);
            double sqrt2 = d8 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0.0d : Math.sqrt(d8);
            double d9 = -sqrt;
            double d10 = (d9 + sqrt2) * 0.5d;
            double sqrt3 = (d8 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? Math.sqrt(Math.abs(d8)) : 0.0d) * 0.5d;
            double d11 = (d9 - sqrt2) * 0.5d;
            if (d6 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                j = 0;
            } else {
                if (d6 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d5 = -d5;
                }
                double abs = Math.abs(d6);
                double d12 = Double.MAX_VALUE;
                if (d4 > 1.0d) {
                    double d13 = (d10 * abs) - d5;
                    double d14 = d10 - d11;
                    double d15 = d13 / d14;
                    double d16 = abs - d15;
                    d = Math.log(Math.abs(d7 / d16)) / d10;
                    double log = Math.log(Math.abs(d7 / d15)) / d11;
                    if ((Double.doubleToRawLongBits(d) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        d = log;
                    } else if ((Double.doubleToRawLongBits(log) & Long.MAX_VALUE) < 9218868437227405312L) {
                        d = Math.max(d, log);
                    }
                    double d17 = d16 * d10;
                    double log2 = Math.log(d17 / ((-d15) * d11)) / (d11 - d10);
                    if (Double.isNaN(log2) || log2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        d7 = -d7;
                    } else {
                        if (log2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            if ((-((Math.exp(log2 * d11) * d15) + (Math.exp(d10 * log2) * d16))) < d7) {
                                d7 = -d7;
                                d = (d15 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d16 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? d : 0.0d;
                            }
                        }
                        d = Math.log((-((d15 * d11) * d11)) / (d17 * d10)) / d14;
                    }
                    double d18 = d15 * d11;
                    if (Math.abs((Math.exp(d11 * d) * d18) + (Math.exp(d10 * d) * d17)) >= 1.0E-4d) {
                        int i2 = 0;
                        while (d12 > 0.001d && i2 < 100) {
                            i2++;
                            double d19 = d10 * d;
                            double d20 = d11 * d;
                            double exp = d - ((((Math.exp(d20) * d15) + (Math.exp(d19) * d16)) + d7) / ((Math.exp(d20) * d18) + (Math.exp(d19) * d17)));
                            d12 = Math.abs(d - exp);
                            d = exp;
                        }
                    }
                } else if (d4 < 1.0d) {
                    double d21 = (d5 - (d10 * abs)) / sqrt3;
                    d = Math.log(d7 / Math.sqrt((d21 * d21) + (abs * abs))) / d10;
                } else {
                    double d22 = d10 * abs;
                    double d23 = d5 - d22;
                    double log3 = Math.log(Math.abs(d7 / abs)) / d10;
                    double log4 = Math.log(Math.abs(d7 / d23));
                    double d24 = log4;
                    for (int i3 = 0; i3 < 6; i3++) {
                        d24 = log4 - Math.log(Math.abs(d24 / d10));
                    }
                    double d25 = d24 / d10;
                    if ((Double.doubleToRawLongBits(log3) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        log3 = d25;
                    } else if ((Double.doubleToRawLongBits(d25) & Long.MAX_VALUE) < 9218868437227405312L) {
                        log3 = Math.max(log3, d25);
                    }
                    double d26 = (-(d22 + d23)) / (d10 * d23);
                    double d27 = d10 * d26;
                    double exp2 = (Math.exp(d27) * d23 * d26) + (Math.exp(d27) * abs);
                    if (!Double.isNaN(d26) && d26 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        if (d26 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (-exp2) >= d7) {
                            log3 = (-(2.0d / d10)) - (abs / d23);
                            d = log3;
                            i = 0;
                            while (d12 > 0.001d && i < 100) {
                                i++;
                                double d28 = d10 * d;
                                double exp3 = d - (((Math.exp(d28) * ((d23 * d) + abs)) + d7) / (Math.exp(d28) * (((1 + d28) * d23) + d22)));
                                d12 = Math.abs(d - exp3);
                                d = exp3;
                            }
                        } else if (d23 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && abs > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            log3 = 0.0d;
                        }
                    }
                    d7 = -d7;
                    d = log3;
                    i = 0;
                    while (d12 > 0.001d) {
                        i++;
                        double d282 = d10 * d;
                        double exp32 = d - (((Math.exp(d282) * ((d23 * d) + abs)) + d7) / (Math.exp(d282) * (((1 + d282) * d23) + d22)));
                        d12 = Math.abs(d - exp32);
                        d = exp32;
                    }
                }
                j = (long) (d * 1000.0d);
            }
        }
        return j * C1848C.MICROS_PER_SECOND;
    }
}
