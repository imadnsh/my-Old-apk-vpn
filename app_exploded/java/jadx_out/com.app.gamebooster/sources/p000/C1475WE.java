package p000;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: WE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1475WE extends FilterInputStream {

    /* renamed from: a */
    public final long f16814a;

    /* renamed from: b */
    public int f16815b;

    public C1475WE(InputStream inputStream, long j) {
        super(inputStream);
        this.f16814a = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f16814a - this.f16815b, ((FilterInputStream) this).in.available());
    }

    /* renamed from: c */
    public final void m7890c(int i) {
        if (i >= 0) {
            this.f16815b += i;
            return;
        }
        long j = this.f16815b;
        long j2 = this.f16814a;
        if (j2 - j <= 0) {
            return;
        }
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(j2, "Failed to read all expected data, expected: ", ", but read: ");
        m4815v.append(this.f16815b);
        throw new IOException(m4815v.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int read;
        read = super.read();
        m7890c(read >= 0 ? 1 : -1);
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int read;
        read = super.read(bArr, i, i2);
        m7890c(read);
        return read;
    }
}
