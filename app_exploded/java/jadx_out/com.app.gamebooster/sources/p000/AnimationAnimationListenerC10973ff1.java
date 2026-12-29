package p000;

import android.view.View;
import android.view.animation.Animation;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import java.lang.ref.WeakReference;

/* renamed from: ff1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AnimationAnimationListenerC10973ff1 implements Animation.AnimationListener {

    /* renamed from: a */
    public final WeakReference f45097a;

    /* renamed from: b */
    public boolean f45098b;

    public AnimationAnimationListenerC10973ff1(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.f45097a = new WeakReference(view);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
        View view = (View) this.f45097a.get();
        if (view == null || !this.f45098b) {
            return;
        }
        view.setLayerType(0, null);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
        View view = (View) this.f45097a.get();
        if (view != null && view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f45098b = true;
            view.setLayerType(2, null);
        }
    }
}
