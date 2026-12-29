package p000;

import java.io.InputStream;

/* renamed from: rq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12965rq1 extends InputStream {

    /* renamed from: a */
    public final C11607jZ0 f56488a;

    /* renamed from: b */
    public int f56489b;

    /* renamed from: c */
    public int f56490c;

    public C12965rq1(C11607jZ0 c11607jZ0) {
        boolean m160C;
        synchronized (c11607jZ0) {
            m160C = C0025AN.m160C(c11607jZ0.f50110b);
        }
        if (!m160C) {
            throw new IllegalArgumentException();
        }
        this.f56488a = c11607jZ0;
        this.f56489b = 0;
        this.f56490c = 0;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f56488a.m31624p() - this.f56489b;
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.f56490c = this.f56489b;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (available() <= 0) {
            return -1;
        }
        int i = this.f56489b;
        this.f56489b = i + 1;
        return this.f56488a.m31622h(i) & 255;
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f56489b = this.f56490c;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        AbstractC8978Ga2.m2702k(Boolean.valueOf(j >= 0));
        int min = Math.min((int) j, available());
        this.f56489b += min;
        return min;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            int available = available();
            if (available <= 0) {
                return -1;
            }
            if (i2 <= 0) {
                return 0;
            }
            int min = Math.min(available, i2);
            this.f56488a.m31623i(this.f56489b, bArr, i, min);
            this.f56489b += min;
            return min;
        }
        StringBuilder sb = new StringBuilder("length=");
        AbstractC0804Lz.m4601r(bArr.length, i, "; regionStart=", "; regionLength=", sb);
        sb.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb.toString());
    }
}
