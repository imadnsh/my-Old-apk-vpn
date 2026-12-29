package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Ie2 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public Object[] f6513a = He2.f5921e.f5925d;

    /* renamed from: b */
    public int f6514b;

    /* renamed from: c */
    public int f6515c;

    /* renamed from: a */
    public final void m3620a(Object[] objArr, int i, int i2) {
        this.f6513a = objArr;
        this.f6514b = i;
        this.f6515c = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6515c < this.f6514b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
