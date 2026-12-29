package p000;

import androidx.media3.common.C1848C;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: pE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12547pE1 extends FilterInputStream {

    /* renamed from: a */
    public volatile byte[] f54658a;

    /* renamed from: b */
    public int f54659b;

    /* renamed from: c */
    public int f54660c;

    /* renamed from: d */
    public int f54661d;

    /* renamed from: e */
    public int f54662e;

    /* renamed from: f */
    public final C13210tK0 f54663f;

    public C12547pE1(InputStream inputStream, C13210tK0 c13210tK0) {
        super(inputStream);
        this.f54661d = -1;
        this.f54663f = c13210tK0;
        this.f54658a = (byte[]) c13210tK0.m34631f(byte[].class, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
    }

    /* renamed from: e */
    public static void m33190e() {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f54658a == null || inputStream == null) {
            m33190e();
            throw null;
        }
        return (this.f54659b - this.f54662e) + inputStream.available();
    }

    /* renamed from: c */
    public final int m33191c(InputStream inputStream, byte[] bArr) {
        int i = this.f54661d;
        if (i != -1) {
            int i2 = this.f54662e - i;
            int i3 = this.f54660c;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length && this.f54659b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f54663f.m34631f(byte[].class, i3);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f54658a = bArr2;
                    this.f54663f.m34636k(bArr);
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f54662e - this.f54661d;
                this.f54662e = i4;
                this.f54661d = 0;
                this.f54659b = 0;
                int read = inputStream.read(bArr, i4, bArr.length - i4);
                int i5 = this.f54662e;
                if (read > 0) {
                    i5 += read;
                }
                this.f54659b = i5;
                return read;
            }
        }
        int read2 = inputStream.read(bArr);
        if (read2 > 0) {
            this.f54661d = -1;
            this.f54662e = 0;
            this.f54659b = read2;
        }
        return read2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f54658a != null) {
            this.f54663f.m34636k(this.f54658a);
            this.f54658a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        this.f54660c = Math.max(this.f54660c, i);
        this.f54661d = this.f54662e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f54658a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            m33190e();
            throw null;
        }
        if (this.f54662e >= this.f54659b && m33191c(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f54658a && (bArr = this.f54658a) == null) {
            m33190e();
            throw null;
        }
        int i = this.f54659b;
        int i2 = this.f54662e;
        if (i - i2 <= 0) {
            return -1;
        }
        this.f54662e = i2 + 1;
        return bArr[i2] & 255;
    }

    public final synchronized void release() {
        if (this.f54658a != null) {
            this.f54663f.m34636k(this.f54658a);
            this.f54658a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f54658a == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.f54661d;
        if (-1 == i) {
            throw new C12383oE1("Mark has been invalidated, pos: " + this.f54662e + " markLimit: " + this.f54660c);
        }
        this.f54662e = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j) {
        if (j < 1) {
            return 0L;
        }
        byte[] bArr = this.f54658a;
        if (bArr == null) {
            m33190e();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            m33190e();
            throw null;
        }
        int i = this.f54659b;
        int i2 = this.f54662e;
        if (i - i2 >= j) {
            this.f54662e = (int) (i2 + j);
            return j;
        }
        long j2 = i - i2;
        this.f54662e = i;
        if (this.f54661d == -1 || j > this.f54660c) {
            long skip = inputStream.skip(j - j2);
            if (skip > 0) {
                this.f54661d = -1;
            }
            return j2 + skip;
        }
        if (m33191c(inputStream, bArr) == -1) {
            return j2;
        }
        int i3 = this.f54659b;
        int i4 = this.f54662e;
        if (i3 - i4 >= j - j2) {
            this.f54662e = (int) ((i4 + j) - j2);
            return j;
        }
        long j3 = (j2 + i3) - i4;
        this.f54662e = i3;
        return j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.f54658a;
        if (bArr2 == null) {
            m33190e();
            throw null;
        }
        if (i2 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i5 = this.f54662e;
            int i6 = this.f54659b;
            if (i5 < i6) {
                int i7 = i6 - i5;
                if (i7 >= i2) {
                    i7 = i2;
                }
                System.arraycopy(bArr2, i5, bArr, i, i7);
                this.f54662e += i7;
                if (i7 == i2 || inputStream.available() == 0) {
                    return i7;
                }
                i += i7;
                i3 = i2 - i7;
            } else {
                i3 = i2;
            }
            while (true) {
                if (this.f54661d == -1 && i3 >= bArr2.length) {
                    i4 = inputStream.read(bArr, i, i3);
                    if (i4 == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                } else {
                    if (m33191c(inputStream, bArr2) == -1) {
                        return i3 != i2 ? i2 - i3 : -1;
                    }
                    if (bArr2 != this.f54658a && (bArr2 = this.f54658a) == null) {
                        m33190e();
                        throw null;
                    }
                    int i8 = this.f54659b;
                    int i9 = this.f54662e;
                    i4 = i8 - i9;
                    if (i4 >= i3) {
                        i4 = i3;
                    }
                    System.arraycopy(bArr2, i9, bArr, i, i4);
                    this.f54662e += i4;
                }
                i3 -= i4;
                if (i3 == 0) {
                    return i2;
                }
                if (inputStream.available() == 0) {
                    return i2 - i3;
                }
                i += i4;
            }
        } else {
            m33190e();
            throw null;
        }
    }
}
