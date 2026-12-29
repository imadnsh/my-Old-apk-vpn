package com.adjust.sdk.sig;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.adjust.sdk.sig.e1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2386e1 implements Iterator, InterfaceC2446q1 {

    /* renamed from: a */
    public final int f22980a;

    /* renamed from: b */
    public final int f22981b;

    /* renamed from: c */
    public boolean f22982c;

    /* renamed from: d */
    public int f22983d;

    public C2386e1(int i, int i2, int i3) {
        this.f22980a = i3;
        this.f22981b = i2;
        boolean z = i3 <= 0 ? i >= i2 : i <= i2;
        this.f22982c = z;
        this.f22983d = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22982c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f22983d;
        if (i != this.f22981b) {
            this.f22983d = this.f22980a + i;
        } else {
            if (!this.f22982c) {
                throw new NoSuchElementException();
            }
            this.f22982c = false;
        }
        return Integer.valueOf(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
