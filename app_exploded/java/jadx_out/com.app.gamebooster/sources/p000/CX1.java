package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CX1 implements Comparable {

    /* renamed from: a */
    public boolean f1984a;

    /* renamed from: e */
    public float f1988e;

    /* renamed from: l */
    public int f1995l;

    /* renamed from: b */
    public int f1985b = -1;

    /* renamed from: c */
    public int f1986c = -1;

    /* renamed from: d */
    public int f1987d = 0;

    /* renamed from: f */
    public boolean f1989f = false;

    /* renamed from: g */
    public final float[] f1990g = new float[9];

    /* renamed from: h */
    public final float[] f1991h = new float[9];

    /* renamed from: i */
    public C6581fi[] f1992i = new C6581fi[16];

    /* renamed from: j */
    public int f1993j = 0;

    /* renamed from: k */
    public int f1994k = 0;

    public CX1(int i) {
        this.f1995l = i;
    }

    /* renamed from: a */
    public final void m1230a(C6581fi c6581fi) {
        int i = 0;
        while (true) {
            int i2 = this.f1993j;
            if (i >= i2) {
                C6581fi[] c6581fiArr = this.f1992i;
                if (i2 >= c6581fiArr.length) {
                    this.f1992i = (C6581fi[]) Arrays.copyOf(c6581fiArr, c6581fiArr.length * 2);
                }
                C6581fi[] c6581fiArr2 = this.f1992i;
                int i3 = this.f1993j;
                c6581fiArr2[i3] = c6581fi;
                this.f1993j = i3 + 1;
                return;
            }
            if (this.f1992i[i] == c6581fi) {
                return;
            } else {
                i++;
            }
        }
    }

    /* renamed from: b */
    public final void m1231b(C6581fi c6581fi) {
        int i = this.f1993j;
        int i2 = 0;
        while (i2 < i) {
            if (this.f1992i[i2] == c6581fi) {
                while (i2 < i - 1) {
                    C6581fi[] c6581fiArr = this.f1992i;
                    int i3 = i2 + 1;
                    c6581fiArr[i2] = c6581fiArr[i3];
                    i2 = i3;
                }
                this.f1993j--;
                return;
            }
            i2++;
        }
    }

    /* renamed from: c */
    public final void m1232c() {
        this.f1995l = 5;
        this.f1987d = 0;
        this.f1985b = -1;
        this.f1986c = -1;
        this.f1988e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f1989f = false;
        int i = this.f1993j;
        for (int i2 = 0; i2 < i; i2++) {
            this.f1992i[i2] = null;
        }
        this.f1993j = 0;
        this.f1994k = 0;
        this.f1984a = false;
        Arrays.fill(this.f1991h, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f1985b - ((CX1) obj).f1985b;
    }

    /* renamed from: d */
    public final void m1233d(GO0 go0, float f) {
        this.f1988e = f;
        this.f1989f = true;
        int i = this.f1993j;
        this.f1986c = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.f1992i[i2].m29525h(go0, this, false);
        }
        this.f1993j = 0;
    }

    /* renamed from: e */
    public final void m1234e(GO0 go0, C6581fi c6581fi) {
        int i = this.f1993j;
        for (int i2 = 0; i2 < i; i2++) {
            this.f1992i[i2].mo28617i(go0, c6581fi, false);
        }
        this.f1993j = 0;
    }

    public final String toString() {
        return "" + this.f1985b;
    }
}
