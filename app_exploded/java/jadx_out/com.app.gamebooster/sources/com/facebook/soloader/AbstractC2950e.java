package com.facebook.soloader;

import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import p000.AbstractC14148z42;
import p000.C10403c70;
import p000.Gj2;

/* renamed from: com.facebook.soloader.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC2950e implements Closeable {
    /* renamed from: c */
    public static void m16290c(C10403c70 c10403c70, byte[] bArr, File file) {
        RandomAccessFile randomAccessFile;
        int read;
        StringBuilder sb = new StringBuilder("extracting DSO ");
        Gj2 gj2 = (Gj2) c10403c70.f22272b;
        InputStream inputStream = (InputStream) c10403c70.f22273c;
        sb.append(gj2.f5202a);
        String sb2 = sb.toString();
        if (Log.isLoggable("fb-UnpackingSoSource", 4)) {
            Log.i("fb-UnpackingSoSource", sb2);
        }
        File file2 = new File(file, gj2.f5202a);
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                try {
                    int available = inputStream.available();
                    if (available > 1) {
                        randomAccessFile = randomAccessFile2;
                        try {
                            SysUtil$LollipopSysdeps.fallocateIfSupported(randomAccessFile2.getFD(), available);
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            try {
                                randomAccessFile.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } else {
                        randomAccessFile = randomAccessFile2;
                    }
                    int i = 0;
                    while (i < Integer.MAX_VALUE && (read = inputStream.read(bArr, 0, Math.min(bArr.length, Integer.MAX_VALUE - i))) != -1) {
                        randomAccessFile.write(bArr, 0, read);
                        i += read;
                    }
                    randomAccessFile.setLength(randomAccessFile.getFilePointer());
                    if (!file2.setExecutable(true, false)) {
                        throw new IOException("cannot make file executable: " + file2);
                    }
                    randomAccessFile.close();
                    if (!file2.exists() || file2.setWritable(false)) {
                        return;
                    }
                    AbstractC6925S.m30751h("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                } catch (Throwable th4) {
                    th = th4;
                    randomAccessFile = randomAccessFile2;
                }
            } catch (IOException e) {
                AbstractC6925S.m30751h("fb-UnpackingSoSource", "error extracting dso  " + file2 + " due to: " + e);
                AbstractC14148z42.m36273b(file2);
                throw e;
            }
        } catch (Throwable th5) {
            if (file2.exists() && !file2.setWritable(false)) {
                AbstractC6925S.m30751h("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
            }
            throw th5;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: e */
    public abstract Gj2[] mo3885e();

    /* renamed from: g */
    public abstract void mo3886g(File file);
}
