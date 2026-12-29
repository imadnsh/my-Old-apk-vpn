package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Ou0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9450Ou0 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f11236a;

    /* renamed from: b */
    public final /* synthetic */ TextView f11237b;

    /* renamed from: c */
    public final /* synthetic */ int f11238c;

    /* renamed from: d */
    public final /* synthetic */ TextView f11239d;

    /* renamed from: e */
    public final /* synthetic */ C9504Pu0 f11240e;

    public C9450Ou0(C9504Pu0 c9504Pu0, int i, TextView textView, int i2, TextView textView2) {
        this.f11240e = c9504Pu0;
        this.f11236a = i;
        this.f11237b = textView;
        this.f11238c = i2;
        this.f11239d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C1634Yf c1634Yf;
        int i = this.f11236a;
        C9504Pu0 c9504Pu0 = this.f11240e;
        c9504Pu0.f12016n = i;
        c9504Pu0.f12014l = null;
        TextView textView = this.f11237b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f11238c == 1 && (c1634Yf = c9504Pu0.f12020r) != null) {
                c1634Yf.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f11239d;
        if (textView2 != null) {
            textView2.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f11239d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }
}
