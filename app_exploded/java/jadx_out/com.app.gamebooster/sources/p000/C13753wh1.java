package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: wh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13753wh1 extends Drawable {

    /* renamed from: a */
    public final Context f59880a;

    /* renamed from: b */
    public C0316Ep f59881b;

    /* renamed from: c */
    public final float f59882c;

    /* renamed from: d */
    public float f59883d;

    /* renamed from: e */
    public EnumC14078yh1 f59884e;

    /* renamed from: f */
    public int f59885f;

    /* renamed from: g */
    public float f59886g;

    /* renamed from: h */
    public final Paint f59887h;

    /* renamed from: i */
    public C1538XC f59888i;

    /* renamed from: j */
    public final RectF f59889j;

    /* renamed from: k */
    public final Path f59890k;

    public C13753wh1(Context context, C0316Ep c0316Ep) {
        EnumC14078yh1 enumC14078yh1 = EnumC14078yh1.f61339b;
        this.f59880a = context;
        this.f59881b = c0316Ep;
        this.f59882c = 0.8f;
        this.f59883d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f59884e = enumC14078yh1;
        this.f59885f = -16777216;
        this.f59886g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16777216);
        paint.setStrokeWidth(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        paint.setPathEffect(m35495b(enumC14078yh1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        this.f59887h = paint;
        this.f59889j = new RectF();
        this.f59890k = new Path();
    }

    /* renamed from: a */
    public static float m35494a(float f, float f2, float f3) {
        return f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : (f2 * 0.5f) + f + f3;
    }

    /* renamed from: b */
    public static DashPathEffect m35495b(EnumC14078yh1 enumC14078yh1, float f) {
        int ordinal = enumC14078yh1.ordinal();
        if (ordinal == 0) {
            return null;
        }
        if (ordinal == 1) {
            float f2 = f * 3;
            return new DashPathEffect(new float[]{f2, f2, f2, f2}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (ordinal == 2) {
            return new DashPathEffect(new float[]{f, f, f, f}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (this.f59886g == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        Path path = this.f59890k;
        path.reset();
        C0316Ep c0316Ep = this.f59881b;
        this.f59888i = c0316Ep != null ? c0316Ep.m2011d(getLayoutDirection(), this.f59880a, AbstractC13263th0.m34702W(getBounds().width()), AbstractC13263th0.m34702W(getBounds().height())) : null;
        Rect bounds = getBounds();
        RectF rectF = this.f59889j;
        rectF.set(bounds);
        float f = rectF.top;
        float f2 = ((this.f59886g * 0.5f) + this.f59883d) - this.f59882c;
        rectF.top = f - f2;
        rectF.bottom += f2;
        rectF.left -= f2;
        rectF.right = f2 + rectF.right;
        C1538XC c1538xc = this.f59888i;
        Paint paint = this.f59887h;
        if (c1538xc == null || !c1538xc.m8162a()) {
            path.addRect(rectF, Path.Direction.CW);
            canvas.drawPath(path, paint);
            return;
        }
        C1538XC c1538xc2 = this.f59888i;
        C0018AG m134a = c1538xc2 != null ? c1538xc2.f17524a.m134a() : new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        C1538XC c1538xc3 = this.f59888i;
        C0018AG m134a2 = c1538xc3 != null ? c1538xc3.f17525b.m134a() : new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        C1538XC c1538xc4 = this.f59888i;
        C0018AG m134a3 = c1538xc4 != null ? c1538xc4.f17526c.m134a() : new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        C1538XC c1538xc5 = this.f59888i;
        C0018AG m134a4 = c1538xc5 != null ? c1538xc5.f17527d.m134a() : new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        path.addRoundRect(rectF, new float[]{m35494a(m134a.f128a, this.f59886g, this.f59883d), m35494a(m134a.f129b, this.f59886g, this.f59883d), m35494a(m134a2.f128a, this.f59886g, this.f59883d), m35494a(m134a2.f129b, this.f59886g, this.f59883d), m35494a(m134a4.f128a, this.f59886g, this.f59883d), m35494a(m134a4.f129b, this.f59886g, this.f59883d), m35494a(m134a3.f128a, this.f59886g, this.f59883d), m35494a(m134a3.f129b, this.f59886g, this.f59883d)}, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.f59887h.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f59887h.setAlpha(C10987fk0.m29576l0((Color.alpha(this.f59885f) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f59887h.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
