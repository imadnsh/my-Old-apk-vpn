package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RJ1 extends Drawable implements PJ1 {

    /* renamed from: g */
    public final int f13040g;

    /* renamed from: a */
    public final float[] f13034a = new float[8];

    /* renamed from: b */
    public final float[] f13035b = new float[8];

    /* renamed from: c */
    public final Paint f13036c = new Paint(1);

    /* renamed from: d */
    public boolean f13037d = false;

    /* renamed from: e */
    public final Path f13038e = new Path();

    /* renamed from: f */
    public final Path f13039f = new Path();

    /* renamed from: h */
    public final RectF f13041h = new RectF();

    /* renamed from: i */
    public int f13042i = 255;

    public RJ1(int i) {
        this.f13040g = 0;
        if (this.f13040g != i) {
            this.f13040g = i;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public final void m6339a() {
        Path path = this.f13038e;
        path.reset();
        Path path2 = this.f13039f;
        path2.reset();
        Rect bounds = getBounds();
        RectF rectF = this.f13041h;
        rectF.set(bounds);
        rectF.inset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        int i = 0;
        while (true) {
            float[] fArr = this.f13035b;
            int length = fArr.length;
            float[] fArr2 = this.f13034a;
            if (i >= length) {
                Path.Direction direction = Path.Direction.CW;
                path2.addRoundRect(rectF, fArr, direction);
                rectF.inset(-0.0f, -0.0f);
                rectF.inset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                path.addRoundRect(rectF, fArr2, direction);
                rectF.inset(-0.0f, -0.0f);
                return;
            }
            fArr[i] = (fArr2[i] + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int m5960N = QF0.m5960N(this.f13040g, this.f13042i);
        Paint paint = this.f13036c;
        paint.setColor(m5960N);
        paint.setStyle(Paint.Style.FILL);
        paint.setFilterBitmap(this.f13037d);
        canvas.drawPath(this.f13038e, paint);
    }

    @Override // p000.PJ1
    /* renamed from: g */
    public final void mo5597g() {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f13042i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int m5960N = QF0.m5960N(this.f13040g, this.f13042i) >>> 24;
        if (m5960N != 0) {
            return m5960N != 255 ? -3 : -1;
        }
        return -2;
    }

    @Override // p000.PJ1
    /* renamed from: h */
    public final void mo5598h() {
    }

    @Override // p000.PJ1
    /* renamed from: i */
    public final void mo5599i() {
        Arrays.fill(this.f13034a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        m6339a();
        invalidateSelf();
    }

    @Override // p000.PJ1
    /* renamed from: k */
    public final void mo5600k(boolean z) {
        if (this.f13037d != z) {
            this.f13037d = z;
            invalidateSelf();
        }
    }

    @Override // p000.PJ1
    /* renamed from: m */
    public final void mo5601m() {
        m6339a();
        invalidateSelf();
    }

    @Override // p000.PJ1
    /* renamed from: n */
    public final void mo5602n() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m6339a();
    }

    @Override // p000.PJ1
    /* renamed from: r */
    public final void mo5603r() {
    }

    @Override // p000.PJ1
    /* renamed from: s */
    public final void mo5604s(float[] fArr) {
        float[] fArr2 = this.f13034a;
        if (fArr == null) {
            Arrays.fill(fArr2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            AbstractC8978Ga2.m2704l(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        m6339a();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i != this.f13042i) {
            this.f13042i = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
