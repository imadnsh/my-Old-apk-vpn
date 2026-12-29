package p000;

import android.graphics.PointF;

/* renamed from: SH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1219SH {

    /* renamed from: a */
    public final PointF f13765a;

    /* renamed from: b */
    public final PointF f13766b;

    /* renamed from: c */
    public final PointF f13767c;

    public C1219SH() {
        this.f13765a = new PointF();
        this.f13766b = new PointF();
        this.f13767c = new PointF();
    }

    public final String toString() {
        PointF pointF = this.f13767c;
        Float valueOf = Float.valueOf(pointF.x);
        Float valueOf2 = Float.valueOf(pointF.y);
        PointF pointF2 = this.f13765a;
        Float valueOf3 = Float.valueOf(pointF2.x);
        Float valueOf4 = Float.valueOf(pointF2.y);
        PointF pointF3 = this.f13766b;
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", valueOf, valueOf2, valueOf3, valueOf4, Float.valueOf(pointF3.x), Float.valueOf(pointF3.y));
    }

    public C1219SH(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f13765a = pointF;
        this.f13766b = pointF2;
        this.f13767c = pointF3;
    }
}
