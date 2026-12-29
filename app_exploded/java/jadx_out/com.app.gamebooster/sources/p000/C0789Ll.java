package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Ll */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0789Ll extends AbstractC11039g11 implements InterfaceC12227nJ0, InterfaceC0499HW, OP1, InterfaceC9927Xp1, InterfaceC11691k11, InterfaceC9595Rl1, TI0, InterfaceC8938Fh0, InterfaceC9084Ia0, InterfaceC9948Ya0, InterfaceC10307bb0, InterfaceC9213Kj1, InterfaceC8064rr {

    /* renamed from: a */
    public InterfaceC10876f11 f8921a;

    @Override // p000.InterfaceC8938Fh0
    /* renamed from: A */
    public final void mo2338A(AbstractC11715k91 abstractC11715k91) {
        AbstractC10379bz0.m10863o(this.f8921a, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        throw new ClassCastException();
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        int i;
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        KP1 mo2043b = ((MP1) interfaceC10876f11).mo2043b();
        AbstractC10379bz0.m10863o(yp1, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        KP1 kp1 = (KP1) yp1;
        O31 o31 = kp1.f7900a;
        if (mo2043b.f7902c) {
            kp1.f7902c = true;
        }
        if (mo2043b.f7903d) {
            kp1.f7903d = true;
        }
        O31 o312 = mo2043b.f7900a;
        Object[] objArr = o312.f10619b;
        Object[] objArr2 = o312.f10620c;
        long[] jArr = o312.f10618a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = objArr[i6];
                        Object obj2 = objArr2[i6];
                        XP1 xp1 = (XP1) obj;
                        if (!o31.m5130b(xp1)) {
                            o31.m5141m(xp1, obj2);
                        } else if (obj2 instanceof C8543z2) {
                            Object m5135g = o31.m5135g(xp1);
                            AbstractC10379bz0.m10863o(m5135g, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            C8543z2 c8543z2 = (C8543z2) m5135g;
                            i = i3;
                            String str = c8543z2.f61602a;
                            if (str == null) {
                                str = ((C8543z2) obj2).f61602a;
                            }
                            InterfaceC8986Ge0 interfaceC8986Ge0 = c8543z2.f61603b;
                            if (interfaceC8986Ge0 == null) {
                                interfaceC8986Ge0 = ((C8543z2) obj2).f61603b;
                            }
                            o31.m5141m(xp1, new C8543z2(str, interfaceC8986Ge0));
                            j >>= i;
                            i5++;
                            i3 = i;
                        }
                    }
                    i = i3;
                    j >>= i;
                    i5++;
                    i3 = i;
                }
                if (i4 != i3) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // p000.TI0
    /* renamed from: N */
    public final void mo2798N(YI0 yi0) {
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: V */
    public final void mo4502V() {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        C1320Ts c1320Ts = ((C10353bq1) interfaceC10876f11).f22052d;
        EnumC10035Zp1 enumC10035Zp1 = (EnumC10035Zp1) c1320Ts.f15039c;
        C10353bq1 c10353bq1 = (C10353bq1) c1320Ts.f15041e;
        if (enumC10035Zp1 == EnumC10035Zp1.f19605b) {
            long uptimeMillis = SystemClock.uptimeMillis();
            C10190aq1 c10190aq1 = new C10190aq1(c10353bq1, 0);
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
            obtain.setSource(0);
            c10190aq1.invoke(obtain);
            obtain.recycle();
            c1320Ts.f15039c = EnumC10035Zp1.f19604a;
            c10353bq1.f22051c = false;
            c1320Ts.f15040d = null;
        }
    }

    @Override // p000.InterfaceC8064rr
    /* renamed from: b */
    public final long mo3686b() {
        return H02.m2931c0(IK1.m3492q0(this, 128).f44411c);
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((C9234Ku0) interfaceC10876f11).f8260a.mo1533a((C13697wJ0) interfaceC0683KE);
    }

    @Override // p000.TI0
    /* renamed from: f */
    public final void mo4503f(long j) {
    }

    @Override // p000.InterfaceC8064rr
    public final InterfaceC2015cR getDensity() {
        return IK1.m3494s0(this).f20688z;
    }

    @Override // p000.InterfaceC8064rr
    public final EnumC10270bJ0 getLayoutDirection() {
        return IK1.m3494s0(this).f20645A;
    }

    @Override // p000.InterfaceC9595Rl1
    /* renamed from: j */
    public final Object mo3318j(InterfaceC2015cR interfaceC2015cR, Object obj) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((InterfaceC9541Ql1) interfaceC10876f11).mo6093a();
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: l0 */
    public final boolean mo4504l0() {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((C10353bq1) interfaceC10876f11).f22052d.getClass();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0133 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // p000.InterfaceC9927Xp1
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo4505m(p000.C9279Lp1 r11, p000.EnumC9387Np1 r12, long r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0789Ll.mo4505m(Lp1, Np1, long):void");
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC11901lJ0) interfaceC10876f11).maxIntrinsicHeight(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC11901lJ0) interfaceC10876f11).maxIntrinsicWidth(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC11901lJ0) interfaceC10876f11).mo36436measure3p2s80s(interfaceC12584pX0, interfaceC11440iX0, j);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC11901lJ0) interfaceC10876f11).minIntrinsicHeight(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((InterfaceC11901lJ0) interfaceC10876f11).minIntrinsicWidth(interfaceC9728Ty0, interfaceC9674Sy0, i);
    }

    @Override // p000.InterfaceC9948Ya0
    /* renamed from: o */
    public final void mo4448o(InterfaceC9840Wa0 interfaceC9840Wa0) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC13145sw0.m34491b("applyFocusProperties called on wrong node");
        interfaceC10876f11.getClass();
        throw new ClassCastException();
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        m4506r0(true);
    }

    @Override // p000.InterfaceC0620JQ
    public final void onDensityChange() {
        if (this.f8921a instanceof C10353bq1) {
            mo4502V();
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        m4507s0();
    }

    @Override // p000.InterfaceC0499HW
    public final void onMeasureResultChanged() {
        AbstractC10216az0.m10525u(this);
    }

    @Override // p000.InterfaceC9084Ia0
    /* renamed from: q */
    public final void mo2667q(EnumC10797eb0 enumC10797eb0) {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC13145sw0.m34491b("onFocusEvent called on wrong node");
        interfaceC10876f11.getClass();
        throw new ClassCastException();
    }

    /* renamed from: r0 */
    public final void m4506r0(boolean z) {
        if (!isAttached()) {
            AbstractC13145sw0.m34491b("initializeModifier called on unattached node");
        }
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        getKindSet$ui();
        if ((getKindSet$ui() & 4) != 0 && !z) {
            IK1.m3492q0(this, 2).m31865b1();
        }
        if ((getKindSet$ui() & 2) != 0) {
            C13663w52 c13663w52 = (C13663w52) IK1.m3494s0(this).f20651G.f55491f;
            AbstractC10379bz0.m10863o(c13663w52, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
            if (c13663w52.f59521a) {
                AbstractC11715k91 coordinator$ui = getCoordinator$ui();
                AbstractC10379bz0.m10862n(coordinator$ui);
                ((C12556pJ0) coordinator$ui).m33211v1(this);
                InterfaceC8943Fj1 interfaceC8943Fj1 = coordinator$ui.f50652L;
                if (interfaceC8943Fj1 != null) {
                    ((C13429ui0) interfaceC8943Fj1).invalidate();
                }
            }
            if (!z) {
                IK1.m3492q0(this, 2).m31865b1();
                IK1.m3494s0(this).m9466G();
            }
        }
        if (interfaceC10876f11 instanceof EK0) {
            EK0 ek0 = (EK0) interfaceC10876f11;
            LayoutNode m3494s0 = IK1.m3494s0(this);
            switch (ek0.f3291a) {
                case 0:
                    ((HK0) ek0.f3292b).f5640j = m3494s0;
                    break;
                case 1:
                    ((C13866xM0) ek0.f3292b).f60310k = m3494s0;
                    break;
                default:
                    ((AbstractC9917Xk1) ek0.f3292b).f17973y.setValue(m3494s0);
                    break;
            }
        }
        getKindSet$ui();
        getKindSet$ui();
        getKindSet$ui();
        if ((getKindSet$ui() & 16) != 0 && (interfaceC10876f11 instanceof C10353bq1)) {
            ((C10353bq1) interfaceC10876f11).f22052d.f15038b = getCoordinator$ui();
        }
        if ((getKindSet$ui() & 8) != 0) {
            ((AndroidComposeView) IK1.m3495t0(this)).m9548z();
        }
    }

    /* renamed from: s0 */
    public final void m4507s0() {
        if (!isAttached()) {
            AbstractC13145sw0.m34491b("unInitializeModifier called on unattached node");
        }
        getKindSet$ui();
        if ((getKindSet$ui() & 8) != 0) {
            ((AndroidComposeView) IK1.m3495t0(this)).m9548z();
        }
    }

    public final String toString() {
        return this.f8921a.toString();
    }

    @Override // p000.InterfaceC9927Xp1
    /* renamed from: w */
    public final void mo4508w() {
        InterfaceC10876f11 interfaceC10876f11 = this.f8921a;
        AbstractC10379bz0.m10863o(interfaceC10876f11, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((C10353bq1) interfaceC10876f11).f22052d.getClass();
    }

    @Override // p000.InterfaceC11691k11
    /* renamed from: y */
    public final C6505eZ mo4509y() {
        return C6505eZ.f44219c;
    }
}
