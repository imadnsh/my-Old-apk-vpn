package p000;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Sw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1260Sw extends Drawable implements Animatable {

    /* renamed from: g */
    public static final LinearInterpolator f14242g = new LinearInterpolator();

    /* renamed from: h */
    public static final P50 f14243h = new P50(1);

    /* renamed from: i */
    public static final int[] f14244i = {-16777216};

    /* renamed from: a */
    public final C1197Rw f14245a;

    /* renamed from: b */
    public float f14246b;

    /* renamed from: c */
    public final Resources f14247c;

    /* renamed from: d */
    public final ValueAnimator f14248d;

    /* renamed from: e */
    public float f14249e;

    /* renamed from: f */
    public boolean f14250f;

    public C1260Sw(Context context) {
        context.getClass();
        this.f14247c = context.getResources();
        C1197Rw c1197Rw = new C1197Rw();
        this.f14245a = c1197Rw;
        c1197Rw.f13518i = f14244i;
        c1197Rw.m6502a(0);
        c1197Rw.f13517h = 2.5f;
        c1197Rw.f13511b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        ofFloat.addUpdateListener(new C1064Pw(this, c1197Rw));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f14242g);
        ofFloat.addListener(new C1133Qw(this, c1197Rw));
        this.f14248d = ofFloat;
    }

    /* renamed from: d */
    public static void m6807d(float f, C1197Rw c1197Rw) {
        if (f <= 0.75f) {
            c1197Rw.f13530u = c1197Rw.f13518i[c1197Rw.f13519j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = c1197Rw.f13518i;
        int i = c1197Rw.f13519j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        c1197Rw.f13530u = ((((i2 >> 24) & 255) + ((int) ((((i3 >> 24) & 255) - r1) * f2))) << 24) | ((((i2 >> 16) & 255) + ((int) ((((i3 >> 16) & 255) - r3) * f2))) << 16) | ((((i2 >> 8) & 255) + ((int) ((((i3 >> 8) & 255) - r4) * f2))) << 8) | ((i2 & 255) + ((int) (f2 * ((i3 & 255) - r2))));
    }

    /* renamed from: a */
    public final void m6808a(float f, C1197Rw c1197Rw, boolean z) {
        float interpolation;
        float f2;
        if (this.f14250f) {
            m6807d(f, c1197Rw);
            float floor = (float) (Math.floor(c1197Rw.f13522m / 0.8f) + 1.0d);
            float f3 = c1197Rw.f13520k;
            float f4 = c1197Rw.f13521l;
            c1197Rw.f13514e = (((f4 - 0.01f) - f3) * f) + f3;
            c1197Rw.f13515f = f4;
            float f5 = c1197Rw.f13522m;
            c1197Rw.f13516g = AbstractC0804Lz.m4586c(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = c1197Rw.f13522m;
            P50 p50 = f14243h;
            if (f < 0.5f) {
                interpolation = c1197Rw.f13520k;
                f2 = (p50.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f7 = c1197Rw.f13520k + 0.79f;
                interpolation = f7 - (((1.0f - p50.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f7;
            }
            float f8 = (0.20999998f * f) + f6;
            float f9 = (f + this.f14249e) * 216.0f;
            c1197Rw.f13514e = interpolation;
            c1197Rw.f13515f = f2;
            c1197Rw.f13516g = f8;
            this.f14246b = f9;
        }
    }

    /* renamed from: b */
    public final void m6809b(float f, float f2, float f3, float f4) {
        float f5 = this.f14247c.getDisplayMetrics().density;
        float f6 = f2 * f5;
        C1197Rw c1197Rw = this.f14245a;
        c1197Rw.f13517h = f6;
        c1197Rw.f13511b.setStrokeWidth(f6);
        c1197Rw.f13526q = f * f5;
        c1197Rw.m6502a(0);
        c1197Rw.f13527r = (int) (f3 * f5);
        c1197Rw.f13528s = (int) (f4 * f5);
    }

    /* renamed from: c */
    public final void m6810c(int i) {
        if (i == 0) {
            m6809b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m6809b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f14246b, bounds.exactCenterX(), bounds.exactCenterY());
        C1197Rw c1197Rw = this.f14245a;
        Paint paint = c1197Rw.f13511b;
        RectF rectF = c1197Rw.f13510a;
        float f = c1197Rw.f13526q;
        float f2 = (c1197Rw.f13517h / 2.0f) + f;
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((c1197Rw.f13527r * c1197Rw.f13525p) / 2.0f, c1197Rw.f13517h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = c1197Rw.f13514e;
        float f4 = c1197Rw.f13516g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((c1197Rw.f13515f + f4) * 360.0f) - f5;
        paint.setColor(c1197Rw.f13530u);
        paint.setAlpha(c1197Rw.f13529t);
        float f7 = c1197Rw.f13517h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, c1197Rw.f13513d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = c1197Rw.f13512c;
        if (c1197Rw.f13523n) {
            Path path = c1197Rw.f13524o;
            if (path == null) {
                Path path2 = new Path();
                c1197Rw.f13524o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (c1197Rw.f13527r * c1197Rw.f13525p) / 2.0f;
            c1197Rw.f13524o.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            c1197Rw.f13524o.lineTo(c1197Rw.f13527r * c1197Rw.f13525p, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Path path3 = c1197Rw.f13524o;
            float f10 = c1197Rw.f13527r;
            float f11 = c1197Rw.f13525p;
            path3.lineTo((f10 * f11) / 2.0f, c1197Rw.f13528s * f11);
            c1197Rw.f13524o.offset((rectF.centerX() + min) - f9, (c1197Rw.f13517h / 2.0f) + rectF.centerY());
            c1197Rw.f13524o.close();
            paint2.setColor(c1197Rw.f13530u);
            paint2.setAlpha(c1197Rw.f13529t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(c1197Rw.f13524o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f14245a.f13529t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f14248d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f14245a.f13529t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f14245a.f13511b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f14248d.cancel();
        C1197Rw c1197Rw = this.f14245a;
        float f = c1197Rw.f13514e;
        c1197Rw.f13520k = f;
        float f2 = c1197Rw.f13515f;
        c1197Rw.f13521l = f2;
        c1197Rw.f13522m = c1197Rw.f13516g;
        if (f2 != f) {
            this.f14250f = true;
            this.f14248d.setDuration(666L);
            this.f14248d.start();
            return;
        }
        c1197Rw.m6502a(0);
        c1197Rw.f13520k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13521l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13522m = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13514e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13515f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13516g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f14248d.setDuration(1332L);
        this.f14248d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f14248d.cancel();
        this.f14246b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        C1197Rw c1197Rw = this.f14245a;
        if (c1197Rw.f13523n) {
            c1197Rw.f13523n = false;
        }
        c1197Rw.m6502a(0);
        c1197Rw.f13520k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13521l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13522m = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13514e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13515f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13516g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        invalidateSelf();
    }
}
