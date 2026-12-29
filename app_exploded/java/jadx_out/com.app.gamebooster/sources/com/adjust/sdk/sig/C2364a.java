package com.adjust.sdk.sig;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.adjust.sdk.sig.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C2364a implements Iterator, InterfaceC2446q1 {

    /* renamed from: a */
    public int f22954a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC2379d f22955b;

    public C2364a(AbstractC2379d abstractC2379d) {
        this.f22955b = abstractC2379d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22954a < this.f22955b.mo11385a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        AbstractC2379d abstractC2379d = this.f22955b;
        int i = this.f22954a;
        this.f22954a = i + 1;
        return abstractC2379d.get(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
