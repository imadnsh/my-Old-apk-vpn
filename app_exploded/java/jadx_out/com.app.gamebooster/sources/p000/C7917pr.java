package p000;

import androidx.media3.common.C1848C;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* renamed from: pr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7917pr extends OutputStream {

    /* renamed from: a */
    public final OutputStream f55127a;

    /* renamed from: b */
    public byte[] f55128b;

    /* renamed from: c */
    public final C13210tK0 f55129c;

    /* renamed from: d */
    public int f55130d;

    public C7917pr(FileOutputStream fileOutputStream, C13210tK0 c13210tK0) {
        this.f55127a = fileOutputStream;
        this.f55129c = c13210tK0;
        this.f55128b = (byte[]) c13210tK0.m34631f(byte[].class, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        OutputStream outputStream = this.f55127a;
        try {
            flush();
            outputStream.close();
            byte[] bArr = this.f55128b;
            if (bArr != null) {
                this.f55129c.m34636k(bArr);
                this.f55128b = null;
            }
        } catch (Throwable th) {
            outputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        int i = this.f55130d;
        OutputStream outputStream = this.f55127a;
        if (i > 0) {
            outputStream.write(this.f55128b, 0, i);
            this.f55130d = 0;
        }
        outputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        byte[] bArr = this.f55128b;
        int i2 = this.f55130d;
        int i3 = i2 + 1;
        this.f55130d = i3;
        bArr[i2] = (byte) i;
        if (i3 != bArr.length || i3 <= 0) {
            return;
        }
        this.f55127a.write(bArr, 0, i3);
        this.f55130d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f55130d;
            OutputStream outputStream = this.f55127a;
            if (i6 == 0 && i4 >= this.f55128b.length) {
                outputStream.write(bArr, i5, i4);
                return;
            }
            int min = Math.min(i4, this.f55128b.length - i6);
            System.arraycopy(bArr, i5, this.f55128b, this.f55130d, min);
            int i7 = this.f55130d + min;
            this.f55130d = i7;
            i3 += min;
            byte[] bArr2 = this.f55128b;
            if (i7 == bArr2.length && i7 > 0) {
                outputStream.write(bArr2, 0, i7);
                this.f55130d = 0;
            }
        } while (i3 < i2);
    }
}
