package p000;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.ext.SdkExtensions;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;

/* renamed from: U2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1331U2 {
    /* renamed from: a */
    public static Icon m7214a(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    /* renamed from: b */
    public static String m7215b(Context context) {
        return context.getAttributionTag();
    }

    /* renamed from: c */
    public static void m7216c(int i) {
        SdkExtensions.getExtensionVersion(i);
    }

    /* renamed from: d */
    public static CharSequence m7217d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getStateDescription();
    }

    /* renamed from: e */
    public static Insets m7218e(DisplayCutout displayCutout) {
        return displayCutout.getWaterfallInsets();
    }

    /* renamed from: f */
    public static void m7219f(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }

    /* renamed from: g */
    public static void m7220g(Window window, boolean z) {
        window.setDecorFitsSystemWindows(z);
    }

    /* renamed from: h */
    public static void m7221h(View view) {
        view.setImportantForContentCapture(1);
    }

    /* renamed from: i */
    public static void m7222i(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    /* renamed from: j */
    public static void m7223j(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
        accessibilityNodeInfo.setStateDescription(charSequence);
    }
}
