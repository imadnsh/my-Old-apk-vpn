package p000;

import android.graphics.PointF;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: hi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11307hi0 extends SG0 {

    /* renamed from: i */
    public final /* synthetic */ int f46511i;

    /* renamed from: j */
    public final Object f46512j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11307hi0(List list, int i) {
        super(list);
        this.f46511i = i;
        switch (i) {
            case 1:
                super(list);
                this.f46512j = new PointF();
                break;
            case 2:
                super(list);
                this.f46512j = new VL1();
                break;
            default:
                int i2 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    C11144gi0 c11144gi0 = (C11144gi0) ((RG0) list.get(i3)).f12990b;
                    if (c11144gi0 != null) {
                        i2 = Math.max(i2, c11144gi0.f45774b.length);
                    }
                }
                this.f46512j = new C11144gi0(new float[i2], new int[i2]);
                break;
        }
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: f */
    public final Object mo1904f(RG0 rg0, float f) {
        Object obj;
        float f2;
        switch (this.f46511i) {
            case 0:
                C11144gi0 c11144gi0 = (C11144gi0) this.f46512j;
                C11144gi0 c11144gi02 = (C11144gi0) rg0.f12990b;
                C11144gi0 c11144gi03 = (C11144gi0) rg0.f12991c;
                int[] iArr = c11144gi0.f45774b;
                float[] fArr = c11144gi0.f45773a;
                boolean equals = c11144gi02.equals(c11144gi03);
                int[] iArr2 = c11144gi02.f45774b;
                if (equals) {
                    c11144gi0.m29812a(c11144gi02);
                } else if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    c11144gi0.m29812a(c11144gi02);
                } else if (f >= 1.0f) {
                    c11144gi0.m29812a(c11144gi03);
                } else {
                    int length = iArr2.length;
                    int[] iArr3 = c11144gi03.f45774b;
                    if (length != iArr3.length) {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr2.length);
                        sb.append(" vs ");
                        throw new IllegalArgumentException(AbstractC0804Lz.m4590g(iArr3.length, ")", sb));
                    }
                    for (int i = 0; i < iArr2.length; i++) {
                        fArr[i] = AbstractC14135z01.m36263f(c11144gi02.f45773a[i], c11144gi03.f45773a[i], f);
                        iArr[i] = AbstractC12776qh2.m33613G(f, iArr2[i], iArr3[i]);
                    }
                    for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
                        fArr[length2] = fArr[iArr2.length - 1];
                        iArr[length2] = iArr[iArr2.length - 1];
                    }
                }
                return c11144gi0;
            case 1:
                return m30100l(rg0, f, f, f);
            default:
                VL1 vl1 = (VL1) this.f46512j;
                Object obj2 = rg0.f12990b;
                if (obj2 == null || (obj = rg0.f12991c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                VL1 vl12 = (VL1) obj2;
                VL1 vl13 = (VL1) obj;
                C9076Hw0 c9076Hw0 = this.f60589e;
                if (c9076Hw0 != null) {
                    f2 = f;
                    VL1 vl14 = (VL1) c9076Hw0.m3341G(rg0.f12995g, rg0.f12996h.floatValue(), vl12, vl13, f2, m35839d(), this.f60588d);
                    if (vl14 != null) {
                        return vl14;
                    }
                } else {
                    f2 = f;
                }
                float m36263f = AbstractC14135z01.m36263f(vl12.f16214a, vl13.f16214a, f2);
                float m36263f2 = AbstractC14135z01.m36263f(vl12.f16215b, vl13.f16215b, f2);
                vl1.f16214a = m36263f;
                vl1.f16215b = m36263f2;
                return vl1;
        }
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: g */
    public /* bridge */ /* synthetic */ Object mo30099g(RG0 rg0, float f, float f2, float f3) {
        switch (this.f46511i) {
            case 1:
                return m30100l(rg0, f, f2, f3);
            default:
                return super.mo30099g(rg0, f, f2, f3);
        }
    }

    /* renamed from: l */
    public PointF m30100l(RG0 rg0, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.f46512j;
        Object obj2 = rg0.f12990b;
        if (obj2 == null || (obj = rg0.f12991c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        C9076Hw0 c9076Hw0 = this.f60589e;
        if (c9076Hw0 != null && (pointF = (PointF) c9076Hw0.m3341G(rg0.f12995g, rg0.f12996h.floatValue(), pointF3, pointF4, f, m35839d(), this.f60588d)) != null) {
            return pointF;
        }
        float f4 = pointF3.x;
        float m4586c = AbstractC0804Lz.m4586c(pointF4.x, f4, f2, f4);
        float f5 = pointF3.y;
        pointF2.set(m4586c, AbstractC0804Lz.m4586c(pointF4.y, f5, f3, f5));
        return pointF2;
    }
}
