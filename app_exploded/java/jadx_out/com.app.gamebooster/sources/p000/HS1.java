package p000;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HS1 {

    /* renamed from: a */
    public final ArrayList f5797a;

    /* renamed from: b */
    public PointF f5798b;

    /* renamed from: c */
    public boolean f5799c;

    public HS1(PointF pointF, boolean z, List list) {
        this.f5798b = pointF;
        this.f5799c = z;
        this.f5797a = new ArrayList(list);
    }

    /* renamed from: a */
    public final void m3194a(float f, float f2) {
        if (this.f5798b == null) {
            this.f5798b = new PointF();
        }
        this.f5798b.set(f, f2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        sb.append(this.f5797a.size());
        sb.append("closed=");
        return GD0.m2532n(sb, this.f5799c, '}');
    }

    public HS1() {
        this.f5797a = new ArrayList();
    }
}
