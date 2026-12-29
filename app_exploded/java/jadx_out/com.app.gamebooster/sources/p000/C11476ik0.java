package p000;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: ik0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11476ik0 implements ListIterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f47287a;

    /* renamed from: b */
    public int f47288b;

    /* renamed from: c */
    public int f47289c;

    /* renamed from: d */
    public int f47290d;

    /* renamed from: e */
    public final Object f47291e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11476ik0(C11802kk0 c11802kk0, int i, int i2) {
        this(c11802kk0, (i2 & 1) != 0 ? 0 : i, 0, c11802kk0.f51093a.f3112b);
        this.f47287a = 0;
    }

    /* renamed from: a */
    public void m30368a() {
        int i;
        i = ((AbstractList) ((WO0) this.f47291e).f16930e).modCount;
        if (i != this.f47290d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        int i2;
        switch (this.f47287a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                m30368a();
                WO0 wo0 = (WO0) this.f47291e;
                int i3 = this.f47288b;
                this.f47288b = i3 + 1;
                wo0.add(i3, obj);
                this.f47289c = -1;
                i = ((AbstractList) wo0).modCount;
                this.f47290d = i;
                return;
            case 2:
                m30369b();
                XO0 xo0 = (XO0) this.f47291e;
                int i4 = this.f47288b;
                this.f47288b = i4 + 1;
                xo0.add(i4, obj);
                this.f47289c = -1;
                i2 = ((AbstractList) xo0).modCount;
                this.f47290d = i2;
                return;
            default:
                m30370c();
                C11930lX1 c11930lX1 = (C11930lX1) this.f47291e;
                c11930lX1.add(this.f47288b + 1, obj);
                this.f47289c = -1;
                this.f47288b++;
                this.f47290d = R81.m6210H(c11930lX1);
                return;
        }
    }

    /* renamed from: b */
    public void m30369b() {
        int i;
        i = ((AbstractList) ((XO0) this.f47291e)).modCount;
        if (i != this.f47290d) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public void m30370c() {
        if (R81.m6210H((C11930lX1) this.f47291e) != this.f47290d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f47287a) {
            case 0:
                return this.f47288b < this.f47290d;
            case 1:
                return this.f47288b < ((WO0) this.f47291e).f16928c;
            case 2:
                return this.f47288b < ((XO0) this.f47291e).f17636b;
            default:
                return this.f47288b < ((C11930lX1) this.f47291e).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f47287a) {
            case 0:
                if (this.f47288b > this.f47289c) {
                }
                break;
            case 1:
                if (this.f47288b > 0) {
                }
                break;
            case 2:
                if (this.f47288b > 0) {
                }
                break;
            default:
                if (this.f47288b >= 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f47287a) {
            case 0:
                E31 e31 = ((C11802kk0) this.f47291e).f51093a;
                int i = this.f47288b;
                this.f47288b = i + 1;
                Object m1773f = e31.m1773f(i);
                AbstractC10379bz0.m10863o(m1773f, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (AbstractC11039g11) m1773f;
            case 1:
                m30368a();
                int i2 = this.f47288b;
                WO0 wo0 = (WO0) this.f47291e;
                if (i2 >= wo0.f16928c) {
                    throw new NoSuchElementException();
                }
                this.f47288b = i2 + 1;
                this.f47289c = i2;
                return wo0.f16926a[wo0.f16927b + i2];
            case 2:
                m30369b();
                int i3 = this.f47288b;
                XO0 xo0 = (XO0) this.f47291e;
                if (i3 >= xo0.f17636b) {
                    throw new NoSuchElementException();
                }
                this.f47288b = i3 + 1;
                this.f47289c = i3;
                return xo0.f17635a[i3];
            default:
                m30370c();
                int i4 = this.f47288b + 1;
                this.f47289c = i4;
                C11930lX1 c11930lX1 = (C11930lX1) this.f47291e;
                R81.m6233i(i4, c11930lX1.size());
                Object obj = c11930lX1.get(i4);
                this.f47288b = i4;
                return obj;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f47287a) {
            case 0:
                return this.f47288b - this.f47289c;
            case 1:
                return this.f47288b;
            case 2:
                return this.f47288b;
            default:
                return this.f47288b + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f47287a) {
            case 0:
                E31 e31 = ((C11802kk0) this.f47291e).f51093a;
                int i = this.f47288b - 1;
                this.f47288b = i;
                Object m1773f = e31.m1773f(i);
                AbstractC10379bz0.m10863o(m1773f, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (AbstractC11039g11) m1773f;
            case 1:
                m30368a();
                int i2 = this.f47288b;
                if (i2 <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i2 - 1;
                this.f47288b = i3;
                this.f47289c = i3;
                WO0 wo0 = (WO0) this.f47291e;
                return wo0.f16926a[wo0.f16927b + i3];
            case 2:
                m30369b();
                int i4 = this.f47288b;
                if (i4 <= 0) {
                    throw new NoSuchElementException();
                }
                int i5 = i4 - 1;
                this.f47288b = i5;
                this.f47289c = i5;
                return ((XO0) this.f47291e).f17635a[i5];
            default:
                m30370c();
                int i6 = this.f47288b;
                C11930lX1 c11930lX1 = (C11930lX1) this.f47291e;
                R81.m6233i(i6, c11930lX1.size());
                int i7 = this.f47288b;
                this.f47289c = i7;
                this.f47288b--;
                return c11930lX1.get(i7);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.f47287a) {
            case 0:
                i = this.f47288b - this.f47289c;
                break;
            case 1:
                i = this.f47288b;
                break;
            case 2:
                i = this.f47288b;
                break;
            default:
                return this.f47288b;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        int i2;
        switch (this.f47287a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                WO0 wo0 = (WO0) this.f47291e;
                m30368a();
                int i3 = this.f47289c;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                wo0.mo1985b(i3);
                this.f47288b = this.f47289c;
                this.f47289c = -1;
                i = ((AbstractList) wo0).modCount;
                this.f47290d = i;
                return;
            case 2:
                XO0 xo0 = (XO0) this.f47291e;
                m30369b();
                int i4 = this.f47289c;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                xo0.mo1985b(i4);
                this.f47288b = this.f47289c;
                this.f47289c = -1;
                i2 = ((AbstractList) xo0).modCount;
                this.f47290d = i2;
                return;
            default:
                m30370c();
                C11930lX1 c11930lX1 = (C11930lX1) this.f47291e;
                c11930lX1.remove(this.f47289c);
                this.f47288b--;
                this.f47289c = -1;
                this.f47290d = R81.m6210H(c11930lX1);
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f47287a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                m30368a();
                int i = this.f47289c;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((WO0) this.f47291e).set(i, obj);
                return;
            case 2:
                m30369b();
                int i2 = this.f47289c;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((XO0) this.f47291e).set(i2, obj);
                return;
            default:
                C11930lX1 c11930lX1 = (C11930lX1) this.f47291e;
                m30370c();
                int i3 = this.f47289c;
                if (i3 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                c11930lX1.set(i3, obj);
                this.f47290d = R81.m6210H(c11930lX1);
                return;
        }
    }

    public C11476ik0(XO0 xo0, int i) {
        int i2;
        this.f47287a = 2;
        this.f47291e = xo0;
        this.f47288b = i;
        this.f47289c = -1;
        i2 = ((AbstractList) xo0).modCount;
        this.f47290d = i2;
    }

    public C11476ik0(C11930lX1 c11930lX1, int i) {
        this.f47287a = 3;
        this.f47291e = c11930lX1;
        this.f47288b = i - 1;
        this.f47289c = -1;
        this.f47290d = R81.m6210H(c11930lX1);
    }

    public C11476ik0(C11802kk0 c11802kk0, int i, int i2, int i3) {
        this.f47287a = 0;
        this.f47291e = c11802kk0;
        this.f47288b = i;
        this.f47289c = i2;
        this.f47290d = i3;
    }

    public C11476ik0(WO0 wo0, int i) {
        int i2;
        this.f47287a = 1;
        this.f47291e = wo0;
        this.f47288b = i;
        this.f47289c = -1;
        i2 = ((AbstractList) wo0).modCount;
        this.f47290d = i2;
    }
}
