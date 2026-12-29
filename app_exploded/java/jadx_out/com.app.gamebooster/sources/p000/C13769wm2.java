package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: wm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13769wm2 {

    /* renamed from: a */
    public final boolean f59956a;

    /* renamed from: b */
    public final EnumC13606vm2 f59957b;

    /* renamed from: c */
    public final int f59958c;

    /* renamed from: d */
    public final C0412GJ[] f59959d;

    /* renamed from: e */
    public int f59960e;

    /* renamed from: f */
    public final float[] f59961f;

    /* renamed from: g */
    public final float[] f59962g;

    /* renamed from: h */
    public final float[] f59963h;

    public C13769wm2(boolean z, EnumC13606vm2 enumC13606vm2) {
        int i;
        this.f59956a = z;
        this.f59957b = enumC13606vm2;
        if (z && enumC13606vm2.equals(EnumC13606vm2.f59334a)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int ordinal = enumC13606vm2.ordinal();
        if (ordinal == 0) {
            i = 3;
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = 2;
        }
        this.f59958c = i;
        this.f59959d = new C0412GJ[20];
        this.f59961f = new float[20];
        this.f59962g = new float[20];
        this.f59963h = new float[3];
    }

    /* renamed from: a */
    public final void m35507a(float f, long j) {
        int i = (this.f59960e + 1) % 20;
        this.f59960e = i;
        C0412GJ[] c0412gjArr = this.f59959d;
        C0412GJ c0412gj = c0412gjArr[i];
        if (c0412gj != null) {
            c0412gj.f4877a = j;
            c0412gj.f4878b = f;
        } else {
            C0412GJ c0412gj2 = new C0412GJ();
            c0412gj2.f4877a = j;
            c0412gj2.f4878b = f;
            c0412gjArr[i] = c0412gj2;
        }
    }

    /* renamed from: b */
    public final float m35508b(float f) {
        EnumC13606vm2 enumC13606vm2;
        float[] fArr;
        float[] fArr2;
        float f2;
        boolean z;
        int i;
        float f3;
        float f4 = f;
        float f5 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (f4 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC13145sw0.m34491b("maximumVelocity should be a positive value. You specified=" + f4);
        }
        int i2 = this.f59960e;
        C0412GJ[] c0412gjArr = this.f59959d;
        C0412GJ c0412gj = c0412gjArr[i2];
        if (c0412gj == null) {
            f2 = 0.0f;
        } else {
            int i3 = 0;
            C0412GJ c0412gj2 = c0412gj;
            while (true) {
                C0412GJ c0412gj3 = c0412gjArr[i2];
                boolean z2 = this.f59956a;
                enumC13606vm2 = this.f59957b;
                fArr = this.f59961f;
                fArr2 = this.f59962g;
                if (c0412gj3 != null) {
                    long j = c0412gj.f4877a;
                    f2 = f5;
                    int i4 = i2;
                    long j2 = c0412gj3.f4877a;
                    float f6 = j - j2;
                    z = z2;
                    i = 1;
                    float abs = Math.abs(j2 - c0412gj2.f4877a);
                    c0412gj2 = (enumC13606vm2 == EnumC13606vm2.f59334a || z) ? c0412gj3 : c0412gj;
                    if (f6 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    fArr[i3] = c0412gj3.f4878b;
                    fArr2[i3] = -f6;
                    i2 = (i4 == 0 ? 20 : i4) - 1;
                    i3++;
                    if (i3 >= 20) {
                        break;
                    }
                    f5 = f2;
                } else {
                    f2 = f5;
                    z = z2;
                    i = 1;
                    break;
                }
            }
            if (i3 >= this.f59958c) {
                int ordinal = enumC13606vm2.ordinal();
                if (ordinal == 0) {
                    try {
                        float[] fArr3 = this.f59963h;
                        H02.m2914M(fArr2, fArr, i3, fArr3);
                        f3 = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        f3 = f2;
                    }
                } else {
                    if (ordinal != i) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i5 = i3 - i;
                    float f7 = fArr2[i5];
                    int i6 = i5;
                    float f8 = f2;
                    while (i6 > 0) {
                        int i7 = i6 - 1;
                        float f9 = fArr2[i7];
                        if (f7 != f9) {
                            float f10 = (z ? -fArr[i7] : fArr[i6] - fArr[i7]) / (f7 - f9);
                            f8 += Math.abs(f10) * (f10 - (Math.signum(f8) * ((float) Math.sqrt(Math.abs(f8) * 2))));
                            if (i6 == i5) {
                                f8 *= 0.5f;
                            }
                        }
                        i6--;
                        f7 = f9;
                    }
                    f3 = Math.signum(f8) * ((float) Math.sqrt(Math.abs(f8) * 2));
                }
                f5 = f3 * 1000;
            } else {
                f5 = f2;
            }
        }
        if (f5 == f2 || Float.isNaN(f5)) {
            return f2;
        }
        if (f5 <= f2) {
            f4 = -f4;
            if (f5 >= f4) {
                return f5;
            }
        } else if (f5 <= f4) {
            f4 = f5;
        }
        return f4;
    }

    public /* synthetic */ C13769wm2() {
        this(false, EnumC13606vm2.f59334a);
    }

    public C13769wm2(int i) {
        this(true, EnumC13606vm2.f59335b);
    }
}
