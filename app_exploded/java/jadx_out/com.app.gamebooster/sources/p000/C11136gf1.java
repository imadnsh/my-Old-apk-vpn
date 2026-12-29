package p000;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import java.lang.ref.WeakReference;

/* renamed from: gf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11136gf1 extends Animation {

    /* renamed from: a */
    public final float f45729a;

    /* renamed from: b */
    public final WeakReference f45730b;

    /* renamed from: c */
    public final float f45731c;

    public C11136gf1(View view, float f, float f2) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.f45729a = f;
        this.f45730b = new WeakReference(view);
        this.f45731c = f2 - f;
        setAnimationListener(new AnimationAnimationListenerC10973ff1(view));
        YM0[] ym0Arr = YM0.f18507a;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        AbstractC10379bz0.m10865q(transformation, "t");
        View view = (View) this.f45730b.get();
        if (view != null) {
            view.setAlpha((this.f45731c * f) + this.f45729a);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        return false;
    }
}
