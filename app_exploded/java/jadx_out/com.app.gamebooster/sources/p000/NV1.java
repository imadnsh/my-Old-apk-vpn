package p000;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NV1 extends Lp2 {

    /* renamed from: J */
    public static final DecelerateInterpolator f10198J = new DecelerateInterpolator();

    /* renamed from: K */
    public static final AccelerateInterpolator f10199K = new AccelerateInterpolator();

    /* renamed from: L */
    public static final KV1 f10200L = new KV1(0);

    /* renamed from: M */
    public static final KV1 f10201M = new KV1(1);

    /* renamed from: N */
    public static final LV1 f10202N = new LV1(0);

    /* renamed from: O */
    public static final KV1 f10203O = new KV1(2);

    /* renamed from: P */
    public static final KV1 f10204P = new KV1(3);

    /* renamed from: Q */
    public static final LV1 f10205Q = new LV1(1);

    /* renamed from: I */
    public final MV1 f10206I;

    public NV1(int i) {
        LV1 lv1 = f10205Q;
        this.f10206I = lv1;
        if (i == 3) {
            this.f10206I = f10200L;
        } else if (i == 5) {
            this.f10206I = f10203O;
        } else if (i == 48) {
            this.f10206I = f10202N;
        } else if (i == 80) {
            this.f10206I = lv1;
        } else if (i == 8388611) {
            this.f10206I = f10201M;
        } else {
            if (i != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.f10206I = f10204P;
        }
        C13996y80 c13996y80 = new C13996y80(2);
        c13996y80.f60941b = i;
        this.f22689w = c13996y80;
    }

    @Override // p000.Lp2
    /* renamed from: Q */
    public final ObjectAnimator mo3424Q(ViewGroup viewGroup, View view, C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        if (c12275ne22 == null) {
            return null;
        }
        int[] iArr = (int[]) c12275ne22.f53354a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return AbstractC10379bz0.m10873y(view, c12275ne22, iArr[0], iArr[1], this.f10206I.mo4139f(viewGroup, view), this.f10206I.mo4064d(viewGroup, view), translationX, translationY, f10198J, this);
    }

    @Override // p000.Lp2
    /* renamed from: R */
    public final ObjectAnimator mo3425R(ViewGroup viewGroup, View view, C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        if (c12275ne2 == null) {
            return null;
        }
        int[] iArr = (int[]) c12275ne2.f53354a.get("android:slide:screenPosition");
        return AbstractC10379bz0.m10873y(view, c12275ne2, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f10206I.mo4139f(viewGroup, view), this.f10206I.mo4064d(viewGroup, view), f10199K, this);
    }

    @Override // p000.Lp2, p000.AbstractC10481ce2
    /* renamed from: d */
    public final void mo4551d(C12275ne2 c12275ne2) {
        Lp2.m4549O(c12275ne2);
        int[] iArr = new int[2];
        c12275ne2.f53355b.getLocationOnScreen(iArr);
        c12275ne2.f53354a.put("android:slide:screenPosition", iArr);
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: g */
    public final void mo3427g(C12275ne2 c12275ne2) {
        Lp2.m4549O(c12275ne2);
        int[] iArr = new int[2];
        c12275ne2.f53355b.getLocationOnScreen(iArr);
        c12275ne2.f53354a.put("android:slide:screenPosition", iArr);
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: u */
    public final boolean mo3428u() {
        return true;
    }
}
