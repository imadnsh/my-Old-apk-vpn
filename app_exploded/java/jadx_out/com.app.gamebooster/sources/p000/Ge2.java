package p000;

import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ge2 extends AbstractC7649m1 {

    /* renamed from: c */
    public int f5160c;

    /* renamed from: d */
    public Object[] f5161d;

    /* renamed from: e */
    public boolean f5162e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public Ge2(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.f5160c = i3;
        Object[] objArr2 = new Object[i3];
        this.f5161d = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.f5162e = r5;
        objArr2[0] = objArr;
        m2746b(i - r5, 1);
    }

    /* renamed from: a */
    public final Object m2745a() {
        int i = this.f52021a & 31;
        Object obj = this.f5161d[this.f5160c - 1];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i];
    }

    /* renamed from: b */
    public final void m2746b(int i, int i2) {
        int i3 = (this.f5160c - i2) * 5;
        while (i2 < this.f5160c) {
            Object[] objArr = this.f5161d;
            Object obj = objArr[i2 - 1];
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i2] = ((Object[]) obj)[Y51.m8399F(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    /* renamed from: c */
    public final void m2747c(int i) {
        int i2 = 0;
        while (Y51.m8399F(this.f52021a, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            m2746b(this.f52021a, ((this.f5160c - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object m2745a = m2745a();
        int i = this.f52021a + 1;
        this.f52021a = i;
        if (i == this.f52022b) {
            this.f5162e = true;
            return m2745a;
        }
        m2747c(0);
        return m2745a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f52021a--;
        if (this.f5162e) {
            this.f5162e = false;
            return m2745a();
        }
        m2747c(31);
        return m2745a();
    }
}
