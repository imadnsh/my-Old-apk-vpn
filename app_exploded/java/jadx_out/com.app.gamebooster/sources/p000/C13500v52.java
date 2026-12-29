package p000;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: v52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13500v52 extends FilterInputStream {

    /* renamed from: a */
    public final byte[] f58838a;

    /* renamed from: b */
    public int f58839b;

    /* renamed from: c */
    public int f58840c;

    public C13500v52(InputStream inputStream, byte[] bArr) {
        super(inputStream);
        this.f58838a = bArr;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i);
            this.f58840c = this.f58839b;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            return read;
        }
        int i = this.f58839b;
        byte[] bArr = this.f58838a;
        if (i >= bArr.length) {
            return -1;
        }
        this.f58839b = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("mark is not supported");
        }
        ((FilterInputStream) this).in.reset();
        this.f58839b = this.f58840c;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3;
        int read = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (read != -1) {
            return read;
        }
        int i4 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (i4 < i2) {
            int i5 = this.f58839b;
            byte[] bArr2 = this.f58838a;
            if (i5 >= bArr2.length) {
                i3 = -1;
            } else {
                this.f58839b = i5 + 1;
                i3 = bArr2[i5] & 255;
            }
            if (i3 == -1) {
                break;
            }
            bArr[i + i4] = (byte) i3;
            i4++;
        }
        if (i4 > 0) {
            return i4;
        }
        return -1;
    }
}
