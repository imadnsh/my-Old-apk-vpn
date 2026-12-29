package p000;

import androidx.compose.p003ui.node.LayoutNode;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: zJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14184zJ0 implements Z12, InterfaceC12584pX0 {

    /* renamed from: a */
    public final /* synthetic */ CJ0 f61765a;

    /* renamed from: b */
    public final /* synthetic */ HJ0 f61766b;

    public C14184zJ0(HJ0 hj0) {
        this.f61766b = hj0;
        this.f61765a = hj0.f5618h;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: G */
    public final int mo1649G(float f) {
        return this.f61765a.mo1649G(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: I */
    public final float mo1650I(long j) {
        return this.f61765a.mo1650I(j);
    }

    @Override // p000.InterfaceC12584pX0
    /* renamed from: R */
    public final InterfaceC12420oX0 mo3059R(int i, int i2, Map map, Function1 function1) {
        return this.f61765a.mo1143j0(i, i2, map, null, function1);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: X */
    public final float mo1651X(int i) {
        return this.f61765a.mo1651X(i);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: Y */
    public final float mo1652Y(float f) {
        return f / this.f61765a.getDensity();
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f61765a.f1784c;
    }

    @Override // p000.Z12
    /* renamed from: e */
    public final List mo1142e(Object obj, Function2 function2) {
        HJ0 hj0 = this.f61766b;
        O31 o31 = hj0.f5620j;
        O31 o312 = hj0.f5622l;
        LayoutNode layoutNode = hj0.f5611a;
        O31 o313 = hj0.f5617g;
        LayoutNode layoutNode2 = (LayoutNode) o313.m5135g(obj);
        if (layoutNode2 != null && ((X31) ((C31) layoutNode.m9501o()).f1571b).m8114j(layoutNode2) < hj0.f5614d) {
            return layoutNode2.m9500n();
        }
        X31 x31 = hj0.f5623m;
        if (x31.f17380c < hj0.f5615e) {
            AbstractC13145sw0.m34490a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        LayoutNode layoutNode3 = (LayoutNode) o313.m5135g(obj);
        int i = x31.f17380c;
        int i2 = hj0.f5615e;
        if (i == i2) {
            x31.m8107b(obj);
        } else {
            Object[] objArr = x31.f17378a;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        hj0.f5615e++;
        boolean m5130b = o31.m5130b(obj);
        if (m5130b || layoutNode3 != null) {
            if (!m5130b && layoutNode3 != null) {
                hj0.m3046j(((X31) ((C31) layoutNode.m9501o()).f1571b).m8114j(layoutNode3), ((X31) ((C31) layoutNode.m9501o()).f1571b).f17380c);
                hj0.f5625o++;
                o313.m5139k(obj);
                o31.m5141m(obj, layoutNode3);
                o312.m5141m(obj, hj0.m3042d(obj));
                if (layoutNode.m9469J()) {
                    hj0.m3044h();
                }
            }
            LayoutNode layoutNode4 = (LayoutNode) o31.m5135g(obj);
            AJ0 aj0 = layoutNode4 != null ? (AJ0) hj0.f5616f.m5135g(layoutNode4) : null;
            if (aj0 != null && aj0.f150d) {
                hj0.m3048l(layoutNode4, obj, false, function2);
            }
            if ((aj0 != null ? aj0.f152f : null) != null) {
                hj0.m3041b(aj0, true);
            }
        } else {
            if (layoutNode.m9469J()) {
                hj0.m3044h();
                if (!o313.m5131c(obj)) {
                    o312.m5139k(obj);
                    Object m5135g = o31.m5135g(obj);
                    if (m5135g == null) {
                        m5135g = hj0.m3049m(obj);
                        if (m5135g != null) {
                            hj0.m3046j(((X31) ((C31) layoutNode.m9501o()).f1571b).m8114j(m5135g), ((X31) ((C31) layoutNode.m9501o()).f1571b).f17380c);
                            hj0.f5625o++;
                        } else {
                            int i3 = ((X31) ((C31) layoutNode.m9501o()).f1571b).f17380c;
                            LayoutNode layoutNode5 = new LayoutNode(2);
                            layoutNode.f20680r = true;
                            layoutNode.m9463D(i3, layoutNode5);
                            layoutNode.f20680r = false;
                            hj0.f5625o++;
                            m5135g = layoutNode5;
                        }
                        o31.m5141m(obj, m5135g);
                    }
                    hj0.m3048l((LayoutNode) m5135g, obj, false, function2);
                }
            }
            o312.m5141m(obj, hj0.m3042d(obj));
        }
        LayoutNode layoutNode6 = (LayoutNode) o31.m5135g(obj);
        if (layoutNode6 == null) {
            return C12994s00.f56619a;
        }
        List m32486t0 = layoutNode6.f20652H.f61021p.m32486t0();
        int size = m32486t0.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C12092mX0) ((C31) m32486t0).get(i4)).f52517f.f61007b = true;
        }
        return m32486t0;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: f0 */
    public final float mo1656f0(float f) {
        return this.f61765a.getDensity() * f;
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f61765a.f1783b;
    }

    @Override // p000.InterfaceC9728Ty0
    public final EnumC10270bJ0 getLayoutDirection() {
        return this.f61765a.f1782a;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: h */
    public final long mo1657h(float f) {
        return this.f61765a.mo1657h(f);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: i */
    public final long mo1658i(long j) {
        return this.f61765a.mo1658i(j);
    }

    @Override // p000.InterfaceC12584pX0
    /* renamed from: j0 */
    public final InterfaceC12420oX0 mo1143j0(int i, int i2, Map map, Function1 function1, Function1 function12) {
        return this.f61765a.mo1143j0(i, i2, map, function1, function12);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: m0 */
    public final long mo1660m0(long j) {
        return this.f61765a.mo1660m0(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: n */
    public final float mo1661n(long j) {
        return this.f61765a.mo1661n(j);
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: u */
    public final long mo1662u(float f) {
        return this.f61765a.mo1662u(f);
    }

    @Override // p000.InterfaceC9728Ty0
    /* renamed from: z */
    public final boolean mo1144z() {
        return this.f61765a.mo1144z();
    }
}
