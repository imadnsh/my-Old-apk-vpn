package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import p000.AE1;
import p000.AbstractC13935xn2;
import p000.AbstractC6490eM;
import p000.AbstractC8194tm;
import p000.C11254hL1;
import p000.C12915rZ1;
import p000.C13078sZ1;
import p000.C13567vZ1;
import p000.C13730wZ1;
import p000.C14175zE1;
import p000.IE1;
import p000.JE1;
import p000.RunnableC1464W3;
import p000.ZJ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class StaggeredGridLayoutManager extends AbstractC1900l implements IE1 {

    /* renamed from: B */
    public final C11254hL1 f21346B;

    /* renamed from: C */
    public final int f21347C;

    /* renamed from: D */
    public boolean f21348D;

    /* renamed from: E */
    public boolean f21349E;

    /* renamed from: F */
    public C13567vZ1 f21350F;

    /* renamed from: G */
    public final Rect f21351G;

    /* renamed from: H */
    public final C12915rZ1 f21352H;

    /* renamed from: I */
    public final boolean f21353I;

    /* renamed from: J */
    public int[] f21354J;

    /* renamed from: K */
    public final RunnableC1464W3 f21355K;

    /* renamed from: p */
    public final int f21356p;

    /* renamed from: q */
    public final C13730wZ1[] f21357q;

    /* renamed from: r */
    public final AbstractC8194tm f21358r;

    /* renamed from: s */
    public final AbstractC8194tm f21359s;

    /* renamed from: t */
    public final int f21360t;

    /* renamed from: u */
    public int f21361u;

    /* renamed from: v */
    public final ZJ0 f21362v;

    /* renamed from: w */
    public boolean f21363w;

    /* renamed from: y */
    public final BitSet f21365y;

    /* renamed from: x */
    public boolean f21364x = false;

    /* renamed from: z */
    public int f21366z = -1;

    /* renamed from: A */
    public int f21345A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f21356p = -1;
        this.f21363w = false;
        C11254hL1 c11254hL1 = new C11254hL1();
        this.f21346B = c11254hL1;
        this.f21347C = 2;
        this.f21351G = new Rect();
        this.f21352H = new C12915rZ1(this);
        this.f21353I = true;
        this.f21355K = new RunnableC1464W3(this, 29);
        C14175zE1 m10402I = AbstractC1900l.m10402I(context, attributeSet, i, i2);
        int i3 = m10402I.f61720a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo10313c(null);
        if (i3 != this.f21360t) {
            this.f21360t = i3;
            AbstractC8194tm abstractC8194tm = this.f21358r;
            this.f21358r = this.f21359s;
            this.f21359s = abstractC8194tm;
            m10423o0();
        }
        int i4 = m10402I.f61721b;
        mo10313c(null);
        if (i4 != this.f21356p) {
            c11254hL1.m30039b();
            m10423o0();
            this.f21356p = i4;
            this.f21365y = new BitSet(this.f21356p);
            this.f21357q = new C13730wZ1[this.f21356p];
            for (int i5 = 0; i5 < this.f21356p; i5++) {
                this.f21357q[i5] = new C13730wZ1(this, i5);
            }
            m10423o0();
        }
        boolean z = m10402I.f61722c;
        mo10313c(null);
        C13567vZ1 c13567vZ1 = this.f21350F;
        if (c13567vZ1 != null && c13567vZ1.f59148h != z) {
            c13567vZ1.f59148h = z;
        }
        this.f21363w = z;
        m10423o0();
        ZJ0 zj0 = new ZJ0();
        zj0.f19154a = true;
        zj0.f19159f = 0;
        zj0.f19160g = 0;
        this.f21362v = zj0;
        this.f21358r = AbstractC8194tm.m34746a(this, this.f21360t);
        this.f21359s = AbstractC8194tm.m34746a(this, 1 - this.f21360t);
    }

    /* renamed from: d1 */
    public static int m10330d1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: A0 */
    public final void mo1900A0(RecyclerView recyclerView, int i) {
        C1895g c1895g = new C1895g(recyclerView.getContext());
        c1895g.f21419a = i;
        m10409B0(c1895g);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: C0 */
    public final boolean mo10254C0() {
        return this.f21350F == null;
    }

    /* renamed from: D0 */
    public final boolean m10331D0() {
        int m10338K0;
        if (m10428v() != 0 && this.f21347C != 0 && this.f21450g) {
            if (this.f21364x) {
                m10338K0 = m10339L0();
                m10338K0();
            } else {
                m10338K0 = m10338K0();
                m10339L0();
            }
            if (m10338K0 == 0 && m10345P0() != null) {
                this.f21346B.m30039b();
                this.f21449f = true;
                m10423o0();
                return true;
            }
        }
        return false;
    }

    /* renamed from: E0 */
    public final int m10332E0(JE1 je1) {
        if (m10428v() == 0) {
            return 0;
        }
        boolean z = !this.f21353I;
        return AbstractC6490eM.m29086s(je1, this.f21358r, m10335H0(z), m10334G0(z), this, this.f21353I, this.f21364x);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x025d, code lost:
    
        m10352V0(r20, r3);
     */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m10333F0(androidx.recyclerview.widget.C1901m r20, p000.ZJ0 r21, p000.JE1 r22) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m10333F0(androidx.recyclerview.widget.m, ZJ0, JE1):int");
    }

    /* renamed from: G0 */
    public final View m10334G0(boolean z) {
        int mo2773k = this.f21358r.mo2773k();
        int mo2769g = this.f21358r.mo2769g();
        View view = null;
        for (int m10428v = m10428v() - 1; m10428v >= 0; m10428v--) {
            View m10427u = m10427u(m10428v);
            int mo2767e = this.f21358r.mo2767e(m10427u);
            int mo2764b = this.f21358r.mo2764b(m10427u);
            if (mo2764b > mo2773k && mo2767e < mo2769g) {
                if (mo2764b <= mo2769g || !z) {
                    return m10427u;
                }
                if (view == null) {
                    view = m10427u;
                }
            }
        }
        return view;
    }

    /* renamed from: H0 */
    public final View m10335H0(boolean z) {
        int mo2773k = this.f21358r.mo2773k();
        int mo2769g = this.f21358r.mo2769g();
        int m10428v = m10428v();
        View view = null;
        for (int i = 0; i < m10428v; i++) {
            View m10427u = m10427u(i);
            int mo2767e = this.f21358r.mo2767e(m10427u);
            if (this.f21358r.mo2764b(m10427u) > mo2773k && mo2767e < mo2769g) {
                if (mo2767e >= mo2773k || !z) {
                    return m10427u;
                }
                if (view == null) {
                    view = m10427u;
                }
            }
        }
        return view;
    }

    /* renamed from: I0 */
    public final void m10336I0(C1901m c1901m, JE1 je1, boolean z) {
        int mo2769g;
        int m10340M0 = m10340M0(Integer.MIN_VALUE);
        if (m10340M0 != Integer.MIN_VALUE && (mo2769g = this.f21358r.mo2769g() - m10340M0) > 0) {
            int i = mo2769g - (-m10356Z0(-mo2769g, je1, c1901m));
            if (!z || i <= 0) {
                return;
            }
            this.f21358r.mo2777o(i);
        }
    }

    /* renamed from: J0 */
    public final void m10337J0(C1901m c1901m, JE1 je1, boolean z) {
        int mo2773k;
        int m10341N0 = m10341N0(Integer.MAX_VALUE);
        if (m10341N0 != Integer.MAX_VALUE && (mo2773k = m10341N0 - this.f21358r.mo2773k()) > 0) {
            int m10356Z0 = mo2773k - m10356Z0(mo2773k, je1, c1901m);
            if (!z || m10356Z0 <= 0) {
                return;
            }
            this.f21358r.mo2777o(-m10356Z0);
        }
    }

    /* renamed from: K0 */
    public final int m10338K0() {
        if (m10428v() == 0) {
            return 0;
        }
        return AbstractC1900l.m10401H(m10427u(0));
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: L */
    public final boolean mo10296L() {
        return this.f21347C != 0;
    }

    /* renamed from: L0 */
    public final int m10339L0() {
        int m10428v = m10428v();
        if (m10428v == 0) {
            return 0;
        }
        return AbstractC1900l.m10401H(m10427u(m10428v - 1));
    }

    /* renamed from: M0 */
    public final int m10340M0(int i) {
        int m35476f = this.f21357q[0].m35476f(i);
        for (int i2 = 1; i2 < this.f21356p; i2++) {
            int m35476f2 = this.f21357q[i2].m35476f(i);
            if (m35476f2 > m35476f) {
                m35476f = m35476f2;
            }
        }
        return m35476f;
    }

    /* renamed from: N0 */
    public final int m10341N0(int i) {
        int m35478h = this.f21357q[0].m35478h(i);
        for (int i2 = 1; i2 < this.f21356p; i2++) {
            int m35478h2 = this.f21357q[i2].m35478h(i);
            if (m35478h2 < m35478h) {
                m35478h = m35478h2;
            }
        }
        return m35478h;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: O */
    public final void mo10342O(int i) {
        super.mo10342O(i);
        for (int i2 = 0; i2 < this.f21356p; i2++) {
            C13730wZ1 c13730wZ1 = this.f21357q[i2];
            int i3 = c13730wZ1.f59778b;
            if (i3 != Integer.MIN_VALUE) {
                c13730wZ1.f59778b = i3 + i;
            }
            int i4 = c13730wZ1.f59779c;
            if (i4 != Integer.MIN_VALUE) {
                c13730wZ1.f59779c = i4 + i;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6  */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m10343O0(int r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m10343O0(int, int, int):void");
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: P */
    public final void mo10344P(int i) {
        super.mo10344P(i);
        for (int i2 = 0; i2 < this.f21356p; i2++) {
            C13730wZ1 c13730wZ1 = this.f21357q[i2];
            int i3 = c13730wZ1.f59778b;
            if (i3 != Integer.MIN_VALUE) {
                c13730wZ1.f59778b = i3 + i;
            }
            int i4 = c13730wZ1.f59779c;
            if (i4 != Integer.MIN_VALUE) {
                c13730wZ1.f59779c = i4 + i;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View m10345P0() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m10345P0():android.view.View");
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: Q */
    public final void mo10346Q() {
        this.f21346B.m30039b();
        for (int i = 0; i < this.f21356p; i++) {
            this.f21357q[i].m35472b();
        }
    }

    /* renamed from: Q0 */
    public final boolean m10347Q0() {
        return m10410C() == 1;
    }

    /* renamed from: R0 */
    public final void m10348R0(View view, int i, int i2) {
        RecyclerView recyclerView = this.f21445b;
        Rect rect = this.f21351G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.getItemDecorInsetsForChild(view));
        }
        C13078sZ1 c13078sZ1 = (C13078sZ1) view.getLayoutParams();
        int m10330d1 = m10330d1(i, ((ViewGroup.MarginLayoutParams) c13078sZ1).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c13078sZ1).rightMargin + rect.right);
        int m10330d12 = m10330d1(i2, ((ViewGroup.MarginLayoutParams) c13078sZ1).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c13078sZ1).bottomMargin + rect.bottom);
        if (m10431x0(view, m10330d1, m10330d12, c13078sZ1)) {
            view.measure(m10330d1, m10330d12);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: S */
    public final void mo10303S(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f21445b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f21355K);
        }
        for (int i = 0; i < this.f21356p; i++) {
            this.f21357q[i].m35472b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01aa, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a6, code lost:
    
        if ((r11 < m10338K0()) != r16.f21364x) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0414, code lost:
    
        if (m10331D0() != false) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0198, code lost:
    
        if (r16.f21364x != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a8, code lost:
    
        r11 = false;
     */
    /* renamed from: S0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m10349S0(androidx.recyclerview.widget.C1901m r17, p000.JE1 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m10349S0(androidx.recyclerview.widget.m, JE1, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x004f, code lost:
    
        if (r8.f21360t == 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0055, code lost:
    
        if (r8.f21360t == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0061, code lost:
    
        if (m10347Q0() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x006d, code lost:
    
        if (m10347Q0() == false) goto L37;
     */
    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View mo10258T(android.view.View r9, int r10, androidx.recyclerview.widget.C1901m r11, p000.JE1 r12) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.mo10258T(android.view.View, int, androidx.recyclerview.widget.m, JE1):android.view.View");
    }

    /* renamed from: T0 */
    public final boolean m10350T0(int i) {
        if (this.f21360t == 0) {
            return (i == -1) != this.f21364x;
        }
        return ((i == -1) == this.f21364x) == m10347Q0();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: U */
    public final void mo10306U(AccessibilityEvent accessibilityEvent) {
        super.mo10306U(accessibilityEvent);
        if (m10428v() > 0) {
            View m10335H0 = m10335H0(false);
            View m10334G0 = m10334G0(false);
            if (m10335H0 == null || m10334G0 == null) {
                return;
            }
            int m10401H = AbstractC1900l.m10401H(m10335H0);
            int m10401H2 = AbstractC1900l.m10401H(m10334G0);
            if (m10401H < m10401H2) {
                accessibilityEvent.setFromIndex(m10401H);
                accessibilityEvent.setToIndex(m10401H2);
            } else {
                accessibilityEvent.setFromIndex(m10401H2);
                accessibilityEvent.setToIndex(m10401H);
            }
        }
    }

    /* renamed from: U0 */
    public final void m10351U0(int i, JE1 je1) {
        int m10338K0;
        int i2;
        if (i > 0) {
            m10338K0 = m10339L0();
            i2 = 1;
        } else {
            m10338K0 = m10338K0();
            i2 = -1;
        }
        ZJ0 zj0 = this.f21362v;
        zj0.f19154a = true;
        m10358b1(m10338K0, je1);
        m10357a1(i2);
        zj0.f19156c = m10338K0 + zj0.f19157d;
        zj0.f19155b = Math.abs(i);
    }

    /* renamed from: V0 */
    public final void m10352V0(C1901m c1901m, ZJ0 zj0) {
        if (!zj0.f19154a || zj0.f19162i) {
            return;
        }
        if (zj0.f19155b == 0) {
            if (zj0.f19158e == -1) {
                m10353W0(c1901m, zj0.f19160g);
                return;
            } else {
                m10354X0(c1901m, zj0.f19159f);
                return;
            }
        }
        int i = 1;
        if (zj0.f19158e == -1) {
            int i2 = zj0.f19159f;
            int m35478h = this.f21357q[0].m35478h(i2);
            while (i < this.f21356p) {
                int m35478h2 = this.f21357q[i].m35478h(i2);
                if (m35478h2 > m35478h) {
                    m35478h = m35478h2;
                }
                i++;
            }
            int i3 = i2 - m35478h;
            m10353W0(c1901m, i3 < 0 ? zj0.f19160g : zj0.f19160g - Math.min(i3, zj0.f19155b));
            return;
        }
        int i4 = zj0.f19160g;
        int m35476f = this.f21357q[0].m35476f(i4);
        while (i < this.f21356p) {
            int m35476f2 = this.f21357q[i].m35476f(i4);
            if (m35476f2 < m35476f) {
                m35476f = m35476f2;
            }
            i++;
        }
        int i5 = m35476f - zj0.f19160g;
        m10354X0(c1901m, i5 < 0 ? zj0.f19159f : Math.min(i5, zj0.f19155b) + zj0.f19159f);
    }

    /* renamed from: W0 */
    public final void m10353W0(C1901m c1901m, int i) {
        for (int m10428v = m10428v() - 1; m10428v >= 0; m10428v--) {
            View m10427u = m10427u(m10428v);
            if (this.f21358r.mo2767e(m10427u) < i || this.f21358r.mo2776n(m10427u) < i) {
                return;
            }
            C13078sZ1 c13078sZ1 = (C13078sZ1) m10427u.getLayoutParams();
            c13078sZ1.getClass();
            if (c13078sZ1.f57058e.f59777a.size() == 1) {
                return;
            }
            C13730wZ1 c13730wZ1 = c13078sZ1.f57058e;
            ArrayList arrayList = c13730wZ1.f59777a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            C13078sZ1 c13078sZ12 = (C13078sZ1) view.getLayoutParams();
            c13078sZ12.f57058e = null;
            if (c13078sZ12.f122a.isRemoved() || c13078sZ12.f122a.isUpdated()) {
                c13730wZ1.f59780d -= c13730wZ1.f59782f.f21358r.mo2765c(view);
            }
            if (size == 1) {
                c13730wZ1.f59778b = Integer.MIN_VALUE;
            }
            c13730wZ1.f59779c = Integer.MIN_VALUE;
            m10421l0(m10427u, c1901m);
        }
    }

    /* renamed from: X0 */
    public final void m10354X0(C1901m c1901m, int i) {
        while (m10428v() > 0) {
            View m10427u = m10427u(0);
            if (this.f21358r.mo2764b(m10427u) > i || this.f21358r.mo2775m(m10427u) > i) {
                return;
            }
            C13078sZ1 c13078sZ1 = (C13078sZ1) m10427u.getLayoutParams();
            c13078sZ1.getClass();
            if (c13078sZ1.f57058e.f59777a.size() == 1) {
                return;
            }
            C13730wZ1 c13730wZ1 = c13078sZ1.f57058e;
            ArrayList arrayList = c13730wZ1.f59777a;
            View view = (View) arrayList.remove(0);
            C13078sZ1 c13078sZ12 = (C13078sZ1) view.getLayoutParams();
            c13078sZ12.f57058e = null;
            if (arrayList.size() == 0) {
                c13730wZ1.f59779c = Integer.MIN_VALUE;
            }
            if (c13078sZ12.f122a.isRemoved() || c13078sZ12.f122a.isUpdated()) {
                c13730wZ1.f59780d -= c13730wZ1.f59782f.f21358r.mo2765c(view);
            }
            c13730wZ1.f59778b = Integer.MIN_VALUE;
            m10421l0(m10427u, c1901m);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: Y */
    public final void mo10260Y(int i, int i2) {
        m10343O0(i, i2, 1);
    }

    /* renamed from: Y0 */
    public final void m10355Y0() {
        if (this.f21360t == 1 || !m10347Q0()) {
            this.f21364x = this.f21363w;
        } else {
            this.f21364x = !this.f21363w;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: Z */
    public final void mo10262Z() {
        this.f21346B.m30039b();
        m10423o0();
    }

    /* renamed from: Z0 */
    public final int m10356Z0(int i, JE1 je1, C1901m c1901m) {
        if (m10428v() == 0 || i == 0) {
            return 0;
        }
        m10351U0(i, je1);
        ZJ0 zj0 = this.f21362v;
        int m10333F0 = m10333F0(c1901m, zj0, je1);
        if (zj0.f19155b >= m10333F0) {
            i = i < 0 ? -m10333F0 : m10333F0;
        }
        this.f21358r.mo2777o(-i);
        this.f21348D = this.f21364x;
        zj0.f19155b = 0;
        m10352V0(c1901m, zj0);
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
    
        if ((r4 < m10338K0()) != r3.f21364x) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3.f21364x != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r1 = 1;
     */
    @Override // p000.IE1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF mo3435a(int r4) {
        /*
            r3 = this;
            int r0 = r3.m10428v()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto Le
            boolean r4 = r3.f21364x
            if (r4 == 0) goto L1b
        Lc:
            r1 = r2
            goto L1b
        Le:
            int r0 = r3.m10338K0()
            if (r4 >= r0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r0 = r3.f21364x
            if (r4 == r0) goto Lc
        L1b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L24
            r4 = 0
            return r4
        L24:
            int r0 = r3.f21360t
            r2 = 0
            if (r0 != 0) goto L2f
            float r0 = (float) r1
            r4.x = r0
            r4.y = r2
            return r4
        L2f:
            r4.x = r2
            float r0 = (float) r1
            r4.y = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.mo3435a(int):android.graphics.PointF");
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: a0 */
    public final void mo10263a0(int i, int i2) {
        m10343O0(i, i2, 8);
    }

    /* renamed from: a1 */
    public final void m10357a1(int i) {
        ZJ0 zj0 = this.f21362v;
        zj0.f19158e = i;
        zj0.f19157d = this.f21364x != (i == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: b0 */
    public final void mo10264b0(int i, int i2) {
        m10343O0(i, i2, 2);
    }

    /* renamed from: b1 */
    public final void m10358b1(int i, JE1 je1) {
        int i2;
        int i3;
        int i4;
        ZJ0 zj0 = this.f21362v;
        boolean z = false;
        zj0.f19155b = 0;
        zj0.f19156c = i;
        C1895g c1895g = this.f21448e;
        if (c1895g == null || !c1895g.f21423e || (i4 = je1.f6974a) == -1) {
            i2 = 0;
            i3 = 0;
        } else {
            if (this.f21364x == (i4 < i)) {
                i2 = this.f21358r.mo2774l();
                i3 = 0;
            } else {
                i3 = this.f21358r.mo2774l();
                i2 = 0;
            }
        }
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView == null || !recyclerView.mClipToPadding) {
            zj0.f19160g = this.f21358r.mo2768f() + i2;
            zj0.f19159f = -i3;
        } else {
            zj0.f19159f = this.f21358r.mo2773k() - i3;
            zj0.f19160g = this.f21358r.mo2769g() + i2;
        }
        zj0.f19161h = false;
        zj0.f19154a = true;
        if (this.f21358r.mo2771i() == 0 && this.f21358r.mo2768f() == 0) {
            z = true;
        }
        zj0.f19162i = z;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: c */
    public final void mo10313c(String str) {
        if (this.f21350F == null) {
            super.mo10313c(str);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: c0 */
    public final void mo10265c0(int i, int i2) {
        m10343O0(i, i2, 4);
    }

    /* renamed from: c1 */
    public final void m10359c1(C13730wZ1 c13730wZ1, int i, int i2) {
        int i3 = c13730wZ1.f59780d;
        int i4 = c13730wZ1.f59781e;
        if (i != -1) {
            int i5 = c13730wZ1.f59779c;
            if (i5 == Integer.MIN_VALUE) {
                c13730wZ1.m35471a();
                i5 = c13730wZ1.f59779c;
            }
            if (i5 - i3 >= i2) {
                this.f21365y.set(i4, false);
                return;
            }
            return;
        }
        int i6 = c13730wZ1.f59778b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) c13730wZ1.f59777a.get(0);
            C13078sZ1 c13078sZ1 = (C13078sZ1) view.getLayoutParams();
            c13730wZ1.f59778b = c13730wZ1.f59782f.f21358r.mo2767e(view);
            c13078sZ1.getClass();
            i6 = c13730wZ1.f59778b;
        }
        if (i6 + i3 <= i2) {
            this.f21365y.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: d */
    public final boolean mo10315d() {
        return this.f21360t == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: d0 */
    public final void mo10266d0(C1901m c1901m, JE1 je1) {
        m10349S0(c1901m, je1, true);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: e */
    public final boolean mo10317e() {
        return this.f21360t == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: e0 */
    public final void mo10267e0(JE1 je1) {
        this.f21366z = -1;
        this.f21345A = Integer.MIN_VALUE;
        this.f21350F = null;
        this.f21352H.m33839a();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: f */
    public final boolean mo10269f(AE1 ae1) {
        return ae1 instanceof C13078sZ1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: f0 */
    public final void mo10318f0(Parcelable parcelable) {
        if (parcelable instanceof C13567vZ1) {
            C13567vZ1 c13567vZ1 = (C13567vZ1) parcelable;
            this.f21350F = c13567vZ1;
            if (this.f21366z != -1) {
                c13567vZ1.f59144d = null;
                c13567vZ1.f59143c = 0;
                c13567vZ1.f59141a = -1;
                c13567vZ1.f59142b = -1;
                c13567vZ1.f59144d = null;
                c13567vZ1.f59143c = 0;
                c13567vZ1.f59145e = 0;
                c13567vZ1.f59146f = null;
                c13567vZ1.f59147g = null;
            }
            m10423o0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: g0 */
    public final Parcelable mo10320g0() {
        int m35478h;
        int mo2773k;
        int[] iArr;
        C13567vZ1 c13567vZ1 = this.f21350F;
        if (c13567vZ1 != null) {
            C13567vZ1 c13567vZ12 = new C13567vZ1();
            c13567vZ12.f59143c = c13567vZ1.f59143c;
            c13567vZ12.f59141a = c13567vZ1.f59141a;
            c13567vZ12.f59142b = c13567vZ1.f59142b;
            c13567vZ12.f59144d = c13567vZ1.f59144d;
            c13567vZ12.f59145e = c13567vZ1.f59145e;
            c13567vZ12.f59146f = c13567vZ1.f59146f;
            c13567vZ12.f59148h = c13567vZ1.f59148h;
            c13567vZ12.f59149i = c13567vZ1.f59149i;
            c13567vZ12.f59150j = c13567vZ1.f59150j;
            c13567vZ12.f59147g = c13567vZ1.f59147g;
            return c13567vZ12;
        }
        C13567vZ1 c13567vZ13 = new C13567vZ1();
        c13567vZ13.f59148h = this.f21363w;
        c13567vZ13.f59149i = this.f21348D;
        c13567vZ13.f59150j = this.f21349E;
        C11254hL1 c11254hL1 = this.f21346B;
        if (c11254hL1 == null || (iArr = (int[]) c11254hL1.f46234a) == null) {
            c13567vZ13.f59145e = 0;
        } else {
            c13567vZ13.f59146f = iArr;
            c13567vZ13.f59145e = iArr.length;
            c13567vZ13.f59147g = (ArrayList) c11254hL1.f46235b;
        }
        if (m10428v() <= 0) {
            c13567vZ13.f59141a = -1;
            c13567vZ13.f59142b = -1;
            c13567vZ13.f59143c = 0;
            return c13567vZ13;
        }
        c13567vZ13.f59141a = this.f21348D ? m10339L0() : m10338K0();
        View m10334G0 = this.f21364x ? m10334G0(true) : m10335H0(true);
        c13567vZ13.f59142b = m10334G0 != null ? AbstractC1900l.m10401H(m10334G0) : -1;
        int i = this.f21356p;
        c13567vZ13.f59143c = i;
        c13567vZ13.f59144d = new int[i];
        for (int i2 = 0; i2 < this.f21356p; i2++) {
            if (this.f21348D) {
                m35478h = this.f21357q[i2].m35476f(Integer.MIN_VALUE);
                if (m35478h != Integer.MIN_VALUE) {
                    mo2773k = this.f21358r.mo2769g();
                    m35478h -= mo2773k;
                    c13567vZ13.f59144d[i2] = m35478h;
                } else {
                    c13567vZ13.f59144d[i2] = m35478h;
                }
            } else {
                m35478h = this.f21357q[i2].m35478h(Integer.MIN_VALUE);
                if (m35478h != Integer.MIN_VALUE) {
                    mo2773k = this.f21358r.mo2773k();
                    m35478h -= mo2773k;
                    c13567vZ13.f59144d[i2] = m35478h;
                } else {
                    c13567vZ13.f59144d[i2] = m35478h;
                }
            }
        }
        return c13567vZ13;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: h */
    public final void mo10322h(int i, int i2, JE1 je1, C1893e c1893e) {
        ZJ0 zj0;
        int m35476f;
        int i3;
        if (this.f21360t != 0) {
            i = i2;
        }
        if (m10428v() == 0 || i == 0) {
            return;
        }
        m10351U0(i, je1);
        int[] iArr = this.f21354J;
        if (iArr == null || iArr.length < this.f21356p) {
            this.f21354J = new int[this.f21356p];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = this.f21356p;
            zj0 = this.f21362v;
            if (i4 >= i6) {
                break;
            }
            if (zj0.f19157d == -1) {
                m35476f = zj0.f19159f;
                i3 = this.f21357q[i4].m35478h(m35476f);
            } else {
                m35476f = this.f21357q[i4].m35476f(zj0.f19160g);
                i3 = zj0.f19160g;
            }
            int i7 = m35476f - i3;
            if (i7 >= 0) {
                this.f21354J[i5] = i7;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.f21354J, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = zj0.f19156c;
            if (i9 < 0 || i9 >= je1.m3766b()) {
                return;
            }
            c1893e.m10388a(zj0.f19156c, this.f21354J[i8]);
            zj0.f19156c += zj0.f19157d;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: h0 */
    public final void mo10360h0(int i) {
        if (i == 0) {
            m10331D0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: j */
    public final int mo10325j(JE1 je1) {
        if (m10428v() == 0) {
            return 0;
        }
        boolean z = !this.f21353I;
        return AbstractC6490eM.m29084r(je1, this.f21358r, m10335H0(z), m10334G0(z), this, this.f21353I);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: k */
    public final int mo10272k(JE1 je1) {
        return m10332E0(je1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: l */
    public final int mo10274l(JE1 je1) {
        if (m10428v() == 0) {
            return 0;
        }
        boolean z = !this.f21353I;
        return AbstractC6490eM.m29088t(je1, this.f21358r, m10335H0(z), m10334G0(z), this, this.f21353I);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: m */
    public final int mo10326m(JE1 je1) {
        if (m10428v() == 0) {
            return 0;
        }
        boolean z = !this.f21353I;
        return AbstractC6490eM.m29084r(je1, this.f21358r, m10335H0(z), m10334G0(z), this, this.f21353I);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: n */
    public final int mo10277n(JE1 je1) {
        return m10332E0(je1);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: o */
    public final int mo10279o(JE1 je1) {
        if (m10428v() == 0) {
            return 0;
        }
        boolean z = !this.f21353I;
        return AbstractC6490eM.m29088t(je1, this.f21358r, m10335H0(z), m10334G0(z), this, this.f21353I);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: p0 */
    public final int mo10281p0(int i, JE1 je1, C1901m c1901m) {
        return m10356Z0(i, je1, c1901m);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: q0 */
    public final void mo10328q0(int i) {
        C13567vZ1 c13567vZ1 = this.f21350F;
        if (c13567vZ1 != null && c13567vZ1.f59141a != i) {
            c13567vZ1.f59144d = null;
            c13567vZ1.f59143c = 0;
            c13567vZ1.f59141a = -1;
            c13567vZ1.f59142b = -1;
        }
        this.f21366z = i;
        this.f21345A = Integer.MIN_VALUE;
        m10423o0();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: r */
    public final AE1 mo10284r() {
        return this.f21360t == 0 ? new C13078sZ1(-2, -1) : new C13078sZ1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: r0 */
    public final int mo10285r0(int i, JE1 je1, C1901m c1901m) {
        return m10356Z0(i, je1, c1901m);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: s */
    public final AE1 mo10286s(Context context, AttributeSet attributeSet) {
        return new C13078sZ1(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: t */
    public final AE1 mo10287t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C13078sZ1((ViewGroup.MarginLayoutParams) layoutParams) : new C13078sZ1(layoutParams);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: u0 */
    public final void mo10288u0(Rect rect, int i, int i2) {
        int m10405g;
        int m10405g2;
        int m10413F = m10413F() + m10412E();
        int m10411D = m10411D() + m10414G();
        int i3 = this.f21360t;
        int i4 = this.f21356p;
        if (i3 == 1) {
            int height = rect.height() + m10411D;
            RecyclerView recyclerView = this.f21445b;
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            m10405g2 = AbstractC1900l.m10405g(i2, height, recyclerView.getMinimumHeight());
            m10405g = AbstractC1900l.m10405g(i, (this.f21361u * i4) + m10413F, this.f21445b.getMinimumWidth());
        } else {
            int width = rect.width() + m10413F;
            RecyclerView recyclerView2 = this.f21445b;
            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
            m10405g = AbstractC1900l.m10405g(i, width, recyclerView2.getMinimumWidth());
            m10405g2 = AbstractC1900l.m10405g(i2, (this.f21361u * i4) + m10411D, this.f21445b.getMinimumHeight());
        }
        this.f21445b.setMeasuredDimension(m10405g, m10405g2);
    }
}
