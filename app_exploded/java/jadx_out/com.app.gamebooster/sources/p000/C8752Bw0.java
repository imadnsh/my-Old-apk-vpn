package p000;

import androidx.compose.p003ui.node.LayoutNode;

/* renamed from: Bw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8752Bw0 extends AbstractC10129aU0 {
    @Override // p000.InterfaceC9674Sy0
    /* renamed from: E */
    public final int mo932E(int i) {
        C10251bA2 m9508v = this.f20069o.f50653o.m9508v();
        InterfaceC12255nX0 m10600L = m9508v.m10600L();
        LayoutNode layoutNode = (LayoutNode) m9508v.f21691a;
        return m10600L.minIntrinsicHeight(layoutNode.getOuterCoordinator$ui(), layoutNode.m9499m(), i);
    }

    @Override // p000.AbstractC10129aU0
    /* renamed from: K0 */
    public final void mo933K0() {
        C10782eU0 c10782eU0 = this.f20069o.f50653o.f20652H.f61022q;
        AbstractC10379bz0.m10862n(c10782eU0);
        c10782eU0.m29130y0();
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: L */
    public final int mo934L(int i) {
        C10251bA2 m9508v = this.f20069o.f50653o.m9508v();
        InterfaceC12255nX0 m10600L = m9508v.m10600L();
        LayoutNode layoutNode = (LayoutNode) m9508v.f21691a;
        return m10600L.minIntrinsicWidth(layoutNode.getOuterCoordinator$ui(), layoutNode.m9499m(), i);
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: N */
    public final int mo935N(int i) {
        C10251bA2 m9508v = this.f20069o.f50653o.m9508v();
        InterfaceC12255nX0 m10600L = m9508v.m10600L();
        LayoutNode layoutNode = (LayoutNode) m9508v.f21691a;
        return m10600L.maxIntrinsicWidth(layoutNode.getOuterCoordinator$ui(), layoutNode.m9499m(), i);
    }

    @Override // p000.InterfaceC11440iX0
    /* renamed from: P */
    public final AbstractC10837eo1 mo936P(long j) {
        m29201s0(j);
        AbstractC11715k91 abstractC11715k91 = this.f20069o;
        X31 m9461B = abstractC11715k91.f50653o.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            C10782eU0 c10782eU0 = ((LayoutNode) objArr[i2]).f20652H.f61022q;
            AbstractC10379bz0.m10862n(c10782eU0);
            c10782eU0.f44118j = EnumC13208tJ0.f57653c;
        }
        LayoutNode layoutNode = abstractC11715k91.f50653o;
        AbstractC10129aU0.m9269J0(this, layoutNode.f20686x.mo36418measure3p2s80s(this, layoutNode.m9499m(), j));
        return this;
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: c */
    public final int mo937c(int i) {
        C10251bA2 m9508v = this.f20069o.f50653o.m9508v();
        InterfaceC12255nX0 m10600L = m9508v.m10600L();
        LayoutNode layoutNode = (LayoutNode) m9508v.f21691a;
        return m10600L.maxIntrinsicHeight(layoutNode.getOuterCoordinator$ui(), layoutNode.m9499m(), i);
    }

    @Override // p000.YT0
    /* renamed from: u0 */
    public final int mo938u0(C9916Xk0 c9916Xk0) {
        C10782eU0 c10782eU0 = this.f20069o.f50653o.f20652H.f61022q;
        AbstractC10379bz0.m10862n(c10782eU0);
        C13534vJ0 c13534vJ0 = c10782eU0.f44125q;
        C14022yJ0 c14022yJ0 = c10782eU0.f44114f;
        if (c14022yJ0.f61009d == EnumC12882rJ0.f56054b) {
            c13534vJ0.f58963d = true;
            if (c13534vJ0.f58961b) {
                c14022yJ0.f61011f = true;
                c14022yJ0.f61012g = true;
            }
        } else {
            c13534vJ0.f58964e = true;
        }
        C8752Bw0 c8752Bw0 = c10782eU0.mo29116J().f2312S;
        if (c8752Bw0 != null) {
            c8752Bw0.f18587k = true;
        }
        c10782eU0.mo29127w();
        C8752Bw0 c8752Bw02 = c10782eU0.mo29116J().f2312S;
        if (c8752Bw02 != null) {
            c8752Bw02.f18587k = false;
        }
        Integer num = (Integer) c13534vJ0.f58966g.get(c9916Xk0);
        int intValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.f20074t.m74g(intValue, c9916Xk0);
        return intValue;
    }
}
