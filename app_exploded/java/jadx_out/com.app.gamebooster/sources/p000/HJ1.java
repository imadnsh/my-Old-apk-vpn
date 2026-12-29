package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HJ1 implements Iterator {

    /* renamed from: a */
    public final GJ1 f5627a;

    /* renamed from: b */
    public C7562ks f5628b;

    /* renamed from: c */
    public int f5629c;

    public HJ1(IJ1 ij1) {
        GJ1 gj1 = new GJ1(ij1);
        this.f5627a = gj1;
        this.f5628b = new C7562ks(gj1.next());
        this.f5629c = ij1.f6300b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5629c > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f5628b.hasNext()) {
            this.f5628b = new C7562ks(this.f5627a.next());
        }
        this.f5629c--;
        return Byte.valueOf(this.f5628b.m32084a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
