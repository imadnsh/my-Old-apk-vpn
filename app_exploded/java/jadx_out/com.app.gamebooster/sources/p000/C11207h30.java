package p000;

import java.io.FilterInputStream;
import java.io.InputStream;

/* renamed from: h30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11207h30 extends FilterInputStream {

    /* renamed from: c */
    public static final byte[] f46004c = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* renamed from: d */
    public static final int f46005d = 31;

    /* renamed from: a */
    public final byte f46006a;

    /* renamed from: b */
    public int f46007b;

    public C11207h30(InputStream inputStream, int i) {
        super(inputStream);
        if (i < -1 || i > 8) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Cannot add invalid orientation: "));
        }
        this.f46006a = (byte) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int i;
        int i2 = this.f46007b;
        int read = (i2 < 2 || i2 > (i = f46005d)) ? super.read() : i2 == i ? this.f46006a : f46004c[i2 - 2] & 255;
        if (read != -1) {
            this.f46007b++;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        long skip = super.skip(j);
        if (skip > 0) {
            this.f46007b = (int) (this.f46007b + skip);
        }
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = this.f46007b;
        int i5 = f46005d;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.f46006a;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int min = Math.min(i5 - i4, i2);
            System.arraycopy(f46004c, this.f46007b - 2, bArr, i, min);
            i3 = min;
        }
        if (i3 > 0) {
            this.f46007b += i3;
        }
        return i3;
    }
}
