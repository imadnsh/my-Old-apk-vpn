package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: Ax0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8700Ax0 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final int f698a;

    /* renamed from: b */
    public final int f699b;

    /* renamed from: c */
    public boolean f700c;

    /* renamed from: d */
    public int f701d;

    public C8700Ax0(int i, int i2, int i3) {
        this.f698a = i3;
        this.f699b = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.f700c = z;
        this.f701d = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f700c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i = this.f701d;
        if (i != this.f699b) {
            this.f701d = this.f698a + i;
            return i;
        }
        if (!this.f700c) {
            throw new NoSuchElementException();
        }
        this.f700c = false;
        return i;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
