package p000;

import androidx.compose.p003ui.node.LayoutNode;
import kotlin.jvm.functions.Function1;

/* renamed from: Cw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8806Cw0 extends AbstractC11715k91 {

    /* renamed from: T */
    public static final C1760aa f2310T;

    /* renamed from: R */
    public final C13663w52 f2311R;

    /* renamed from: S */
    public C8752Bw0 f2312S;

    static {
        C1760aa m2933e = H02.m2933e();
        m2933e.m9293g(C8604zz.f62151d);
        m2933e.m9299m(1.0f);
        m2933e.m9300n(1);
        f2310T = m2933e;
    }

    public C8806Cw0(LayoutNode layoutNode) {
        super(layoutNode);
        C13663w52 c13663w52 = new C13663w52();
        c13663w52.setAggregateChildKindSet$ui(0);
        this.f2311R = c13663w52;
        c13663w52.updateCoordinator$ui(this);
        this.f2312S = layoutNode.f20671i != null ? new C8752Bw0(this) : null;
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: E */
    public final int mo932E(int i) {
        C10251bA2 m9508v = this.f50653o.m9508v();
        InterfaceC12255nX0 m10600L = m9508v.m10600L();
        LayoutNode layoutNode = (LayoutNode) m9508v.f21691a;
        return m10600L.minIntrinsicHeight(layoutNode.getOuterCoordinator$ui(), layoutNode.m9500n(), i);
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: L */
    public final int mo934L(int i) {
        C10251bA2 m9508v = this.f50653o.m9508v();
        InterfaceC12255nX0 m10600L = m9508v.m10600L();
        LayoutNode layoutNode = (LayoutNode) m9508v.f21691a;
        return m10600L.minIntrinsicWidth(layoutNode.getOuterCoordinator$ui(), layoutNode.m9500n(), i);
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: N */
    public final int mo935N(int i) {
        C10251bA2 m9508v = this.f50653o.m9508v();
        InterfaceC12255nX0 m10600L = m9508v.m10600L();
        LayoutNode layoutNode = (LayoutNode) m9508v.f21691a;
        return m10600L.maxIntrinsicWidth(layoutNode.getOuterCoordinator$ui(), layoutNode.m9500n(), i);
    }

    @Override // p000.InterfaceC11440iX0
    /* renamed from: P */
    public final AbstractC10837eo1 mo936P(long j) {
        m29201s0(j);
        LayoutNode layoutNode = this.f50653o;
        X31 m9461B = layoutNode.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            ((LayoutNode) objArr[i2]).f20652H.f61021p.f52523l = EnumC13208tJ0.f57653c;
        }
        m31876n1(layoutNode.f20686x.mo36418measure3p2s80s(this, layoutNode.m9500n(), j));
        m31868e1();
        return this;
    }

    @Override // p000.AbstractC11715k91
    /* renamed from: P0 */
    public final void mo1418P0() {
        if (this.f2312S == null) {
            this.f2312S = new C8752Bw0(this);
        }
    }

    @Override // p000.AbstractC11715k91
    /* renamed from: S0 */
    public final AbstractC10129aU0 mo1419S0() {
        return this.f2312S;
    }

    @Override // p000.AbstractC11715k91
    /* renamed from: U0 */
    public final AbstractC11039g11 mo1420U0() {
        return this.f2311R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v10, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // p000.AbstractC11715k91
    /* renamed from: a1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo1421a1(p000.InterfaceC11063g91 r18, long r19, p000.C11802kk0 r21, int r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8806Cw0.mo1421a1(g91, long, kk0, int, boolean):void");
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: c */
    public final int mo937c(int i) {
        C10251bA2 m9508v = this.f50653o.m9508v();
        InterfaceC12255nX0 m10600L = m9508v.m10600L();
        LayoutNode layoutNode = (LayoutNode) m9508v.f21691a;
        return m10600L.maxIntrinsicHeight(layoutNode.getOuterCoordinator$ui(), layoutNode.m9500n(), i);
    }

    @Override // p000.AbstractC11715k91
    /* renamed from: j1 */
    public final void mo1422j1(InterfaceC8202tu interfaceC8202tu, C12940ri0 c12940ri0) {
        LayoutNode layoutNode = this.f50653o;
        InterfaceC9159Jj1 m35710a = AbstractC13860xJ0.m35710a(layoutNode);
        X31 m9460A = layoutNode.m9460A();
        Object[] objArr = m9460A.f17378a;
        int i = m9460A.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if (layoutNode2.m9470K()) {
                layoutNode2.m9497j(interfaceC8202tu, c12940ri0);
            }
        }
        if (m35710a.getShowLayoutBounds()) {
            long j = this.f44411c;
            interfaceC8202tu.mo28766t(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, f2310T);
        }
    }

    @Override // p000.AbstractC10837eo1
    /* renamed from: q0 */
    public final void mo1423q0(long j, float f, Function1 function1) {
        m31873k1(j, f, function1);
        if (this.f18586j) {
            return;
        }
        this.f50653o.f20652H.f61021p.m32491y0();
    }

    @Override // p000.YT0
    /* renamed from: u0 */
    public final int mo938u0(C9916Xk0 c9916Xk0) {
        C8752Bw0 c8752Bw0 = this.f2312S;
        if (c8752Bw0 != null) {
            return c8752Bw0.mo938u0(c9916Xk0);
        }
        C12092mX0 c12092mX0 = this.f50653o.f20652H.f61021p;
        C13534vJ0 c13534vJ0 = c12092mX0.f52534w;
        if (c12092mX0.f52517f.f61009d == EnumC12882rJ0.f56053a) {
            c13534vJ0.f58963d = true;
            if (c13534vJ0.f58961b) {
                c12092mX0.f52532u = true;
                c12092mX0.f52533v = true;
            }
        } else {
            c13534vJ0.f58964e = true;
        }
        C8806Cw0 mo29116J = c12092mX0.mo29116J();
        boolean z = mo29116J.f18587k;
        mo29116J.f18587k = true;
        c12092mX0.mo29127w();
        mo29116J.f18587k = z;
        Integer num = (Integer) c13534vJ0.f58966g.get(c9916Xk0);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
