package p000;

import androidx.compose.p003ui.node.LayoutNode;
import kotlin.jvm.functions.Function1;

/* renamed from: pJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12556pJ0 extends AbstractC11715k91 {

    /* renamed from: T */
    public static final C1760aa f54712T;

    /* renamed from: R */
    public InterfaceC12227nJ0 f54713R;

    /* renamed from: S */
    public C12392oJ0 f54714S;

    static {
        C1760aa m2933e = H02.m2933e();
        m2933e.m9293g(C8604zz.f62152e);
        m2933e.m9299m(1.0f);
        m2933e.m9300n(1);
        f54712T = m2933e;
    }

    public C12556pJ0(LayoutNode layoutNode, InterfaceC12227nJ0 interfaceC12227nJ0) {
        super(layoutNode);
        this.f54713R = interfaceC12227nJ0;
        this.f54714S = layoutNode.f20671i != null ? new C12392oJ0(this) : null;
        if ((interfaceC12227nJ0.getNode().getKindSet$ui() & 512) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: E */
    public final int mo932E(int i) {
        InterfaceC12227nJ0 interfaceC12227nJ0 = this.f54713R;
        AbstractC11715k91 abstractC11715k91 = this.f50654p;
        AbstractC10379bz0.m10862n(abstractC11715k91);
        return interfaceC12227nJ0.minIntrinsicHeight(this, abstractC11715k91, i);
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: L */
    public final int mo934L(int i) {
        InterfaceC12227nJ0 interfaceC12227nJ0 = this.f54713R;
        AbstractC11715k91 abstractC11715k91 = this.f50654p;
        AbstractC10379bz0.m10862n(abstractC11715k91);
        return interfaceC12227nJ0.minIntrinsicWidth(this, abstractC11715k91, i);
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: N */
    public final int mo935N(int i) {
        InterfaceC12227nJ0 interfaceC12227nJ0 = this.f54713R;
        AbstractC11715k91 abstractC11715k91 = this.f50654p;
        AbstractC10379bz0.m10862n(abstractC11715k91);
        return interfaceC12227nJ0.maxIntrinsicWidth(this, abstractC11715k91, i);
    }

    @Override // p000.InterfaceC11440iX0
    /* renamed from: P */
    public final AbstractC10837eo1 mo936P(long j) {
        m29201s0(j);
        InterfaceC12227nJ0 interfaceC12227nJ0 = this.f54713R;
        AbstractC11715k91 abstractC11715k91 = this.f50654p;
        AbstractC10379bz0.m10862n(abstractC11715k91);
        m31876n1(interfaceC12227nJ0.mo36419measure3p2s80s(this, abstractC11715k91, j));
        m31868e1();
        return this;
    }

    @Override // p000.AbstractC11715k91
    /* renamed from: P0 */
    public final void mo1418P0() {
        if (this.f54714S == null) {
            this.f54714S = new C12392oJ0(this);
        }
    }

    @Override // p000.AbstractC11715k91
    /* renamed from: S0 */
    public final AbstractC10129aU0 mo1419S0() {
        return this.f54714S;
    }

    @Override // p000.AbstractC11715k91
    /* renamed from: U0 */
    public final AbstractC11039g11 mo1420U0() {
        return this.f54713R.getNode();
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: c */
    public final int mo937c(int i) {
        InterfaceC12227nJ0 interfaceC12227nJ0 = this.f54713R;
        AbstractC11715k91 abstractC11715k91 = this.f50654p;
        AbstractC10379bz0.m10862n(abstractC11715k91);
        return interfaceC12227nJ0.maxIntrinsicHeight(this, abstractC11715k91, i);
    }

    @Override // p000.AbstractC11715k91
    /* renamed from: j1 */
    public final void mo1422j1(InterfaceC8202tu interfaceC8202tu, C12940ri0 c12940ri0) {
        AbstractC11715k91 abstractC11715k91;
        AbstractC11715k91 abstractC11715k912 = this.f50654p;
        AbstractC10379bz0.m10862n(abstractC11715k912);
        abstractC11715k912.m31855N0(interfaceC8202tu, c12940ri0);
        if (!AbstractC13860xJ0.m35710a(this.f50653o).getShowLayoutBounds() || (abstractC11715k91 = this.f50654p) == null) {
            return;
        }
        if (C9024Gx0.m2832a(this.f44411c, abstractC11715k91.f44411c) && C14125yx0.m36232a(abstractC11715k91.f50664z, 0L)) {
            return;
        }
        long j = this.f44411c;
        interfaceC8202tu.mo28766t(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, f54712T);
    }

    @Override // p000.AbstractC10837eo1
    /* renamed from: q0 */
    public final void mo1423q0(long j, float f, Function1 function1) {
        m31873k1(j, f, function1);
        if (this.f18586j) {
            return;
        }
        m31869f1();
        AbstractC11715k91 abstractC11715k91 = this.f50654p;
        AbstractC10379bz0.m10862n(abstractC11715k91);
        abstractC11715k91.f18587k = this.f18587k;
        mo8610C0().mo511b();
        abstractC11715k91.f18587k = false;
    }

    @Override // p000.YT0
    /* renamed from: u0 */
    public final int mo938u0(C9916Xk0 c9916Xk0) {
        C12392oJ0 c12392oJ0 = this.f54714S;
        if (c12392oJ0 == null) {
            return AbstractC13426uh0.m34965f(this, c9916Xk0);
        }
        A31 a31 = c12392oJ0.f20074t;
        int m71d = a31.m71d(c9916Xk0);
        if (m71d >= 0) {
            return a31.f39c[m71d];
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: v1 */
    public final void m33211v1(InterfaceC12227nJ0 interfaceC12227nJ0) {
        if (!interfaceC12227nJ0.equals(this.f54713R) && (interfaceC12227nJ0.getNode().getKindSet$ui() & 512) != 0) {
            throw new ClassCastException();
        }
        this.f54713R = interfaceC12227nJ0;
    }
}
