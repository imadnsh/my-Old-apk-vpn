package p000;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S12 implements List, InterfaceC14174zE0 {

    /* renamed from: a */
    public final C11930lX1 f13591a;

    /* renamed from: b */
    public final int f13592b;

    /* renamed from: c */
    public int f13593c;

    /* renamed from: d */
    public int f13594d;

    public S12(C11930lX1 c11930lX1, int i, int i2) {
        this.f13591a = c11930lX1;
        this.f13592b = i;
        this.f13593c = R81.m6210H(c11930lX1);
        this.f13594d = i2 - i;
    }

    /* renamed from: a */
    public final void m6572a() {
        if (R81.m6210H(this.f13591a) != this.f13593c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        m6572a();
        int i = this.f13592b + this.f13594d;
        C11930lX1 c11930lX1 = this.f13591a;
        c11930lX1.add(i, obj);
        this.f13594d++;
        this.f13593c = R81.m6210H(c11930lX1);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f13594d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f13594d > 0) {
            m6572a();
            int i = this.f13594d;
            int i2 = this.f13592b;
            C11930lX1 c11930lX1 = this.f13591a;
            c11930lX1.m32230a(i2, i + i2);
            this.f13594d = 0;
            this.f13593c = R81.m6210H(c11930lX1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m6572a();
        R81.m6233i(i, this.f13594d);
        return this.f13591a.get(this.f13592b + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m6572a();
        int i = this.f13594d;
        int i2 = this.f13592b;
        Iterator it = C10987fk0.m29598w0(i2, i + i2).iterator();
        while (it.hasNext()) {
            int nextInt = ((C8700Ax0) it).nextInt();
            if (AbstractC10379bz0.m10859k(obj, this.f13591a.get(nextInt))) {
                return nextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f13594d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m6572a();
        int i = this.f13594d;
        int i2 = this.f13592b;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (AbstractC10379bz0.m10859k(obj, this.f13591a.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        AbstractC0669K1 abstractC0669K1;
        OW1 m7650j;
        boolean m6238o;
        m6572a();
        C11930lX1 c11930lX1 = this.f13591a;
        int i2 = this.f13592b;
        int i3 = this.f13594d + i2;
        int size = c11930lX1.size();
        do {
            synchronized (R81.f12913b) {
                C12341o02 c12341o02 = c11930lX1.f51626a;
                AbstractC10379bz0.m10863o(c12341o02, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C12341o02 c12341o022 = (C12341o02) VW1.m7648h(c12341o02);
                i = c12341o022.f53697d;
                abstractC0669K1 = c12341o022.f53696c;
            }
            AbstractC10379bz0.m10862n(abstractC0669K1);
            C8897En1 mo1613f = abstractC0669K1.mo1613f();
            mo1613f.subList(i2, i3).retainAll(collection);
            AbstractC0669K1 m1986d = mo1613f.m1986d();
            if (AbstractC10379bz0.m10859k(m1986d, abstractC0669K1)) {
                break;
            }
            C12341o02 c12341o023 = c11930lX1.f51626a;
            AbstractC10379bz0.m10863o(c12341o023, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (VW1.f16303c) {
                m7650j = VW1.m7650j();
                m6238o = R81.m6238o((C12341o02) VW1.m7663w(c12341o023, c11930lX1, m7650j), i, m1986d, true);
            }
            VW1.m7654n(m7650j, c11930lX1);
        } while (!m6238o);
        int size2 = size - c11930lX1.size();
        if (size2 > 0) {
            this.f13593c = R81.m6210H(this.f13591a);
            this.f13594d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        R81.m6233i(i, this.f13594d);
        m6572a();
        int i2 = i + this.f13592b;
        C11930lX1 c11930lX1 = this.f13591a;
        Object obj2 = c11930lX1.set(i2, obj);
        this.f13593c = R81.m6210H(c11930lX1);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f13594d;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= this.f13594d)) {
            AbstractC9119Iq1.m3678a("fromIndex or toIndex are out of bounds");
        }
        m6572a();
        int i3 = this.f13592b;
        return new S12(this.f13591a, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return R81.m6222T(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        m6572a();
        WE1 we1 = new WE1();
        we1.f16818a = i - 1;
        return new GI1(we1, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return R81.m6223U(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        m6572a();
        int i2 = i + this.f13592b;
        C11930lX1 c11930lX1 = this.f13591a;
        boolean addAll = c11930lX1.addAll(i2, collection);
        if (addAll) {
            this.f13594d = collection.size() + this.f13594d;
            this.f13593c = R81.m6210H(c11930lX1);
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        m6572a();
        int i2 = this.f13592b + i;
        C11930lX1 c11930lX1 = this.f13591a;
        Object remove = c11930lX1.remove(i2);
        this.f13594d--;
        this.f13593c = R81.m6210H(c11930lX1);
        return remove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        m6572a();
        int i2 = this.f13592b + i;
        C11930lX1 c11930lX1 = this.f13591a;
        c11930lX1.add(i2, obj);
        this.f13594d++;
        this.f13593c = R81.m6210H(c11930lX1);
    }
}
