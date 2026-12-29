package p000;

import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: ls1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11990ls1 {

    /* renamed from: e */
    public static final HashMap f51916e = new HashMap();

    /* renamed from: a */
    public final boolean f51917a;

    /* renamed from: b */
    public final File f51918b;

    /* renamed from: c */
    public final Lock f51919c;

    /* renamed from: d */
    public FileChannel f51920d;

    public C11990ls1(File file, String str, boolean z) {
        Lock lock;
        this.f51917a = z;
        File file2 = new File(file, str.concat(".lck"));
        this.f51918b = file2;
        String absolutePath = file2.getAbsolutePath();
        AbstractC10379bz0.m10864p(absolutePath, "lockFile.absolutePath");
        HashMap hashMap = f51916e;
        synchronized (hashMap) {
            try {
                Object obj = hashMap.get(absolutePath);
                if (obj == null) {
                    obj = new ReentrantLock();
                    hashMap.put(absolutePath, obj);
                }
                lock = (Lock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f51919c = lock;
    }

    /* renamed from: a */
    public final void m32336a(boolean z) {
        File file = this.f51918b;
        this.f51919c.lock();
        if (z) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = AbstractC7152a.m31041k(new FileOutputStream(file), file).getChannel();
                channel.lock();
                this.f51920d = channel;
            } catch (IOException e) {
                this.f51920d = null;
                AbstractC6925S.m30742A("SupportSQLiteLock", "Unable to grab file lock.", e);
            }
        }
    }

    /* renamed from: b */
    public final void m32337b() {
        try {
            FileChannel fileChannel = this.f51920d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f51919c.unlock();
    }
}
