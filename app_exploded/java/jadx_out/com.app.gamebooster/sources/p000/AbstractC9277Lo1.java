package p000;

import android.content.pm.ApkChecksum;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.fonts.Font;
import android.os.VibratorManager;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewGroup;
import android.window.SplashScreenView;
import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: Lo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract /* synthetic */ class AbstractC9277Lo1 {
    /* renamed from: C */
    public static /* bridge */ /* synthetic */ boolean m4518C(View view) {
        return view instanceof SplashScreenView;
    }

    /* renamed from: e */
    public static /* bridge */ /* synthetic */ ApkChecksum m4524e(Object obj) {
        return (ApkChecksum) obj;
    }

    /* renamed from: h */
    public static /* synthetic */ Font.Builder m4527h(Font font) {
        return new Font.Builder(font);
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ VibratorManager m4531l(Object obj) {
        return (VibratorManager) obj;
    }

    /* renamed from: o */
    public static /* synthetic */ ScrollCaptureTarget m4534o(AndroidComposeView androidComposeView, Rect rect, Point point, ScrollCaptureCallback scrollCaptureCallback) {
        return new ScrollCaptureTarget(androidComposeView, rect, point, scrollCaptureCallback);
    }

    /* renamed from: s */
    public static /* bridge */ /* synthetic */ SplashScreenView m4538s(View view) {
        return (SplashScreenView) view;
    }

    /* renamed from: t */
    public static /* bridge */ /* synthetic */ SplashScreenView m4539t(ViewGroup viewGroup) {
        return (SplashScreenView) viewGroup;
    }
}
