package p000;

import android.view.accessibility.AccessibilityManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EP0 implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a */
    public final C9433Ol1 f3338a = AbstractC11621je0.m31648I(Boolean.FALSE);

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.f3338a.setValue(Boolean.valueOf(z));
    }
}
