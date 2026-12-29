package com.ironsource.sdk.utils;

import android.content.Context;
import android.os.Build;
import com.ironsource.C3327C4;
import com.ironsource.C3565P8;
import com.ironsource.C3625Sf;
import com.ironsource.C4957dc;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.internal.partials.IronSourceFilesBridge;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class IronSourceStorageUtils {

    /* renamed from: a */
    private static final String f37778a = "supersonicads";

    /* renamed from: b */
    private static C3625Sf f37779b;

    /* renamed from: c */
    private static boolean f37780c;

    /* renamed from: a */
    private static void m24158a(Context context) {
        C3625Sf c3625Sf = f37779b;
        if (c3625Sf != null && c3625Sf.m19634b()) {
            deleteCacheDirectories(context);
        }
        C3625Sf c3625Sf2 = f37779b;
        if (c3625Sf2 == null || !c3625Sf2.m19635c()) {
            return;
        }
        deleteFilesDirectories(context);
    }

    /* renamed from: b */
    private static File m24161b(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        C3625Sf c3625Sf = f37779b;
        return (c3625Sf == null || !c3625Sf.m19636d()) ? mo20255a.mo19142g(context) : mo20255a.mo19154m(context);
    }

    public static String buildAbsolutePathToDirInCache(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return AbstractC0804Lz.m4595l(File.separator, str2, AbstractC8323vk.m35205p(str));
    }

    public static JSONObject buildFilesMap(String str, String str2) {
        File file = new File(str, str2);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                try {
                    Object m24164c = m24164c(file2);
                    if (m24164c instanceof JSONArray) {
                        jsonObjectInit.put(FileUploadManager.f38898i, m24164c(file2));
                    } else if (m24164c instanceof JSONObject) {
                        jsonObjectInit.put(file2.getName(), m24164c(file2));
                    }
                } catch (JSONException e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
            }
        }
        return jsonObjectInit;
    }

    public static JSONObject buildFilesMapOfDirectory(C3565P8 c3565p8, JSONObject jSONObject) throws Exception {
        if (c3565p8 == null || !c3565p8.isDirectory()) {
            return IronSourceNetworkBridge.jsonObjectInit();
        }
        File[] listFiles = c3565p8.listFiles();
        if (listFiles == null) {
            return IronSourceNetworkBridge.jsonObjectInit();
        }
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        for (File file : listFiles) {
            C3565P8 c3565p82 = new C3565P8(file.getPath());
            if (c3565p82.isFile()) {
                String name = c3565p82.getName();
                JSONObject m19317a = c3565p82.m19317a();
                if (jSONObject.has(name)) {
                    jsonObjectInit.put(name, SDKUtils.mergeJSONObjects(m19317a, jSONObject.getJSONObject(name)));
                } else {
                    jsonObjectInit.put(name, m19317a);
                }
            } else if (c3565p82.isDirectory()) {
                jsonObjectInit.put(c3565p82.getName(), buildFilesMapOfDirectory(c3565p82, jSONObject));
            }
        }
        return jsonObjectInit;
    }

    /* renamed from: c */
    private static File m24163c(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        C3625Sf c3625Sf = f37779b;
        return (c3625Sf == null || !c3625Sf.m19636d()) ? mo20255a.mo19150k(context) : mo20255a.mo19113C(context);
    }

    public static void deleteCacheDirectories(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        m24159a(mo20255a.mo19154m(context));
        m24159a(mo20255a.mo19113C(context));
    }

    public static synchronized boolean deleteFile(C3565P8 c3565p8) {
        synchronized (IronSourceStorageUtils.class) {
            if (!c3565p8.exists()) {
                return false;
            }
            return c3565p8.delete();
        }
    }

    public static void deleteFilesDirectories(Context context) {
        InterfaceC3528N7 mo20255a = C4957dc.m21521o0().mo20255a();
        m24159a(mo20255a.mo19142g(context));
        m24159a(mo20255a.mo19150k(context));
    }

    public static synchronized boolean deleteFolder(String str) {
        boolean z;
        synchronized (IronSourceStorageUtils.class) {
            File file = new File(str);
            if (deleteFolderContentRecursive(file)) {
                z = file.delete();
            }
        }
        return z;
    }

    public static boolean deleteFolderContentRecursive(File file) {
        File[] listFiles = file.listFiles();
        boolean z = true;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    z &= deleteFolderContentRecursive(file2);
                }
                if (!file2.delete()) {
                    z = false;
                }
            }
        }
        return z;
    }

    public static void ensurePathSafety(File file, String str) throws Exception {
        C3625Sf c3625Sf = f37779b;
        if (c3625Sf == null || !c3625Sf.m19637e()) {
            String canonicalPath = new File(str).getCanonicalPath();
            String canonicalPath2 = file.getCanonicalPath();
            if (!canonicalPath2.startsWith(canonicalPath)) {
                throw new Exception(C5126m4.c.f35813u.concat(canonicalPath2));
            }
        }
    }

    public static String getCachedFilesMap(String str, String str2) {
        JSONObject buildFilesMap = buildFilesMap(str, str2);
        try {
            buildFilesMap.put("path", str2);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return buildFilesMap.toString();
    }

    public static String getDiskCacheDirPath(Context context) {
        File m24161b;
        if (!m24160a() || !SDKUtils.isExternalStorageAvailable() || (m24161b = m24161b(context)) == null || !m24161b.canWrite()) {
            return m24163c(context).getPath();
        }
        f37780c = true;
        return m24161b.getPath();
    }

    public static ArrayList<C3565P8> getFilesInFolderRecursive(C3565P8 c3565p8) {
        if (c3565p8 == null || !c3565p8.isDirectory()) {
            return new ArrayList<>();
        }
        ArrayList<C3565P8> arrayList = new ArrayList<>();
        File[] listFiles = c3565p8.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                C3565P8 c3565p82 = new C3565P8(file.getPath());
                if (c3565p82.isDirectory()) {
                    arrayList.addAll(getFilesInFolderRecursive(c3565p82));
                }
                if (c3565p82.isFile()) {
                    arrayList.add(c3565p82);
                }
            }
        }
        return arrayList;
    }

    public static String getNetworkStorageDir(Context context) {
        File m24162b = m24162b(new File(getDiskCacheDirPath(context)));
        if (!m24162b.exists()) {
            m24162b.mkdir();
        }
        return m24162b.getPath();
    }

    public static long getTotalSizeOfDir(C3565P8 c3565p8) {
        long totalSizeOfDir;
        long j = 0;
        if (c3565p8 != null && c3565p8.isDirectory()) {
            File[] listFiles = c3565p8.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file : listFiles) {
                C3565P8 c3565p82 = new C3565P8(file.getPath());
                if (c3565p82.isFile()) {
                    totalSizeOfDir = c3565p82.length();
                } else if (c3565p82.isDirectory()) {
                    totalSizeOfDir = getTotalSizeOfDir(c3565p82);
                }
                j = totalSizeOfDir + j;
            }
        }
        return j;
    }

    public static void initializeCacheDirectory(Context context, C3625Sf c3625Sf) {
        f37779b = c3625Sf;
        m24158a(context);
    }

    public static boolean isPathExist(String str, String str2) {
        return new File(str, str2).exists();
    }

    public static boolean isUxt() {
        return f37780c;
    }

    public static String makeDir(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file.getPath();
        }
        return null;
    }

    public static String readFile(C3565P8 c3565p8) throws Exception {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(c3565p8));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(readLine);
            sb.append('\n');
        }
    }

    public static boolean renameFile(String str, String str2) throws Exception {
        File file = new File(str);
        File file2 = new File(str2);
        File parentFile = file2.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            return file.renameTo(file2);
        }
        return false;
    }

    public static int saveFile(byte[] bArr, String str) throws Exception {
        File file = new File(str);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            return 0;
        }
        FileOutputStream fileOutputStreamCtor = IronSourceFilesBridge.fileOutputStreamCtor(file);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            byte[] bArr2 = new byte[102400];
            int i = 0;
            while (true) {
                int read = byteArrayInputStream.read(bArr2);
                if (read == -1) {
                    return i;
                }
                fileOutputStreamCtor.write(bArr2, 0, read);
                i += read;
            }
        } finally {
            fileOutputStreamCtor.close();
            byteArrayInputStream.close();
        }
    }

    /* renamed from: a */
    private static void m24159a(File file) {
        if (file != null) {
            deleteFolder(m24162b(file).getPath());
        }
    }

    /* renamed from: b */
    private static File m24162b(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append(file.getAbsolutePath());
        String str = File.separator;
        return new File(GD0.m2530l(str, f37778a, sb, str));
    }

    /* renamed from: c */
    private static Object m24164c(File file) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        JSONArray jSONArray = new JSONArray();
        try {
            if (file.isFile()) {
                jSONArray.put(file.getName());
                return jSONArray;
            }
            for (File file2 : file.listFiles()) {
                if (file2.isDirectory()) {
                    jsonObjectInit.put(file2.getName(), m24164c(file2));
                } else {
                    jSONArray.put(file2.getName());
                    jsonObjectInit.put(FileUploadManager.f38898i, jSONArray);
                }
            }
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }

    /* renamed from: a */
    private static boolean m24160a() {
        C3625Sf c3625Sf;
        return Build.VERSION.SDK_INT > 29 && (c3625Sf = f37779b) != null && c3625Sf.m19633a();
    }
}
