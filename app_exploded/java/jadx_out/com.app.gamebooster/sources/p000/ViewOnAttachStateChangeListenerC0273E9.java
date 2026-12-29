package p000;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.WeakHashMap;

/* renamed from: E9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnAttachStateChangeListenerC0273E9 implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f3161a;

    /* renamed from: b */
    public final /* synthetic */ Object f3162b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0273E9(Object obj, int i) {
        this.f3161a = i;
        this.f3162b = obj;
    }

    /* renamed from: a */
    private final void m1793a(View view) {
    }

    /* renamed from: b */
    private final void m1794b(View view) {
    }

    /* renamed from: c */
    private final void m1795c(View view) {
    }

    /* renamed from: d */
    private final void m1796d(View view) {
    }

    /* renamed from: e */
    private final void m1797e(View view) {
    }

    /* renamed from: f */
    private final void m1798f(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.f3161a;
        Object obj = this.f3162b;
        switch (i) {
            case 0:
                C0337F9 c0337f9 = (C0337F9) obj;
                Context context = view.getContext();
                if (!c0337f9.f4053d) {
                    context.getApplicationContext().registerComponentCallbacks(c0337f9.f4054e);
                    c0337f9.f4053d = true;
                    break;
                }
                break;
            case 2:
                Q00 q00 = (Q00) obj;
                AccessibilityManager accessibilityManager = q00.f12141t;
                if (q00.f12142u != null && accessibilityManager != null && q00.isAttachedToWindow()) {
                    accessibilityManager.addTouchExplorationStateChangeListener(q00.f12142u);
                    break;
                }
                break;
            case 3:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12302nn2.m32815c(view2);
                break;
            case 6:
                AbstractC10379bz0.m10865q(view, "v");
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        AccessibilityManager accessibilityManager2;
        AccessibilityManager accessibilityManager3;
        switch (this.f3161a) {
            case 0:
                C0337F9 c0337f9 = (C0337F9) this.f3162b;
                Context context = view.getContext();
                if (c0337f9.f4053d) {
                    context.getApplicationContext().unregisterComponentCallbacks(c0337f9.f4054e);
                    c0337f9.f4053d = false;
                    break;
                }
                break;
            case 1:
                ViewOnKeyListenerC0995Ou viewOnKeyListenerC0995Ou = (ViewOnKeyListenerC0995Ou) this.f3162b;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC0995Ou.f11234y;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC0995Ou.f11234y = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC0995Ou.f11234y.removeGlobalOnLayoutListener(viewOnKeyListenerC0995Ou.f11219j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                Q00 q00 = (Q00) this.f3162b;
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = q00.f12142u;
                if (touchExplorationStateChangeListener != null && (accessibilityManager = q00.f12141t) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                    break;
                }
                break;
            case 3:
                break;
            case 4:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) this.f3162b;
                AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0 accessibilityManagerTouchExplorationStateChangeListenerC10824ek0 = hideBottomViewOnScrollBehavior.f26948h;
                if (accessibilityManagerTouchExplorationStateChangeListenerC10824ek0 != null && (accessibilityManager2 = hideBottomViewOnScrollBehavior.f26947g) != null) {
                    accessibilityManager2.removeTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC10824ek0);
                    hideBottomViewOnScrollBehavior.f26948h = null;
                    break;
                }
                break;
            case 5:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) this.f3162b;
                AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0 accessibilityManagerTouchExplorationStateChangeListenerC10824ek02 = hideViewOnScrollBehavior.f26954c;
                if (accessibilityManagerTouchExplorationStateChangeListenerC10824ek02 != null && (accessibilityManager3 = hideViewOnScrollBehavior.f26953b) != null) {
                    accessibilityManager3.removeTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC10824ek02);
                    hideViewOnScrollBehavior.f26954c = null;
                    break;
                }
                break;
            case 6:
                AbstractC10379bz0.m10865q(view, "v");
                ((ObjectAnimator) this.f3162b).cancel();
                view.removeOnAttachStateChangeListener(this);
                break;
            case 7:
                EZ1 ez1 = (EZ1) this.f3162b;
                ViewTreeObserver viewTreeObserver2 = ez1.f3485p;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        ez1.f3485p = view.getViewTreeObserver();
                    }
                    ez1.f3485p.removeGlobalOnLayoutListener(ez1.f3479j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((C14217zZ1) this.f3162b).mo8854c(null);
                break;
        }
    }
}
