package p000;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* renamed from: iW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC11439iW1 {
    /* renamed from: a */
    public static final int m30309a(int i, int[] iArr) {
        return iArr[(i * 5) + 3];
    }

    /* renamed from: b */
    public static final int m30310b(ArrayList arrayList, int i, int i2) {
        int m30313e = m30313e(arrayList, i, i2);
        return m30313e >= 0 ? m30313e : -(m30313e + 1);
    }

    /* renamed from: c */
    public static final int m30311c(int i, int[] iArr) {
        int i2 = i * 5;
        return Integer.bitCount(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }

    /* renamed from: d */
    public static final void m30312d(int i, int i2, int[] iArr) {
        if (i2 >= 0) {
        }
        int i3 = (i * 5) + 1;
        iArr[i3] = i2 | (iArr[i3] & (-67108864));
    }

    /* renamed from: e */
    public static final int m30313e(ArrayList arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((C1009P7) arrayList.get(i4)).f11348a;
            if (i5 < 0) {
                i5 += i2;
            }
            int m10869u = AbstractC10379bz0.m10869u(i5, i);
            if (m10869u < 0) {
                i3 = i4 + 1;
            } else {
                if (m10869u <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* renamed from: f */
    public static final void m30314f() {
        throw new ConcurrentModificationException();
    }
}
