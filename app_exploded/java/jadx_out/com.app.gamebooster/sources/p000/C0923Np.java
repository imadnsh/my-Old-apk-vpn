package p000;

import android.animation.ValueAnimator;
import android.widget.TextView;
import androidx.recyclerview.widget.C1892d;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: Np */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0923Np implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f10451a;

    /* renamed from: b */
    public final /* synthetic */ Object f10452b;

    public /* synthetic */ C0923Np(Object obj, int i) {
        this.f10451a = i;
        this.f10452b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f10451a) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RW0 rw0 = ((BottomSheetBehavior) this.f10452b).f27014j;
                if (rw0 != null) {
                    PW0 pw0 = rw0.f13172b;
                    if (pw0.f11621i != floatValue) {
                        pw0.f11621i = floatValue;
                        rw0.f13176f = true;
                        rw0.f13177g = true;
                        rw0.invalidateSelf();
                        break;
                    }
                }
                break;
            case 1:
                int floatValue2 = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C1892d c1892d = (C1892d) this.f10452b;
                c1892d.f21385c.setAlpha(floatValue2);
                c1892d.f21386d.setAlpha(floatValue2);
                c1892d.f21401s.invalidate();
                break;
            case 2:
                ((TextInputLayout) this.f10452b).f27244w0.m33120m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) this.f10452b;
                textView.setScaleX(floatValue3);
                textView.setScaleY(floatValue3);
                break;
        }
    }
}
