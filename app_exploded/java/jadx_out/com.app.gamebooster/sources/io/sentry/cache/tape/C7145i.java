package io.sentry.cache.tape;

import androidx.media3.common.C1848C;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p000.AbstractC0804Lz;
import p000.AbstractC9327Mm1;
import p000.GD0;

/* renamed from: io.sentry.cache.tape.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7145i implements Closeable, Iterable {

    /* renamed from: l */
    public static final byte[] f48632l = new byte[4096];

    /* renamed from: a */
    public RandomAccessFile f48633a;

    /* renamed from: b */
    public final File f48634b;

    /* renamed from: c */
    public long f48635c;

    /* renamed from: d */
    public int f48636d;

    /* renamed from: e */
    public C7143g f48637e;

    /* renamed from: f */
    public C7143g f48638f;

    /* renamed from: g */
    public final byte[] f48639g = new byte[32];

    /* renamed from: h */
    public int f48640h = 0;

    /* renamed from: i */
    public final int f48641i;

    /* renamed from: j */
    public final boolean f48642j;

    /* renamed from: k */
    public boolean f48643k;

    public C7145i(File file, RandomAccessFile randomAccessFile, int i, boolean z) {
        this.f48634b = file;
        this.f48633a = randomAccessFile;
        this.f48641i = i;
        this.f48642j = z;
        m30993j0();
    }

    /* renamed from: h0 */
    public static RandomAccessFile m30987h0(File file, boolean z) {
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                randomAccessFile.writeInt(C1848C.RATE_UNSET_INT);
                randomAccessFile.writeLong(4096L);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        return new RandomAccessFile(file, z ? "rwd" : "rw");
    }

    /* renamed from: k0 */
    public static int m30988k0(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    /* renamed from: l0 */
    public static long m30989l0(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 56) + ((bArr[i + 1] & 255) << 48) + ((bArr[i + 2] & 255) << 40) + ((bArr[i + 3] & 255) << 32) + ((bArr[i + 4] & 255) << 24) + ((bArr[i + 5] & 255) << 16) + ((bArr[i + 6] & 255) << 8) + (bArr[i + 7] & 255);
    }

    /* renamed from: s0 */
    public static void m30990s0(int i, byte[] bArr, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    /* renamed from: t0 */
    public static void m30991t0(int i, long j, byte[] bArr) {
        bArr[i] = (byte) (j >> 56);
        bArr[i + 1] = (byte) (j >> 48);
        bArr[i + 2] = (byte) (j >> 40);
        bArr[i + 3] = (byte) (j >> 32);
        bArr[i + 4] = (byte) (j >> 24);
        bArr[i + 5] = (byte) (j >> 16);
        bArr[i + 6] = (byte) (j >> 8);
        bArr[i + 7] = (byte) j;
    }

    public final void clear() {
        if (this.f48643k) {
            throw new IllegalStateException("closed");
        }
        m30999r0(4096L, 0, 0L, 0L);
        this.f48633a.seek(32L);
        this.f48633a.write(f48632l, 0, 4064);
        this.f48636d = 0;
        C7143g c7143g = C7143g.f48625c;
        this.f48637e = c7143g;
        this.f48638f = c7143g;
        if (this.f48635c > 4096) {
            this.f48633a.setLength(4096L);
            this.f48633a.getChannel().force(true);
        }
        this.f48635c = 4096L;
        this.f48640h++;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48643k = true;
        this.f48633a.close();
    }

    /* renamed from: i0 */
    public final C7143g m30992i0(long j) {
        if (j != 0) {
            byte[] bArr = this.f48639g;
            if (m30996o0(4, j, bArr)) {
                return new C7143g(j, m30988k0(0, bArr));
            }
        }
        return C7143g.f48625c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C7144h(this);
    }

    /* renamed from: j0 */
    public final void m30993j0() {
        this.f48633a.seek(0L);
        RandomAccessFile randomAccessFile = this.f48633a;
        byte[] bArr = this.f48639g;
        randomAccessFile.readFully(bArr);
        this.f48635c = m30989l0(4, bArr);
        this.f48636d = m30988k0(12, bArr);
        long m30989l0 = m30989l0(16, bArr);
        long m30989l02 = m30989l0(24, bArr);
        if (this.f48635c > this.f48633a.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f48635c + ", Actual length: " + this.f48633a.length());
        }
        if (this.f48635c <= 32) {
            throw new IOException(GD0.m2527i(this.f48635c, ") is invalid.", new StringBuilder("File is corrupt; length stored in header (")));
        }
        this.f48637e = m30992i0(m30989l0);
        this.f48638f = m30992i0(m30989l02);
    }

    /* renamed from: m0 */
    public final void m30994m0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Cannot remove negative (", ") number of elements."));
        }
        if (i == 0) {
            return;
        }
        int i2 = this.f48636d;
        if (i == i2) {
            clear();
            return;
        }
        if (i2 == 0) {
            throw new NoSuchElementException();
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4590g(this.f48636d, ").", AbstractC9327Mm1.m4814u(i, "Cannot remove more elements (", ") than present in queue (")));
        }
        C7143g c7143g = this.f48637e;
        long j = c7143g.f48626a;
        int i3 = c7143g.f48627b;
        long j2 = j;
        long j3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            j3 += i3 + 4;
            j2 = m30998q0(j2 + 4 + i3);
            byte[] bArr = this.f48639g;
            if (!m30996o0(4, j2, bArr)) {
                return;
            }
            i3 = m30988k0(0, bArr);
        }
        m30999r0(this.f48635c, this.f48636d - i, j2, this.f48638f.f48626a);
        this.f48636d -= i;
        this.f48640h++;
        this.f48637e = new C7143g(j2, i3);
        while (j3 > 0) {
            int min = (int) Math.min(j3, 4096);
            m30997p0(min, j, f48632l);
            long j4 = min;
            j3 -= j4;
            j += j4;
        }
    }

    /* renamed from: n0 */
    public final void m30995n0() {
        this.f48633a.close();
        File file = this.f48634b;
        file.delete();
        this.f48633a = m30987h0(file, this.f48642j);
        m30993j0();
    }

    /* renamed from: o0 */
    public final boolean m30996o0(int i, long j, byte[] bArr) {
        try {
            long m30998q0 = m30998q0(j);
            long j2 = i + m30998q0;
            long j3 = this.f48635c;
            if (j2 <= j3) {
                this.f48633a.seek(m30998q0);
                this.f48633a.readFully(bArr, 0, i);
                return true;
            }
            int i2 = (int) (j3 - m30998q0);
            this.f48633a.seek(m30998q0);
            this.f48633a.readFully(bArr, 0, i2);
            this.f48633a.seek(32L);
            this.f48633a.readFully(bArr, i2, i - i2);
            return true;
        } catch (EOFException unused) {
            m30995n0();
            return false;
        } catch (IOException e) {
            throw e;
        } catch (Throwable unused2) {
            m30995n0();
            return false;
        }
    }

    /* renamed from: p0 */
    public final void m30997p0(int i, long j, byte[] bArr) {
        long m30998q0 = m30998q0(j);
        long j2 = i + m30998q0;
        long j3 = this.f48635c;
        if (j2 <= j3) {
            this.f48633a.seek(m30998q0);
            this.f48633a.write(bArr, 0, i);
            return;
        }
        int i2 = (int) (j3 - m30998q0);
        this.f48633a.seek(m30998q0);
        this.f48633a.write(bArr, 0, i2);
        this.f48633a.seek(32L);
        this.f48633a.write(bArr, i2, i - i2);
    }

    /* renamed from: q0 */
    public final long m30998q0(long j) {
        long j2 = this.f48635c;
        return j < j2 ? j : (j + 32) - j2;
    }

    /* renamed from: r0 */
    public final void m30999r0(long j, int i, long j2, long j3) {
        this.f48633a.seek(0L);
        byte[] bArr = this.f48639g;
        m30990s0(0, bArr, C1848C.RATE_UNSET_INT);
        m30991t0(4, j, bArr);
        m30990s0(12, bArr, i);
        m30991t0(16, j2, bArr);
        m30991t0(24, j3, bArr);
        this.f48633a.write(bArr, 0, 32);
    }

    public final String toString() {
        return "QueueFile{file=" + this.f48634b + ", zero=true, length=" + this.f48635c + ", size=" + this.f48636d + ", first=" + this.f48637e + ", last=" + this.f48638f + '}';
    }
}
