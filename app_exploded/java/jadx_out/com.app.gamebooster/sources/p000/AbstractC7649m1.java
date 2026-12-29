package p000;

import java.util.ListIterator;

/* renamed from: m1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7649m1 implements ListIterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public int f52021a;

    /* renamed from: b */
    public int f52022b;

    public AbstractC7649m1(int i, int i2) {
        this.f52021a = i;
        this.f52022b = i2;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f52021a < this.f52022b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f52021a > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f52021a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f52021a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
