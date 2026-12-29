package com.adjust.sdk.sig;

import java.util.Iterator;

/* renamed from: com.adjust.sdk.sig.f1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2391f1 implements Iterable, InterfaceC2446q1 {

    /* renamed from: a */
    public final int f22988a;

    /* renamed from: b */
    public final int f22989b;

    /* renamed from: c */
    public final int f22990c;

    static {
        new C2391f1(1, 0);
    }

    public C2391f1(int i, int i2) {
        this.f22988a = i;
        if (i < i2) {
            int i3 = i2 % 1;
            int i4 = i % 1;
            int i5 = ((i3 < 0 ? i3 + 1 : i3) - (i4 < 0 ? i4 + 1 : i4)) % 1;
            i2 -= i5 < 0 ? i5 + 1 : i5;
        }
        this.f22989b = i2;
        this.f22990c = 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2391f1)) {
            return false;
        }
        if (isEmpty() && ((C2391f1) obj).isEmpty()) {
            return true;
        }
        C2391f1 c2391f1 = (C2391f1) obj;
        return this.f22988a == c2391f1.f22988a && this.f22989b == c2391f1.f22989b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f22988a * 31) + this.f22989b;
    }

    public final boolean isEmpty() {
        return this.f22988a > this.f22989b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2386e1(this.f22988a, this.f22989b, this.f22990c);
    }

    public final String toString() {
        return this.f22988a + ".." + this.f22989b;
    }
}
