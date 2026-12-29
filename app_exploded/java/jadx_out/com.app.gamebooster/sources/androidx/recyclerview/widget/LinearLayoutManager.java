package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import p000.AE1;
import p000.AbstractC6490eM;
import p000.AbstractC8194tm;
import p000.AbstractC9327Mm1;
import p000.C14175zE1;
import p000.CO0;
import p000.DO0;
import p000.EO0;
import p000.FO0;
import p000.IE1;
import p000.JE1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class LinearLayoutManager extends AbstractC1900l implements IE1 {

    /* renamed from: A */
    public final CO0 f21330A;

    /* renamed from: B */
    public final DO0 f21331B;

    /* renamed from: C */
    public final int f21332C;

    /* renamed from: D */
    public final int[] f21333D;

    /* renamed from: p */
    public int f21334p;

    /* renamed from: q */
    public EO0 f21335q;

    /* renamed from: r */
    public AbstractC8194tm f21336r;

    /* renamed from: s */
    public boolean f21337s;

    /* renamed from: t */
    public final boolean f21338t;

    /* renamed from: u */
    public boolean f21339u;

    /* renamed from: v */
    public boolean f21340v;

    /* renamed from: w */
    public final boolean f21341w;

    /* renamed from: x */
    public int f21342x;

    /* renamed from: y */
    public int f21343y;

    /* renamed from: z */
    public FO0 f21344z;

    public LinearLayoutManager(int i) {
        this.f21334p = 1;
        this.f21338t = false;
        this.f21339u = false;
        this.f21340v = false;
        this.f21341w = true;
        this.f21342x = -1;
        this.f21343y = Integer.MIN_VALUE;
        this.f21344z = null;
        this.f21330A = new CO0();
        this.f21331B = new DO0();
        this.f21332C = 2;
        this.f21333D = new int[2];
        m10316d1(i);
        mo10313c(null);
        if (this.f21338t) {
            this.f21338t = false;
            m10423o0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: A0 */
    public void mo1900A0(RecyclerView recyclerView, int i) {
        C1895g c1895g = new C1895g(recyclerView.getContext());
        c1895g.f21419a = i;
        m10409B0(c1895g);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: C0 */
    public boolean mo10254C0() {
        return this.f21344z == null && this.f21337s == this.f21340v;
    }

    /* renamed from: D0 */
    public void mo316D0(JE1 je1, int[] iArr) {
        int i;
        int mo2774l = je1.f6974a != -1 ? this.f21336r.mo2774l() : 0;
        if (this.f21335q.f3330f == -1) {
            i = 0;
        } else {
            i = mo2774l;
            mo2774l = 0;
        }
        iArr[0] = mo2774l;
        iArr[1] = i;
    }

    /* renamed from: E0 */
    public void mo10255E0(JE1 je1, EO0 eo0, C1893e c1893e) {
        int i = eo0.f3328d;
        if (i < 0 || i >= je1.m3766b()) {
            return;
        }
        c1893e.m10388a(i, Math.max(0, eo0.f3331g));
    }

    /* renamed from: F0 */
    public final int m10290F0(JE1 je1) {
        if (m10428v() == 0) {
            return 0;
        }
        m10294J0();
        AbstractC8194tm abstractC8194tm = this.f21336r;
        boolean z = !this.f21341w;
        return AbstractC6490eM.m29084r(je1, abstractC8194tm, m10298M0(z), m10297L0(z), this, this.f21341w);
    }

    /* renamed from: G0 */
    public final int m10291G0(JE1 je1) {
        if (m10428v() == 0) {
            return 0;
        }
        m10294J0();
        AbstractC8194tm abstractC8194tm = this.f21336r;
        boolean z = !this.f21341w;
        return AbstractC6490eM.m29086s(je1, abstractC8194tm, m10298M0(z), m10297L0(z), this, this.f21341w, this.f21339u);
    }

    /* renamed from: H0 */
    public final int m10292H0(JE1 je1) {
        if (m10428v() == 0) {
            return 0;
        }
        m10294J0();
        AbstractC8194tm abstractC8194tm = this.f21336r;
        boolean z = !this.f21341w;
        return AbstractC6490eM.m29088t(je1, abstractC8194tm, m10298M0(z), m10297L0(z), this, this.f21341w);
    }

    /* renamed from: I0 */
    public final int m10293I0(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f21334p == 1) ? 1 : Integer.MIN_VALUE : this.f21334p == 0 ? 1 : Integer.MIN_VALUE : this.f21334p == 1 ? -1 : Integer.MIN_VALUE : this.f21334p == 0 ? -1 : Integer.MIN_VALUE : (this.f21334p != 1 && m10309W0()) ? -1 : 1 : (this.f21334p != 1 && m10309W0()) ? 1 : -1;
    }

    /* renamed from: J0 */
    public final void m10294J0() {
        if (this.f21335q == null) {
            EO0 eo0 = new EO0();
            eo0.f3325a = true;
            eo0.f3332h = 0;
            eo0.f3333i = 0;
            eo0.f3335k = null;
            this.f21335q = eo0;
        }
    }

    /* renamed from: K0 */
    public final int m10295K0(C1901m c1901m, EO0 eo0, JE1 je1, boolean z) {
        int i;
        int i2 = eo0.f3327c;
        int i3 = eo0.f3331g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                eo0.f3331g = i3 + i2;
            }
            m10310Z0(c1901m, eo0);
        }
        int i4 = eo0.f3327c + eo0.f3332h;
        while (true) {
            if ((!eo0.f3336l && i4 <= 0) || (i = eo0.f3328d) < 0 || i >= je1.m3766b()) {
                break;
            }
            DO0 do0 = this.f21331B;
            do0.f2649a = 0;
            do0.f2650b = false;
            do0.f2651c = false;
            do0.f2652d = false;
            mo10259X0(c1901m, je1, eo0, do0);
            if (!do0.f2650b) {
                int i5 = eo0.f3326b;
                int i6 = do0.f2649a;
                eo0.f3326b = (eo0.f3330f * i6) + i5;
                if (!do0.f2651c || eo0.f3335k != null || !je1.f6980g) {
                    eo0.f3327c -= i6;
                    i4 -= i6;
                }
                int i7 = eo0.f3331g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    eo0.f3331g = i8;
                    int i9 = eo0.f3327c;
                    if (i9 < 0) {
                        eo0.f3331g = i8 + i9;
                    }
                    m10310Z0(c1901m, eo0);
                }
                if (z && do0.f2652d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - eo0.f3327c;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: L */
    public final boolean mo10296L() {
        return true;
    }

    /* renamed from: L0 */
    public final View m10297L0(boolean z) {
        return this.f21339u ? m10302Q0(0, m10428v(), z) : m10302Q0(m10428v() - 1, -1, z);
    }

    /* renamed from: M0 */
    public final View m10298M0(boolean z) {
        return this.f21339u ? m10302Q0(m10428v() - 1, -1, z) : m10302Q0(0, m10428v(), z);
    }

    /* renamed from: N0 */
    public final int m10299N0() {
        View m10302Q0 = m10302Q0(0, m10428v(), false);
        if (m10302Q0 == null) {
            return -1;
        }
        return AbstractC1900l.m10401H(m10302Q0);
    }

    /* renamed from: O0 */
    public final int m10300O0() {
        View m10302Q0 = m10302Q0(m10428v() - 1, -1, false);
        if (m10302Q0 == null) {
            return -1;
        }
        return AbstractC1900l.m10401H(m10302Q0);
    }

    /* renamed from: P0 */
    public final View m10301P0(int i, int i2) {
        int i3;
        int i4;
        m10294J0();
        if (i2 <= i && i2 >= i) {
            return m10427u(i);
        }
        if (this.f21336r.mo2767e(m10427u(i)) < this.f21336r.mo2773k()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.f21334p == 0 ? this.f21446c.m3205h(i, i2, i3, i4) : this.f21447d.m3205h(i, i2, i3, i4);
    }

    /* renamed from: Q0 */
    public final View m10302Q0(int i, int i2, boolean z) {
        m10294J0();
        int i3 = z ? 24579 : 320;
        return this.f21334p == 0 ? this.f21446c.m3205h(i, i2, i3, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE) : this.f21447d.m3205h(i, i2, i3, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
    }

    /* renamed from: R0 */
    public View mo10257R0(C1901m c1901m, JE1 je1, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        m10294J0();
        int m10428v = m10428v();
        if (z2) {
            i2 = m10428v() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = m10428v;
            i2 = 0;
            i3 = 1;
        }
        int m3766b = je1.m3766b();
        int mo2773k = this.f21336r.mo2773k();
        int mo2769g = this.f21336r.mo2769g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i2 != i) {
            View m10427u = m10427u(i2);
            int m10401H = AbstractC1900l.m10401H(m10427u);
            int mo2767e = this.f21336r.mo2767e(m10427u);
            int mo2764b = this.f21336r.mo2764b(m10427u);
            if (m10401H >= 0 && m10401H < m3766b) {
                if (!((AE1) m10427u.getLayoutParams()).f122a.isRemoved()) {
                    boolean z3 = mo2764b <= mo2773k && mo2767e < mo2773k;
                    boolean z4 = mo2767e >= mo2769g && mo2764b > mo2769g;
                    if (!z3 && !z4) {
                        return m10427u;
                    }
                    if (z) {
                        if (!z4) {
                            if (view != null) {
                            }
                            view = m10427u;
                        }
                        view2 = m10427u;
                    } else {
                        if (!z3) {
                            if (view != null) {
                            }
                            view = m10427u;
                        }
                        view2 = m10427u;
                    }
                } else if (view3 == null) {
                    view3 = m10427u;
                }
            }
            i2 += i3;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: S */
    public final void mo10303S(RecyclerView recyclerView) {
    }

    /* renamed from: S0 */
    public final int m10304S0(int i, C1901m c1901m, JE1 je1, boolean z) {
        int mo2769g;
        int mo2769g2 = this.f21336r.mo2769g() - i;
        if (mo2769g2 <= 0) {
            return 0;
        }
        int i2 = -m10314c1(-mo2769g2, je1, c1901m);
        int i3 = i + i2;
        if (!z || (mo2769g = this.f21336r.mo2769g() - i3) <= 0) {
            return i2;
        }
        this.f21336r.mo2777o(mo2769g);
        return mo2769g + i2;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: T */
    public View mo10258T(View view, int i, C1901m c1901m, JE1 je1) {
        int m10293I0;
        m10312b1();
        if (m10428v() != 0 && (m10293I0 = m10293I0(i)) != Integer.MIN_VALUE) {
            m10294J0();
            m10319f1(m10293I0, (int) (this.f21336r.mo2774l() * 0.33333334f), false, je1);
            EO0 eo0 = this.f21335q;
            eo0.f3331g = Integer.MIN_VALUE;
            eo0.f3325a = false;
            m10295K0(c1901m, eo0, je1, true);
            View m10301P0 = m10293I0 == -1 ? this.f21339u ? m10301P0(m10428v() - 1, -1) : m10301P0(0, m10428v()) : this.f21339u ? m10301P0(0, m10428v()) : m10301P0(m10428v() - 1, -1);
            View m10308V0 = m10293I0 == -1 ? m10308V0() : m10307U0();
            if (!m10308V0.hasFocusable()) {
                return m10301P0;
            }
            if (m10301P0 != null) {
                return m10308V0;
            }
        }
        return null;
    }

    /* renamed from: T0 */
    public final int m10305T0(int i, C1901m c1901m, JE1 je1, boolean z) {
        int mo2773k;
        int mo2773k2 = i - this.f21336r.mo2773k();
        if (mo2773k2 <= 0) {
            return 0;
        }
        int i2 = -m10314c1(mo2773k2, je1, c1901m);
        int i3 = i + i2;
        if (!z || (mo2773k = i3 - this.f21336r.mo2773k()) <= 0) {
            return i2;
        }
        this.f21336r.mo2777o(-mo2773k);
        return i2 - mo2773k;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: U */
    public final void mo10306U(AccessibilityEvent accessibilityEvent) {
        super.mo10306U(accessibilityEvent);
        if (m10428v() > 0) {
            accessibilityEvent.setFromIndex(m10299N0());
            accessibilityEvent.setToIndex(m10300O0());
        }
    }

    /* renamed from: U0 */
    public final View m10307U0() {
        return m10427u(this.f21339u ? 0 : m10428v() - 1);
    }

    /* renamed from: V0 */
    public final View m10308V0() {
        return m10427u(this.f21339u ? m10428v() - 1 : 0);
    }

    /* renamed from: W0 */
    public final boolean m10309W0() {
        return m10410C() == 1;
    }

    /* renamed from: X0 */
    public void mo10259X0(C1901m c1901m, JE1 je1, EO0 eo0, DO0 do0) {
        int i;
        int i2;
        int i3;
        int i4;
        View m1880b = eo0.m1880b(c1901m);
        if (m1880b == null) {
            do0.f2650b = true;
            return;
        }
        AE1 ae1 = (AE1) m1880b.getLayoutParams();
        if (eo0.f3335k == null) {
            if (this.f21339u == (eo0.f3330f == -1)) {
                m10418b(m1880b, -1, false);
            } else {
                m10418b(m1880b, 0, false);
            }
        } else {
            if (this.f21339u == (eo0.f3330f == -1)) {
                m10418b(m1880b, -1, true);
            } else {
                m10418b(m1880b, 0, true);
            }
        }
        AE1 ae12 = (AE1) m1880b.getLayoutParams();
        Rect itemDecorInsetsForChild = this.f21445b.getItemDecorInsetsForChild(m1880b);
        int i5 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
        int i6 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
        int m10406w = AbstractC1900l.m10406w(this.f21457n, this.f21455l, m10413F() + m10412E() + ((ViewGroup.MarginLayoutParams) ae12).leftMargin + ((ViewGroup.MarginLayoutParams) ae12).rightMargin + i5, ((ViewGroup.MarginLayoutParams) ae12).width, mo10315d());
        int m10406w2 = AbstractC1900l.m10406w(this.f21458o, this.f21456m, m10411D() + m10414G() + ((ViewGroup.MarginLayoutParams) ae12).topMargin + ((ViewGroup.MarginLayoutParams) ae12).bottomMargin + i6, ((ViewGroup.MarginLayoutParams) ae12).height, mo10317e());
        if (m10431x0(m1880b, m10406w, m10406w2, ae12)) {
            m1880b.measure(m10406w, m10406w2);
        }
        do0.f2649a = this.f21336r.mo2765c(m1880b);
        if (this.f21334p == 1) {
            if (m10309W0()) {
                i4 = this.f21457n - m10413F();
                i = i4 - this.f21336r.mo2766d(m1880b);
            } else {
                i = m10412E();
                i4 = this.f21336r.mo2766d(m1880b) + i;
            }
            if (eo0.f3330f == -1) {
                i2 = eo0.f3326b;
                i3 = i2 - do0.f2649a;
            } else {
                i3 = eo0.f3326b;
                i2 = do0.f2649a + i3;
            }
        } else {
            int m10414G = m10414G();
            int mo2766d = this.f21336r.mo2766d(m1880b) + m10414G;
            if (eo0.f3330f == -1) {
                int i7 = eo0.f3326b;
                int i8 = i7 - do0.f2649a;
                i4 = i7;
                i2 = mo2766d;
                i = i8;
                i3 = m10414G;
            } else {
                int i9 = eo0.f3326b;
                int i10 = do0.f2649a + i9;
                i = i9;
                i2 = mo2766d;
                i3 = m10414G;
                i4 = i10;
            }
        }
        AbstractC1900l.m10404N(m1880b, i, i3, i4, i2);
        if (ae1.f122a.isRemoved() || ae1.f122a.isUpdated()) {
            do0.f2651c = true;
        }
        do0.f2652d = m1880b.hasFocusable();
    }

    /* renamed from: Y0 */
    public void mo10261Y0(C1901m c1901m, JE1 je1, CO0 co0, int i) {
    }

    /* renamed from: Z0 */
    public final void m10310Z0(C1901m c1901m, EO0 eo0) {
        if (!eo0.f3325a || eo0.f3336l) {
            return;
        }
        int i = eo0.f3331g;
        int i2 = eo0.f3333i;
        if (eo0.f3330f == -1) {
            int m10428v = m10428v();
            if (i < 0) {
                return;
            }
            int mo2768f = (this.f21336r.mo2768f() - i) + i2;
            if (this.f21339u) {
                for (int i3 = 0; i3 < m10428v; i3++) {
                    View m10427u = m10427u(i3);
                    if (this.f21336r.mo2767e(m10427u) < mo2768f || this.f21336r.mo2776n(m10427u) < mo2768f) {
                        m10311a1(c1901m, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = m10428v - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View m10427u2 = m10427u(i5);
                if (this.f21336r.mo2767e(m10427u2) < mo2768f || this.f21336r.mo2776n(m10427u2) < mo2768f) {
                    m10311a1(c1901m, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int m10428v2 = m10428v();
        if (!this.f21339u) {
            for (int i7 = 0; i7 < m10428v2; i7++) {
                View m10427u3 = m10427u(i7);
                if (this.f21336r.mo2764b(m10427u3) > i6 || this.f21336r.mo2775m(m10427u3) > i6) {
                    m10311a1(c1901m, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = m10428v2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View m10427u4 = m10427u(i9);
            if (this.f21336r.mo2764b(m10427u4) > i6 || this.f21336r.mo2775m(m10427u4) > i6) {
                m10311a1(c1901m, i8, i9);
                return;
            }
        }
    }

    @Override // p000.IE1
    /* renamed from: a */
    public final PointF mo3435a(int i) {
        if (m10428v() == 0) {
            return null;
        }
        int i2 = (i < AbstractC1900l.m10401H(m10427u(0))) != this.f21339u ? -1 : 1;
        return this.f21334p == 0 ? new PointF(i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) : new PointF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2);
    }

    /* renamed from: a1 */
    public final void m10311a1(C1901m c1901m, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View m10427u = m10427u(i);
                m10422m0(i);
                c1901m.m10443j(m10427u);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View m10427u2 = m10427u(i3);
            m10422m0(i3);
            c1901m.m10443j(m10427u2);
        }
    }

    /* renamed from: b1 */
    public final void m10312b1() {
        if (this.f21334p == 1 || !m10309W0()) {
            this.f21339u = this.f21338t;
        } else {
            this.f21339u = !this.f21338t;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: c */
    public final void mo10313c(String str) {
        if (this.f21344z == null) {
            super.mo10313c(str);
        }
    }

    /* renamed from: c1 */
    public final int m10314c1(int i, JE1 je1, C1901m c1901m) {
        if (m10428v() != 0 && i != 0) {
            m10294J0();
            this.f21335q.f3325a = true;
            int i2 = i > 0 ? 1 : -1;
            int abs = Math.abs(i);
            m10319f1(i2, abs, true, je1);
            EO0 eo0 = this.f21335q;
            int m10295K0 = m10295K0(c1901m, eo0, je1, false) + eo0.f3331g;
            if (m10295K0 >= 0) {
                if (abs > m10295K0) {
                    i = i2 * m10295K0;
                }
                this.f21336r.mo2777o(-i);
                this.f21335q.f3334j = i;
                return i;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: d */
    public final boolean mo10315d() {
        return this.f21334p == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: d0 */
    public void mo10266d0(C1901m c1901m, JE1 je1) {
        View view;
        View view2;
        View mo10257R0;
        int i;
        int mo2767e;
        int i2;
        int i3;
        List list;
        int i4;
        int i5;
        int m10304S0;
        int i6;
        View mo10327q;
        int mo2767e2;
        int i7;
        int i8;
        int i9 = -1;
        if (!(this.f21344z == null && this.f21342x == -1) && je1.m3766b() == 0) {
            m10419j0(c1901m);
            return;
        }
        FO0 fo0 = this.f21344z;
        if (fo0 != null && (i8 = fo0.f4197a) >= 0) {
            this.f21342x = i8;
        }
        m10294J0();
        this.f21335q.f3325a = false;
        m10312b1();
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || this.f21444a.f21375c.contains(view)) {
            view = null;
        }
        CO0 co0 = this.f21330A;
        if (!co0.f1849d || this.f21342x != -1 || this.f21344z != null) {
            co0.m1174f();
            co0.f1848c = this.f21339u ^ this.f21340v;
            if (!je1.f6980g && (i = this.f21342x) != -1) {
                if (i < 0 || i >= je1.m3766b()) {
                    this.f21342x = -1;
                    this.f21343y = Integer.MIN_VALUE;
                } else {
                    int i10 = this.f21342x;
                    co0.f1847b = i10;
                    FO0 fo02 = this.f21344z;
                    if (fo02 != null && fo02.f4197a >= 0) {
                        boolean z = fo02.f4199c;
                        co0.f1848c = z;
                        if (z) {
                            co0.f1850e = this.f21336r.mo2769g() - this.f21344z.f4198b;
                        } else {
                            co0.f1850e = this.f21336r.mo2773k() + this.f21344z.f4198b;
                        }
                    } else if (this.f21343y == Integer.MIN_VALUE) {
                        View mo10327q2 = mo10327q(i10);
                        if (mo10327q2 == null) {
                            if (m10428v() > 0) {
                                co0.f1848c = (this.f21342x < AbstractC1900l.m10401H(m10427u(0))) == this.f21339u;
                            }
                            co0.m1170b();
                        } else if (this.f21336r.mo2765c(mo10327q2) > this.f21336r.mo2774l()) {
                            co0.m1170b();
                        } else if (this.f21336r.mo2767e(mo10327q2) - this.f21336r.mo2773k() < 0) {
                            co0.f1850e = this.f21336r.mo2773k();
                            co0.f1848c = false;
                        } else if (this.f21336r.mo2769g() - this.f21336r.mo2764b(mo10327q2) < 0) {
                            co0.f1850e = this.f21336r.mo2769g();
                            co0.f1848c = true;
                        } else {
                            if (co0.f1848c) {
                                int mo2764b = this.f21336r.mo2764b(mo10327q2);
                                AbstractC8194tm abstractC8194tm = this.f21336r;
                                mo2767e = (Integer.MIN_VALUE == abstractC8194tm.f57987a ? 0 : abstractC8194tm.mo2774l() - abstractC8194tm.f57987a) + mo2764b;
                            } else {
                                mo2767e = this.f21336r.mo2767e(mo10327q2);
                            }
                            co0.f1850e = mo2767e;
                        }
                    } else {
                        boolean z2 = this.f21339u;
                        co0.f1848c = z2;
                        if (z2) {
                            co0.f1850e = this.f21336r.mo2769g() - this.f21343y;
                        } else {
                            co0.f1850e = this.f21336r.mo2773k() + this.f21343y;
                        }
                    }
                    co0.f1849d = true;
                }
            }
            if (m10428v() != 0) {
                RecyclerView recyclerView2 = this.f21445b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || this.f21444a.f21375c.contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    AE1 ae1 = (AE1) view2.getLayoutParams();
                    if (!ae1.f122a.isRemoved() && ae1.f122a.getLayoutPosition() >= 0 && ae1.f122a.getLayoutPosition() < je1.m3766b()) {
                        co0.m1172d(AbstractC1900l.m10401H(view2), view2);
                        co0.f1849d = true;
                    }
                }
                boolean z3 = this.f21337s;
                boolean z4 = this.f21340v;
                if (z3 == z4 && (mo10257R0 = mo10257R0(c1901m, je1, co0.f1848c, z4)) != null) {
                    co0.m1171c(AbstractC1900l.m10401H(mo10257R0), mo10257R0);
                    if (!je1.f6980g && mo10254C0()) {
                        int mo2767e3 = this.f21336r.mo2767e(mo10257R0);
                        int mo2764b2 = this.f21336r.mo2764b(mo10257R0);
                        int mo2773k = this.f21336r.mo2773k();
                        int mo2769g = this.f21336r.mo2769g();
                        boolean z5 = mo2764b2 <= mo2773k && mo2767e3 < mo2773k;
                        boolean z6 = mo2767e3 >= mo2769g && mo2764b2 > mo2769g;
                        if (z5 || z6) {
                            if (co0.f1848c) {
                                mo2773k = mo2769g;
                            }
                            co0.f1850e = mo2773k;
                        }
                    }
                    co0.f1849d = true;
                }
            }
            co0.m1170b();
            co0.f1847b = this.f21340v ? je1.m3766b() - 1 : 0;
            co0.f1849d = true;
        } else if (view != null && (this.f21336r.mo2767e(view) >= this.f21336r.mo2769g() || this.f21336r.mo2764b(view) <= this.f21336r.mo2773k())) {
            co0.m1172d(AbstractC1900l.m10401H(view), view);
        }
        EO0 eo0 = this.f21335q;
        eo0.f3330f = eo0.f3334j >= 0 ? 1 : -1;
        int[] iArr = this.f21333D;
        iArr[0] = 0;
        iArr[1] = 0;
        mo316D0(je1, iArr);
        int mo2773k2 = this.f21336r.mo2773k() + Math.max(0, iArr[0]);
        int mo2770h = this.f21336r.mo2770h() + Math.max(0, iArr[1]);
        if (je1.f6980g && (i6 = this.f21342x) != -1 && this.f21343y != Integer.MIN_VALUE && (mo10327q = mo10327q(i6)) != null) {
            if (this.f21339u) {
                i7 = this.f21336r.mo2769g() - this.f21336r.mo2764b(mo10327q);
                mo2767e2 = this.f21343y;
            } else {
                mo2767e2 = this.f21336r.mo2767e(mo10327q) - this.f21336r.mo2773k();
                i7 = this.f21343y;
            }
            int i11 = i7 - mo2767e2;
            if (i11 > 0) {
                mo2773k2 += i11;
            } else {
                mo2770h -= i11;
            }
        }
        if (!co0.f1848c ? !this.f21339u : this.f21339u) {
            i9 = 1;
        }
        mo10261Y0(c1901m, je1, co0, i9);
        m10424p(c1901m);
        this.f21335q.f3336l = this.f21336r.mo2771i() == 0 && this.f21336r.mo2768f() == 0;
        this.f21335q.getClass();
        this.f21335q.f3333i = 0;
        if (co0.f1848c) {
            m10323h1(co0.f1847b, co0.f1850e);
            EO0 eo02 = this.f21335q;
            eo02.f3332h = mo2773k2;
            m10295K0(c1901m, eo02, je1, false);
            EO0 eo03 = this.f21335q;
            i3 = eo03.f3326b;
            int i12 = eo03.f3328d;
            int i13 = eo03.f3327c;
            if (i13 > 0) {
                mo2770h += i13;
            }
            m10321g1(co0.f1847b, co0.f1850e);
            EO0 eo04 = this.f21335q;
            eo04.f3332h = mo2770h;
            eo04.f3328d += eo04.f3329e;
            m10295K0(c1901m, eo04, je1, false);
            EO0 eo05 = this.f21335q;
            i2 = eo05.f3326b;
            int i14 = eo05.f3327c;
            if (i14 > 0) {
                m10323h1(i12, i3);
                EO0 eo06 = this.f21335q;
                eo06.f3332h = i14;
                m10295K0(c1901m, eo06, je1, false);
                i3 = this.f21335q.f3326b;
            }
        } else {
            m10321g1(co0.f1847b, co0.f1850e);
            EO0 eo07 = this.f21335q;
            eo07.f3332h = mo2770h;
            m10295K0(c1901m, eo07, je1, false);
            EO0 eo08 = this.f21335q;
            i2 = eo08.f3326b;
            int i15 = eo08.f3328d;
            int i16 = eo08.f3327c;
            if (i16 > 0) {
                mo2773k2 += i16;
            }
            m10323h1(co0.f1847b, co0.f1850e);
            EO0 eo09 = this.f21335q;
            eo09.f3332h = mo2773k2;
            eo09.f3328d += eo09.f3329e;
            m10295K0(c1901m, eo09, je1, false);
            EO0 eo010 = this.f21335q;
            int i17 = eo010.f3326b;
            int i18 = eo010.f3327c;
            if (i18 > 0) {
                m10321g1(i15, i2);
                EO0 eo011 = this.f21335q;
                eo011.f3332h = i18;
                m10295K0(c1901m, eo011, je1, false);
                i2 = this.f21335q.f3326b;
            }
            i3 = i17;
        }
        if (m10428v() > 0) {
            if (this.f21339u ^ this.f21340v) {
                int m10304S02 = m10304S0(i2, c1901m, je1, true);
                i4 = i3 + m10304S02;
                i5 = i2 + m10304S02;
                m10304S0 = m10305T0(i4, c1901m, je1, false);
            } else {
                int m10305T0 = m10305T0(i3, c1901m, je1, true);
                i4 = i3 + m10305T0;
                i5 = i2 + m10305T0;
                m10304S0 = m10304S0(i5, c1901m, je1, false);
            }
            i3 = i4 + m10304S0;
            i2 = i5 + m10304S0;
        }
        if (je1.f6984k && m10428v() != 0 && !je1.f6980g && mo10254C0()) {
            List list2 = c1901m.f21462d;
            int size = list2.size();
            int m10401H = AbstractC1900l.m10401H(m10427u(0));
            int i19 = 0;
            int i20 = 0;
            for (int i21 = 0; i21 < size; i21++) {
                AbstractC1905q abstractC1905q = (AbstractC1905q) list2.get(i21);
                if (!abstractC1905q.isRemoved()) {
                    if ((abstractC1905q.getLayoutPosition() < m10401H) != this.f21339u) {
                        i19 += this.f21336r.mo2765c(abstractC1905q.itemView);
                    } else {
                        i20 += this.f21336r.mo2765c(abstractC1905q.itemView);
                    }
                }
            }
            this.f21335q.f3335k = list2;
            if (i19 > 0) {
                m10323h1(AbstractC1900l.m10401H(m10308V0()), i3);
                EO0 eo012 = this.f21335q;
                eo012.f3332h = i19;
                eo012.f3327c = 0;
                eo012.m1879a(null);
                m10295K0(c1901m, this.f21335q, je1, false);
            }
            if (i20 > 0) {
                m10321g1(AbstractC1900l.m10401H(m10307U0()), i2);
                EO0 eo013 = this.f21335q;
                eo013.f3332h = i20;
                eo013.f3327c = 0;
                list = null;
                eo013.m1879a(null);
                m10295K0(c1901m, this.f21335q, je1, false);
            } else {
                list = null;
            }
            this.f21335q.f3335k = list;
        }
        if (je1.f6980g) {
            co0.m1174f();
        } else {
            AbstractC8194tm abstractC8194tm2 = this.f21336r;
            abstractC8194tm2.f57987a = abstractC8194tm2.mo2774l();
        }
        this.f21337s = this.f21340v;
    }

    /* renamed from: d1 */
    public final void m10316d1(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "invalid orientation:"));
        }
        mo10313c(null);
        if (i != this.f21334p || this.f21336r == null) {
            AbstractC8194tm m34746a = AbstractC8194tm.m34746a(this, i);
            this.f21336r = m34746a;
            this.f21330A.f1851f = m34746a;
            this.f21334p = i;
            m10423o0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: e */
    public final boolean mo10317e() {
        return this.f21334p == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: e0 */
    public void mo10267e0(JE1 je1) {
        this.f21344z = null;
        this.f21342x = -1;
        this.f21343y = Integer.MIN_VALUE;
        this.f21330A.m1174f();
    }

    /* renamed from: e1 */
    public void mo10268e1(boolean z) {
        mo10313c(null);
        if (this.f21340v == z) {
            return;
        }
        this.f21340v = z;
        m10423o0();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: f0 */
    public final void mo10318f0(Parcelable parcelable) {
        if (parcelable instanceof FO0) {
            FO0 fo0 = (FO0) parcelable;
            this.f21344z = fo0;
            if (this.f21342x != -1) {
                fo0.f4197a = -1;
            }
            m10423o0();
        }
    }

    /* renamed from: f1 */
    public final void m10319f1(int i, int i2, boolean z, JE1 je1) {
        int mo2773k;
        this.f21335q.f3336l = this.f21336r.mo2771i() == 0 && this.f21336r.mo2768f() == 0;
        this.f21335q.f3330f = i;
        int[] iArr = this.f21333D;
        iArr[0] = 0;
        iArr[1] = 0;
        mo316D0(je1, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        EO0 eo0 = this.f21335q;
        int i3 = z2 ? max2 : max;
        eo0.f3332h = i3;
        if (!z2) {
            max = max2;
        }
        eo0.f3333i = max;
        if (z2) {
            eo0.f3332h = this.f21336r.mo2770h() + i3;
            View m10307U0 = m10307U0();
            EO0 eo02 = this.f21335q;
            eo02.f3329e = this.f21339u ? -1 : 1;
            int m10401H = AbstractC1900l.m10401H(m10307U0);
            EO0 eo03 = this.f21335q;
            eo02.f3328d = m10401H + eo03.f3329e;
            eo03.f3326b = this.f21336r.mo2764b(m10307U0);
            mo2773k = this.f21336r.mo2764b(m10307U0) - this.f21336r.mo2769g();
        } else {
            View m10308V0 = m10308V0();
            EO0 eo04 = this.f21335q;
            eo04.f3332h = this.f21336r.mo2773k() + eo04.f3332h;
            EO0 eo05 = this.f21335q;
            eo05.f3329e = this.f21339u ? 1 : -1;
            int m10401H2 = AbstractC1900l.m10401H(m10308V0);
            EO0 eo06 = this.f21335q;
            eo05.f3328d = m10401H2 + eo06.f3329e;
            eo06.f3326b = this.f21336r.mo2767e(m10308V0);
            mo2773k = (-this.f21336r.mo2767e(m10308V0)) + this.f21336r.mo2773k();
        }
        EO0 eo07 = this.f21335q;
        eo07.f3327c = i2;
        if (z) {
            eo07.f3327c = i2 - mo2773k;
        }
        eo07.f3331g = mo2773k;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: g0 */
    public final Parcelable mo10320g0() {
        FO0 fo0 = this.f21344z;
        if (fo0 != null) {
            FO0 fo02 = new FO0();
            fo02.f4197a = fo0.f4197a;
            fo02.f4198b = fo0.f4198b;
            fo02.f4199c = fo0.f4199c;
            return fo02;
        }
        FO0 fo03 = new FO0();
        if (m10428v() <= 0) {
            fo03.f4197a = -1;
            return fo03;
        }
        m10294J0();
        boolean z = this.f21337s ^ this.f21339u;
        fo03.f4199c = z;
        if (z) {
            View m10307U0 = m10307U0();
            fo03.f4198b = this.f21336r.mo2769g() - this.f21336r.mo2764b(m10307U0);
            fo03.f4197a = AbstractC1900l.m10401H(m10307U0);
            return fo03;
        }
        View m10308V0 = m10308V0();
        fo03.f4197a = AbstractC1900l.m10401H(m10308V0);
        fo03.f4198b = this.f21336r.mo2767e(m10308V0) - this.f21336r.mo2773k();
        return fo03;
    }

    /* renamed from: g1 */
    public final void m10321g1(int i, int i2) {
        this.f21335q.f3327c = this.f21336r.mo2769g() - i2;
        EO0 eo0 = this.f21335q;
        eo0.f3329e = this.f21339u ? -1 : 1;
        eo0.f3328d = i;
        eo0.f3330f = 1;
        eo0.f3326b = i2;
        eo0.f3331g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: h */
    public final void mo10322h(int i, int i2, JE1 je1, C1893e c1893e) {
        if (this.f21334p != 0) {
            i = i2;
        }
        if (m10428v() == 0 || i == 0) {
            return;
        }
        m10294J0();
        m10319f1(i > 0 ? 1 : -1, Math.abs(i), true, je1);
        mo10255E0(je1, this.f21335q, c1893e);
    }

    /* renamed from: h1 */
    public final void m10323h1(int i, int i2) {
        this.f21335q.f3327c = i2 - this.f21336r.mo2773k();
        EO0 eo0 = this.f21335q;
        eo0.f3328d = i;
        eo0.f3329e = this.f21339u ? 1 : -1;
        eo0.f3330f = -1;
        eo0.f3326b = i2;
        eo0.f3331g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: i */
    public final void mo10324i(int i, C1893e c1893e) {
        boolean z;
        int i2;
        FO0 fo0 = this.f21344z;
        if (fo0 == null || (i2 = fo0.f4197a) < 0) {
            m10312b1();
            z = this.f21339u;
            i2 = this.f21342x;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = fo0.f4199c;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.f21332C && i2 >= 0 && i2 < i; i4++) {
            c1893e.m10388a(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: j */
    public final int mo10325j(JE1 je1) {
        return m10290F0(je1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: k */
    public int mo10272k(JE1 je1) {
        return m10291G0(je1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: l */
    public int mo10274l(JE1 je1) {
        return m10292H0(je1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: m */
    public final int mo10326m(JE1 je1) {
        return m10290F0(je1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: n */
    public int mo10277n(JE1 je1) {
        return m10291G0(je1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: o */
    public int mo10279o(JE1 je1) {
        return m10292H0(je1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: p0 */
    public int mo10281p0(int i, JE1 je1, C1901m c1901m) {
        if (this.f21334p == 1) {
            return 0;
        }
        return m10314c1(i, je1, c1901m);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: q */
    public final View mo10327q(int i) {
        int m10428v = m10428v();
        if (m10428v == 0) {
            return null;
        }
        int m10401H = i - AbstractC1900l.m10401H(m10427u(0));
        if (m10401H >= 0 && m10401H < m10428v) {
            View m10427u = m10427u(m10401H);
            if (AbstractC1900l.m10401H(m10427u) == i) {
                return m10427u;
            }
        }
        return super.mo10327q(i);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: q0 */
    public final void mo10328q0(int i) {
        this.f21342x = i;
        this.f21343y = Integer.MIN_VALUE;
        FO0 fo0 = this.f21344z;
        if (fo0 != null) {
            fo0.f4197a = -1;
        }
        m10423o0();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: r */
    public AE1 mo10284r() {
        return new AE1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: r0 */
    public int mo10285r0(int i, JE1 je1, C1901m c1901m) {
        if (this.f21334p == 0) {
            return 0;
        }
        return m10314c1(i, je1, c1901m);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: y0 */
    public final boolean mo10329y0() {
        if (this.f21456m != 1073741824 && this.f21455l != 1073741824) {
            int m10428v = m10428v();
            for (int i = 0; i < m10428v; i++) {
                ViewGroup.LayoutParams layoutParams = m10427u(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f21334p = 1;
        this.f21338t = false;
        this.f21339u = false;
        this.f21340v = false;
        this.f21341w = true;
        this.f21342x = -1;
        this.f21343y = Integer.MIN_VALUE;
        this.f21344z = null;
        this.f21330A = new CO0();
        this.f21331B = new DO0();
        this.f21332C = 2;
        this.f21333D = new int[2];
        C14175zE1 m10402I = AbstractC1900l.m10402I(context, attributeSet, i, i2);
        m10316d1(m10402I.f61720a);
        boolean z = m10402I.f61722c;
        mo10313c(null);
        if (z != this.f21338t) {
            this.f21338t = z;
            m10423o0();
        }
        mo10268e1(m10402I.f61723d);
    }
}
