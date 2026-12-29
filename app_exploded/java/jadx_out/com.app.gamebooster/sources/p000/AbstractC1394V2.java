package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import androidx.media3.common.PlaybackException;

/* renamed from: V2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1394V2 {
    /* renamed from: a */
    public static PackageInfo m7552a(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }

    /* renamed from: b */
    public static Object m7553b(Bundle bundle, String str, Class cls) {
        return bundle.getParcelable(str, cls);
    }

    /* renamed from: c */
    public static String m7554c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    /* renamed from: d */
    public static boolean m7555d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    /* renamed from: e */
    public static final void m7556e(C13943xq1 c13943xq1, C8450xe c8450xe) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (c8450xe == null || (findOnBackInvokedDispatcher = c13943xq1.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(PlaybackException.CUSTOM_ERROR_CODE_BASE, c8450xe);
    }

    /* renamed from: f */
    public static final void m7557f(C13943xq1 c13943xq1, C8450xe c8450xe) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (c8450xe == null || (findOnBackInvokedDispatcher = c13943xq1.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(c8450xe);
    }
}
