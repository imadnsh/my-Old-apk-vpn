package p000;

import com.vungle.ads.internal.executor.FutureC5932b;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Hi2 extends OutputStream {

    /* renamed from: a */
    public final FileOutputStream f5944a;

    public Hi2(FileOutputStream fileOutputStream) {
        AbstractC10379bz0.m10865q(fileOutputStream, "fileOutputStream");
        this.f5944a = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f5944a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.f5944a.write(i);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        AbstractC10379bz0.m10865q(bArr, FutureC5932b.f41786b);
        this.f5944a.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        AbstractC10379bz0.m10865q(bArr, "bytes");
        this.f5944a.write(bArr, i, i2);
    }
}
