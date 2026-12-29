package p000;

import android.view.animation.AnimationUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Wd2 extends AbstractC11134ge2 {

    /* renamed from: b */
    public boolean f17073b;

    /* renamed from: c */
    public boolean f17074c;

    /* renamed from: e */
    public JY1 f17076e;

    /* renamed from: f */
    public final C0473H9 f17077f;

    /* renamed from: g */
    public Runnable f17078g;

    /* renamed from: h */
    public final /* synthetic */ C11949le2 f17079h;

    /* renamed from: a */
    public long f17072a = -1;

    /* renamed from: d */
    public int f17075d = 0;

    public Wd2(C11949le2 c11949le2) {
        this.f17079h = c11949le2;
        C0473H9 c0473h9 = new C0473H9(16);
        long[] jArr = new long[20];
        c0473h9.f5504c = jArr;
        c0473h9.f5505d = new float[20];
        c0473h9.f5503b = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.f17077f = c0473h9;
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: d */
    public final void mo2964d(AbstractC10481ce2 abstractC10481ce2) {
        this.f17074c = true;
    }

    /* renamed from: h */
    public final void m7974h() {
        if (this.f17073b) {
            m7975i();
            this.f17076e.m3826a(this.f17079h.f22692z + 1);
        } else {
            this.f17075d = 1;
            this.f17078g = null;
        }
    }

    /* renamed from: i */
    public final void m7975i() {
        if (this.f17076e != null) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f = this.f17072a;
        C0473H9 c0473h9 = this.f17077f;
        char c = 20;
        int i = (c0473h9.f5503b + 1) % 20;
        c0473h9.f5503b = i;
        ((long[]) c0473h9.f5504c)[i] = currentAnimationTimeMillis;
        ((float[]) c0473h9.f5505d)[i] = f;
        this.f17076e = new JY1(new C0510Hh(4));
        KY1 ky1 = new KY1();
        ky1.m4149a(1.0f);
        ky1.m4150b(200.0f);
        JY1 jy1 = this.f17076e;
        jy1.f7232m = ky1;
        jy1.f7221b = this.f17072a;
        jy1.f7222c = true;
        ArrayList arrayList = jy1.f7231l;
        if (jy1.f7225f) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        JY1 jy12 = this.f17076e;
        float[] fArr = (float[]) c0473h9.f5505d;
        long[] jArr = (long[]) c0473h9.f5504c;
        int i2 = c0473h9.f5503b;
        long j = Long.MIN_VALUE;
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (i2 != 0 || jArr[i2] != Long.MIN_VALUE) {
            long j2 = jArr[i2];
            int i3 = 0;
            long j3 = j2;
            while (true) {
                long j4 = jArr[i2];
                if (j4 != j) {
                    float f3 = j2 - j4;
                    float abs = Math.abs(j4 - j3);
                    if (f3 > 100.0f || abs > 40.0f) {
                        break;
                    }
                    if (i2 == 0) {
                        i2 = 20;
                    }
                    i2--;
                    i3++;
                    if (i3 >= 20) {
                        break;
                    }
                    j3 = j4;
                    j = Long.MIN_VALUE;
                } else {
                    break;
                }
            }
            if (i3 >= 2) {
                float f4 = 1000.0f;
                if (i3 == 2) {
                    int i4 = c0473h9.f5503b;
                    int i5 = i4 == 0 ? 19 : i4 - 1;
                    float f5 = jArr[i4] - jArr[i5];
                    if (f5 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        f2 = ((fArr[i4] - fArr[i5]) / f5) * 1000.0f;
                    }
                } else {
                    int i6 = c0473h9.f5503b;
                    int i7 = ((i6 - i3) + 21) % 20;
                    int i8 = (i6 + 21) % 20;
                    long j5 = jArr[i7];
                    float f6 = fArr[i7];
                    int i9 = i7 + 1;
                    int i10 = i9 % 20;
                    float f7 = 0.0f;
                    while (i10 != i8) {
                        long j6 = jArr[i10];
                        char c2 = c;
                        float f8 = f4;
                        float f9 = j6 - j5;
                        if (f9 != f2) {
                            float f10 = fArr[i10];
                            float f11 = (f10 - f6) / f9;
                            float abs2 = (Math.abs(f11) * (f11 - ((float) (Math.sqrt(2.0f * Math.abs(f7)) * Math.signum(f7))))) + f7;
                            if (i10 == i9) {
                                abs2 *= 0.5f;
                            }
                            f7 = abs2;
                            f6 = f10;
                            j5 = j6;
                        }
                        i10 = (i10 + 1) % 20;
                        c = c2;
                        f4 = f8;
                        f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    }
                    f2 = ((float) (Math.sqrt(Math.abs(f7) * 2.0f) * Math.signum(f7))) * f4;
                }
            }
        }
        jy12.f7220a = f2;
        JY1 jy13 = this.f17076e;
        jy13.f7226g = this.f17079h.f22692z + 1;
        jy13.f7227h = -1.0f;
        jy13.f7229j = 4.0f;
        C11243hG0 c11243hG0 = new C11243hG0(this, 1);
        ArrayList arrayList2 = jy13.f7230k;
        if (arrayList2.contains(c11243hG0)) {
            return;
        }
        arrayList2.add(c11243hG0);
    }
}
