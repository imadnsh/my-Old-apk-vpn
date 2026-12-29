package io.sentry.cache.tape;

import java.io.IOException;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: io.sentry.cache.tape.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7144h implements Iterator {

    /* renamed from: a */
    public int f48628a = 0;

    /* renamed from: b */
    public long f48629b;

    /* renamed from: c */
    public int f48630c;

    /* renamed from: d */
    public final /* synthetic */ C7145i f48631d;

    public C7144h(C7145i c7145i) {
        this.f48631d = c7145i;
        this.f48629b = c7145i.f48637e.f48626a;
        this.f48630c = c7145i.f48640h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C7145i c7145i = this.f48631d;
        if (c7145i.f48643k) {
            throw new IllegalStateException("closed");
        }
        if (c7145i.f48640h == this.f48630c) {
            return this.f48628a != c7145i.f48636d;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte[] bArr = C7145i.f48632l;
        C7145i c7145i = this.f48631d;
        if (c7145i.f48643k) {
            throw new IllegalStateException("closed");
        }
        if (c7145i.f48640h != this.f48630c) {
            throw new ConcurrentModificationException();
        }
        int i = c7145i.f48636d;
        if (i == 0) {
            throw new NoSuchElementException();
        }
        if (this.f48628a >= i) {
            throw new NoSuchElementException();
        }
        try {
            C7143g m30992i0 = c7145i.m30992i0(this.f48629b);
            int i2 = m30992i0.f48627b;
            long j = m30992i0.f48626a;
            byte[] bArr2 = new byte[i2];
            long j2 = j + 4;
            long m30998q0 = c7145i.m30998q0(j2);
            this.f48629b = m30998q0;
            if (!c7145i.m30996o0(i2, m30998q0, bArr2)) {
                this.f48628a = c7145i.f48636d;
                return bArr;
            }
            this.f48629b = c7145i.m30998q0(j2 + i2);
            this.f48628a++;
            return bArr2;
        } catch (IOException e) {
            throw e;
        } catch (OutOfMemoryError unused) {
            c7145i.m30995n0();
            this.f48628a = c7145i.f48636d;
            return bArr;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        C7145i c7145i = this.f48631d;
        if (c7145i.f48640h != this.f48630c) {
            throw new ConcurrentModificationException();
        }
        if (c7145i.f48636d == 0) {
            throw new NoSuchElementException();
        }
        if (this.f48628a != 1) {
            throw new UnsupportedOperationException("Removal is only permitted from the head.");
        }
        c7145i.m30994m0(1);
        this.f48630c = c7145i.f48640h;
        this.f48628a--;
    }
}
