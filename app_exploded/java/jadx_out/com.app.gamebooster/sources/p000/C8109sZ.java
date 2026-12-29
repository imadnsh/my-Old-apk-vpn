package p000;

import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* renamed from: sZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8109sZ implements InterfaceC8032rZ {

    /* renamed from: a */
    public File f57053a;

    /* renamed from: b */
    public FileInputStream f57054b;

    /* renamed from: c */
    public FileChannel f57055c;

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f57054b.close();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.f57055c.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        return this.f57055c.read(byteBuffer);
    }

    @Override // p000.InterfaceC8032rZ
    /* renamed from: s */
    public final int mo33838s(ByteBuffer byteBuffer, long j) {
        return this.f57055c.read(byteBuffer, j);
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        return this.f57055c.write(byteBuffer);
    }
}
