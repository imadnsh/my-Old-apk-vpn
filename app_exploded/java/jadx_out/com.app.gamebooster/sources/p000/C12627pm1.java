package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: pm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12627pm1 extends RG0 {

    /* renamed from: q */
    public Path f55074q;

    /* renamed from: r */
    public final RG0 f55075r;

    public C12627pm1(C13393uU0 c13393uU0, RG0 rg0) {
        super(c13393uU0, (PointF) rg0.f12990b, (PointF) rg0.f12991c, rg0.f12992d, rg0.f12993e, rg0.f12994f, rg0.f12995g, rg0.f12996h);
        this.f55075r = rg0;
        m33411d();
    }

    /* renamed from: d */
    public final void m33411d() {
        Object obj;
        Object obj2 = this.f12991c;
        Object obj3 = this.f12990b;
        boolean z = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.f12991c) == null || z) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        RG0 rg0 = this.f55075r;
        PointF pointF3 = rg0.f13003o;
        PointF pointF4 = rg0.f13004p;
        Matrix matrix = AbstractC11644jl2.f50351a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && pointF4.length() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF3.x + pointF.x;
            float f2 = pointF.y + pointF3.y;
            float f3 = pointF2.x;
            float f4 = f3 + pointF4.x;
            float f5 = pointF2.y;
            path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        }
        this.f55074q = path;
    }
}
