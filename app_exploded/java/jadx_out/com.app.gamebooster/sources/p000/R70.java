package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class R70 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final Iterator f12902a;

    /* renamed from: b */
    public final S70 f12903b;

    /* renamed from: c */
    public Object f12904c;

    public R70(Iterator it, S70 s70) {
        AbstractC10379bz0.m10865q(it, "iterator");
        this.f12902a = it;
        this.f12903b = s70;
        while (it.hasNext()) {
            Object next = it.next();
            this.f12904c = next;
            if (this.f12903b.m6645a(next)) {
                return;
            }
        }
        this.f12904c = null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12904c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next;
        Object obj = this.f12904c;
        AbstractC10379bz0.m10862n(obj);
        do {
            Iterator it = this.f12902a;
            if (!it.hasNext()) {
                this.f12904c = null;
                return obj;
            }
            next = it.next();
            this.f12904c = next;
        } while (!this.f12903b.m6645a(next));
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
