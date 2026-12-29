package com.adjust.sdk.sig;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p000.GD0;

/* renamed from: com.adjust.sdk.sig.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2369b extends C2364a implements ListIterator {

    /* renamed from: c */
    public final /* synthetic */ AbstractC2379d f22958c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2369b(AbstractC2379d abstractC2379d, int i) {
        super(abstractC2379d);
        this.f22958c = abstractC2379d;
        int mo11385a = abstractC2379d.mo11385a();
        if (i < 0 || i > mo11385a) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", mo11385a, ", size: "));
        }
        this.f22954a = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22954a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22954a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        AbstractC2379d abstractC2379d = this.f22958c;
        int i = this.f22954a - 1;
        this.f22954a = i;
        return abstractC2379d.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22954a - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
