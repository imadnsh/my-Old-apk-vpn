package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import p000.AbstractC10379bz0;
import p000.AnimationAnimationListenerC0619JP;
import p000.C10251bA2;
import p000.RunnableC10008Zc0;
import p000.XX1;

/* renamed from: androidx.fragment.app.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1810c extends XX1 {

    /* renamed from: c */
    public final C1811d f20981c;

    public C1810c(C1811d c1811d) {
        this.f20981c = c1811d;
    }

    @Override // p000.XX1
    /* renamed from: b */
    public final void mo8222b(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        C1811d c1811d = this.f20981c;
        C1806E c1806e = c1811d.f20987a;
        View view = c1806e.f20950c.mView;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        c1811d.f20987a.m9795c(this);
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Animation from operation " + c1806e + " has been cancelled.");
        }
    }

    @Override // p000.XX1
    /* renamed from: c */
    public final void mo8223c(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        C1811d c1811d = this.f20981c;
        C1806E c1806e = c1811d.f20987a;
        if (c1811d.m9812a()) {
            c1806e.m9795c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = c1806e.f20950c.mView;
        AbstractC10379bz0.m10864p(context, "context");
        C10251bA2 m9811b = c1811d.m9811b(context);
        if (m9811b == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Animation animation = (Animation) m9811b.f21691a;
        if (animation == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (c1806e.f20948a != 1) {
            view.startAnimation(animation);
            c1806e.m9795c(this);
            return;
        }
        viewGroup.startViewTransition(view);
        RunnableC10008Zc0 runnableC10008Zc0 = new RunnableC10008Zc0(animation, viewGroup, view);
        runnableC10008Zc0.setAnimationListener(new AnimationAnimationListenerC0619JP(c1806e, viewGroup, view, this));
        view.startAnimation(runnableC10008Zc0);
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Animation from operation " + c1806e + " has started.");
        }
    }
}
