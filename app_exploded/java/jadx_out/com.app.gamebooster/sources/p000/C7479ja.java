package p000;

import android.graphics.PathMeasure;

/* renamed from: ja */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7479ja {

    /* renamed from: a */
    public final PathMeasure f50113a;

    public C7479ja(PathMeasure pathMeasure) {
        this.f50113a = pathMeasure;
    }

    /* renamed from: a */
    public final boolean m31625a(float f, float f2, C6768ia c6768ia) {
        if (c6768ia == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        return this.f50113a.getSegment(f, f2, c6768ia.f47186a, true);
    }
}
