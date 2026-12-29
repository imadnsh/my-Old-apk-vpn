package p000;

import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: lF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7595lF {
    /* renamed from: a */
    public static Handler m32165a(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* renamed from: b */
    public static Handler m32166b(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* renamed from: c */
    public static Bitmap m32167c(Picture picture) {
        return Bitmap.createBitmap(picture);
    }

    /* renamed from: d */
    public static List m32168d(DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    /* renamed from: e */
    public static String[] m32169e(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* renamed from: f */
    public static long m32170f(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    /* renamed from: g */
    public static Executor m32171g(Context context) {
        return context.getMainExecutor();
    }

    /* renamed from: h */
    public static int m32172h(Object obj) {
        return ((Icon) obj).getResId();
    }

    /* renamed from: i */
    public static String m32173i(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    /* renamed from: j */
    public static int m32174j(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    /* renamed from: k */
    public static int m32175k(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    /* renamed from: l */
    public static int m32176l(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    /* renamed from: m */
    public static int m32177m(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    /* renamed from: n */
    public static PrecomputedText.Params m32178n(C1634Yf c1634Yf) {
        return c1634Yf.getTextMetricsParams();
    }

    /* renamed from: o */
    public static int m32179o(Object obj) {
        return ((Icon) obj).getType();
    }

    /* renamed from: p */
    public static Uri m32180p(Object obj) {
        return ((Icon) obj).getUri();
    }

    /* renamed from: q */
    public static boolean m32181q(LocationManager locationManager) {
        return locationManager.isLocationEnabled();
    }

    /* renamed from: r */
    public static void m32182r(TextView textView, int i) {
        textView.setFirstBaselineToTopHeight(i);
    }

    /* renamed from: s */
    public static void m32183s(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    /* renamed from: t */
    public static boolean m32184t(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }
}
