package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import io.sentry.android.core.AbstractC6925S;
import java.util.WeakHashMap;
import p000.AE1;
import p000.AbstractC13935xn2;
import p000.AbstractC9327Mm1;
import p000.C1592Y2;
import p000.C9048Hi0;
import p000.C9568Qz0;
import p000.CO0;
import p000.EO0;
import p000.JE1;
import p000.Ow2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: E */
    public boolean f21322E;

    /* renamed from: F */
    public int f21323F;

    /* renamed from: G */
    public int[] f21324G;

    /* renamed from: H */
    public View[] f21325H;

    /* renamed from: I */
    public final SparseIntArray f21326I;

    /* renamed from: J */
    public final SparseIntArray f21327J;

    /* renamed from: K */
    public final C9568Qz0 f21328K;

    /* renamed from: L */
    public final Rect f21329L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f21322E = false;
        this.f21323F = -1;
        this.f21326I = new SparseIntArray();
        this.f21327J = new SparseIntArray();
        this.f21328K = new C9568Qz0(16);
        this.f21329L = new Rect();
        m10282p1(AbstractC1900l.m10402I(context, attributeSet, i, i2).f61721b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: C0 */
    public final boolean mo10254C0() {
        return this.f21344z == null && !this.f21322E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: E0 */
    public final void mo10255E0(JE1 je1, EO0 eo0, C1893e c1893e) {
        int i;
        int i2 = this.f21323F;
        for (int i3 = 0; i3 < this.f21323F && (i = eo0.f3328d) >= 0 && i < je1.m3766b() && i2 > 0; i3++) {
            c1893e.m10388a(eo0.f3328d, Math.max(0, eo0.f3331g));
            this.f21328K.getClass();
            i2--;
            eo0.f3328d += eo0.f3329e;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: J */
    public final int mo10256J(C1901m c1901m, JE1 je1) {
        if (this.f21334p == 0) {
            return this.f21323F;
        }
        if (je1.m3766b() < 1) {
            return 0;
        }
        return m10275l1(je1.m3766b() - 1, je1, c1901m) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: R0 */
    public final View mo10257R0(C1901m c1901m, JE1 je1, boolean z, boolean z2) {
        int i;
        int i2;
        int m10428v = m10428v();
        int i3 = 1;
        if (z2) {
            i2 = m10428v() - 1;
            i = -1;
            i3 = -1;
        } else {
            i = m10428v;
            i2 = 0;
        }
        int m3766b = je1.m3766b();
        m10294J0();
        int mo2773k = this.f21336r.mo2773k();
        int mo2769g = this.f21336r.mo2769g();
        View view = null;
        View view2 = null;
        while (i2 != i) {
            View m10427u = m10427u(i2);
            int m10401H = AbstractC1900l.m10401H(m10427u);
            if (m10401H >= 0 && m10401H < m3766b && m10276m1(m10401H, je1, c1901m) == 0) {
                if (((AE1) m10427u.getLayoutParams()).f122a.isRemoved()) {
                    if (view2 == null) {
                        view2 = m10427u;
                    }
                } else {
                    if (this.f21336r.mo2767e(m10427u) < mo2769g && this.f21336r.mo2764b(m10427u) >= mo2773k) {
                        return m10427u;
                    }
                    if (view == null) {
                        view = m10427u;
                    }
                }
            }
            i2 += i3;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e0, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0105, code lost:
    
        if (r13 == (r2 > r8)) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x001f, code lost:
    
        if (r22.f21444a.f21375c.contains(r3) != false) goto L10;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View mo10258T(android.view.View r23, int r24, androidx.recyclerview.widget.C1901m r25, p000.JE1 r26) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo10258T(android.view.View, int, androidx.recyclerview.widget.m, JE1):android.view.View");
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: V */
    public final void mo317V(C1901m c1901m, JE1 je1, C1592Y2 c1592y2) {
        super.mo317V(c1901m, je1, c1592y2);
        c1592y2.m8371n(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: X */
    public final void mo318X(C1901m c1901m, JE1 je1, View view, C1592Y2 c1592y2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C9048Hi0)) {
            m10417W(c1592y2, view);
            return;
        }
        C9048Hi0 c9048Hi0 = (C9048Hi0) layoutParams;
        int m10275l1 = m10275l1(c9048Hi0.f122a.getLayoutPosition(), je1, c1901m);
        if (this.f21334p == 0) {
            c1592y2.m8374q(Ow2.m5453v(c9048Hi0.f5941e, c9048Hi0.f5942f, m10275l1, 1, false));
        } else {
            c1592y2.m8374q(Ow2.m5453v(m10275l1, 1, c9048Hi0.f5941e, c9048Hi0.f5942f, false));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
    
        r22.f2650b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v34 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: X0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo10259X0(androidx.recyclerview.widget.C1901m r19, p000.JE1 r20, p000.EO0 r21, p000.DO0 r22) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo10259X0(androidx.recyclerview.widget.m, JE1, EO0, DO0):void");
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: Y */
    public final void mo10260Y(int i, int i2) {
        C9568Qz0 c9568Qz0 = this.f21328K;
        c9568Qz0.m6150u();
        ((SparseIntArray) c9568Qz0.f12838b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: Y0 */
    public final void mo10261Y0(C1901m c1901m, JE1 je1, CO0 co0, int i) {
        m10283q1();
        if (je1.m3766b() > 0 && !je1.f6980g) {
            boolean z = i == 1;
            int m10276m1 = m10276m1(co0.f1847b, je1, c1901m);
            if (z) {
                while (m10276m1 > 0) {
                    int i2 = co0.f1847b;
                    if (i2 <= 0) {
                        break;
                    }
                    int i3 = i2 - 1;
                    co0.f1847b = i3;
                    m10276m1 = m10276m1(i3, je1, c1901m);
                }
            } else {
                int m3766b = je1.m3766b() - 1;
                int i4 = co0.f1847b;
                while (i4 < m3766b) {
                    int i5 = i4 + 1;
                    int m10276m12 = m10276m1(i5, je1, c1901m);
                    if (m10276m12 <= m10276m1) {
                        break;
                    }
                    i4 = i5;
                    m10276m1 = m10276m12;
                }
                co0.f1847b = i4;
            }
        }
        m10271j1();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: Z */
    public final void mo10262Z() {
        C9568Qz0 c9568Qz0 = this.f21328K;
        c9568Qz0.m6150u();
        ((SparseIntArray) c9568Qz0.f12838b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: a0 */
    public final void mo10263a0(int i, int i2) {
        C9568Qz0 c9568Qz0 = this.f21328K;
        c9568Qz0.m6150u();
        ((SparseIntArray) c9568Qz0.f12838b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: b0 */
    public final void mo10264b0(int i, int i2) {
        C9568Qz0 c9568Qz0 = this.f21328K;
        c9568Qz0.m6150u();
        ((SparseIntArray) c9568Qz0.f12838b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: c0 */
    public final void mo10265c0(int i, int i2) {
        C9568Qz0 c9568Qz0 = this.f21328K;
        c9568Qz0.m6150u();
        ((SparseIntArray) c9568Qz0.f12838b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: d0 */
    public final void mo10266d0(C1901m c1901m, JE1 je1) {
        boolean z = je1.f6980g;
        SparseIntArray sparseIntArray = this.f21327J;
        SparseIntArray sparseIntArray2 = this.f21326I;
        if (z) {
            int m10428v = m10428v();
            for (int i = 0; i < m10428v; i++) {
                C9048Hi0 c9048Hi0 = (C9048Hi0) m10427u(i).getLayoutParams();
                int layoutPosition = c9048Hi0.f122a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, c9048Hi0.f5942f);
                sparseIntArray.put(layoutPosition, c9048Hi0.f5941e);
            }
        }
        super.mo10266d0(c1901m, je1);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: e0 */
    public final void mo10267e0(JE1 je1) {
        super.mo10267e0(je1);
        this.f21322E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: e1 */
    public final void mo10268e1(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo10268e1(false);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: f */
    public final boolean mo10269f(AE1 ae1) {
        return ae1 instanceof C9048Hi0;
    }

    /* renamed from: i1 */
    public final void m10270i1(int i) {
        int i2;
        int[] iArr = this.f21324G;
        int i3 = this.f21323F;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.f21324G = iArr;
    }

    /* renamed from: j1 */
    public final void m10271j1() {
        View[] viewArr = this.f21325H;
        if (viewArr == null || viewArr.length != this.f21323F) {
            this.f21325H = new View[this.f21323F];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: k */
    public final int mo10272k(JE1 je1) {
        return m10291G0(je1);
    }

    /* renamed from: k1 */
    public final int m10273k1(int i, int i2) {
        if (this.f21334p != 1 || !m10309W0()) {
            int[] iArr = this.f21324G;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.f21324G;
        int i3 = this.f21323F;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: l */
    public final int mo10274l(JE1 je1) {
        return m10292H0(je1);
    }

    /* renamed from: l1 */
    public final int m10275l1(int i, JE1 je1, C1901m c1901m) {
        boolean z = je1.f6980g;
        C9568Qz0 c9568Qz0 = this.f21328K;
        if (!z) {
            int i2 = this.f21323F;
            c9568Qz0.getClass();
            return C9568Qz0.m6128p(i, i2);
        }
        int m10436b = c1901m.m10436b(i);
        if (m10436b != -1) {
            int i3 = this.f21323F;
            c9568Qz0.getClass();
            return C9568Qz0.m6128p(m10436b, i3);
        }
        AbstractC6925S.m30769z("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    /* renamed from: m1 */
    public final int m10276m1(int i, JE1 je1, C1901m c1901m) {
        boolean z = je1.f6980g;
        C9568Qz0 c9568Qz0 = this.f21328K;
        if (!z) {
            int i2 = this.f21323F;
            c9568Qz0.getClass();
            return i % i2;
        }
        int i3 = this.f21327J.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int m10436b = c1901m.m10436b(i);
        if (m10436b != -1) {
            int i4 = this.f21323F;
            c9568Qz0.getClass();
            return m10436b % i4;
        }
        AbstractC6925S.m30769z("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: n */
    public final int mo10277n(JE1 je1) {
        return m10291G0(je1);
    }

    /* renamed from: n1 */
    public final int m10278n1(int i, JE1 je1, C1901m c1901m) {
        boolean z = je1.f6980g;
        C9568Qz0 c9568Qz0 = this.f21328K;
        if (!z) {
            c9568Qz0.getClass();
            return 1;
        }
        int i2 = this.f21326I.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (c1901m.m10436b(i) != -1) {
            c9568Qz0.getClass();
            return 1;
        }
        AbstractC6925S.m30769z("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: o */
    public final int mo10279o(JE1 je1) {
        return m10292H0(je1);
    }

    /* renamed from: o1 */
    public final void m10280o1(View view, int i, boolean z) {
        int i2;
        int i3;
        C9048Hi0 c9048Hi0 = (C9048Hi0) view.getLayoutParams();
        Rect rect = c9048Hi0.f123b;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c9048Hi0).topMargin + ((ViewGroup.MarginLayoutParams) c9048Hi0).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c9048Hi0).leftMargin + ((ViewGroup.MarginLayoutParams) c9048Hi0).rightMargin;
        int m10273k1 = m10273k1(c9048Hi0.f5941e, c9048Hi0.f5942f);
        if (this.f21334p == 1) {
            i3 = AbstractC1900l.m10406w(m10273k1, i, i5, ((ViewGroup.MarginLayoutParams) c9048Hi0).width, false);
            i2 = AbstractC1900l.m10406w(this.f21336r.mo2774l(), this.f21456m, i4, ((ViewGroup.MarginLayoutParams) c9048Hi0).height, true);
        } else {
            int m10406w = AbstractC1900l.m10406w(m10273k1, i, i4, ((ViewGroup.MarginLayoutParams) c9048Hi0).height, false);
            int m10406w2 = AbstractC1900l.m10406w(this.f21336r.mo2774l(), this.f21455l, i5, ((ViewGroup.MarginLayoutParams) c9048Hi0).width, true);
            i2 = m10406w;
            i3 = m10406w2;
        }
        AE1 ae1 = (AE1) view.getLayoutParams();
        if (z ? m10433z0(view, i3, i2, ae1) : m10431x0(view, i3, i2, ae1)) {
            view.measure(i3, i2);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: p0 */
    public final int mo10281p0(int i, JE1 je1, C1901m c1901m) {
        m10283q1();
        m10271j1();
        return super.mo10281p0(i, je1, c1901m);
    }

    /* renamed from: p1 */
    public final void m10282p1(int i) {
        if (i == this.f21323F) {
            return;
        }
        this.f21322E = true;
        if (i < 1) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Span count should be at least 1. Provided "));
        }
        this.f21323F = i;
        this.f21328K.m6150u();
        m10423o0();
    }

    /* renamed from: q1 */
    public final void m10283q1() {
        int m10411D;
        int m10414G;
        if (this.f21334p == 1) {
            m10411D = this.f21457n - m10413F();
            m10414G = m10412E();
        } else {
            m10411D = this.f21458o - m10411D();
            m10414G = m10414G();
        }
        m10270i1(m10411D - m10414G);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: r */
    public final AE1 mo10284r() {
        return this.f21334p == 0 ? new C9048Hi0(-2, -1) : new C9048Hi0(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: r0 */
    public final int mo10285r0(int i, JE1 je1, C1901m c1901m) {
        m10283q1();
        m10271j1();
        return super.mo10285r0(i, je1, c1901m);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: s */
    public final AE1 mo10286s(Context context, AttributeSet attributeSet) {
        C9048Hi0 c9048Hi0 = new C9048Hi0(context, attributeSet);
        c9048Hi0.f5941e = -1;
        c9048Hi0.f5942f = 0;
        return c9048Hi0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: t */
    public final AE1 mo10287t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C9048Hi0 c9048Hi0 = new C9048Hi0((ViewGroup.MarginLayoutParams) layoutParams);
            c9048Hi0.f5941e = -1;
            c9048Hi0.f5942f = 0;
            return c9048Hi0;
        }
        C9048Hi0 c9048Hi02 = new C9048Hi0(layoutParams);
        c9048Hi02.f5941e = -1;
        c9048Hi02.f5942f = 0;
        return c9048Hi02;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: u0 */
    public final void mo10288u0(Rect rect, int i, int i2) {
        int m10405g;
        int m10405g2;
        if (this.f21324G == null) {
            super.mo10288u0(rect, i, i2);
        }
        int m10413F = m10413F() + m10412E();
        int m10411D = m10411D() + m10414G();
        if (this.f21334p == 1) {
            int height = rect.height() + m10411D;
            RecyclerView recyclerView = this.f21445b;
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            m10405g2 = AbstractC1900l.m10405g(i2, height, recyclerView.getMinimumHeight());
            int[] iArr = this.f21324G;
            m10405g = AbstractC1900l.m10405g(i, iArr[iArr.length - 1] + m10413F, this.f21445b.getMinimumWidth());
        } else {
            int width = rect.width() + m10413F;
            RecyclerView recyclerView2 = this.f21445b;
            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
            m10405g = AbstractC1900l.m10405g(i, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f21324G;
            m10405g2 = AbstractC1900l.m10405g(i2, iArr2[iArr2.length - 1] + m10411D, this.f21445b.getMinimumHeight());
        }
        this.f21445b.setMeasuredDimension(m10405g, m10405g2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: x */
    public final int mo10289x(C1901m c1901m, JE1 je1) {
        if (this.f21334p == 1) {
            return this.f21323F;
        }
        if (je1.m3766b() < 1) {
            return 0;
        }
        return m10275l1(je1.m3766b() - 1, je1, c1901m) + 1;
    }

    public GridLayoutManager(int i) {
        super(1);
        this.f21322E = false;
        this.f21323F = -1;
        this.f21326I = new SparseIntArray();
        this.f21327J = new SparseIntArray();
        this.f21328K = new C9568Qz0(16);
        this.f21329L = new Rect();
        m10282p1(i);
    }
}
