package p000;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: DA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0210DA implements Iterator {

    /* renamed from: a */
    public int f2490a;

    /* renamed from: b */
    public int f2491b;

    /* renamed from: c */
    public int f2492c;

    /* renamed from: d */
    public final /* synthetic */ C0403GA f2493d;

    /* renamed from: e */
    public final /* synthetic */ int f2494e;

    /* renamed from: f */
    public final /* synthetic */ C0403GA f2495f;

    public C0210DA(C0403GA c0403ga, int i) {
        this.f2494e = i;
        this.f2495f = c0403ga;
        this.f2493d = c0403ga;
        this.f2490a = c0403ga.f4807e;
        this.f2491b = c0403ga.isEmpty() ? -1 : 0;
        this.f2492c = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2491b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        C0403GA c0403ga = this.f2493d;
        if (c0403ga.f4807e != this.f2490a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f2491b;
        this.f2492c = i;
        switch (this.f2494e) {
            case 0:
                obj = this.f2495f.m2502i()[i];
                break;
            case 1:
                obj = new C0338FA(this.f2495f, i);
                break;
            default:
                obj = this.f2495f.m2503j()[i];
                break;
        }
        int i2 = this.f2491b + 1;
        if (i2 >= c0403ga.f4808f) {
            i2 = -1;
        }
        this.f2491b = i2;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C0403GA c0403ga = this.f2493d;
        if (c0403ga.f4807e != this.f2490a) {
            throw new ConcurrentModificationException();
        }
        Cg2.m1291D(this.f2492c >= 0, "no calls to next() since the last call to remove()");
        this.f2490a += 32;
        c0403ga.remove(c0403ga.m2502i()[this.f2492c]);
        this.f2491b--;
        this.f2492c = -1;
    }
}
