package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1806E;
import androidx.fragment.app.C1812e;

/* renamed from: KP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0694KP extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f7894a;

    /* renamed from: b */
    public final /* synthetic */ View f7895b;

    /* renamed from: c */
    public final /* synthetic */ boolean f7896c;

    /* renamed from: d */
    public final /* synthetic */ C1806E f7897d;

    /* renamed from: e */
    public final /* synthetic */ C1812e f7898e;

    public C0694KP(ViewGroup viewGroup, View view, boolean z, C1806E c1806e, C1812e c1812e) {
        this.f7894a = viewGroup;
        this.f7895b = view;
        this.f7896c = z;
        this.f7897d = c1806e;
        this.f7898e = c1812e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC10379bz0.m10865q(animator, "anim");
        ViewGroup viewGroup = this.f7894a;
        View view = this.f7895b;
        viewGroup.endViewTransition(view);
        boolean z = this.f7896c;
        C1806E c1806e = this.f7897d;
        if (z || c1806e.f20948a == 3) {
            int i = c1806e.f20948a;
            AbstractC10379bz0.m10864p(view, "viewToAnimate");
            AbstractC9327Mm1.m4794a(i, view, viewGroup);
        }
        C1812e c1812e = this.f7898e;
        c1812e.f20985c.f20987a.m9795c(c1812e);
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Animator from operation " + c1806e + " has ended.");
        }
    }
}
