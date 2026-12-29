package com.adjust.sdk.sig;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.adjust.sdk.sig.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2389f implements Iterator, InterfaceC2446q1 {

    /* renamed from: a */
    public final Object[] f22985a;

    /* renamed from: b */
    public int f22986b;

    public C2389f(Object[] objArr) {
        this.f22985a = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22986b < this.f22985a.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            Object[] objArr = this.f22985a;
            int i = this.f22986b;
            this.f22986b = i + 1;
            return objArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f22986b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
