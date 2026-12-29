package p000;

import java.util.NoSuchElementException;

/* renamed from: Fn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8951Fn1 extends AbstractC7649m1 {

    /* renamed from: c */
    public final Object[] f4522c;

    /* renamed from: d */
    public final Ge2 f4523d;

    public C8951Fn1(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        super(i, i2);
        this.f4522c = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.f4523d = new Ge2(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Ge2 ge2 = this.f4523d;
        if (ge2.hasNext()) {
            this.f52021a++;
            return ge2.next();
        }
        int i = this.f52021a;
        this.f52021a = i + 1;
        return this.f4522c[i - ge2.f52022b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f52021a;
        Ge2 ge2 = this.f4523d;
        int i2 = ge2.f52022b;
        if (i <= i2) {
            this.f52021a = i - 1;
            return ge2.previous();
        }
        int i3 = i - 1;
        this.f52021a = i3;
        return this.f4522c[i3 - i2];
    }
}
