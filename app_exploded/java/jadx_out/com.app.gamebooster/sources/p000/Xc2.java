package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Xc2 {

    /* renamed from: a */
    public final int f17794a;

    /* renamed from: b */
    public final byte[] f17795b;

    /* renamed from: c */
    public final int f17796c;

    /* renamed from: d */
    public final int f17797d;

    public Xc2(int i, byte[] bArr, int i2, int i3) {
        this.f17794a = i;
        this.f17795b = bArr;
        this.f17796c = i2;
        this.f17797d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Xc2.class == obj.getClass()) {
            Xc2 xc2 = (Xc2) obj;
            if (this.f17794a == xc2.f17794a && this.f17796c == xc2.f17796c && this.f17797d == xc2.f17797d && Arrays.equals(this.f17795b, xc2.f17795b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f17795b) + (this.f17794a * 31)) * 31) + this.f17796c) * 31) + this.f17797d;
    }
}
