package p000;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;

/* renamed from: ek0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0 implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f44363a;

    /* renamed from: b */
    public final /* synthetic */ View f44364b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC0822MF f44365c;

    public /* synthetic */ AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0(AbstractC0822MF abstractC0822MF, View view, int i) {
        this.f44363a = i;
        this.f44365c = abstractC0822MF;
        this.f44364b = view;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        switch (this.f44363a) {
            case 0:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) this.f44365c;
                if (z && hideBottomViewOnScrollBehavior.f26950j == 1) {
                    hideBottomViewOnScrollBehavior.m16375s(this.f44364b);
                    break;
                }
                break;
            default:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) this.f44365c;
                if (z && hideViewOnScrollBehavior.f26961j == 1) {
                    hideViewOnScrollBehavior.m16377t(this.f44364b);
                    break;
                }
                break;
        }
    }
}
