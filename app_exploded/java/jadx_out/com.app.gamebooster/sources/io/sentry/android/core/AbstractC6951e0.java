package io.sentry.android.core;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import io.sentry.config.AbstractC7152a;
import io.sentry.util.C7385a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;

/* renamed from: io.sentry.android.core.e0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC6951e0 {

    /* renamed from: a */
    public static String f47927a;

    /* renamed from: b */
    public static final Charset f47928b = Charset.forName(Constants.ENCODING);

    /* renamed from: c */
    public static final C7385a f47929c = new C7385a();

    /* renamed from: a */
    public static String m30807a(Context context) {
        C7385a c7385a = f47929c;
        c7385a.m31259c();
        try {
            if (f47927a == null) {
                File file = new File(context.getFilesDir(), "INSTALLATION");
                try {
                    boolean exists = file.exists();
                    Charset charset = f47928b;
                    if (!exists) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            String m31052v = AbstractC7152a.m31052v();
                            fileOutputStream.write(m31052v.getBytes(charset));
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            f47927a = m31052v;
                            c7385a.close();
                            return m31052v;
                        } finally {
                        }
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                    try {
                        byte[] bArr = new byte[(int) randomAccessFile.length()];
                        randomAccessFile.readFully(bArr);
                        String str = new String(bArr, charset);
                        randomAccessFile.close();
                        f47927a = str;
                    } finally {
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            String str2 = f47927a;
            c7385a.close();
            return str2;
        } catch (Throwable th2) {
            try {
                c7385a.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
