package p000;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: Mh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0850Mh implements Collection, InterfaceC13687wE0 {

    /* renamed from: a */
    public final Object[] f9549a;

    /* renamed from: b */
    public final boolean f9550b;

    public C0850Mh(Object[] objArr, boolean z) {
        AbstractC10379bz0.m10865q(objArr, AdaptyCustomAssetTypeAdapterFactory.VALUES);
        this.f9549a = objArr;
        this.f9550b = z;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return AbstractC7626li.m32285d0(this.f9549a, obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!AbstractC7626li.m32285d0(this.f9549a, it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f9549a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return AbstractC12586pY0.m33297y(this.f9549a);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f9549a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "array");
        return R81.m6223U(this, objArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        Object[] objArr = this.f9549a;
        AbstractC10379bz0.m10865q(objArr, "<this>");
        if (this.f9550b && objArr.getClass().equals(Object[].class)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }
}
