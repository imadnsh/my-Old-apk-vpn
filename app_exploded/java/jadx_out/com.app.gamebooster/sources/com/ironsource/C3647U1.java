package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.U1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3647U1 {
    /* renamed from: a */
    public static boolean m19830a() {
        return true;
    }

    /* renamed from: b */
    public static String m19831b(Context context) {
        try {
            return m19827a(context).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return "";
        }
    }

    /* renamed from: c */
    public static String m19833c(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            return cacheDir.getPath();
        }
        return null;
    }

    /* renamed from: d */
    public static boolean m19836d(Context context, String str) {
        boolean z = false;
        int i = 0;
        z = false;
        z = false;
        if (!TextUtils.isEmpty(str)) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
                if (packageInfo.requestedPermissions != null) {
                    boolean z2 = false;
                    while (true) {
                        try {
                            String[] strArr = packageInfo.requestedPermissions;
                            if (i >= strArr.length || z2) {
                                break;
                            }
                            z2 = str.equals(strArr[i]);
                            i++;
                        } catch (Exception e) {
                            e = e;
                            z = z2;
                            C3327C4.m17884d().m17887a(e);
                            IronLog.INTERNAL.error(e.toString());
                            return z;
                        }
                    }
                    return z2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return z;
    }

    /* renamed from: e */
    public static String m19837e(Context context) {
        String str;
        try {
            str = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            str = null;
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* renamed from: f */
    public static long m19838f(Context context) {
        try {
            return m19827a(context).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return -1L;
        }
    }

    /* renamed from: g */
    public static String m19839g(Context context) {
        return context.getPackageName();
    }

    /* renamed from: a */
    public static int m19826a(Activity activity) {
        return activity.getRequestedOrientation();
    }

    /* renamed from: a */
    public static JSONObject m19829a(Context context, JSONArray jSONArray) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            int i = 0;
            if (jSONArray.length() == 0) {
                while (true) {
                    String[] strArr = packageInfo.requestedPermissions;
                    if (i >= strArr.length) {
                        break;
                    }
                    jsonObjectInit.put(strArr[i], (packageInfo.requestedPermissionsFlags[i] & 2) != 0 ? "Granted" : "Rejected");
                    i++;
                }
            } else {
                List asList = Arrays.asList(packageInfo.requestedPermissions);
                while (i < jSONArray.length()) {
                    String string = jSONArray.getString(i);
                    int indexOf = asList.indexOf(string);
                    if (indexOf != -1) {
                        jsonObjectInit.put(string, (packageInfo.requestedPermissionsFlags[indexOf] & 2) != 0 ? "Granted" : "Rejected");
                    } else {
                        jsonObjectInit.put(string, "notFoundInManifest");
                    }
                    i++;
                }
            }
            return jsonObjectInit;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }

    /* renamed from: c */
    public static boolean m19834c(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: b */
    public static String m19832b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* renamed from: d */
    public static long m19835d(Context context) {
        try {
            return m19827a(context).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return -1L;
        }
    }

    /* renamed from: a */
    public static PackageInfo m19827a(Context context) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(m19839g(context), 0);
    }

    /* renamed from: a */
    public static String m19828a(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || TextUtils.isEmpty(str)) {
                return null;
            }
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return null;
        }
    }
}
