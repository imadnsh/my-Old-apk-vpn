package p000;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: qm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12790qm1 extends SG0 {

    /* renamed from: i */
    public final PointF f55759i;

    /* renamed from: j */
    public final float[] f55760j;

    /* renamed from: k */
    public final float[] f55761k;

    /* renamed from: l */
    public final PathMeasure f55762l;

    /* renamed from: m */
    public C12627pm1 f55763m;

    public C12790qm1(ArrayList arrayList) {
        super(arrayList);
        this.f55759i = new PointF();
        this.f55760j = new float[2];
        this.f55761k = new float[2];
        this.f55762l = new PathMeasure();
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: f */
    public final Object mo1904f(RG0 rg0, float f) {
        float f2;
        C12627pm1 c12627pm1 = (C12627pm1) rg0;
        Path path = c12627pm1.f55074q;
        C9076Hw0 c9076Hw0 = this.f60589e;
        if (c9076Hw0 == null || rg0.f12996h == null) {
            f2 = f;
        } else {
            f2 = f;
            PointF pointF = (PointF) c9076Hw0.m3341G(c12627pm1.f12995g, c12627pm1.f12996h.floatValue(), (PointF) c12627pm1.f12990b, (PointF) c12627pm1.f12991c, m35839d(), f2, this.f60588d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) rg0.f12990b;
        }
        C12627pm1 c12627pm12 = this.f55763m;
        PathMeasure pathMeasure = this.f55762l;
        if (c12627pm12 != c12627pm1) {
            pathMeasure.setPath(path, false);
            this.f55763m = c12627pm1;
        }
        float length = pathMeasure.getLength();
        float f3 = f2 * length;
        float[] fArr = this.f55760j;
        float[] fArr2 = this.f55761k;
        pathMeasure.getPosTan(f3, fArr, fArr2);
        float f4 = fArr[0];
        float f5 = fArr[1];
        PointF pointF2 = this.f55759i;
        pointF2.set(f4, f5);
        if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            pointF2.offset(fArr2[0] * f3, fArr2[1] * f3);
            return pointF2;
        }
        if (f3 > length) {
            float f6 = f3 - length;
            pointF2.offset(fArr2[0] * f6, fArr2[1] * f6);
        }
        return pointF2;
    }
}
