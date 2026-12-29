package p000;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: La0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC9246La0 extends AbstractC11039g11 implements InterfaceC9948Ya0, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: a */
    public View f8763a;

    /* renamed from: b */
    public ViewTreeObserver f8764b;

    /* renamed from: c */
    public final C9192Ka0 f8765c = new C9192Ka0(this, 0);

    /* renamed from: d */
    public final C9192Ka0 f8766d = new C9192Ka0(this, 1);

    @Override // p000.InterfaceC9948Ya0
    /* renamed from: o */
    public final void mo4448o(InterfaceC9840Wa0 interfaceC9840Wa0) {
        interfaceC9840Wa0.mo7967b(false);
        interfaceC9840Wa0.mo7966a(this.f8765c);
        interfaceC9840Wa0.mo7969d(this.f8766d);
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        super.onAttach();
        ViewTreeObserver viewTreeObserver = H02.m2920U(this).getViewTreeObserver();
        this.f8764b = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        ViewTreeObserver viewTreeObserver = this.f8764b;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.f8764b = null;
        H02.m2920U(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.f8763a = null;
        super.onDetach();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        boolean z2;
        if (IK1.m3494s0(this).f20677o == null) {
            return;
        }
        View m33915i = AbstractC12937rh0.m33915i(this);
        InterfaceC9678Ta0 focusOwner = IK1.m3495t0(this).getFocusOwner();
        InterfaceC9159Jj1 m3495t0 = IK1.m3495t0(this);
        if (view != null && !view.equals(m3495t0)) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (parent == m33915i.getParent()) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (view2 != null && !view2.equals(m3495t0)) {
            for (ViewParent parent2 = view2.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 == m33915i.getParent()) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (z && z2) {
            this.f8763a = view2;
            return;
        }
        if (!z2) {
            if (!z) {
                this.f8763a = null;
                return;
            }
            this.f8763a = null;
            if (m4449r0().m31632w0().m29161a()) {
                ((C9786Va0) focusOwner).m7674b(8, false, false);
                return;
            }
            return;
        }
        this.f8763a = view2;
        C11612jb0 m4449r0 = m4449r0();
        int ordinal = m4449r0.m31632w0().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return;
        }
        if (ordinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC13426uh0.m34948L(m4449r0);
    }

    /* renamed from: r0 */
    public final C11612jb0 m4449r0() {
        if (!getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitLocalDescendants called on an unattached node");
        }
        AbstractC11039g11 node = getNode();
        if ((node.getAggregateChildKindSet$ui() & 1024) != 0) {
            boolean z = false;
            for (AbstractC11039g11 child$ui = node.getChild$ui(); child$ui != null; child$ui = child$ui.getChild$ui()) {
                if ((child$ui.getKindSet$ui() & 1024) != 0) {
                    AbstractC11039g11 abstractC11039g11 = child$ui;
                    X31 x31 = null;
                    while (abstractC11039g11 != null) {
                        if (abstractC11039g11 instanceof C11612jb0) {
                            C11612jb0 c11612jb0 = (C11612jb0) abstractC11039g11;
                            if (z) {
                                return c11612jb0;
                            }
                            z = true;
                        } else if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                            int i = 0;
                            for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC11039g11 = abstractC11039g112;
                                    } else {
                                        if (x31 == null) {
                                            x31 = new X31(new AbstractC11039g11[16]);
                                        }
                                        if (abstractC11039g11 != null) {
                                            x31.m8107b(abstractC11039g11);
                                            abstractC11039g11 = null;
                                        }
                                        x31.m8107b(abstractC11039g112);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC11039g11 = IK1.m3465M(x31);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }
}
