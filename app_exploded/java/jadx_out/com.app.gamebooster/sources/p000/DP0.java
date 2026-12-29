package p000;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DP0 implements AccessibilityManager$AccessibilityServicesStateChangeListener {

    /* renamed from: a */
    public final C9433Ol1 f2657a = AbstractC11621je0.m31648I(Boolean.FALSE);

    public DP0(FP0 fp0) {
    }

    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.f2657a.setValue(Boolean.valueOf(FP0.m2274b(accessibilityManager)));
    }
}
