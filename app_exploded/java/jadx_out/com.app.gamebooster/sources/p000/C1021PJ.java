package p000;

import androidx.media3.common.util.Assertions;
import java.io.InputStream;

/* renamed from: PJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1021PJ extends InputStream {

    /* renamed from: a */
    public final InterfaceC0955OJ f11472a;

    /* renamed from: b */
    public final C1221SJ f11473b;

    /* renamed from: d */
    public boolean f11475d = false;

    /* renamed from: e */
    public boolean f11476e = false;

    /* renamed from: c */
    public final byte[] f11474c = new byte[1];

    public C1021PJ(InterfaceC0955OJ interfaceC0955OJ, C1221SJ c1221sj) {
        this.f11472a = interfaceC0955OJ;
        this.f11473b = c1221sj;
    }

    /* renamed from: c */
    public final void m5591c() {
        if (this.f11475d) {
            return;
        }
        this.f11472a.open(this.f11473b);
        this.f11475d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f11476e) {
            return;
        }
        this.f11472a.close();
        this.f11476e = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f11474c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        Assertions.checkState(!this.f11476e);
        m5591c();
        int read = this.f11472a.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        return read;
    }
}
