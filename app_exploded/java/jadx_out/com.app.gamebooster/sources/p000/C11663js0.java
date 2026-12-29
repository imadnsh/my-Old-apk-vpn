package p000;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: js0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11663js0 extends AbstractC13434uj2 implements ListIterator {

    /* renamed from: a */
    public final int f50418a;

    /* renamed from: b */
    public int f50419b;

    /* renamed from: c */
    public final AbstractC12315ns0 f50420c;

    public C11663js0(AbstractC12315ns0 abstractC12315ns0, int i) {
        int size = abstractC12315ns0.size();
        Cg2.m1289B(i, size);
        this.f50418a = size;
        this.f50419b = i;
        this.f50420c = abstractC12315ns0;
    }

    /* renamed from: a */
    public final Object m31814a(int i) {
        return this.f50420c.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f50419b < this.f50418a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f50419b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f50419b;
        this.f50419b = i + 1;
        return m31814a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f50419b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f50419b - 1;
        this.f50419b = i;
        return m31814a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f50419b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
