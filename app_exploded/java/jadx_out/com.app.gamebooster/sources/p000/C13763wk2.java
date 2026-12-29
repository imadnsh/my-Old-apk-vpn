package p000;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* renamed from: wk2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13763wk2 extends UploadDataProvider {

    /* renamed from: a */
    public volatile FileChannel f59929a;

    /* renamed from: b */
    public final InterfaceC13600vk2 f59930b;

    /* renamed from: c */
    public final Object f59931c = new Object();

    public C13763wk2(InterfaceC13600vk2 interfaceC13600vk2) {
        this.f59930b = interfaceC13600vk2;
    }

    /* renamed from: c */
    public final FileChannel m35500c() {
        if (this.f59929a == null) {
            synchronized (this.f59931c) {
                try {
                    if (this.f59929a == null) {
                        this.f59929a = this.f59930b.mo30191b();
                    }
                } finally {
                }
            }
        }
        return this.f59929a;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileChannel fileChannel = this.f59929a;
        if (fileChannel != null) {
            fileChannel.close();
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return m35500c().size();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
        }
        FileChannel m35500c = m35500c();
        int i = 0;
        while (i == 0) {
            int read = m35500c.read(byteBuffer);
            if (read == -1) {
                break;
            } else {
                i += read;
            }
        }
        uploadDataSink.onReadSucceeded(false);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        m35500c().position(0L);
        uploadDataSink.onRewindSucceeded();
    }
}
