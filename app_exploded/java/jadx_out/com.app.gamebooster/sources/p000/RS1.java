package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RS1 extends WS1 {

    /* renamed from: c */
    public final TS1 f13129c;

    public RS1(TS1 ts1) {
        this.f13129c = ts1;
    }

    @Override // p000.WS1
    /* renamed from: a */
    public final void mo6037a(Matrix matrix, C13553vS1 c13553vS1, int i, Canvas canvas) {
        float f;
        TS1 ts1 = this.f13129c;
        float f2 = ts1.f14723f;
        float f3 = ts1.f14724g;
        RectF rectF = new RectF(ts1.f14719b, ts1.f14720c, ts1.f14721d, ts1.f14722e);
        Paint paint = c13553vS1.f59070b;
        boolean z = f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Path path = c13553vS1.f59075g;
        int[] iArr = C13553vS1.f59067k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = c13553vS1.f59074f;
            iArr[2] = c13553vS1.f59073e;
            iArr[3] = c13553vS1.f59072d;
            f = 0.0f;
        } else {
            path.rewind();
            f = 0.0f;
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f2, f3);
            path.close();
            float f4 = -i;
            rectF.inset(f4, f4);
            iArr[0] = 0;
            iArr[1] = c13553vS1.f59072d;
            iArr[2] = c13553vS1.f59073e;
            iArr[3] = c13553vS1.f59074f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= f) {
            return;
        }
        float f5 = 1.0f - (i / width);
        float[] fArr = C13553vS1.f59068l;
        fArr[1] = f5;
        fArr[2] = ((1.0f - f5) / 2.0f) + f5;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, c13553vS1.f59076h);
        }
        canvas.drawArc(rectF, f2, f3, true, paint);
        canvas.restore();
    }
}
