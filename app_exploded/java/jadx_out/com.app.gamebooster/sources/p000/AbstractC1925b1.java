package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: b1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1925b1 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public int f21621a;

    /* renamed from: b */
    public Object f21622b;

    /* renamed from: a */
    public abstract void mo10531a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f21621a;
        if (i == 0) {
            this.f21621a = 3;
            mo10531a();
            return this.f21621a == 1;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f21621a;
        if (i == 1) {
            this.f21621a = 0;
            return this.f21622b;
        }
        if (i != 2) {
            this.f21621a = 3;
            mo10531a();
            if (this.f21621a == 1) {
                this.f21621a = 0;
                return this.f21622b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
