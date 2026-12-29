package p000;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* renamed from: Gn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9005Gn1 extends AbstractC7649m1 {

    /* renamed from: c */
    public final C8897En1 f5241c;

    /* renamed from: d */
    public int f5242d;

    /* renamed from: e */
    public Ge2 f5243e;

    /* renamed from: f */
    public int f5244f;

    public C9005Gn1(C8897En1 c8897En1, int i) {
        super(i, c8897En1.f3709h);
        this.f5241c = c8897En1;
        this.f5242d = c8897En1.m1987j();
        this.f5244f = -1;
        m2789b();
    }

    /* renamed from: a */
    public final void m2788a() {
        if (this.f5242d != this.f5241c.m1987j()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p000.AbstractC7649m1, java.util.ListIterator
    public final void add(Object obj) {
        m2788a();
        int i = this.f52021a;
        C8897En1 c8897En1 = this.f5241c;
        c8897En1.add(i, obj);
        this.f52021a++;
        this.f52022b = c8897En1.mo1984a();
        this.f5242d = c8897En1.m1987j();
        this.f5244f = -1;
        m2789b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* renamed from: b */
    public final void m2789b() {
        C8897En1 c8897En1 = this.f5241c;
        Object[] objArr = c8897En1.f3707f;
        if (objArr == null) {
            this.f5243e = null;
            return;
        }
        int i = (c8897En1.f3709h - 1) & (-32);
        int i2 = this.f52021a;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (c8897En1.f3705d / 5) + 1;
        Ge2 ge2 = this.f5243e;
        if (ge2 == null) {
            this.f5243e = new Ge2(objArr, i2, i, i3);
            return;
        }
        ge2.f52021a = i2;
        ge2.f52022b = i;
        ge2.f5160c = i3;
        if (ge2.f5161d.length < i3) {
            ge2.f5161d = new Object[i3];
        }
        ge2.f5161d[0] = objArr;
        ?? r6 = i2 == i ? 1 : 0;
        ge2.f5162e = r6;
        ge2.m2746b(i2 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m2788a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f52021a;
        this.f5244f = i;
        Ge2 ge2 = this.f5243e;
        C8897En1 c8897En1 = this.f5241c;
        if (ge2 == null) {
            Object[] objArr = c8897En1.f3708g;
            this.f52021a = i + 1;
            return objArr[i];
        }
        if (ge2.hasNext()) {
            this.f52021a++;
            return ge2.next();
        }
        Object[] objArr2 = c8897En1.f3708g;
        int i2 = this.f52021a;
        this.f52021a = i2 + 1;
        return objArr2[i2 - ge2.f52022b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m2788a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f52021a;
        this.f5244f = i - 1;
        Ge2 ge2 = this.f5243e;
        C8897En1 c8897En1 = this.f5241c;
        if (ge2 == null) {
            Object[] objArr = c8897En1.f3708g;
            int i2 = i - 1;
            this.f52021a = i2;
            return objArr[i2];
        }
        int i3 = ge2.f52022b;
        if (i <= i3) {
            this.f52021a = i - 1;
            return ge2.previous();
        }
        Object[] objArr2 = c8897En1.f3708g;
        int i4 = i - 1;
        this.f52021a = i4;
        return objArr2[i4 - i3];
    }

    @Override // p000.AbstractC7649m1, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m2788a();
        int i = this.f5244f;
        if (i == -1) {
            throw new IllegalStateException();
        }
        C8897En1 c8897En1 = this.f5241c;
        c8897En1.mo1985b(i);
        int i2 = this.f5244f;
        if (i2 < this.f52021a) {
            this.f52021a = i2;
        }
        this.f52022b = c8897En1.mo1984a();
        this.f5242d = c8897En1.m1987j();
        this.f5244f = -1;
        m2789b();
    }

    @Override // p000.AbstractC7649m1, java.util.ListIterator
    public final void set(Object obj) {
        m2788a();
        int i = this.f5244f;
        if (i == -1) {
            throw new IllegalStateException();
        }
        C8897En1 c8897En1 = this.f5241c;
        c8897En1.set(i, obj);
        this.f5242d = c8897En1.m1987j();
        m2789b();
    }
}
