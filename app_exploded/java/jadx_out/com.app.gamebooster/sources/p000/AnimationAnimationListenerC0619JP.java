package p000;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1806E;
import androidx.fragment.app.C1810c;

/* renamed from: JP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AnimationAnimationListenerC0619JP implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ C1806E f7095a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f7096b;

    /* renamed from: c */
    public final /* synthetic */ View f7097c;

    /* renamed from: d */
    public final /* synthetic */ C1810c f7098d;

    public AnimationAnimationListenerC0619JP(C1806E c1806e, ViewGroup viewGroup, View view, C1810c c1810c) {
        this.f7095a = c1806e;
        this.f7096b = viewGroup;
        this.f7097c = view;
        this.f7098d = c1810c;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
        ViewGroup viewGroup = this.f7096b;
        viewGroup.post(new RunnableC0400G7(viewGroup, this.f7097c, this.f7098d, 11));
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f7095a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f7095a + " has reached onAnimationStart.");
        }
    }
}
