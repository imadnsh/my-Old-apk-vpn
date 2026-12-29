package p000;

import android.os.Build;
import com.facebook.soloader.SoLoader;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import dalvik.system.BaseDexClassLoader;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Stack;

/* renamed from: z42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC14148z42 {
    /* renamed from: a */
    public static void m36272a(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.canWrite() && !parentFile.setWritable(true)) {
            AbstractC6925S.m30751h("SysUtil", "Enable write permission failed: " + parentFile);
        }
        if (!file.delete() && file.exists()) {
            throw new IOException(AbstractC8432xM.m35718d(file, "Could not delete file "));
        }
    }

    /* renamed from: b */
    public static void m36273b(File file) {
        Stack stack = new Stack();
        stack.push(file);
        ArrayList arrayList = new ArrayList();
        while (!stack.isEmpty()) {
            File file2 = (File) stack.pop();
            if (file2.isDirectory()) {
                arrayList.add(file2);
                File[] listFiles = file2.listFiles();
                if (listFiles != null) {
                    for (File file3 : listFiles) {
                        stack.push(file3);
                    }
                }
            } else {
                m36272a(file2);
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m36272a((File) arrayList.get(size));
        }
    }

    /* renamed from: c */
    public static void m36274c(File file) {
        Stack stack = new Stack();
        stack.push(file);
        while (!stack.isEmpty()) {
            File file2 = (File) stack.pop();
            if (file2.isDirectory()) {
                File[] listFiles = file2.listFiles();
                if (listFiles == null) {
                    throw new IOException(AbstractC8432xM.m35718d(file2, "cannot list directory "));
                }
                for (File file3 : listFiles) {
                    stack.push(file3);
                }
            } else if (file2.getPath().endsWith("_lock")) {
                continue;
            } else {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file2, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                    try {
                        randomAccessFile.getFD().sync();
                        randomAccessFile.close();
                    } catch (Throwable th) {
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    AbstractC6925S.m30751h("SysUtil", "Syncing failed for " + file2 + ": " + e.getMessage());
                }
            }
        }
    }

    /* renamed from: d */
    public static C10403c70 m36275d(File file, File file2) {
        boolean z;
        try {
            return new C10403c70(file2);
        } catch (FileNotFoundException e) {
            z = true;
            try {
                if (!file.setWritable(true)) {
                    throw e;
                }
                C10403c70 c10403c70 = new C10403c70(file2);
                if (!file.setWritable(false)) {
                    AbstractC6925S.m30769z("SysUtil", "error removing " + file.getCanonicalPath() + " write permission");
                }
                return c10403c70;
            } catch (Throwable th) {
                th = th;
                if (z && !file.setWritable(false)) {
                    AbstractC6925S.m30769z("SysUtil", "error removing " + file.getCanonicalPath() + " write permission");
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
            if (z) {
                AbstractC6925S.m30769z("SysUtil", "error removing " + file.getCanonicalPath() + " write permission");
            }
            throw th;
        }
    }

    @InterfaceC7474jV
    public static String getClassLoaderLdLoadLibrary() {
        ClassLoader classLoader = SoLoader.class.getClassLoader();
        if (classLoader != null && !(classLoader instanceof BaseDexClassLoader)) {
            throw new IllegalStateException("ClassLoader " + classLoader.getClass().getName() + " should be of type BaseDexClassLoader");
        }
        try {
            return (String) BaseDexClassLoader.class.getMethod("getLdLibraryPath", null).invoke((BaseDexClassLoader) classLoader, null);
        } catch (Exception e) {
            AbstractC6925S.m30752i("SysUtil", "Cannot call getLdLibraryPath", e);
            return null;
        }
    }

    @InterfaceC7474jV
    public static Method getNativeLoadRuntimeMethod() {
        if (Build.VERSION.SDK_INT > 27) {
            return null;
        }
        try {
            Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception e) {
            AbstractC6925S.m30742A("SysUtil", "Cannot get nativeLoad method", e);
            return null;
        }
    }
}
