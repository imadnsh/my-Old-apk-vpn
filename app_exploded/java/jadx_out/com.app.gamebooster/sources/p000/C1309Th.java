package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* renamed from: Th */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1309Th {

    /* renamed from: b */
    public final C6581fi f14909b;

    /* renamed from: c */
    public final C0495HS f14910c;

    /* renamed from: a */
    public int f14908a = 0;

    /* renamed from: d */
    public int f14911d = 8;

    /* renamed from: e */
    public int[] f14912e = new int[8];

    /* renamed from: f */
    public int[] f14913f = new int[8];

    /* renamed from: g */
    public float[] f14914g = new float[8];

    /* renamed from: h */
    public int f14915h = -1;

    /* renamed from: i */
    public int f14916i = -1;

    /* renamed from: j */
    public boolean f14917j = false;

    public C1309Th(C6581fi c6581fi, C0495HS c0495hs) {
        this.f14909b = c6581fi;
        this.f14910c = c0495hs;
    }

    /* renamed from: a */
    public final void m7058a(CX1 cx1, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int i = this.f14915h;
            C6581fi c6581fi = this.f14909b;
            if (i == -1) {
                this.f14915h = 0;
                this.f14914g[0] = f;
                this.f14912e[0] = cx1.f1985b;
                this.f14913f[0] = -1;
                cx1.f1994k++;
                cx1.m1230a(c6581fi);
                this.f14908a++;
                if (this.f14917j) {
                    return;
                }
                int i2 = this.f14916i + 1;
                this.f14916i = i2;
                int[] iArr = this.f14912e;
                if (i2 >= iArr.length) {
                    this.f14917j = true;
                    this.f14916i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f14908a; i4++) {
                int i5 = this.f14912e[i];
                int i6 = cx1.f1985b;
                if (i5 == i6) {
                    float[] fArr = this.f14914g;
                    float f2 = fArr[i] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i] = f2;
                    if (f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        if (i == this.f14915h) {
                            this.f14915h = this.f14913f[i];
                        } else {
                            int[] iArr2 = this.f14913f;
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            cx1.m1231b(c6581fi);
                        }
                        if (this.f14917j) {
                            this.f14916i = i;
                        }
                        cx1.f1994k--;
                        this.f14908a--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.f14913f[i];
            }
            int i7 = this.f14916i;
            int i8 = i7 + 1;
            if (this.f14917j) {
                int[] iArr3 = this.f14912e;
                if (iArr3[i7] != -1) {
                    i7 = iArr3.length;
                }
            } else {
                i7 = i8;
            }
            int[] iArr4 = this.f14912e;
            if (i7 >= iArr4.length && this.f14908a < iArr4.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr5 = this.f14912e;
                    if (i9 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i9] == -1) {
                        i7 = i9;
                        break;
                    }
                    i9++;
                }
            }
            int[] iArr6 = this.f14912e;
            if (i7 >= iArr6.length) {
                i7 = iArr6.length;
                int i10 = this.f14911d * 2;
                this.f14911d = i10;
                this.f14917j = false;
                this.f14916i = i7 - 1;
                this.f14914g = Arrays.copyOf(this.f14914g, i10);
                this.f14912e = Arrays.copyOf(this.f14912e, this.f14911d);
                this.f14913f = Arrays.copyOf(this.f14913f, this.f14911d);
            }
            this.f14912e[i7] = cx1.f1985b;
            this.f14914g[i7] = f;
            if (i3 != -1) {
                int[] iArr7 = this.f14913f;
                iArr7[i7] = iArr7[i3];
                iArr7[i3] = i7;
            } else {
                this.f14913f[i7] = this.f14915h;
                this.f14915h = i7;
            }
            cx1.f1994k++;
            cx1.m1230a(c6581fi);
            this.f14908a++;
            if (!this.f14917j) {
                this.f14916i++;
            }
            int i11 = this.f14916i;
            int[] iArr8 = this.f14912e;
            if (i11 >= iArr8.length) {
                this.f14917j = true;
                this.f14916i = iArr8.length - 1;
            }
        }
    }

    /* renamed from: b */
    public final void m7059b() {
        int i = this.f14915h;
        for (int i2 = 0; i != -1 && i2 < this.f14908a; i2++) {
            CX1 cx1 = ((CX1[]) this.f14910c.f5795c)[this.f14912e[i]];
            if (cx1 != null) {
                cx1.m1231b(this.f14909b);
            }
            i = this.f14913f[i];
        }
        this.f14915h = -1;
        this.f14916i = -1;
        this.f14917j = false;
        this.f14908a = 0;
    }

    /* renamed from: c */
    public final float m7060c(CX1 cx1) {
        int i = this.f14915h;
        for (int i2 = 0; i != -1 && i2 < this.f14908a; i2++) {
            if (this.f14912e[i] == cx1.f1985b) {
                return this.f14914g[i];
            }
            i = this.f14913f[i];
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: d */
    public final int m7061d() {
        return this.f14908a;
    }

    /* renamed from: e */
    public final CX1 m7062e(int i) {
        int i2 = this.f14915h;
        for (int i3 = 0; i2 != -1 && i3 < this.f14908a; i3++) {
            if (i3 == i) {
                return ((CX1[]) this.f14910c.f5795c)[this.f14912e[i2]];
            }
            i2 = this.f14913f[i2];
        }
        return null;
    }

    /* renamed from: f */
    public final float m7063f(int i) {
        int i2 = this.f14915h;
        for (int i3 = 0; i2 != -1 && i3 < this.f14908a; i3++) {
            if (i3 == i) {
                return this.f14914g[i2];
            }
            i2 = this.f14913f[i2];
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: g */
    public final void m7064g(CX1 cx1, float f) {
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m7065h(cx1, true);
            return;
        }
        int i = this.f14915h;
        C6581fi c6581fi = this.f14909b;
        if (i == -1) {
            this.f14915h = 0;
            this.f14914g[0] = f;
            this.f14912e[0] = cx1.f1985b;
            this.f14913f[0] = -1;
            cx1.f1994k++;
            cx1.m1230a(c6581fi);
            this.f14908a++;
            if (this.f14917j) {
                return;
            }
            int i2 = this.f14916i + 1;
            this.f14916i = i2;
            int[] iArr = this.f14912e;
            if (i2 >= iArr.length) {
                this.f14917j = true;
                this.f14916i = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f14908a; i4++) {
            int i5 = this.f14912e[i];
            int i6 = cx1.f1985b;
            if (i5 == i6) {
                this.f14914g[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.f14913f[i];
        }
        int i7 = this.f14916i;
        int i8 = i7 + 1;
        if (this.f14917j) {
            int[] iArr2 = this.f14912e;
            if (iArr2[i7] != -1) {
                i7 = iArr2.length;
            }
        } else {
            i7 = i8;
        }
        int[] iArr3 = this.f14912e;
        if (i7 >= iArr3.length && this.f14908a < iArr3.length) {
            int i9 = 0;
            while (true) {
                int[] iArr4 = this.f14912e;
                if (i9 >= iArr4.length) {
                    break;
                }
                if (iArr4[i9] == -1) {
                    i7 = i9;
                    break;
                }
                i9++;
            }
        }
        int[] iArr5 = this.f14912e;
        if (i7 >= iArr5.length) {
            i7 = iArr5.length;
            int i10 = this.f14911d * 2;
            this.f14911d = i10;
            this.f14917j = false;
            this.f14916i = i7 - 1;
            this.f14914g = Arrays.copyOf(this.f14914g, i10);
            this.f14912e = Arrays.copyOf(this.f14912e, this.f14911d);
            this.f14913f = Arrays.copyOf(this.f14913f, this.f14911d);
        }
        this.f14912e[i7] = cx1.f1985b;
        this.f14914g[i7] = f;
        if (i3 != -1) {
            int[] iArr6 = this.f14913f;
            iArr6[i7] = iArr6[i3];
            iArr6[i3] = i7;
        } else {
            this.f14913f[i7] = this.f14915h;
            this.f14915h = i7;
        }
        cx1.f1994k++;
        cx1.m1230a(c6581fi);
        int i11 = this.f14908a + 1;
        this.f14908a = i11;
        if (!this.f14917j) {
            this.f14916i++;
        }
        int[] iArr7 = this.f14912e;
        if (i11 >= iArr7.length) {
            this.f14917j = true;
        }
        if (this.f14916i >= iArr7.length) {
            this.f14917j = true;
            this.f14916i = iArr7.length - 1;
        }
    }

    /* renamed from: h */
    public final float m7065h(CX1 cx1, boolean z) {
        int i = this.f14915h;
        if (i == -1) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f14908a) {
            if (this.f14912e[i] == cx1.f1985b) {
                if (i == this.f14915h) {
                    this.f14915h = this.f14913f[i];
                } else {
                    int[] iArr = this.f14913f;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    cx1.m1231b(this.f14909b);
                }
                cx1.f1994k--;
                this.f14908a--;
                this.f14912e[i] = -1;
                if (this.f14917j) {
                    this.f14916i = i;
                }
                return this.f14914g[i];
            }
            i2++;
            i3 = i;
            i = this.f14913f[i];
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final String toString() {
        int i = this.f14915h;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f14908a; i2++) {
            StringBuilder m35205p = AbstractC8323vk.m35205p(AbstractC0804Lz.m4593j(str, " -> "));
            m35205p.append(this.f14914g[i]);
            m35205p.append(" : ");
            StringBuilder m35205p2 = AbstractC8323vk.m35205p(m35205p.toString());
            m35205p2.append(((CX1[]) this.f14910c.f5795c)[this.f14912e[i]]);
            str = m35205p2.toString();
            i = this.f14913f[i];
        }
        return str;
    }
}
