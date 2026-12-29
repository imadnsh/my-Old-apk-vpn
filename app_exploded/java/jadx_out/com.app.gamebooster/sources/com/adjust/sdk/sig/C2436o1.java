package com.adjust.sdk.sig;

import java.util.Arrays;

/* renamed from: com.adjust.sdk.sig.o1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2436o1 {

    /* renamed from: a */
    public char[] f23027a;

    /* renamed from: b */
    public int f23028b;

    public C2436o1() {
        char[] cArr;
        C2404i c2404i = C2404i.f22997c;
        synchronized (c2404i) {
            C2384e c2384e = c2404i.f22998a;
            cArr = null;
            char[] cArr2 = (char[]) (c2384e.isEmpty() ? null : c2384e.removeLast());
            if (cArr2 != null) {
                c2404i.f22999b -= cArr2.length;
                cArr = cArr2;
            }
        }
        this.f23027a = cArr == null ? new char[128] : cArr;
    }

    /* renamed from: a */
    public final void m11415a() {
        C2404i c2404i = C2404i.f22997c;
        char[] cArr = this.f23027a;
        synchronized (c2404i) {
            int i = c2404i.f22999b;
            if (cArr.length + i < AbstractC2394g.f22993a) {
                c2404i.f22999b = i + cArr.length;
                c2404i.f22998a.addLast(cArr);
            }
        }
    }

    public final String toString() {
        return new String(this.f23027a, 0, this.f23028b);
    }

    /* renamed from: a */
    public final int m11414a(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.f23027a;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.f23027a = Arrays.copyOf(cArr, i3);
        }
        return i;
    }
}
