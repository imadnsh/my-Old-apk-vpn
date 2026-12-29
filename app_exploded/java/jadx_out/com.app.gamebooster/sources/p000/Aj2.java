package p000;

import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Aj2 implements ListIterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ ListIterator f478a;

    public Aj2(ListIterator listIterator) {
        AbstractC10379bz0.m10865q(listIterator, "delegate");
        this.f478a = listIterator;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f478a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f478a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f478a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f478a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f478a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f478a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
