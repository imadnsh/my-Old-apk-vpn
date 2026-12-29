package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* renamed from: zf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8584zf extends RatingBar {

    /* renamed from: a */
    public final C9076Hw0 f61922a;

    public C8584zf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969740);
        R92.m6255a(this, getContext());
        C9076Hw0 c9076Hw0 = new C9076Hw0(this, 1);
        this.f61922a = c9076Hw0;
        c9076Hw0.mo1272H(attributeSet, 2130969740);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = (Bitmap) this.f61922a.f6091c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
