package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class XJ1 extends C8874Ec0 implements PJ1 {

    /* renamed from: d */
    public final int f17591d;

    /* renamed from: e */
    public final RectF f17592e;

    /* renamed from: f */
    public final float[] f17593f;

    /* renamed from: g */
    public final float[] f17594g;

    /* renamed from: h */
    public final Paint f17595h;

    /* renamed from: i */
    public int f17596i;

    /* renamed from: j */
    public boolean f17597j;

    /* renamed from: k */
    public final Path f17598k;

    /* renamed from: l */
    public final Path f17599l;

    /* renamed from: m */
    public final RectF f17600m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XJ1(Drawable drawable) {
        super(drawable);
        drawable.getClass();
        this.f17591d = 1;
        this.f17592e = new RectF();
        this.f17593f = new float[8];
        this.f17594g = new float[8];
        this.f17595h = new Paint(1);
        this.f17596i = 0;
        this.f17597j = false;
        this.f17598k = new Path();
        this.f17599l = new Path();
        this.f17600m = new RectF();
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f17592e.set(getBounds());
        int m4582A = AbstractC0804Lz.m4582A(this.f17591d);
        Path path = this.f17598k;
        if (m4582A != 0) {
            if (m4582A != 1) {
                return;
            }
            int save = canvas.save();
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restoreToCount(save);
            return;
        }
        super.draw(canvas);
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f17595h;
        paint.setStyle(style);
        paint.setColor(this.f17596i);
        paint.setStrokeWidth(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        paint.setFilterBitmap(this.f17597j);
        path.setFillType(Path.FillType.EVEN_ODD);
        canvas.drawPath(path, paint);
    }

    @Override // p000.PJ1
    /* renamed from: g */
    public final void mo5597g() {
        m8189v();
        invalidateSelf();
    }

    @Override // p000.PJ1
    /* renamed from: h */
    public final void mo5598h() {
        m8189v();
        invalidateSelf();
    }

    @Override // p000.PJ1
    /* renamed from: i */
    public final void mo5599i() {
        Arrays.fill(this.f17593f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        m8189v();
        invalidateSelf();
    }

    @Override // p000.PJ1
    /* renamed from: k */
    public final void mo5600k(boolean z) {
        if (this.f17597j != z) {
            this.f17597j = z;
            invalidateSelf();
        }
    }

    @Override // p000.PJ1
    /* renamed from: m */
    public final void mo5601m() {
        m8189v();
        invalidateSelf();
    }

    @Override // p000.PJ1
    /* renamed from: n */
    public final void mo5602n() {
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m8189v();
    }

    @Override // p000.PJ1
    /* renamed from: r */
    public final void mo5603r() {
        m8189v();
        invalidateSelf();
    }

    @Override // p000.PJ1
    /* renamed from: s */
    public final void mo5604s(float[] fArr) {
        float[] fArr2 = this.f17593f;
        if (fArr == null) {
            Arrays.fill(fArr2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            AbstractC8978Ga2.m2704l(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        m8189v();
        invalidateSelf();
    }

    /* renamed from: v */
    public final void m8189v() {
        Path path = this.f17598k;
        path.reset();
        Path path2 = this.f17599l;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.f17600m;
        rectF.set(bounds);
        rectF.inset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (this.f17591d == 1) {
            path.addRect(rectF, Path.Direction.CW);
        }
        Path.Direction direction = Path.Direction.CW;
        float[] fArr = this.f17593f;
        path.addRoundRect(rectF, fArr, direction);
        rectF.inset(-0.0f, -0.0f);
        rectF.inset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        int i = 0;
        while (true) {
            float[] fArr2 = this.f17594g;
            if (i >= fArr2.length) {
                path2.addRoundRect(rectF, fArr2, Path.Direction.CW);
                rectF.inset(-0.0f, -0.0f);
                return;
            } else {
                fArr2[i] = (fArr[i] + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                i++;
            }
        }
    }
}
