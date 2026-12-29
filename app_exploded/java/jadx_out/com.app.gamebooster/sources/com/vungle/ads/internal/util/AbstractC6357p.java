package com.vungle.ads.internal.util;

import android.webkit.URLUtil;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.internal.partials.LiftoffMonetizeFilesBridge;
import com.vungle.ads.AssetFailedToDeleteError;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import okhttp3.HttpUrl;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC6595fw;
import p000.C10868ey2;
import p000.F70;
import p000.Uv2;

/* renamed from: com.vungle.ads.internal.util.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6357p {

    /* renamed from: a */
    public static InterfaceC6356o f42772a = new C10868ey2(5);

    /* renamed from: b */
    public static final List f42773b = Uv2.m7484S(LinkedHashSet.class, HashSet.class, HashMap.class, ArrayList.class, File.class);

    /* renamed from: a */
    public static final ObjectInputStream m28540a(InputStream inputStream) {
        return new C6367z(inputStream, f42773b);
    }

    /* renamed from: b */
    public static final void m28548b(File file) {
        AbstractC10379bz0.m10865q(file, "file");
        try {
            Files.delete(file.toPath());
        } catch (Exception e) {
            StringBuilder m17298a = AbstractC3251l.m17298a("Failed to delete ");
            m17298a.append(file.getName());
            m17298a.append(" with error :");
            m17298a.append(e.getMessage());
            new AssetFailedToDeleteError(m17298a.toString()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x002c: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:48:0x002c */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.vungle.ads.internal.util.o] */
    /* renamed from: c */
    public static final Object m28549c(File file) {
        Closeable closeable;
        Closeable closeable2;
        ObjectInputStream objectInputStream;
        Closeable closeable3;
        AbstractC10379bz0.m10865q(file, "file");
        ?? exists = file.exists();
        Closeable closeable4 = null;
        try {
            if (exists == 0) {
                return null;
            }
            try {
                exists = new FileInputStream(file);
            } catch (IOException e) {
                e = e;
                exists = 0;
                objectInputStream = null;
            } catch (ClassNotFoundException e2) {
                e = e2;
                exists = 0;
                objectInputStream = null;
            } catch (Exception e3) {
                e = e3;
                exists = 0;
                objectInputStream = null;
            } catch (Throwable th) {
                th = th;
                closeable2 = null;
                m28542a(closeable2);
                m28542a(closeable4);
                throw th;
            }
            try {
                objectInputStream = f42772a.mo28539a(exists);
                try {
                    Object readObject = objectInputStream.readObject();
                    m28542a((Closeable) objectInputStream);
                    m28542a((Closeable) exists);
                    return readObject;
                } catch (IOException e4) {
                    e = e4;
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28588b("FileUtility", "IOException: " + e.getMessage());
                    closeable3 = exists;
                    m28542a((Closeable) objectInputStream);
                    m28542a(closeable3);
                    try {
                        m28546a(file, (Set) null);
                    } catch (IOException unused) {
                    }
                    return null;
                } catch (ClassNotFoundException e5) {
                    e = e5;
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28588b("FileUtility", "ClassNotFoundException: " + e.getMessage());
                    closeable3 = exists;
                    m28542a((Closeable) objectInputStream);
                    m28542a(closeable3);
                    m28546a(file, (Set) null);
                    return null;
                } catch (Exception e6) {
                    e = e6;
                    boolean z3 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28588b("FileUtility", "cannot read serializable " + e.getMessage());
                    closeable3 = exists;
                    m28542a((Closeable) objectInputStream);
                    m28542a(closeable3);
                    m28546a(file, (Set) null);
                    return null;
                }
            } catch (IOException e7) {
                e = e7;
                objectInputStream = null;
            } catch (ClassNotFoundException e8) {
                e = e8;
                objectInputStream = null;
            } catch (Exception e9) {
                e = e9;
                objectInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable4;
                closeable4 = exists;
                m28542a(closeable2);
                m28542a(closeable4);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable4 = closeable;
        }
    }

    /* renamed from: d */
    public static String m28550d(File file) {
        AbstractC10379bz0.m10865q(file, "file");
        if (!file.exists()) {
            return null;
        }
        try {
            return F70.m2106w0(file);
        } catch (IOException e) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("IOException: ");
            m17298a.append(e.getMessage());
            AbstractC6363v.m28588b("FileUtility", m17298a.toString());
            return null;
        } catch (Exception e2) {
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder m17298a2 = AbstractC3251l.m17298a("cannot read string ");
            m17298a2.append(e2.getMessage());
            AbstractC6363v.m28588b("FileUtility", m17298a2.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static final void m28546a(File file, Set set) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        if (set != null && set.contains(file.getName())) {
                            boolean z = AbstractC6364w.f42790a;
                            AbstractC6363v.m28583a("FileUtility", "Skipping deletion of directory: " + file.getName());
                            return;
                        }
                        File[] listFiles = file.listFiles();
                        if (listFiles != null) {
                            for (File file2 : listFiles) {
                                m28546a(file2, set);
                            }
                        }
                    }
                    if (set != null && set.contains(file.getName())) {
                        boolean z2 = AbstractC6364w.f42790a;
                        AbstractC6363v.m28583a("FileUtility", "Skipping deletion of file: " + file.getName());
                        return;
                    }
                    if (file.delete()) {
                        return;
                    }
                    boolean z3 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("FileUtility", "Failed to delete file: " + file);
                }
            } catch (Exception e) {
                boolean z4 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Failed to delete file: ");
                m17298a.append(e.getLocalizedMessage());
                AbstractC6363v.m28588b("FileUtility", m17298a.toString());
            }
        }
    }

    /* renamed from: a */
    public static void m28542a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* renamed from: a */
    public static final void m28544a(File file, Serializable serializable) {
        Throwable th;
        ?? r2;
        IOException e;
        FileOutputStream fileOutputStream;
        Closeable closeable;
        AbstractC10379bz0.m10865q(file, "file");
        if (file.exists()) {
            m28548b(file);
        }
        if (serializable == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = LiftoffMonetizeFilesBridge.fileOutputStreamCtor(file);
        } catch (IOException e2) {
            e = e2;
            r2 = 0;
        } catch (Throwable th2) {
            th = th2;
            r2 = 0;
            fileOutputStream = fileOutputStream2;
            fileOutputStream2 = r2;
            m28542a(fileOutputStream2);
            m28542a(fileOutputStream);
            throw th;
        }
        try {
            r2 = new ObjectOutputStream(fileOutputStream);
            try {
                r2.writeObject(serializable);
                r2.reset();
                closeable = r2;
            } catch (IOException e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                r2 = r2;
                try {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28588b("FileUtility", String.valueOf(e.getMessage()));
                    fileOutputStream = fileOutputStream2;
                    closeable = r2;
                    m28542a(closeable);
                    m28542a(fileOutputStream);
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                    fileOutputStream2 = r2;
                    m28542a(fileOutputStream2);
                    m28542a(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = r2;
                m28542a(fileOutputStream2);
                m28542a(fileOutputStream);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            r2 = 0;
        } catch (Throwable th5) {
            th = th5;
            m28542a(fileOutputStream2);
            m28542a(fileOutputStream);
            throw th;
        }
        m28542a(closeable);
        m28542a(fileOutputStream);
    }

    /* renamed from: a */
    public static void m28545a(File file, String str) {
        AbstractC10379bz0.m10865q(file, "file");
        if (str == null) {
            return;
        }
        try {
            F70.m2109z0(file, str, AbstractC6595fw.f45310a);
        } catch (IOException e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28588b("FileUtility", String.valueOf(e.getMessage()));
        }
    }

    /* renamed from: a */
    public static boolean m28547a(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (AbstractC13814x12.m35599K0(str)) {
                return false;
            }
            return HttpUrl.INSTANCE.parse(str) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static String m28541a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "url");
        String guessFileName = URLUtil.guessFileName(str, null, str2);
        AbstractC10379bz0.m10864p(guessFileName, "guessFileName(url, null, ext)");
        return guessFileName;
    }
}
