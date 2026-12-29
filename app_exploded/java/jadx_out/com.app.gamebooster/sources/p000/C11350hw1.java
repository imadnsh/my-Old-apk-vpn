package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: hw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11350hw1 extends TC1 {

    /* renamed from: a */
    public Bitmap f46710a;

    /* renamed from: b */
    public boolean f46711b;

    /* renamed from: c */
    public Paint f46712c;

    /* renamed from: d */
    public PorterDuffXfermode f46713d;

    /* renamed from: e */
    public int f46714e;

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        Paint paint = this.f46712c;
        super.dispatchDraw(canvas);
        if (this.f46711b) {
            View childAt = getChildAt(0);
            if (childAt != null) {
                childAt.setVisibility(0);
                Bitmap bitmap2 = this.f46710a;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                if (childAt.getMeasuredWidth() <= 0 || childAt.getMeasuredHeight() <= 0) {
                    bitmap = null;
                } else {
                    bitmap = Bitmap.createBitmap(childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    childAt.draw(new Canvas(bitmap));
                }
                this.f46710a = bitmap;
                childAt.setVisibility(4);
            }
            this.f46711b = false;
        }
        if (this.f46710a != null) {
            setLayerType(this.f46714e, paint);
            paint.setXfermode(this.f46713d);
            canvas.drawBitmap(this.f46710a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
            paint.setXfermode(null);
        }
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f46711b = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        View childAt;
        super.onDescendantInvalidated(view, view2);
        if (!this.f46711b && (childAt = getChildAt(0)) != null && childAt.equals(view)) {
            this.f46711b = true;
        }
        invalidate();
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.f46711b = true;
        }
    }

    public void setRenderingMode(String str) {
        this.f46714e = str.equals("software") ? 1 : 2;
    }
}
