package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import java.util.ArrayList;

/* renamed from: v3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8277v3 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f58816a;

    /* renamed from: b */
    public final /* synthetic */ Object f58817b;

    public /* synthetic */ C8277v3(Object obj, int i) {
        this.f58816a = i;
        this.f58817b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f58816a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f58817b;
                actionBarOverlayLayout.f20472w = null;
                actionBarOverlayLayout.f20459j = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f58816a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f58817b;
                actionBarOverlayLayout.f20472w = null;
                actionBarOverlayLayout.f20459j = false;
                break;
            case 1:
                C0568Ic c0568Ic = (C0568Ic) this.f58817b;
                ArrayList arrayList = new ArrayList(c0568Ic.f6487e);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ColorStateList colorStateList = ((IW0) arrayList.get(i)).f6430b.f8005o;
                    if (colorStateList != null) {
                        c0568Ic.setTintList(colorStateList);
                    }
                }
                break;
            case 2:
                C1102QX c1102qx = (C1102QX) this.f58817b;
                c1102qx.m6156q();
                c1102qx.f12522r.start();
                break;
            case 3:
                ((HideBottomViewOnScrollBehavior) this.f58817b).f26951k = null;
                break;
            case 4:
                ((HideViewOnScrollBehavior) this.f58817b).f26962k = null;
                break;
            case 5:
                AbstractC10379bz0.m10865q(animator, "animation");
                KT1 kt1 = (KT1) this.f58817b;
                kt1.f7968d = false;
                kt1.f7965a.m1506e();
                break;
            default:
                ((AbstractC10481ce2) this.f58817b).m11111m();
                animator.removeListener(this);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f58816a) {
            case 1:
                C0568Ic c0568Ic = (C0568Ic) this.f58817b;
                ArrayList arrayList = new ArrayList(c0568Ic.f6487e);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    KW0 kw0 = ((IW0) arrayList.get(i)).f6430b;
                    ColorStateList colorStateList = kw0.f8005o;
                    if (colorStateList != null) {
                        c0568Ic.setTint(colorStateList.getColorForState(kw0.f8009s, colorStateList.getDefaultColor()));
                    }
                }
                break;
            case 5:
                AbstractC10379bz0.m10865q(animator, "animation");
                ((KT1) this.f58817b).f7968d = true;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
