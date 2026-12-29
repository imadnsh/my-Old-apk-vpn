package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* renamed from: Bf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0109Bf extends SeekBar {

    /* renamed from: a */
    public final C0176Cf f1195a;

    public C0109Bf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969802);
        R92.m6255a(this, getContext());
        C0176Cf c0176Cf = new C0176Cf(this);
        this.f1195a = c0176Cf;
        c0176Cf.mo1272H(attributeSet, 2130969802);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0176Cf c0176Cf = this.f1195a;
        C0109Bf c0109Bf = c0176Cf.f2112e;
        Drawable drawable = c0176Cf.f2113f;
        if (drawable != null && drawable.isStateful() && drawable.setState(c0109Bf.getDrawableState())) {
            c0109Bf.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1195a.f2113f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f1195a.m1274U(canvas);
    }
}
