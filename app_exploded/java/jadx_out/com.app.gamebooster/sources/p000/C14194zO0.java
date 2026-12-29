package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: zO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C14194zO0 extends View {

    /* renamed from: a */
    public final Paint f61803a;

    /* renamed from: b */
    public Path f61804b;

    /* renamed from: c */
    public RectF f61805c;

    /* renamed from: d */
    public float[] f61806d;

    /* renamed from: e */
    public float[] f61807e;

    /* renamed from: f */
    public float[] f61808f;

    /* renamed from: g */
    public int[] f61809g;

    /* renamed from: h */
    public int[] f61810h;

    /* renamed from: i */
    public float[] f61811i;

    public C14194zO0(Context context) {
        super(context);
        this.f61803a = new Paint(5);
        this.f61807e = new float[]{0.5f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f61808f = new float[]{0.5f, 1.0f};
        this.f61810h = new int[]{0, 0};
        this.f61811i = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
    }

    /* renamed from: a */
    public final void m36308a() {
        int[] iArr = this.f61809g;
        if (iArr != null) {
            float[] fArr = this.f61806d;
            if (fArr == null || iArr.length == fArr.length) {
                float[] fArr2 = this.f61807e;
                float f = fArr2[0];
                int[] iArr2 = this.f61810h;
                int i = iArr2[0];
                float f2 = fArr2[1];
                int i2 = iArr2[1];
                float[] fArr3 = this.f61808f;
                this.f61803a.setShader(new LinearGradient(f * i, f2 * i2, i * fArr3[0], fArr3[1] * i2, this.f61809g, this.f61806d, Shader.TileMode.CLAMP));
                invalidate();
            }
        }
    }

    /* renamed from: b */
    public final void m36309b() {
        if (this.f61804b == null) {
            this.f61804b = new Path();
            this.f61805c = new RectF();
        }
        this.f61804b.reset();
        RectF rectF = this.f61805c;
        int[] iArr = this.f61810h;
        rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, iArr[0], iArr[1]);
        this.f61804b.addRoundRect(this.f61805c, this.f61811i, Path.Direction.CW);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f61804b;
        Paint paint = this.f61803a;
        if (path == null) {
            canvas.drawPaint(paint);
        } else {
            canvas.drawPath(path, paint);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.f61810h = new int[]{i, i2};
        m36309b();
        m36308a();
    }

    public void setBorderRadii(float[] fArr) {
        for (int i = 0; i < fArr.length; i++) {
            fArr[i] = TypedValue.applyDimension(1, fArr[i], getContext().getResources().getDisplayMetrics());
        }
        this.f61811i = fArr;
        m36309b();
        m36308a();
    }

    public void setColors(int[] iArr) {
        this.f61809g = iArr;
        m36308a();
    }

    public void setDither(boolean z) {
        this.f61803a.setDither(z);
        m36308a();
    }

    public void setLocations(float[] fArr) {
        this.f61806d = fArr;
        m36308a();
    }
}
