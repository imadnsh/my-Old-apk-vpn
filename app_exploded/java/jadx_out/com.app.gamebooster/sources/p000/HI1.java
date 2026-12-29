package p000;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HI1 extends AbstractC0465H1 {

    /* renamed from: a */
    public final List f5610a;

    public HI1(List list) {
        AbstractC10379bz0.m10865q(list, "delegate");
        this.f5610a = list;
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: a */
    public final int mo1984a() {
        return this.f5610a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        this.f5610a.add(AbstractC8207tz.m34784F0(i, this), obj);
    }

    @Override // p000.AbstractC0465H1
    /* renamed from: b */
    public final Object mo1985b(int i) {
        return this.f5610a.remove(AbstractC8207tz.m34783E0(i, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f5610a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.f5610a.get(AbstractC8207tz.m34783E0(i, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new GI1(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new GI1(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        return this.f5610a.set(AbstractC8207tz.m34783E0(i, this), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new GI1(this, i);
    }
}
