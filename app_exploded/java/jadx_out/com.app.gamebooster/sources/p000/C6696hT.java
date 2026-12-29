package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import java.lang.ref.WeakReference;

/* renamed from: hT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6696hT {

    /* renamed from: a */
    public static final C6696hT f46304a = new C6696hT();

    /* renamed from: b */
    public static final int f46305b;

    static {
        C11493ip2.f49568a.getClass();
        f46305b = C11493ip2.m31334a(24);
    }

    private C6696hT() {
    }

    /* renamed from: a */
    public static String m30065a(Context context) {
        AbstractC10379bz0.m10865q(context, "appContext");
        try {
            Object systemService = context.getSystemService("phone");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            String networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
            if ("".equals(networkOperatorName)) {
                return null;
            }
            return networkOperatorName;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static Integer m30066b(Context context) {
        AbstractC10379bz0.m10865q(context, "appContext");
        Object systemService = context.getSystemService("connectivity");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return null;
        }
        int type = activeNetworkInfo.getType();
        return (type == 1 || type == 9) ? 0 : 1;
    }

    /* renamed from: c */
    public static boolean m30067c(WeakReference weakReference) {
        View view;
        boolean isVisible;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Rect rect = new Rect();
        if (weakReference.get() != null) {
            Object obj = weakReference.get();
            AbstractC10379bz0.m10862n(obj);
            Window window = ((Activity) obj).getWindow();
            view = window.getDecorView();
            view.getWindowVisibleDisplayFrame(rect);
            window.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            view = null;
        }
        if (view == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 30) {
            return displayMetrics.heightPixels - rect.bottom > f46305b;
        }
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return false;
        }
        isVisible = rootWindowInsets.isVisible(8);
        return isVisible;
    }
}
