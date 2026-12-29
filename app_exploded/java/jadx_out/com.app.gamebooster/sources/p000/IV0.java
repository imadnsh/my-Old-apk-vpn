package p000;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IV0 extends AbstractCollection implements Collection, InterfaceC14012yE0 {

    /* renamed from: a */
    public final /* synthetic */ int f6427a;

    /* renamed from: b */
    public final Object f6428b;

    public /* synthetic */ IV0(Object obj, int i) {
        this.f6427a = i;
        this.f6428b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f6427a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.f6427a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f6427a) {
            case 0:
                ((GV0) this.f6428b).clear();
                break;
            default:
                ((C12793qn1) this.f6428b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f6427a) {
            case 0:
                return ((GV0) this.f6428b).containsValue(obj);
            default:
                return ((C12793qn1) this.f6428b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f6427a) {
            case 0:
                return ((GV0) this.f6428b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f6427a) {
            case 0:
                GV0 gv0 = (GV0) this.f6428b;
                gv0.getClass();
                return new DV0(gv0, 2);
            default:
                C12793qn1 c12793qn1 = (C12793qn1) this.f6428b;
                Ie2[] ie2Arr = new Ie2[8];
                for (int i = 0; i < 8; i++) {
                    ie2Arr[i] = new Je2(2);
                }
                return new C14096yn1(c12793qn1, ie2Arr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f6427a) {
            case 0:
                GV0 gv0 = (GV0) this.f6428b;
                gv0.m2640c();
                int m2646j = gv0.m2646j(obj);
                if (m2646j < 0) {
                    return false;
                }
                gv0.m2649n(m2646j);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f6427a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                ((GV0) this.f6428b).m2640c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f6427a) {
            case 0:
                AbstractC10379bz0.m10865q(collection, "elements");
                ((GV0) this.f6428b).m2640c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f6427a) {
            case 0:
                return ((GV0) this.f6428b).f5037i;
            default:
                C12793qn1 c12793qn1 = (C12793qn1) this.f6428b;
                c12793qn1.getClass();
                return c12793qn1.f55775e;
        }
    }
}
