package io.sentry.cache.tape;

import java.nio.channels.FileChannel;
import java.util.Iterator;
import p000.N40;

/* renamed from: io.sentry.cache.tape.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7140d extends AbstractC7142f {

    /* renamed from: a */
    public final C7145i f48622a;

    /* renamed from: b */
    public final N40 f48623b = new N40();

    /* renamed from: c */
    public final InterfaceC7141e f48624c;

    public C7140d(C7145i c7145i, InterfaceC7141e interfaceC7141e) {
        this.f48622a = c7145i;
        this.f48624c = interfaceC7141e;
    }

    @Override // io.sentry.cache.tape.AbstractC7142f
    public final void clear() {
        this.f48622a.clear();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48622a.close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3, types: [long] */
    /* JADX WARN: Type inference failed for: r28v4 */
    @Override // io.sentry.cache.tape.AbstractC7142f
    /* renamed from: h0 */
    public final void mo30983h0(Comparable comparable) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        N40 n40 = this.f48623b;
        n40.reset();
        this.f48624c.mo30635f(comparable, n40);
        byte[] m4887c = n40.m4887c();
        int size = n40.size();
        C7145i c7145i = this.f48622a;
        c7145i.getClass();
        byte[] bArr = c7145i.f48639g;
        if (m4887c == null) {
            throw new NullPointerException("data == null");
        }
        if (size < 0 || size > m4887c.length) {
            throw new IndexOutOfBoundsException();
        }
        if (c7145i.f48643k) {
            throw new IllegalStateException("closed");
        }
        int i = c7145i.f48641i;
        if (i != -1 && c7145i.f48636d == i) {
            c7145i.m30994m0(1);
        }
        long j6 = size + 4;
        long j7 = c7145i.f48635c;
        long j8 = 32;
        if (c7145i.f48636d == 0) {
            z = 1;
            j = 4;
            j2 = 32;
        } else {
            C7143g c7143g = c7145i.f48638f;
            long j9 = c7143g.f48626a;
            int i2 = c7143g.f48627b;
            j = 4;
            long j10 = c7145i.f48637e.f48626a;
            if (j9 >= j10) {
                j2 = (j9 - j10) + 4 + i2 + 32;
                z = 1;
            } else {
                z = 1;
                j2 = (((j9 + 4) + i2) + j7) - j10;
            }
        }
        long j11 = j7 - j2;
        if (j11 < j6) {
            do {
                j11 += j7;
                j7 <<= z;
            } while (j11 < j6);
            c7145i.f48633a.setLength(j7);
            c7145i.f48633a.getChannel().force(z);
            long m30998q0 = c7145i.m30998q0(c7145i.f48638f.f48626a + j + r4.f48627b);
            if (m30998q0 <= c7145i.f48637e.f48626a) {
                FileChannel channel = c7145i.f48633a.getChannel();
                channel.position(c7145i.f48635c);
                j3 = m30998q0 - 32;
                if (channel.transferTo(32L, j3, channel) != j3) {
                    throw new AssertionError("Copied insufficient number of bytes!");
                }
            } else {
                j3 = 0;
            }
            long j12 = c7145i.f48638f.f48626a;
            long j13 = c7145i.f48637e.f48626a;
            if (j12 < j13) {
                j5 = 0;
                long j14 = (c7145i.f48635c + j12) - 32;
                j4 = j7;
                c7145i.m30999r0(j4, c7145i.f48636d, j13, j14);
                c7145i.f48638f = new C7143g(j14, c7145i.f48638f.f48627b);
            } else {
                j4 = j7;
                j5 = 0;
                c7145i.m30999r0(j4, c7145i.f48636d, j13, j12);
            }
            c7145i.f48635c = j4;
            long j15 = 32;
            long j16 = j3;
            while (j16 > j5) {
                int min = (int) Math.min(j16, 4096);
                c7145i.m30997p0(min, j15, C7145i.f48632l);
                long j17 = min;
                j16 -= j17;
                j15 += j17;
            }
        }
        boolean z2 = c7145i.f48636d == 0;
        if (!z2) {
            j8 = c7145i.m30998q0(c7145i.f48638f.f48626a + j + r4.f48627b);
        }
        long j18 = j8;
        C7143g c7143g2 = new C7143g(j18, size);
        C7145i.m30990s0(0, bArr, size);
        c7145i.m30997p0(4, j18, bArr);
        c7145i.m30997p0(size, j18 + j, m4887c);
        c7145i.m30999r0(c7145i.f48635c, c7145i.f48636d + 1, z2 ? j18 : c7145i.f48637e.f48626a, j18);
        c7145i.f48638f = c7143g2;
        c7145i.f48636d++;
        c7145i.f48640h++;
        if (z2) {
            c7145i.f48637e = c7143g2;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C7145i c7145i = this.f48622a;
        c7145i.getClass();
        return new C7139c(this, new C7144h(c7145i));
    }

    @Override // io.sentry.cache.tape.AbstractC7142f
    /* renamed from: j0 */
    public final void mo30984j0(int i) {
        this.f48622a.m30994m0(i);
    }

    @Override // io.sentry.cache.tape.AbstractC7142f
    /* renamed from: k0 */
    public final void mo30985k0() {
        C7145i c7145i = this.f48622a;
        if (c7145i.f48642j) {
            return;
        }
        c7145i.f48633a.getChannel().force(false);
    }

    @Override // io.sentry.cache.tape.AbstractC7142f
    public final int size() {
        return this.f48622a.f48636d;
    }

    public final String toString() {
        return "FileObjectQueue{queueFile=" + this.f48622a + '}';
    }
}
