package p000;

import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B31 implements ListIterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f794a;

    /* renamed from: b */
    public final Object f795b;

    /* renamed from: c */
    public int f796c;

    public B31(int i, int i2, List list) {
        this.f794a = i2;
        switch (i2) {
            case 1:
                this.f795b = list;
                this.f796c = i;
                break;
            default:
                this.f795b = list;
                this.f796c = i - 1;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f794a) {
            case 0:
                int i = this.f796c + 1;
                this.f796c = i;
                this.f795b.add(i, obj);
                break;
            default:
                this.f795b.add(this.f796c, obj);
                this.f796c++;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f794a) {
            case 0:
                return this.f796c < this.f795b.size() - 1;
            default:
                return this.f796c < this.f795b.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f794a) {
            case 0:
                if (this.f796c >= 0) {
                }
                break;
            default:
                if (this.f796c > 0) {
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f794a) {
            case 0:
                int i = this.f796c + 1;
                this.f796c = i;
                return this.f795b.get(i);
            default:
                int i2 = this.f796c;
                this.f796c = i2 + 1;
                return this.f795b.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f794a) {
            case 0:
                return this.f796c + 1;
            default:
                return this.f796c;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f794a) {
            case 0:
                int i = this.f796c;
                this.f796c = i - 1;
                return this.f795b.get(i);
            default:
                int i2 = this.f796c - 1;
                this.f796c = i2;
                return this.f795b.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f794a) {
            case 0:
                return this.f796c;
            default:
                return this.f796c - 1;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f794a) {
            case 0:
                this.f795b.remove(this.f796c);
                this.f796c--;
                break;
            default:
                int i = this.f796c - 1;
                this.f796c = i;
                this.f795b.remove(i);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f794a) {
            case 0:
                this.f795b.set(this.f796c, obj);
                break;
            default:
                this.f795b.set(this.f796c, obj);
                break;
        }
    }
}
