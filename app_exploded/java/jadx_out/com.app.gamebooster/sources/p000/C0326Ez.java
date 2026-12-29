package p000;

import android.graphics.PointF;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: Ez */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0326Ez extends SG0 {

    /* renamed from: i */
    public final /* synthetic */ int f3888i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0326Ez(List list, int i) {
        super(list);
        this.f3888i = i;
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: f */
    public final Object mo1904f(RG0 rg0, float f) {
        int i;
        int i2;
        Integer num;
        Object obj;
        switch (this.f3888i) {
            case 0:
                return Integer.valueOf(m2045l(rg0, f));
            case 1:
                Object obj2 = rg0.f12990b;
                if (obj2 == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                Object obj3 = rg0.f12991c;
                if (obj3 == null) {
                    if (rg0.f12999k == 784923401) {
                        rg0.f12999k = ((Integer) obj2).intValue();
                    }
                    i = rg0.f12999k;
                } else {
                    if (rg0.f13000l == 784923401) {
                        rg0.f13000l = ((Integer) obj3).intValue();
                    }
                    i = rg0.f13000l;
                }
                int i3 = i;
                C9076Hw0 c9076Hw0 = this.f60589e;
                if (c9076Hw0 == null || (num = (Integer) c9076Hw0.m3341G(rg0.f12995g, rg0.f12996h.floatValue(), (Integer) obj2, Integer.valueOf(i3), f, m35839d(), this.f60588d)) == null) {
                    if (rg0.f12999k == 784923401) {
                        rg0.f12999k = ((Integer) obj2).intValue();
                    }
                    int i4 = rg0.f12999k;
                    PointF pointF = AbstractC14135z01.f61590a;
                    i2 = (int) (((i3 - i4) * f) + i4);
                } else {
                    i2 = num.intValue();
                }
                return Integer.valueOf(i2);
            default:
                Object obj4 = rg0.f12990b;
                C9076Hw0 c9076Hw02 = this.f60589e;
                if (c9076Hw02 == null) {
                    return (f != 1.0f || (obj = rg0.f12991c) == null) ? (C7742nV) obj4 : (C7742nV) obj;
                }
                float f2 = rg0.f12995g;
                Float f3 = rg0.f12996h;
                float floatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
                C7742nV c7742nV = (C7742nV) obj4;
                Object obj5 = rg0.f12991c;
                return (C7742nV) c9076Hw02.m3341G(f2, floatValue, c7742nV, obj5 == null ? c7742nV : (C7742nV) obj5, f, m35838c(), this.f60588d);
        }
    }

    /* renamed from: l */
    public int m2045l(RG0 rg0, float f) {
        float f2;
        Float f3;
        Object obj = rg0.f12990b;
        Object obj2 = rg0.f12990b;
        if (obj == null || rg0.f12991c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C9076Hw0 c9076Hw0 = this.f60589e;
        if (c9076Hw0 == null || (f3 = rg0.f12996h) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) c9076Hw0.m3341G(rg0.f12995g, f3.floatValue(), (Integer) obj2, (Integer) rg0.f12991c, f2, m35839d(), this.f60588d);
            if (num != null) {
                return num.intValue();
            }
        }
        return AbstractC12776qh2.m33613G(AbstractC14135z01.m36259b(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), ((Integer) obj2).intValue(), ((Integer) rg0.f12991c).intValue());
    }
}
