package p000;

import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: a02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10058a02 {

    /* renamed from: h */
    public static C10058a02 f19752h;

    /* renamed from: i */
    public static final long f19753i = TimeUnit.MINUTES.toMillis(2);

    /* renamed from: b */
    public volatile File f19755b;

    /* renamed from: d */
    public volatile File f19757d;

    /* renamed from: e */
    public long f19758e;

    /* renamed from: a */
    public volatile StatFs f19754a = null;

    /* renamed from: c */
    public volatile StatFs f19756c = null;

    /* renamed from: g */
    public volatile boolean f19760g = false;

    /* renamed from: f */
    public final ReentrantLock f19759f = new ReentrantLock();

    /* renamed from: b */
    public static StatFs m9102b(StatFs statFs, File file) {
        if (file != null && file.exists()) {
            try {
                if (statFs == null) {
                    return new StatFs(file.getAbsolutePath());
                }
                statFs.restat(file.getAbsolutePath());
                return statFs;
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                AbstractC1676ZI.m8914N(th);
                throw null;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m9103a() {
        if (this.f19760g) {
            return;
        }
        this.f19759f.lock();
        try {
            if (!this.f19760g) {
                this.f19755b = Environment.getDataDirectory();
                this.f19757d = Environment.getExternalStorageDirectory();
                this.f19754a = m9102b(this.f19754a, this.f19755b);
                this.f19756c = m9102b(this.f19756c, this.f19757d);
                this.f19758e = SystemClock.uptimeMillis();
                this.f19760g = true;
            }
        } finally {
            this.f19759f.unlock();
        }
    }
}
