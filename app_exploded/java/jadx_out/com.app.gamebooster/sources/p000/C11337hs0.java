package p000;

import java.io.Serializable;

/* renamed from: hs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11337hs0 implements Serializable {

    /* renamed from: c */
    public static final /* synthetic */ int f46635c = 0;

    /* renamed from: a */
    public final int[] f46636a;

    /* renamed from: b */
    public final int f46637b;

    static {
        new C11337hs0(new int[0]);
    }

    public C11337hs0(int[] iArr) {
        int length = iArr.length;
        this.f46636a = iArr;
        this.f46637b = length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C11337hs0) {
            C11337hs0 c11337hs0 = (C11337hs0) obj;
            int i = c11337hs0.f46637b;
            int i2 = this.f46637b;
            if (i2 == i) {
                for (int i3 = 0; i3 < i2; i3++) {
                    Cg2.m1351w(i3, i2);
                    int i4 = this.f46636a[i3];
                    Cg2.m1351w(i3, c11337hs0.f46637b);
                    if (i4 == c11337hs0.f46636a[i3]) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f46637b; i2++) {
            i = (i * 31) + this.f46636a[i2];
        }
        return i;
    }

    public final String toString() {
        int i = this.f46637b;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.f46636a;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}
