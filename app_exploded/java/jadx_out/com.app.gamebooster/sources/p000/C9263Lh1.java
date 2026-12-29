package p000;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Lh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9263Lh1 extends Drawable {

    /* renamed from: a */
    public final Context f8819a;

    /* renamed from: b */
    public final int f8820b;

    /* renamed from: c */
    public final float f8821c;

    /* renamed from: d */
    public final float f8822d;

    /* renamed from: e */
    public final float f8823e;

    /* renamed from: f */
    public C0316Ep f8824f;

    /* renamed from: g */
    public final Paint f8825g;

    public C9263Lh1(Context context, int i, float f, float f2, float f3, float f4, C0316Ep c0316Ep) {
        this.f8819a = context;
        this.f8820b = i;
        this.f8821c = f;
        this.f8822d = f2;
        this.f8823e = f4;
        this.f8824f = c0316Ep;
        Paint paint = new Paint();
        paint.setColor(i);
        float m34703X = AbstractC13263th0.m34703X(f3 * 0.5f);
        float f5 = m34703X > 0.5f ? (m34703X - 0.5f) / 0.57735f : 0.0f;
        if (f5 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            paint.setMaskFilter(new BlurMaskFilter(f5, BlurMaskFilter.Blur.NORMAL));
        }
        this.f8825g = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C1538XC c1538xc;
        AbstractC10379bz0.m10865q(canvas, "canvas");
        float m34702W = AbstractC13263th0.m34702W(getBounds().width());
        float m34702W2 = AbstractC13263th0.m34702W(getBounds().height());
        C0316Ep c0316Ep = this.f8824f;
        if (c0316Ep != null) {
            C1538XC m2011d = c0316Ep.m2011d(getLayoutDirection(), this.f8819a, m34702W, m34702W2);
            C0018AG c0018ag = m2011d.f17527d;
            C0018AG c0018ag2 = m2011d.f17526c;
            C0018AG c0018ag3 = m2011d.f17525b;
            C0018AG c0018ag4 = m2011d.f17524a;
            c1538xc = new C1538XC(new C0018AG(AbstractC13263th0.m34703X(c0018ag4.f128a), AbstractC13263th0.m34703X(c0018ag4.f129b)), new C0018AG(AbstractC13263th0.m34703X(c0018ag3.f128a), AbstractC13263th0.m34703X(c0018ag3.f129b)), new C0018AG(AbstractC13263th0.m34703X(c0018ag2.f128a), AbstractC13263th0.m34703X(c0018ag2.f129b)), new C0018AG(AbstractC13263th0.m34703X(c0018ag.f128a), AbstractC13263th0.m34703X(c0018ag.f129b)));
        } else {
            c1538xc = null;
        }
        float m34703X = AbstractC13263th0.m34703X(this.f8823e);
        RectF rectF = new RectF(getBounds());
        float f = -m34703X;
        rectF.inset(f, f);
        rectF.offset(AbstractC13263th0.m34703X(this.f8821c), AbstractC13263th0.m34703X(this.f8822d));
        int save = canvas.save();
        Paint paint = this.f8825g;
        if (c1538xc != null) {
            C0018AG c0018ag5 = c1538xc.f17524a;
            if (c1538xc.m8162a()) {
                RectF rectF2 = new RectF(getBounds());
                rectF2.inset(0.4f, 0.4f);
                Path path = new Path();
                float f2 = c0018ag5.f128a;
                float f3 = c0018ag5.f129b;
                C0018AG c0018ag6 = c1538xc.f17525b;
                float f4 = c0018ag6.f128a;
                float f5 = c0018ag6.f129b;
                C0018AG c0018ag7 = c1538xc.f17527d;
                float f6 = c0018ag7.f128a;
                float f7 = c0018ag7.f129b;
                C0018AG c0018ag8 = c1538xc.f17526c;
                float[] fArr = {f2, f3, f4, f5, f6, f7, c0018ag8.f128a, c0018ag8.f129b};
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas.clipOutPath(path);
                Path path2 = new Path();
                path2.addRoundRect(rectF, new float[]{AbstractC11621je0.m31676f(c0018ag5.f128a, m34703X), AbstractC11621je0.m31676f(c0018ag5.f129b, m34703X), AbstractC11621je0.m31676f(c0018ag6.f128a, m34703X), AbstractC11621je0.m31676f(c0018ag6.f129b, m34703X), AbstractC11621je0.m31676f(c0018ag7.f128a, m34703X), AbstractC11621je0.m31676f(c0018ag7.f129b, m34703X), AbstractC11621je0.m31676f(c0018ag8.f128a, m34703X), AbstractC11621je0.m31676f(c0018ag8.f129b, m34703X)}, direction);
                canvas.drawPath(path2, paint);
                canvas.restoreToCount(save);
            }
        }
        canvas.clipOutRect(getBounds());
        canvas.drawRect(rectF, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.f8825g.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f8825g.setAlpha(C10987fk0.m29576l0((Color.alpha(this.f8820b) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8825g.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
