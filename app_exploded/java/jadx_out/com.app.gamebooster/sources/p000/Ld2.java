package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Ld2 implements Iterator {

    /* renamed from: a */
    public final Iterator f8793a;

    public Ld2(Iterator it) {
        it.getClass();
        this.f8793a = it;
    }

    /* renamed from: a */
    public abstract Object mo4336a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8793a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo4336a(this.f8793a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f8793a.remove();
    }
}
