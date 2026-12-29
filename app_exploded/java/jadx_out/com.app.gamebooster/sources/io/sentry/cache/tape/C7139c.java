package io.sentry.cache.tape;

import java.util.Iterator;

/* renamed from: io.sentry.cache.tape.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7139c implements Iterator {

    /* renamed from: a */
    public final C7144h f48620a;

    /* renamed from: b */
    public final /* synthetic */ C7140d f48621b;

    public C7139c(C7140d c7140d, C7144h c7144h) {
        this.f48621b = c7140d;
        this.f48620a = c7144h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f48620a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f48621b.f48624c.mo30633d((byte[]) this.f48620a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f48620a.remove();
    }
}
