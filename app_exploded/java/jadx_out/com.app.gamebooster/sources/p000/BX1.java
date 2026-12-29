package p000;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BX1 extends AbstractC8526ym {

    /* renamed from: D */
    public final RectF f1129D;

    /* renamed from: E */
    public final CI0 f1130E;

    /* renamed from: F */
    public final float[] f1131F;

    /* renamed from: G */
    public final Path f1132G;

    /* renamed from: H */
    public final KI0 f1133H;

    /* renamed from: I */
    public C13929xl2 f1134I;

    /* renamed from: J */
    public C13929xl2 f1135J;

    public BX1(IU0 iu0, KI0 ki0) {
        super(iu0, ki0);
        this.f1129D = new RectF();
        CI0 ci0 = new CI0();
        this.f1130E = ci0;
        this.f1131F = new float[8];
        this.f1132G = new Path();
        this.f1133H = ki0;
        ci0.setAlpha(0);
        ci0.setStyle(Paint.Style.FILL);
        ci0.setColor(ki0.f7830l);
    }

    @Override // p000.AbstractC8526ym, p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        super.mo664e(rectF, matrix, z);
        KI0 ki0 = this.f1133H;
        float f = ki0.f7828j;
        float f2 = ki0.f7829k;
        RectF rectF2 = this.f1129D;
        rectF2.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2);
        this.f61399n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // p000.AbstractC8526ym, p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        super.mo665g(c9076Hw0, obj);
        if (obj == NU0.f10160I) {
            this.f1134I = new C13929xl2(c9076Hw0, null);
        } else if (obj == 1) {
            this.f1135J = new C13929xl2(c9076Hw0, null);
        }
    }

    @Override // p000.AbstractC8526ym
    /* renamed from: k */
    public final void mo666k(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        KI0 ki0 = this.f1133H;
        int alpha = Color.alpha(ki0.f7830l);
        if (alpha == 0) {
            return;
        }
        C13929xl2 c13929xl2 = this.f1135J;
        Integer num = c13929xl2 == null ? null : (Integer) c13929xl2.mo1903e();
        CI0 ci0 = this.f1130E;
        if (num != null) {
            ci0.setColor(num.intValue());
        } else {
            ci0.setColor(ki0.f7830l);
        }
        int intValue = (int) ((((alpha / 255.0f) * (this.f61408w.f4423p == null ? 100 : ((Integer) r2.mo1903e()).intValue())) / 100.0f) * (i / 255.0f) * 255.0f);
        ci0.setAlpha(intValue);
        if (c0500hx == null) {
            ci0.clearShadowLayer();
        } else if (Color.alpha(c0500hx.f5834d) > 0) {
            ci0.setShadowLayer(Math.max(c0500hx.f5831a, Float.MIN_VALUE), c0500hx.f5832b, c0500hx.f5833c, c0500hx.f5834d);
        } else {
            ci0.clearShadowLayer();
        }
        C13929xl2 c13929xl22 = this.f1134I;
        if (c13929xl22 != null) {
            ci0.setColorFilter((ColorFilter) c13929xl22.mo1903e());
        }
        if (intValue > 0) {
            float[] fArr = this.f1131F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = ki0.f7828j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = ki0.f7829k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            Path path = this.f1132G;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, ci0);
        }
    }
}
