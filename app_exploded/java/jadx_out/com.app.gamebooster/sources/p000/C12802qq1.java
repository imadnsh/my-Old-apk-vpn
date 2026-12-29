package p000;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: qq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12802qq1 extends InputStream {

    /* renamed from: a */
    public final InputStream f55790a;

    /* renamed from: b */
    public final byte[] f55791b;

    /* renamed from: c */
    public final YH1 f55792c;

    /* renamed from: d */
    public int f55793d;

    /* renamed from: e */
    public int f55794e;

    /* renamed from: f */
    public boolean f55795f;

    public C12802qq1(InputStream inputStream, byte[] bArr, YH1 yh1) {
        this.f55790a = inputStream;
        bArr.getClass();
        this.f55791b = bArr;
        yh1.getClass();
        this.f55792c = yh1;
        this.f55793d = 0;
        this.f55794e = 0;
        this.f55795f = false;
    }

    @Override // java.io.InputStream
    public final int available() {
        AbstractC8978Ga2.m2710o(this.f55794e <= this.f55793d);
        m33692c();
        return this.f55790a.available() + (this.f55793d - this.f55794e);
    }

    /* renamed from: c */
    public final void m33692c() {
        if (this.f55795f) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f55795f) {
            return;
        }
        this.f55795f = true;
        this.f55792c.mo836a(this.f55791b);
        super.close();
    }

    public final void finalize() {
        if (!this.f55795f) {
            AbstractC13498v50.m35062h("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public final int read() {
        AbstractC8978Ga2.m2710o(this.f55794e <= this.f55793d);
        m33692c();
        int i = this.f55794e;
        int i2 = this.f55793d;
        byte[] bArr = this.f55791b;
        if (i >= i2) {
            int read = this.f55790a.read(bArr);
            if (read <= 0) {
                return -1;
            }
            this.f55793d = read;
            this.f55794e = 0;
        }
        int i3 = this.f55794e;
        this.f55794e = i3 + 1;
        return bArr[i3] & 255;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        AbstractC8978Ga2.m2710o(this.f55794e <= this.f55793d);
        m33692c();
        int i = this.f55793d;
        int i2 = this.f55794e;
        long j2 = i - i2;
        if (j2 >= j) {
            this.f55794e = (int) (i2 + j);
            return j;
        }
        this.f55794e = i;
        return this.f55790a.skip(j - j2) + j2;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        AbstractC8978Ga2.m2710o(this.f55794e <= this.f55793d);
        m33692c();
        int i3 = this.f55794e;
        int i4 = this.f55793d;
        byte[] bArr2 = this.f55791b;
        if (i3 >= i4) {
            int read = this.f55790a.read(bArr2);
            if (read <= 0) {
                return -1;
            }
            this.f55793d = read;
            this.f55794e = 0;
        }
        int min = Math.min(this.f55793d - this.f55794e, i2);
        System.arraycopy(bArr2, this.f55794e, bArr, i, min);
        this.f55794e += min;
        return min;
    }
}
