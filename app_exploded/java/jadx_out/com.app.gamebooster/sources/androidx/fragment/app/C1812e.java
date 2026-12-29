package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import p000.AbstractC10379bz0;
import p000.C0694KP;
import p000.C0765LP;
import p000.C0832MP;
import p000.C10251bA2;
import p000.C8192tl;
import p000.XX1;

/* renamed from: androidx.fragment.app.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1812e extends XX1 {

    /* renamed from: c */
    public final C1811d f20985c;

    /* renamed from: d */
    public AnimatorSet f20986d;

    public C1812e(C1811d c1811d) {
        this.f20985c = c1811d;
    }

    @Override // p000.XX1
    /* renamed from: b */
    public final void mo8222b(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        AnimatorSet animatorSet = this.f20986d;
        C1811d c1811d = this.f20985c;
        if (animatorSet == null) {
            c1811d.f20987a.m9795c(this);
            return;
        }
        C1806E c1806e = c1811d.f20987a;
        if (c1806e.f20954g) {
            C0832MP.f9318a.m4718a(animatorSet);
        } else {
            animatorSet.end();
        }
        if (AbstractC1831x.m9841M(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(c1806e);
            sb.append(" has been canceled");
            sb.append(c1806e.f20954g ? " with seeking." : ".");
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    @Override // p000.XX1
    /* renamed from: c */
    public final void mo8223c(ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        C1806E c1806e = this.f20985c.f20987a;
        AnimatorSet animatorSet = this.f20986d;
        if (animatorSet == null) {
            c1806e.m9795c(this);
            return;
        }
        animatorSet.start();
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Animator from operation " + c1806e + " has started.");
        }
    }

    @Override // p000.XX1
    /* renamed from: d */
    public final void mo8224d(C8192tl c8192tl, ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(viewGroup, "container");
        C1806E c1806e = this.f20985c.f20987a;
        AnimatorSet animatorSet = this.f20986d;
        if (animatorSet == null) {
            c1806e.m9795c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !c1806e.f20950c.mTransitioning) {
            return;
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + c1806e);
        }
        long m4335a = C0765LP.f8678a.m4335a(animatorSet);
        long j = (long) (c8192tl.f57970c * m4335a);
        if (j == 0) {
            j = 1;
        }
        if (j == m4335a) {
            j = m4335a - 1;
        }
        if (AbstractC1831x.m9841M(2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + c1806e);
        }
        C0832MP.f9318a.m4719b(animatorSet, j);
    }

    @Override // p000.XX1
    /* renamed from: e */
    public final void mo8225e(ViewGroup viewGroup) {
        C1812e c1812e;
        AbstractC10379bz0.m10865q(viewGroup, "container");
        C1811d c1811d = this.f20985c;
        if (c1811d.m9812a()) {
            return;
        }
        Context context = viewGroup.getContext();
        AbstractC10379bz0.m10864p(context, "context");
        C10251bA2 m9811b = c1811d.m9811b(context);
        this.f20986d = m9811b != null ? (AnimatorSet) m9811b.f21692b : null;
        C1806E c1806e = c1811d.f20987a;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1806e.f20950c;
        boolean z = c1806e.f20948a == 3;
        View view = abstractComponentCallbacksC1822o.mView;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.f20986d;
        if (animatorSet != null) {
            c1812e = this;
            animatorSet.addListener(new C0694KP(viewGroup, view, z, c1806e, c1812e));
        } else {
            c1812e = this;
        }
        AnimatorSet animatorSet2 = c1812e.f20986d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
