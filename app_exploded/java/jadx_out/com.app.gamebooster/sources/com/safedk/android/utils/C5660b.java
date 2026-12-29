package com.safedk.android.utils;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.adjust.sdk.Constants;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* renamed from: com.safedk.android.utils.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5660b {

    /* renamed from: a */
    public static List<String> f41133a = Arrays.asList(C5672n.f41225f, "java.util.List", "java.util.ArrayList", "java.util.Map", "java.util.HashMap", "org.json.JSONObject", "com.five_corp.ad.internal.cache", "com.five_corp.ad.internal.context", C5626m.f40487w, Constants.LONG);

    /* renamed from: b */
    private static final String f41134b = "DebugUtils";

    /* renamed from: a */
    private static void m26822a(String str, String str2, ViewGroup viewGroup, String str3) {
        try {
            int childCount = viewGroup.getChildCount();
            int length = (childCount + "").length();
            int i = 0;
            while (i < childCount) {
                View childAt = viewGroup.getChildAt(i);
                float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (Build.VERSION.SDK_INT >= 21) {
                    f = childAt.getZ();
                }
                String str4 = "type : " + childAt.getClass().getName() + ", viewId :" + Integer.toHexString(childAt.getId()) + ", address : " + BrandSafetyUtils.m25366a(childAt) + ", top/left/width/height : " + childAt.getTop() + "," + childAt.getLeft() + "," + childAt.getWidth() + "," + childAt.getHeight() + ",z-order : " + f;
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                i++;
                sb.append(String.format(str2 + " " + ("|— %0" + length + "d/%0" + length + "d %s"), Integer.valueOf(i), Integer.valueOf(childCount), str4));
                String sb2 = sb.toString();
                if (childAt instanceof SurfaceView) {
                    SurfaceView surfaceView = (SurfaceView) childAt;
                    sb2 = sb2 + ", surfaceView Holder : " + surfaceView.getHolder();
                    if (surfaceView.getHolder() != null) {
                        sb2 = sb2 + ", surfaceView Holder Surface object : " + surfaceView.getHolder().getSurface();
                    }
                }
                Logger.m26788d(str, sb2);
                if (childAt instanceof ViewGroup) {
                    m26822a(str, str2, (ViewGroup) childAt, str3 + "  ");
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f41134b, "Exception in printViewHierarchy", th);
        }
    }

    /* renamed from: a */
    private static void m26818a(View view, String str, String str2) {
        try {
            Logger.m26788d(str, str2, " getViewDetails started, View type is ", view.getClass().getName(), ", Id=", Integer.toHexString(view.getId()));
            if (view.getParent() != null) {
                if (view.getParent() instanceof View) {
                    m26818a((View) view.getParent(), str, str2);
                } else {
                    Log.d(str, str2 + " getViewDetails parent is ViewParent, view : " + view.getId() + ", View type is " + view.getClass().getName());
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(str, str2, " Exception in getViewDetails", th);
        }
    }

    /* renamed from: a */
    private static void m26817a(Context context, String str) {
        File file = new File(context.getFilesDir() + "/" + str);
        if (file.exists()) {
            m26819a(file);
        } else {
            Logger.m26788d(f41134b, "listFiles directory does not exist : ", file);
        }
    }

    /* renamed from: a */
    private static void m26816a(Context context) {
        Logger.m26788d(f41134b, "listFilesInFilesDir started, dir : ", context.getFilesDir().getPath());
        m26819a(context.getFilesDir());
    }

    /* renamed from: b */
    private static void m26825b(Context context) {
        m26819a(context.getCacheDir());
    }

    /* renamed from: a */
    private static void m26819a(File file) {
        if (file != null) {
            if (file.isFile()) {
                Logger.m26788d(f41134b, "listFilesInDir file ", m26814a(file.length()), " ", file.getPath());
                return;
            }
            if (file.isDirectory()) {
                Logger.m26788d(f41134b, "listFilesInDir dir  ", file.getPath());
                for (File file2 : file.listFiles()) {
                    m26819a(file2);
                }
            }
        }
    }

    /* renamed from: a */
    private static String m26814a(long j) {
        if (j <= 0) {
            return "0 Bytes";
        }
        double d = j;
        int log10 = (int) (Math.log10(d) / Math.log10(1024.0d));
        return new DecimalFormat("#,##0.#").format(d / Math.pow(1024.0d, log10)) + " " + new String[]{"Bt", "kB", "MB", "GB", "TB"}[log10];
    }

    /* renamed from: a */
    private static void m26823a(String str, String str2, Object obj, int i, int i2) {
        String str3;
        if (obj == null) {
            return;
        }
        boolean z = true;
        try {
            if (obj.getClass() == null) {
                return;
            }
            if (i > i2) {
                Log.d(str, str2 + " reflectRecursively cannot go beyond level " + i2 + " current level is " + i);
                return;
            }
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            int length = declaredFields.length;
            int i3 = 0;
            while (i3 < length) {
                Field field = declaredFields[i3];
                field.setAccessible(z);
                Object obj2 = field.get(obj);
                if (m26827c(field.getType().getName())) {
                    str3 = obj2 != null ? obj2.toString() : "null";
                } else {
                    str3 = null;
                }
                String replace = new String(new char[i * 2]).replace(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "-");
                if (f41133a.contains(field.getType().getName())) {
                    Logger.m26788d(str, str2, " reflectRecursively level ", Integer.valueOf(i), replace, ", name : ", field.getName(), ", type : ", field.getType().getName(), ", value : ", str3);
                } else {
                    Logger.m26788d(str, str2, " reflectRecursively level ", Integer.valueOf(i), replace, ", name : ", field.getName(), ", type : ", field.getType().getName());
                }
                if (!field.getType().isPrimitive() && obj2 != null) {
                    m26823a(str, str2, obj2, i + 1, i2);
                }
                i3++;
                z = true;
            }
        } catch (Throwable th) {
            Logger.m26790e(str, str2, " reflectRecursively Exception, stopping", th);
        }
    }

    /* renamed from: c */
    private static boolean m26827c(String str) {
        Iterator<String> it = f41133a.iterator();
        while (it.hasNext()) {
            if (str.toLowerCase().startsWith(it.next().toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m26821a(String str, String str2) {
        String str3;
        Logger.m26788d(f41134b, "Copy File To External Storage: src is: ", str, " directory: ", str2);
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        sb.append(File.separator);
        if (str2 != null) {
            str3 = str2 + File.separator;
        } else {
            str3 = "";
        }
        sb.append(str3);
        String sb2 = sb.toString();
        Logger.m26788d(f41134b, "Copy File To External Storage: destination: ", sb2);
        String[] split = str.split("/");
        String str4 = sb2 + split[split.length - 1];
        Logger.m26788d(f41134b, "Copy File To External Storage: target = ", str4);
        Logger.m26788d(f41134b, "Copy File To External Storage: result = ", Boolean.valueOf(m26826b(str, str4)));
    }

    /* renamed from: b */
    private static boolean m26826b(String str, String str2) {
        int i;
        try {
            if (new File(str).exists()) {
                FileInputStream fileInputStream = new FileInputStream(str);
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                byte[] bArr = new byte[1444];
                i = 0;
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    i += read;
                    fileOutputStream.write(bArr, 0, read);
                }
                fileInputStream.close();
                fileOutputStream.close();
            } else {
                i = 0;
            }
            if (new File(str2).exists()) {
                Logger.m26788d(f41134b, "copyFile finished creating file ", str2, ", ", Integer.valueOf(i), " bytes written");
            } else {
                Logger.m26788d(f41134b, "copyFile failed to create file ", str2);
            }
            return true;
        } catch (Throwable th) {
            Logger.m26788d(f41134b, "Exception in copyFile : ", th.getMessage(), th);
            return false;
        }
    }

    /* renamed from: a */
    public static List<String> m26815a(String str) {
        File[] listFiles = new File(str).listFiles(new FileFilter() { // from class: com.safedk.android.utils.b.1

            /* renamed from: a */
            private final List<String> f41135a = Arrays.asList("jpeg", "jpg", "png", "bmp", "gif");

            @Override // java.io.FileFilter
            public boolean accept(File pathname) {
                String path = pathname.getPath();
                return this.f41135a.contains(path.substring(path.lastIndexOf(".") + 1));
            }
        });
        ArrayList arrayList = new ArrayList();
        if (listFiles != null && listFiles.length > 0) {
            for (File file : listFiles) {
                arrayList.add(file.getName());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:5|6)|8|9|(1:11)|(1:16)|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        com.safedk.android.utils.Logger.m26788d(com.safedk.android.utils.C5660b.f41134b, "Exception copying file :", r4.getMessage(), r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r14 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r15 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066 A[ORIG_RETURN, RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void m26820a(java.io.File r14, java.io.File r15) throws java.io.IOException {
        /*
            r0 = 2
            r1 = 1
            r2 = 0
            r3 = 3
            r4 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L1c
            r5.<init>(r14)     // Catch: java.io.FileNotFoundException -> L1c
            java.nio.channels.FileChannel r14 = r5.getChannel()     // Catch: java.io.FileNotFoundException -> L1c
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.io.FileNotFoundException -> L1a
            r5.<init>(r15)     // Catch: java.io.FileNotFoundException -> L1a
            java.nio.channels.FileChannel r15 = r5.getChannel()     // Catch: java.io.FileNotFoundException -> L1a
            goto L32
        L1a:
            r15 = move-exception
            goto L1e
        L1c:
            r15 = move-exception
            r14 = r4
        L1e:
            java.lang.String r5 = "DebugUtils"
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r7 = "Exception copying file :"
            r6[r2] = r7
            java.lang.String r7 = r15.getMessage()
            r6[r1] = r7
            r6[r0] = r15
            com.safedk.android.utils.Logger.m26788d(r5, r6)
            r15 = r4
        L32:
            r9 = 0
            long r11 = r14.size()     // Catch: java.lang.Throwable -> L48 java.lang.Throwable -> L4a
            r8 = r14
            r13 = r15
            r8.transferTo(r9, r11, r13)     // Catch: java.lang.Throwable -> L48 java.lang.Throwable -> L4a
            if (r14 == 0) goto L42
            r14.close()
        L42:
            if (r15 == 0) goto L66
        L44:
            r15.close()
            goto L66
        L48:
            r0 = move-exception
            goto L67
        L4a:
            r4 = move-exception
            java.lang.String r5 = "DebugUtils"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L48
            java.lang.String r6 = "Exception copying file :"
            r3[r2] = r6     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = r4.getMessage()     // Catch: java.lang.Throwable -> L48
            r3[r1] = r2     // Catch: java.lang.Throwable -> L48
            r3[r0] = r4     // Catch: java.lang.Throwable -> L48
            com.safedk.android.utils.Logger.m26788d(r5, r3)     // Catch: java.lang.Throwable -> L48
            if (r14 == 0) goto L63
            r14.close()
        L63:
            if (r15 == 0) goto L66
            goto L44
        L66:
            return
        L67:
            if (r14 == 0) goto L6c
            r14.close()
        L6c:
            if (r15 == 0) goto L71
            r15.close()
        L71:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.C5660b.m26820a(java.io.File, java.io.File):void");
    }

    /* renamed from: b */
    public static String m26824b(String str) {
        SafeDK.getInstance().m25140m();
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(str)));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
            }
        } catch (FileNotFoundException e) {
            Logger.m26790e(f41134b, "Exception reading file ", str, e);
        } catch (IOException e2) {
            Logger.m26790e(f41134b, "Exception reading file ", str, e2);
        }
        return sb.toString();
    }
}
