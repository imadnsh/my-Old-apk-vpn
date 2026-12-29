package p000;

import java.util.Iterator;
import java.util.Map;

/* renamed from: aD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1737aD implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f19884a = 1;

    /* renamed from: b */
    public final Iterator f19885b;

    /* renamed from: c */
    public final Iterator f19886c;

    public C1737aD(Iterator it, Iterator it2) {
        AbstractC10379bz0.m10865q(it, "first");
        AbstractC10379bz0.m10865q(it2, "second");
        this.f19885b = it;
        this.f19886c = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f19884a) {
            case 0:
                return this.f19885b.hasNext() || this.f19886c.hasNext();
            default:
                return this.f19885b.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f19884a) {
            case 0:
                Iterator it = this.f19885b;
                return it.hasNext() ? it.next() : this.f19886c.next();
            default:
                return new Cj2((Map.Entry) this.f19886c.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f19884a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1737aD(Iterator it) {
        this.f19886c = it;
        this.f19885b = it;
    }
}
