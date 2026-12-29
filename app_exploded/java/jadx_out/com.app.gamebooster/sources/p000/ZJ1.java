package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class ZJ1 extends Drawable implements PJ1, Bd2 {

    /* renamed from: a */
    public final Drawable f19163a;

    /* renamed from: b */
    public boolean f19164b = false;

    /* renamed from: c */
    public final Path f19165c = new Path();

    /* renamed from: d */
    public boolean f19166d = true;

    /* renamed from: e */
    public final Path f19167e = new Path();

    /* renamed from: f */
    public final float[] f19168f = new float[8];

    /* renamed from: g */
    public final float[] f19169g = new float[8];

    /* renamed from: h */
    public final RectF f19170h = new RectF();

    /* renamed from: i */
    public final RectF f19171i = new RectF();

    /* renamed from: j */
    public final RectF f19172j = new RectF();

    /* renamed from: k */
    public final RectF f19173k = new RectF();

    /* renamed from: l */
    public final Matrix f19174l = new Matrix();

    /* renamed from: m */
    public final Matrix f19175m = new Matrix();

    /* renamed from: n */
    public final Matrix f19176n = new Matrix();

    /* renamed from: o */
    public final Matrix f19177o = new Matrix();

    /* renamed from: p */
    public final Matrix f19178p = new Matrix();

    /* renamed from: q */
    public final Matrix f19179q = new Matrix();

    /* renamed from: r */
    public boolean f19180r = false;

    /* renamed from: s */
    public boolean f19181s = true;

    /* renamed from: t */
    public Cd2 f19182t;

    public ZJ1(Drawable drawable) {
        this.f19163a = drawable;
    }

    /* renamed from: a */
    public final void m8949a() {
        if (!this.f19181s) {
            return;
        }
        Path path = this.f19167e;
        path.reset();
        RectF rectF = this.f19170h;
        rectF.inset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        int i = 0;
        while (true) {
            float[] fArr = this.f19169g;
            int length = fArr.length;
            float[] fArr2 = this.f19168f;
            if (i >= length) {
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, fArr, direction);
                rectF.inset(-0.0f, -0.0f);
                Path path2 = this.f19165c;
                path2.reset();
                rectF.inset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                path2.addRoundRect(rectF, fArr2, direction);
                rectF.inset(-0.0f, -0.0f);
                path2.setFillType(Path.FillType.WINDING);
                this.f19181s = false;
                return;
            }
            fArr[i] = (fArr2[i] + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            i++;
        }
    }

    /* renamed from: b */
    public void mo6001b() {
        Cd2 cd2 = this.f19182t;
        Matrix matrix = this.f19176n;
        RectF rectF = this.f19170h;
        if (cd2 != null) {
            cd2.mo1269b(matrix);
            this.f19182t.mo1270o(rectF);
        } else {
            matrix.reset();
            rectF.set(getBounds());
        }
        Drawable drawable = this.f19163a;
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF2 = this.f19172j;
        rectF2.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intrinsicWidth, intrinsicHeight);
        Rect bounds = drawable.getBounds();
        RectF rectF3 = this.f19173k;
        rectF3.set(bounds);
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        Matrix matrix2 = this.f19174l;
        matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
        Matrix matrix3 = this.f19177o;
        boolean equals = matrix.equals(matrix3);
        Matrix matrix4 = this.f19175m;
        if (!equals || !matrix2.equals(matrix4)) {
            this.f19166d = true;
            matrix.invert(this.f19178p);
            Matrix matrix5 = this.f19179q;
            matrix5.set(matrix);
            matrix5.preConcat(matrix2);
            matrix3.set(matrix);
            matrix4.set(matrix2);
        }
        RectF rectF4 = this.f19171i;
        if (rectF.equals(rectF4)) {
            return;
        }
        this.f19181s = true;
        rectF4.set(rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public final void clearColorFilter() {
        this.f19163a.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        AbstractC12602pe0.m33331F();
        this.f19163a.draw(canvas);
        AbstractC12602pe0.m33331F();
    }

    @Override // p000.Bd2
    /* renamed from: f */
    public final void mo707f(Cd2 cd2) {
        this.f19182t = cd2;
    }

    @Override // p000.PJ1
    /* renamed from: g */
    public final void mo5597g() {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f19163a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f19163a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f19163a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f19163a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f19163a.getOpacity();
    }

    @Override // p000.PJ1
    /* renamed from: h */
    public final void mo5598h() {
    }

    @Override // p000.PJ1
    /* renamed from: i */
    public final void mo5599i() {
        Arrays.fill(this.f19168f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f19164b = false;
        this.f19181s = true;
        invalidateSelf();
    }

    @Override // p000.PJ1
    /* renamed from: k */
    public final void mo5600k(boolean z) {
        if (this.f19180r != z) {
            this.f19180r = z;
            invalidateSelf();
        }
    }

    @Override // p000.PJ1
    /* renamed from: m */
    public final void mo5601m() {
        this.f19181s = true;
        invalidateSelf();
    }

    /* renamed from: n */
    public void mo5602n() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f19163a.setBounds(rect);
    }

    @Override // p000.PJ1
    /* renamed from: r */
    public final void mo5603r() {
    }

    @Override // p000.PJ1
    /* renamed from: s */
    public final void mo5604s(float[] fArr) {
        float[] fArr2 = this.f19168f;
        if (fArr == null) {
            Arrays.fill(fArr2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            this.f19164b = false;
        } else {
            AbstractC8978Ga2.m2704l(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, fArr2, 0, 8);
            this.f19164b = false;
            for (int i = 0; i < 8; i++) {
                this.f19164b |= fArr[i] > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
        }
        this.f19181s = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f19163a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(int i, PorterDuff.Mode mode) {
        this.f19163a.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19163a.setColorFilter(colorFilter);
    }
}
