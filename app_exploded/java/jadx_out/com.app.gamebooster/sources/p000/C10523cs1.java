package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* renamed from: cs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10523cs1 extends C6581fi {

    /* renamed from: f */
    public CX1[] f42859f;

    /* renamed from: g */
    public CX1[] f42860g;

    /* renamed from: h */
    public int f42861h;

    /* renamed from: i */
    public C11197gz2 f42862i;

    @Override // p000.C6581fi
    /* renamed from: d */
    public final CX1 mo28615d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f42861h; i2++) {
            CX1[] cx1Arr = this.f42859f;
            CX1 cx1 = cx1Arr[i2];
            if (!zArr[cx1.f1985b]) {
                C11197gz2 c11197gz2 = this.f42862i;
                c11197gz2.f45979b = cx1;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = ((CX1) c11197gz2.f45979b).f1991h[i3];
                        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    CX1 cx12 = cx1Arr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = cx12.f1991h[i3];
                            float f3 = ((CX1) c11197gz2.f45979b).f1991h[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 >= f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f42859f[i];
    }

    @Override // p000.C6581fi
    /* renamed from: e */
    public final boolean mo28616e() {
        return this.f42861h == 0;
    }

    @Override // p000.C6581fi
    /* renamed from: i */
    public final void mo28617i(GO0 go0, C6581fi c6581fi, boolean z) {
        CX1 cx1 = c6581fi.f45126a;
        if (cx1 == null) {
            return;
        }
        float[] fArr = cx1.f1991h;
        C1309Th c1309Th = c6581fi.f45129d;
        int m7061d = c1309Th.m7061d();
        for (int i = 0; i < m7061d; i++) {
            CX1 m7062e = c1309Th.m7062e(i);
            float m7063f = c1309Th.m7063f(i);
            C11197gz2 c11197gz2 = this.f42862i;
            c11197gz2.f45979b = m7062e;
            if (m7062e.f1984a) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((CX1) c11197gz2.f45979b).f1991h;
                    float f = (fArr[i2] * m7063f) + fArr2[i2];
                    fArr2[i2] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        ((CX1) c11197gz2.f45979b).f1991h[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((C10523cs1) c11197gz2.f45980c).m28619k((CX1) c11197gz2.f45979b);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f2 = fArr[i3];
                    if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        float f3 = f2 * m7063f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        ((CX1) c11197gz2.f45979b).f1991h[i3] = f3;
                    } else {
                        ((CX1) c11197gz2.f45979b).f1991h[i3] = 0.0f;
                    }
                }
                m28618j(m7062e);
            }
            this.f45127b = (c6581fi.f45127b * m7063f) + this.f45127b;
        }
        m28619k(cx1);
    }

    /* renamed from: j */
    public final void m28618j(CX1 cx1) {
        int i;
        int i2 = this.f42861h + 1;
        CX1[] cx1Arr = this.f42859f;
        if (i2 > cx1Arr.length) {
            CX1[] cx1Arr2 = (CX1[]) Arrays.copyOf(cx1Arr, cx1Arr.length * 2);
            this.f42859f = cx1Arr2;
            this.f42860g = (CX1[]) Arrays.copyOf(cx1Arr2, cx1Arr2.length * 2);
        }
        CX1[] cx1Arr3 = this.f42859f;
        int i3 = this.f42861h;
        cx1Arr3[i3] = cx1;
        int i4 = i3 + 1;
        this.f42861h = i4;
        if (i4 > 1 && cx1Arr3[i3].f1985b > cx1.f1985b) {
            int i5 = 0;
            while (true) {
                i = this.f42861h;
                if (i5 >= i) {
                    break;
                }
                this.f42860g[i5] = this.f42859f[i5];
                i5++;
            }
            Arrays.sort(this.f42860g, 0, i, new C12101mb0(20));
            for (int i6 = 0; i6 < this.f42861h; i6++) {
                this.f42859f[i6] = this.f42860g[i6];
            }
        }
        cx1.f1984a = true;
        cx1.m1230a(this);
    }

    /* renamed from: k */
    public final void m28619k(CX1 cx1) {
        int i = 0;
        while (i < this.f42861h) {
            if (this.f42859f[i] == cx1) {
                while (true) {
                    int i2 = this.f42861h;
                    if (i >= i2 - 1) {
                        this.f42861h = i2 - 1;
                        cx1.f1984a = false;
                        return;
                    } else {
                        CX1[] cx1Arr = this.f42859f;
                        int i3 = i + 1;
                        cx1Arr[i] = cx1Arr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // p000.C6581fi
    public final String toString() {
        C11197gz2 c11197gz2 = this.f42862i;
        String str = " goal -> (" + this.f45127b + ") : ";
        for (int i = 0; i < this.f42861h; i++) {
            c11197gz2.f45979b = this.f42859f[i];
            str = str + c11197gz2 + " ";
        }
        return str;
    }
}
