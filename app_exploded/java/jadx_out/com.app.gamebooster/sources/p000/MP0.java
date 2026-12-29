package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MP0 extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: a */
    public final List f9319a;

    /* renamed from: b */
    public final InterfaceC8824De0 f9320b;

    public MP0(List list, InterfaceC8824De0 interfaceC8824De0) {
        list.getClass();
        this.f9319a = list;
        this.f9320b = interfaceC8824De0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.f9320b.apply(this.f9319a.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f9319a.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new LP0(this, this.f9319a.listIterator(i), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        return this.f9320b.apply(this.f9319a.remove(i));
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        this.f9319a.subList(i, i2).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9319a.size();
    }
}
