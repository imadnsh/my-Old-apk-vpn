package p000;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* renamed from: y92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14001y92 extends AbstractC10481ce2 {
    @Override // p000.AbstractC10481ce2
    /* renamed from: d */
    public final void mo4551d(C12275ne2 c12275ne2) {
        View view = c12275ne2.f53355b;
        if (view instanceof TextView) {
            c12275ne2.f53354a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: g */
    public final void mo3427g(C12275ne2 c12275ne2) {
        View view = c12275ne2.f53355b;
        if (view instanceof TextView) {
            c12275ne2.f53354a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: k */
    public final Animator mo4552k(ViewGroup viewGroup, C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        if (c12275ne2 == null || c12275ne22 == null || !(c12275ne2.f53355b instanceof TextView)) {
            return null;
        }
        View view = c12275ne22.f53355b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap hashMap = c12275ne2.f53354a;
        HashMap hashMap2 = c12275ne22.f53354a;
        float floatValue = hashMap.get("android:textscale:scale") != null ? ((Float) hashMap.get("android:textscale:scale")).floatValue() : 1.0f;
        float floatValue2 = hashMap2.get("android:textscale:scale") != null ? ((Float) hashMap2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (floatValue == floatValue2) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, floatValue2);
        ofFloat.addUpdateListener(new C0923Np(textView, 3));
        return ofFloat;
    }
}
