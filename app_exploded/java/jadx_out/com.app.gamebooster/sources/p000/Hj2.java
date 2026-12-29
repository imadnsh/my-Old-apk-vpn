package p000;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import com.facebook.soloader.AbstractC2950e;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Hj2 extends C2019cU {

    /* renamed from: d */
    public final Context f5952d;

    public Hj2(Context context, String str, boolean z) {
        super(new File(GD0.m2530l(context.getApplicationInfo().dataDir, "/", new StringBuilder(), str)), z ? 1 : 0);
        this.f5952d = context;
    }

    /* renamed from: i */
    public static void m3306i(File file, byte b, boolean z) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile.seek(0L);
                randomAccessFile.write(b);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                if (z) {
                    randomAccessFile.getFD().sync();
                }
                randomAccessFile.close();
            } finally {
            }
        } catch (SyncFailedException e) {
            AbstractC6925S.m30742A("fb-UnpackingSoSource", "state file sync failed", e);
        }
    }

    @Override // p000.AbstractC13237tX1
    /* renamed from: d */
    public void mo3307d(int i) {
        File file = this.f22535a;
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new IOException(AbstractC8432xM.m35718d(file, "cannot mkdir: "));
        }
        if (!file.canWrite() && !file.setWritable(true)) {
            throw new IOException("error adding " + file.getCanonicalPath() + " write permission");
        }
        C10403c70 c10403c70 = null;
        try {
            try {
                C10403c70 m36275d = AbstractC14148z42.m36275d(file, new File(file, "dso_lock"));
                try {
                    AbstractC12586pY0.m33271N("fb-UnpackingSoSource", "locked dso store " + file);
                    if (!file.canWrite() && !file.setWritable(true)) {
                        throw new IOException("error adding " + file.getCanonicalPath() + " write permission");
                    }
                    if (!m3311h(m36275d, i)) {
                        String str = "dso store is up-to-date: " + file;
                        if (Log.isLoggable("fb-UnpackingSoSource", 4)) {
                            Log.i("fb-UnpackingSoSource", str);
                        }
                        c10403c70 = m36275d;
                    }
                    if (c10403c70 != null) {
                        AbstractC12586pY0.m33271N("fb-UnpackingSoSource", "releasing dso store lock for " + file);
                        c10403c70.close();
                    } else {
                        AbstractC12586pY0.m33271N("fb-UnpackingSoSource", "not releasing dso store lock for " + file + " (syncer thread started)");
                    }
                    if (!file.canWrite() || file.setWritable(false)) {
                        return;
                    }
                    throw new IOException("error removing " + file.getCanonicalPath() + " write permission");
                } catch (Throwable th) {
                    th = th;
                    c10403c70 = m36275d;
                    if (c10403c70 != null) {
                        AbstractC12586pY0.m33271N("fb-UnpackingSoSource", "releasing dso store lock for " + file);
                        c10403c70.close();
                    } else {
                        AbstractC12586pY0.m33271N("fb-UnpackingSoSource", "not releasing dso store lock for " + file + " (syncer thread started)");
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (!file.canWrite() || file.setWritable(false)) {
                    throw th2;
                }
                throw new IOException("error removing " + file.getCanonicalPath() + " write permission");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: e */
    public byte[] mo3308e() {
        Parcel obtain = Parcel.obtain();
        AbstractC2950e mo3310g = mo3310g();
        try {
            Gj2[] mo3885e = mo3310g.mo3885e();
            obtain.writeInt(mo3885e.length);
            for (Gj2 gj2 : mo3885e) {
                obtain.writeString(gj2.f5202a);
                obtain.writeString(gj2.f5203b);
            }
            mo3310g.close();
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            return marshall;
        } catch (Throwable th) {
            try {
                mo3310g.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: f */
    public Gj2[] mo3309f() {
        AbstractC2950e mo3310g = mo3310g();
        try {
            Gj2[] mo3885e = mo3310g.mo3885e();
            mo3310g.close();
            return mo3885e;
        } catch (Throwable th) {
            try {
                mo3310g.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: g */
    public abstract AbstractC2950e mo3310g();

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m3311h(p000.C10403c70 r17, int r18) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Hj2.m3311h(c70, int):boolean");
    }
}
