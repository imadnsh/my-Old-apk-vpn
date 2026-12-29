package p000;

import java.io.Serializable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C21 {

    /* renamed from: a */
    public int f1546a;

    /* renamed from: b */
    public int f1547b;

    /* renamed from: c */
    public int f1548c;

    /* renamed from: d */
    public int f1549d;

    /* renamed from: e */
    public int f1550e;

    /* renamed from: f */
    public int f1551f;

    /* renamed from: g */
    public Serializable f1552g;

    /* renamed from: a */
    public boolean m997a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        this.f1546a = i2;
        this.f1552g = AbstractC9028Gz0.f5405c[3 - i3];
        int i6 = AbstractC9028Gz0.f5406d[i5];
        this.f1548c = i6;
        if (i2 == 2) {
            this.f1548c = i6 / 2;
        } else if (i2 == 0) {
            this.f1548c = i6 / 4;
        }
        int i7 = (i >>> 9) & 1;
        int i8 = 1152;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalArgumentException();
                }
                i8 = 384;
            }
        } else if (i2 != 3) {
            i8 = 576;
        }
        this.f1551f = i8;
        if (i3 == 3) {
            int i9 = i2 == 3 ? AbstractC9028Gz0.f5407e[i4 - 1] : AbstractC9028Gz0.f5408f[i4 - 1];
            this.f1550e = i9;
            this.f1547b = (((i9 * 12) / this.f1548c) + i7) * 4;
        } else {
            if (i2 == 3) {
                int i10 = i3 == 2 ? AbstractC9028Gz0.f5409g[i4 - 1] : AbstractC9028Gz0.f5410h[i4 - 1];
                this.f1550e = i10;
                this.f1547b = ((i10 * 144) / this.f1548c) + i7;
            } else {
                int i11 = AbstractC9028Gz0.f5411i[i4 - 1];
                this.f1550e = i11;
                this.f1547b = (((i3 == 1 ? 72 : 144) * i11) / this.f1548c) + i7;
            }
        }
        this.f1549d = ((i >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
