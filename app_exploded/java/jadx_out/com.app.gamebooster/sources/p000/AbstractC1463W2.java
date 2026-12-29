package p000;

import android.app.Notification;
import android.view.accessibility.AccessibilityNodeInfo;

/* renamed from: W2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1463W2 {
    /* renamed from: a */
    public static int m7813a(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getChecked();
    }

    /* renamed from: b */
    public static int m7814b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getExpandedState();
    }

    /* renamed from: c */
    public static CharSequence m7815c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getSupplementalDescription();
    }

    /* renamed from: d */
    public static boolean m7816d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isFieldRequired();
    }

    /* renamed from: e */
    public static void m7817e(Notification.Builder builder) {
        builder.setShortCriticalText(null);
    }
}
