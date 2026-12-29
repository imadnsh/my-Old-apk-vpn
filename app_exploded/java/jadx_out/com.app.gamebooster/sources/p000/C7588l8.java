package p000;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: l8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7588l8 extends AbstractC11039g11 implements InterfaceC8262uq, OP1, TF0, InterfaceC12227nJ0, InterfaceC14232ze2, InterfaceC0620JQ {

    /* renamed from: a */
    public final C8150t7 f51374a = new C8150t7(this, 2);

    /* renamed from: b */
    public final /* synthetic */ AndroidComposeView f51375b;

    public C7588l8(AndroidComposeView androidComposeView) {
        this.f51375b = androidComposeView;
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
    }

    @Override // p000.TF0
    /* renamed from: L */
    public final boolean mo6984L(KeyEvent keyEvent) {
        return false;
    }

    @Override // p000.TF0
    /* renamed from: T */
    public final boolean mo6985T(KeyEvent keyEvent) {
        C9030Ha0 c9030Ha0;
        int[] iArr = AbstractC9462Pa0.f11662a;
        long m5950D = QF0.m5950D(keyEvent);
        boolean z = true;
        if (LF0.m4323a(m5950D, LF0.f8535b)) {
            c9030Ha0 = new C9030Ha0(2);
        } else if (LF0.m4323a(m5950D, LF0.f8536c)) {
            c9030Ha0 = new C9030Ha0(1);
        } else if (LF0.m4323a(m5950D, LF0.f8549p)) {
            c9030Ha0 = new C9030Ha0(keyEvent.isShiftPressed() ? 2 : 1);
        } else {
            c9030Ha0 = LF0.m4323a(m5950D, LF0.f8540g) ? new C9030Ha0(4) : LF0.m4323a(m5950D, LF0.f8539f) ? new C9030Ha0(3) : (LF0.m4323a(m5950D, LF0.f8537d) || LF0.m4323a(m5950D, LF0.f8530C)) ? new C9030Ha0(5) : (LF0.m4323a(m5950D, LF0.f8538e) || LF0.m4323a(m5950D, LF0.f8531D)) ? new C9030Ha0(6) : (LF0.m4323a(m5950D, LF0.f8541h) || LF0.m4323a(m5950D, LF0.f8551r) || LF0.m4323a(m5950D, LF0.f8532E)) ? new C9030Ha0(7) : (LF0.m4323a(m5950D, LF0.f8534a) || LF0.m4323a(m5950D, LF0.f8554u)) ? new C9030Ha0(8) : null;
        }
        if (c9030Ha0 != null) {
            int i = c9030Ha0.f5857a;
            if (QF0.m5952F(keyEvent) == 2) {
                AndroidComposeView androidComposeView = this.f51375b;
                C11612jb0 m7678f = ((C9786Va0) androidComposeView.getFocusOwner()).m7678f();
                if (m7678f == null || !m7678f.f50130a || !androidComposeView.m9542t(i)) {
                    Boolean m7677e = ((C9786Va0) androidComposeView.getFocusOwner()).m7677e(i, androidComposeView.getEmbeddedViewFocusRect(), new C8150t7(c9030Ha0, 1));
                    if (!(m7677e != null ? m7677e.booleanValue() : true)) {
                        if (i != 1 && i != 2) {
                            z = false;
                        }
                        if (z) {
                            Integer m5653c = AbstractC9462Pa0.m5653c(i);
                            int intValue = m5653c != null ? m5653c.intValue() : 2;
                            FocusFinder focusFinder = FocusFinder.getInstance();
                            View rootView = androidComposeView.getRootView();
                            AbstractC10379bz0.m10863o(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                            View findNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, androidComposeView.getView(), intValue);
                            if (findNextFocus == null || findNextFocus.equals(androidComposeView)) {
                                return ((C9786Va0) androidComposeView.getFocusOwner()).m7680h(i);
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC14232ze2
    /* renamed from: c */
    public final Object mo708c() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // p000.InterfaceC8262uq
    /* renamed from: i0 */
    public final Object mo2799i0(AbstractC11715k91 abstractC11715k91, C6539f3 c6539f3, AbstractC0017AF abstractC0017AF) {
        long mo8551W = abstractC11715k91.mo8551W(0L);
        C11403iE1 c11403iE1 = (C11403iE1) c6539f3.invoke();
        C11403iE1 m30274i = c11403iE1 != null ? c11403iE1.m30274i(mo8551W) : null;
        if (m30274i != null) {
            this.f51375b.requestRectangleOnScreen(new Rect((int) m30274i.f47005a, (int) m30274i.f47006b, (int) m30274i.f47007c, (int) m30274i.f47008d), false);
        }
        return Ti2.f14964a;
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        return interfaceC12584pX0.mo1143j0(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, this.f51374a, new C7515k8(mo936P, 0));
    }
}
