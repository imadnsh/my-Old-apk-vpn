package p000;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* renamed from: Lb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0777Lb extends Animatable2.AnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ IW0 f8774a;

    public C0777Lb(IW0 iw0) {
        this.f8774a = iw0;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f8774a.f6430b.f8005o;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        KW0 kw0 = this.f8774a.f6430b;
        ColorStateList colorStateList = kw0.f8005o;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(kw0.f8009s, colorStateList.getDefaultColor()));
        }
    }
}
