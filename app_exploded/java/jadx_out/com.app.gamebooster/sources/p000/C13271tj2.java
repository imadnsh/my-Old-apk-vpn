package p000;

import java.util.Iterator;

/* renamed from: tj2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13271tj2 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f57957a = 1;

    /* renamed from: b */
    public final Iterator f57958b;

    public C13271tj2(Iterator it) {
        AbstractC10379bz0.m10865q(it, "delegate");
        this.f57958b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f57957a) {
        }
        return this.f57958b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f57957a) {
            case 0:
                return this.f57958b.next();
            default:
                return (AbstractC11810km2) this.f57958b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f57957a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C13271tj2(C11484im2 c11484im2) {
        this.f57958b = c11484im2.f47315j.iterator();
    }
}
