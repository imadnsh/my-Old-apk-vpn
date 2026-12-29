package p000;

import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GI1 implements ListIterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f4874a = 0;

    /* renamed from: b */
    public final Object f4875b;

    /* renamed from: c */
    public final /* synthetic */ Object f4876c;

    public GI1(C12745qW0 c12745qW0, int i) {
        this.f4876c = c12745qW0;
        this.f4875b = ((List) c12745qW0.f55630b).listIterator(AbstractC8207tz.m34784F0(i, c12745qW0));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f4874a) {
            case 0:
                ListIterator listIterator = (ListIterator) this.f4875b;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4874a) {
            case 0:
                break;
            case 1:
                break;
            default:
                if (((WE1) this.f4875b).f16818a < ((S12) this.f4876c).f13594d - 1) {
                }
                break;
        }
        return ((ListIterator) this.f4875b).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f4874a) {
            case 0:
                break;
            case 1:
                break;
            default:
                if (((WE1) this.f4875b).f16818a >= 0) {
                }
                break;
        }
        return ((ListIterator) this.f4875b).hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f4874a) {
            case 0:
                return ((ListIterator) this.f4875b).previous();
            case 1:
                return ((ListIterator) this.f4875b).previous();
            default:
                WE1 we1 = (WE1) this.f4875b;
                int i = we1.f16818a + 1;
                S12 s12 = (S12) this.f4876c;
                R81.m6233i(i, s12.f13594d);
                we1.f16818a = i;
                return s12.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f4874a) {
            case 0:
                HI1 hi1 = (HI1) this.f4876c;
                return Uv2.m7475H(hi1) - ((ListIterator) this.f4875b).previousIndex();
            case 1:
                C12745qW0 c12745qW0 = (C12745qW0) this.f4876c;
                return Uv2.m7475H(c12745qW0) - ((ListIterator) this.f4875b).previousIndex();
            default:
                return ((WE1) this.f4875b).f16818a + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f4874a) {
            case 0:
                return ((ListIterator) this.f4875b).next();
            case 1:
                return ((ListIterator) this.f4875b).next();
            default:
                WE1 we1 = (WE1) this.f4875b;
                int i = we1.f16818a;
                S12 s12 = (S12) this.f4876c;
                R81.m6233i(i, s12.f13594d);
                we1.f16818a = i - 1;
                return s12.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f4874a) {
            case 0:
                HI1 hi1 = (HI1) this.f4876c;
                return Uv2.m7475H(hi1) - ((ListIterator) this.f4875b).nextIndex();
            case 1:
                C12745qW0 c12745qW0 = (C12745qW0) this.f4876c;
                return Uv2.m7475H(c12745qW0) - ((ListIterator) this.f4875b).nextIndex();
            default:
                return ((WE1) this.f4875b).f16818a;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f4874a) {
            case 0:
                ((ListIterator) this.f4875b).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f4874a) {
            case 0:
                ((ListIterator) this.f4875b).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public GI1(HI1 hi1, int i) {
        this.f4876c = hi1;
        this.f4875b = hi1.f5610a.listIterator(AbstractC8207tz.m34784F0(i, hi1));
    }

    public GI1(WE1 we1, S12 s12) {
        this.f4875b = we1;
        this.f4876c = s12;
    }
}
