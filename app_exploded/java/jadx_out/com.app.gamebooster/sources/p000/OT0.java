package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OT0 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final long f10907a;

    /* renamed from: b */
    public final long f10908b;

    /* renamed from: c */
    public boolean f10909c;

    /* renamed from: d */
    public long f10910d;

    public OT0(long j, long j2, long j3) {
        this.f10907a = j3;
        this.f10908b = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.f10909c = z;
        this.f10910d = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10909c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.f10910d;
        if (j != this.f10908b) {
            this.f10910d = this.f10907a + j;
        } else {
            if (!this.f10909c) {
                throw new NoSuchElementException();
            }
            this.f10909c = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
