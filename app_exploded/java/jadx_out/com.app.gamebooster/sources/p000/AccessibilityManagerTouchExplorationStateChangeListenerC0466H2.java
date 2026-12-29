package p000;

import android.view.accessibility.AccessibilityManager;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;

/* renamed from: H2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AccessibilityManagerTouchExplorationStateChangeListenerC0466H2 implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ AccessibilityInfoModule f5435a;

    public AccessibilityManagerTouchExplorationStateChangeListenerC0466H2(AccessibilityInfoModule accessibilityInfoModule) {
        this.f5435a = accessibilityInfoModule;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.f5435a.updateAndSendTouchExplorationChangeEvent(z);
    }
}
