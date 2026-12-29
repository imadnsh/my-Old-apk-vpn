package p000;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JP0 implements ListIterator {

    /* renamed from: a */
    public boolean f7099a;

    /* renamed from: b */
    public final /* synthetic */ ListIterator f7100b;

    /* renamed from: c */
    public final /* synthetic */ KP0 f7101c;

    public JP0(KP0 kp0, ListIterator listIterator) {
        this.f7101c = kp0;
        this.f7100b = listIterator;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.f7100b;
        listIterator.add(obj);
        listIterator.previous();
        this.f7099a = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f7100b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f7100b.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ListIterator listIterator = this.f7100b;
        if (!listIterator.hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f7099a = true;
        return listIterator.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f7101c.m4115a(this.f7100b.nextIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        ListIterator listIterator = this.f7100b;
        if (!listIterator.hasNext()) {
            throw new NoSuchElementException();
        }
        this.f7099a = true;
        return listIterator.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        Cg2.m1291D(this.f7099a, "no calls to next() since the last call to remove()");
        this.f7100b.remove();
        this.f7099a = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        if (!this.f7099a) {
            throw new IllegalStateException();
        }
        this.f7100b.set(obj);
    }
}
