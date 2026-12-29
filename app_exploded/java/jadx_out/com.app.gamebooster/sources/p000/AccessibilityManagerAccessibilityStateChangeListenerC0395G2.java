package p000;

import android.view.accessibility.AccessibilityManager;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;

/* renamed from: G2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AccessibilityManagerAccessibilityStateChangeListenerC0395G2 implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ AccessibilityInfoModule f4738a;

    public AccessibilityManagerAccessibilityStateChangeListenerC0395G2(AccessibilityInfoModule accessibilityInfoModule) {
        this.f4738a = accessibilityInfoModule;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.f4738a.updateAndSendAccessibilityServiceChangeEvent(z);
    }
}
