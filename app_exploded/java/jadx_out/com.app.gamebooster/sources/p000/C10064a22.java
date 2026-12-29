package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* renamed from: a22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C10064a22 implements Collection, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f19780a = 0;

    /* renamed from: b */
    public final Object f19781b;

    public C10064a22(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "delegate");
        this.f19781b = collection;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f19780a) {
            case 0:
                return ((F31) this.f19781b).m2070a(obj);
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f19780a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.f19780a) {
            case 0:
                ((F31) this.f19781b).m2071b();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f19780a) {
            case 0:
                return ((F31) this.f19781b).m2072c(obj);
            case 1:
                return ((Collection) this.f19781b).contains(obj);
            default:
                return ((O31) this.f19781b).m5132d(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f19780a) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!((F31) this.f19781b).m2072c(it.next())) {
                        return false;
                    }
                }
                return true;
            case 1:
                AbstractC10379bz0.m10865q(collection, "elements");
                return ((Collection) this.f19781b).containsAll(collection);
            default:
                AbstractC10379bz0.m10865q(collection, "elements");
                Collection collection2 = collection;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator it2 = collection2.iterator();
                while (it2.hasNext()) {
                    if (!((O31) this.f19781b).m5132d(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        switch (this.f19780a) {
            case 0:
                return ((F31) this.f19781b).f3940g == 0;
            case 1:
                return ((Collection) this.f19781b).isEmpty();
            default:
                return ((O31) this.f19781b).m5137i();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f19780a) {
            case 0:
                F31 f31 = (F31) this.f19781b;
                f31.getClass();
                return new C9852Wf0(new H31(f31));
            case 1:
                return new C13271tj2(((Collection) this.f19781b).iterator());
            default:
                return AbstractC10379bz0.m10831N(new Ol2(this, null));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f19780a) {
            case 0:
                return ((F31) this.f19781b).m2076g(obj);
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f19780a) {
            case 0:
                return ((F31) this.f19781b).m2076g(collection);
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.f19780a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f19780a) {
            case 0:
                return ((F31) this.f19781b).m2078i(collection);
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final int size() {
        switch (this.f19780a) {
            case 0:
                return ((F31) this.f19781b).f3940g;
            case 1:
                return ((Collection) this.f19781b).size();
            default:
                return ((O31) this.f19781b).f10622e;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.f19780a) {
        }
        return R81.m6222T(this);
    }

    public C10064a22() {
        int i = AbstractC8829Dg1.f2815a;
        this.f19781b = new F31(6);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f19780a) {
            case 0:
                break;
            case 1:
                AbstractC10379bz0.m10865q(objArr, "array");
                break;
            default:
                AbstractC10379bz0.m10865q(objArr, "array");
                break;
        }
        return R81.m6223U(this, objArr);
    }

    public C10064a22(O31 o31) {
        AbstractC10379bz0.m10865q(o31, "parent");
        this.f19781b = o31;
    }
}
