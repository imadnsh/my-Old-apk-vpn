package p000;

import com.ironsource.C5126m4;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

@GQ1(with = BB0.class)
/* renamed from: yB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14005yB0 extends OB0 implements List<OB0>, InterfaceC13687wE0 {
    public static final C13842xB0 Companion = new C13842xB0();

    /* renamed from: a */
    public final List f60956a;

    public C14005yB0(List list) {
        AbstractC10379bz0.m10865q(list, "content");
        this.f60956a = list;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, OB0 ob0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends OB0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof OB0)) {
            return false;
        }
        OB0 ob0 = (OB0) obj;
        AbstractC10379bz0.m10865q(ob0, "element");
        return this.f60956a.contains(ob0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        return this.f60956a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        return AbstractC10379bz0.m10859k(this.f60956a, obj);
    }

    @Override // java.util.List
    public final OB0 get(int i) {
        return (OB0) this.f60956a.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return this.f60956a.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof OB0)) {
            return -1;
        }
        OB0 ob0 = (OB0) obj;
        AbstractC10379bz0.m10865q(ob0, "element");
        return this.f60956a.indexOf(ob0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f60956a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f60956a.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof OB0)) {
            return -1;
        }
        OB0 ob0 = (OB0) obj;
        AbstractC10379bz0.m10865q(ob0, "element");
        return this.f60956a.lastIndexOf(ob0);
    }

    @Override // java.util.List
    public final ListIterator<OB0> listIterator() {
        return this.f60956a.listIterator();
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ OB0 remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator<OB0> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ OB0 set(int i, OB0 ob0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f60956a.size();
    }

    @Override // java.util.List
    public final void sort(Comparator<? super OB0> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List<OB0> subList(int i, int i2) {
        return this.f60956a.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return R81.m6222T(this);
    }

    public final String toString() {
        return AbstractC8207tz.m34802X0(this.f60956a, ",", C5126m4.j.f36037d, C5126m4.j.f36039e, null, 56);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator<OB0> listIterator(int i) {
        return this.f60956a.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        return R81.m6223U(this, objArr);
    }
}
