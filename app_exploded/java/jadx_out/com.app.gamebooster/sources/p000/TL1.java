package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TL1 extends C8874Ec0 {

    /* renamed from: d */
    public WL1 f14661d;

    /* renamed from: e */
    public int f14662e;

    /* renamed from: f */
    public int f14663f;

    /* renamed from: g */
    public Matrix f14664g;

    /* renamed from: h */
    public final Matrix f14665h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TL1(Drawable drawable, WL1 wl1) {
        super(drawable);
        AbstractC10379bz0.m10865q(wl1, "scaleType");
        this.f14665h = new Matrix();
        this.f14661d = wl1;
    }

    @Override // p000.C8874Ec0, p000.Cd2
    /* renamed from: b */
    public final void mo1269b(Matrix matrix) {
        AbstractC10379bz0.m10865q(matrix, "transform");
        m1920t(matrix);
        Drawable drawable = this.f3524a;
        if (drawable != null && (this.f14662e != drawable.getIntrinsicWidth() || this.f14663f != drawable.getIntrinsicHeight())) {
            m6995v();
        }
        Matrix matrix2 = this.f14664g;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        Drawable drawable = this.f3524a;
        if (drawable != null && (this.f14662e != drawable.getIntrinsicWidth() || this.f14663f != drawable.getIntrinsicHeight())) {
            m6995v();
        }
        if (this.f14664g == null) {
            super.draw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.f14664g);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        AbstractC10379bz0.m10865q(rect, "bounds");
        m6995v();
    }

    @Override // p000.C8874Ec0
    /* renamed from: u */
    public final Drawable mo1921u(Drawable drawable) {
        Drawable mo1921u = super.mo1921u(drawable);
        m6995v();
        return mo1921u;
    }

    /* renamed from: v */
    public final void m6995v() {
        Drawable drawable = this.f3524a;
        if (drawable == null) {
            this.f14663f = 0;
            this.f14662e = 0;
            this.f14664g = null;
            return;
        }
        Rect bounds = getBounds();
        AbstractC10379bz0.m10864p(bounds, "getBounds(...)");
        int width = bounds.width();
        int height = bounds.height();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        this.f14662e = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.f14663f = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(bounds);
            this.f14664g = null;
            return;
        }
        if (intrinsicWidth == width && intrinsicHeight == height) {
            drawable.setBounds(bounds);
            this.f14664g = null;
        } else {
            if (this.f14661d == UL1.f15351m) {
                drawable.setBounds(bounds);
                this.f14664g = null;
                return;
            }
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            Matrix matrix = this.f14665h;
            matrix.reset();
            ((Uv2) this.f14661d).m7537K(matrix, bounds, intrinsicWidth, intrinsicHeight, 0.5f, 0.5f);
            this.f14664g = matrix;
        }
    }
}
