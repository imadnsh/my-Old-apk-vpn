package p000;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SS1 extends WS1 {

    /* renamed from: c */
    public final US1 f13898c;

    /* renamed from: d */
    public final float f13899d;

    /* renamed from: e */
    public final float f13900e;

    public SS1(US1 us1, float f, float f2) {
        this.f13898c = us1;
        this.f13899d = f;
        this.f13900e = f2;
    }

    @Override // p000.WS1
    /* renamed from: a */
    public final void mo6037a(Matrix matrix, C13553vS1 c13553vS1, int i, Canvas canvas) {
        US1 us1 = this.f13898c;
        float f = us1.f15457c;
        float f2 = this.f13900e;
        float f3 = us1.f15456b;
        float f4 = this.f13899d;
        RectF rectF = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (float) Math.hypot(f - f2, f3 - f4), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Matrix matrix2 = this.f16949a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(m6718b());
        c13553vS1.getClass();
        rectF.bottom += i;
        rectF.offset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -i);
        int i2 = c13553vS1.f59074f;
        int[] iArr = C13553vS1.f59065i;
        iArr[0] = i2;
        iArr[1] = c13553vS1.f59073e;
        iArr[2] = c13553vS1.f59072d;
        Paint paint = c13553vS1.f59071c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, C13553vS1.f59066j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    /* renamed from: b */
    public final float m6718b() {
        US1 us1 = this.f13898c;
        return (float) Math.toDegrees(Math.atan((us1.f15457c - this.f13900e) / (us1.f15456b - this.f13899d)));
    }
}
