package p000;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.channels.FileLock;

/* renamed from: c70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10403c70 implements Closeable {

    /* renamed from: a */
    public final /* synthetic */ int f22271a = 1;

    /* renamed from: b */
    public final Object f22272b;

    /* renamed from: c */
    public final AutoCloseable f22273c;

    public C10403c70(File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.f22272b = fileOutputStream;
        try {
            FileLock lock = fileOutputStream.getChannel().lock();
            if (lock == null) {
                fileOutputStream.close();
            }
            this.f22273c = lock;
        } catch (Throwable th) {
            ((FileOutputStream) this.f22272b).close();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f22271a) {
            case 0:
                FileOutputStream fileOutputStream = (FileOutputStream) this.f22272b;
                try {
                    FileLock fileLock = (FileLock) this.f22273c;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    return;
                } finally {
                    fileOutputStream.close();
                }
            default:
                ((InputStream) this.f22273c).close();
                return;
        }
    }

    public C10403c70(Gj2 gj2, InputStream inputStream) {
        this.f22272b = gj2;
        this.f22273c = inputStream;
    }
}
