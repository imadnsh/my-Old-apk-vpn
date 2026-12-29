package p000;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* renamed from: kk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11802kk0 implements List, InterfaceC13687wE0 {

    /* renamed from: a */
    public final E31 f51093a = new E31(16);

    /* renamed from: b */
    public final C13493v31 f51094b = new C13493v31(16);

    /* renamed from: c */
    public int f51095c = -1;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m32036a() {
        /*
            r7 = this;
            r0 = 2139095040(0x7f800000, float:Infinity)
            r1 = 0
            long r0 = p000.AbstractC12586pY0.m33274b(r0, r1, r1)
            int r2 = r7.f51095c
            int r2 = r2 + 1
            int r3 = p000.Uv2.m7475H(r7)
            if (r2 > r3) goto L44
        L11:
            v31 r4 = r7.f51094b
            if (r2 < 0) goto L3a
            int r5 = r4.f58827b
            if (r2 >= r5) goto L3d
            long[] r4 = r4.f58826a
            r5 = r4[r2]
            int r4 = p000.AbstractC6490eM.m29082q(r5, r0)
            if (r4 >= 0) goto L24
            r0 = r5
        L24:
            float r4 = p000.AbstractC6490eM.m29042K(r0)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L34
            boolean r4 = p000.AbstractC6490eM.m29054X(r0)
            if (r4 == 0) goto L34
            goto L39
        L34:
            if (r2 == r3) goto L39
            int r2 = r2 + 1
            goto L11
        L39:
            return r0
        L3a:
            r4.getClass()
        L3d:
            java.lang.String r0 = "Index must be between 0 and size"
            p000.FB1.m2133G0(r0)
            r0 = 0
            throw r0
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11802kk0.m32036a():long");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: b */
    public final void m32037b(int i, int i2) {
        if (i >= i2) {
            return;
        }
        this.f51093a.m1779l(i, i2);
        C13493v31 c13493v31 = this.f51094b;
        if (i >= 0) {
            int i3 = c13493v31.f58827b;
            if (i <= i3 && i2 >= 0 && i2 <= i3) {
                if (i2 < i) {
                    FB1.m2131F0("The end index must be < start index");
                    throw null;
                }
                if (i2 != i) {
                    if (i2 < i3) {
                        long[] jArr = c13493v31.f58826a;
                        AbstractC7626li.m32290i0(jArr, jArr, i, i2, i3);
                    }
                    c13493v31.f58827b -= i2 - i;
                    return;
                }
                return;
            }
        } else {
            c13493v31.getClass();
        }
        FB1.m2133G0("Index must be between 0 and size");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f51095c = -1;
        this.f51093a.m1771d();
        this.f51094b.f58827b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC11039g11) && indexOf((AbstractC11039g11) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC11039g11) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object m1773f = this.f51093a.m1773f(i);
        AbstractC10379bz0.m10863o(m1773f, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC11039g11) m1773f;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC11039g11)) {
            return -1;
        }
        AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) obj;
        int m7475H = Uv2.m7475H(this);
        if (m7475H >= 0) {
            int i = 0;
            while (!AbstractC10379bz0.m10859k(this.f51093a.m1773f(i), abstractC11039g11)) {
                if (i != m7475H) {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f51093a.m1775h();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C11476ik0(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC11039g11)) {
            return -1;
        }
        AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) obj;
        for (int m7475H = Uv2.m7475H(this); -1 < m7475H; m7475H--) {
            if (AbstractC10379bz0.m10859k(this.f51093a.m1773f(m7475H), abstractC11039g11)) {
                return m7475H;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C11476ik0(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f51093a.f3112b;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return new C11639jk0(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return R81.m6222T(this);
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
    public final ListIterator listIterator(int i) {
        return new C11476ik0(this, i, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return R81.m6223U(this, objArr);
    }
}
