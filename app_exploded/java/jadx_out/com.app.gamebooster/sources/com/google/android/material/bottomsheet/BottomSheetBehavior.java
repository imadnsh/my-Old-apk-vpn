package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.safedk.android.internal.C5651d;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.apache.commons.net.ftp.FTPReply;
import p000.AbstractC0804Lz;
import p000.AbstractC0822MF;
import p000.AbstractC1126Qp;
import p000.AbstractC11330hp2;
import p000.AbstractC12631pn2;
import p000.AbstractC13935xn2;
import p000.AbstractC1609YI;
import p000.AbstractC8978Ga2;
import p000.AbstractC9327Mm1;
import p000.AbstractC9615Rv1;
import p000.C0134C2;
import p000.C0923Np;
import p000.C0990Op;
import p000.C1017PF;
import p000.C1055Pp;
import p000.C1190Rp;
import p000.C1253Sp;
import p000.C1267T2;
import p000.C6454dm;
import p000.C9724Tw0;
import p000.DS1;
import p000.Dn2;
import p000.PW0;
import p000.RW0;
import p000.RunnableC1112Qf;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class BottomSheetBehavior<V extends View> extends AbstractC0822MF {

    /* renamed from: A */
    public boolean f26970A;

    /* renamed from: B */
    public final C1253Sp f26971B;

    /* renamed from: C */
    public final ValueAnimator f26972C;

    /* renamed from: D */
    public int f26973D;

    /* renamed from: E */
    public int f26974E;

    /* renamed from: F */
    public int f26975F;

    /* renamed from: G */
    public float f26976G;

    /* renamed from: H */
    public int f26977H;

    /* renamed from: I */
    public final float f26978I;

    /* renamed from: J */
    public boolean f26979J;

    /* renamed from: K */
    public boolean f26980K;

    /* renamed from: L */
    public boolean f26981L;

    /* renamed from: M */
    public final boolean f26982M;

    /* renamed from: N */
    public boolean f26983N;

    /* renamed from: O */
    public int f26984O;

    /* renamed from: P */
    public Dn2 f26985P;

    /* renamed from: Q */
    public boolean f26986Q;

    /* renamed from: R */
    public int f26987R;

    /* renamed from: S */
    public boolean f26988S;

    /* renamed from: T */
    public final float f26989T;

    /* renamed from: U */
    public int f26990U;

    /* renamed from: V */
    public int f26991V;

    /* renamed from: W */
    public int f26992W;

    /* renamed from: X */
    public WeakReference f26993X;

    /* renamed from: Y */
    public final ArrayList f26994Y;

    /* renamed from: Z */
    public final ArrayList f26995Z;

    /* renamed from: a */
    public final int f26996a;

    /* renamed from: a0 */
    public VelocityTracker f26997a0;

    /* renamed from: b */
    public boolean f26998b;

    /* renamed from: b0 */
    public int f26999b0;

    /* renamed from: c */
    public final float f27000c;

    /* renamed from: c0 */
    public int f27001c0;

    /* renamed from: d */
    public final int f27002d;

    /* renamed from: d0 */
    public WeakReference f27003d0;

    /* renamed from: e */
    public final boolean f27004e;

    /* renamed from: e0 */
    public boolean f27005e0;

    /* renamed from: f */
    public int f27006f;

    /* renamed from: f0 */
    public HashMap f27007f0;

    /* renamed from: g */
    public boolean f27008g;

    /* renamed from: g0 */
    public final SparseIntArray f27009g0;

    /* renamed from: h */
    public int f27010h;

    /* renamed from: h0 */
    public final SparseIntArray f27011h0;

    /* renamed from: i */
    public final int f27012i;

    /* renamed from: i0 */
    public final SparseIntArray f27013i0;

    /* renamed from: j */
    public final RW0 f27014j;

    /* renamed from: j0 */
    public final C1055Pp f27015j0;

    /* renamed from: k */
    public final ColorStateList f27016k;

    /* renamed from: l */
    public final int f27017l;

    /* renamed from: m */
    public int f27018m;

    /* renamed from: n */
    public int f27019n;

    /* renamed from: o */
    public boolean f27020o;

    /* renamed from: p */
    public final boolean f27021p;

    /* renamed from: q */
    public final boolean f27022q;

    /* renamed from: r */
    public final boolean f27023r;

    /* renamed from: s */
    public final boolean f27024s;

    /* renamed from: t */
    public final boolean f27025t;

    /* renamed from: u */
    public final boolean f27026u;

    /* renamed from: v */
    public final boolean f27027v;

    /* renamed from: w */
    public int f27028w;

    /* renamed from: x */
    public int f27029x;

    /* renamed from: y */
    public final boolean f27030y;

    /* renamed from: z */
    public final DS1 f27031z;

    public BottomSheetBehavior() {
        this.f26996a = 0;
        this.f26998b = true;
        this.f27017l = -1;
        this.f27018m = -1;
        this.f26971B = new C1253Sp(this);
        this.f26976G = 0.5f;
        this.f26978I = -1.0f;
        this.f26981L = true;
        this.f26982M = true;
        this.f26984O = 4;
        this.f26989T = 0.1f;
        this.f26994Y = new ArrayList();
        this.f26995Z = new ArrayList();
        this.f27001c0 = -1;
        this.f27009g0 = new SparseIntArray();
        this.f27011h0 = new SparseIntArray();
        this.f27013i0 = new SparseIntArray();
        this.f27015j0 = new C1055Pp(this, 0);
    }

    /* renamed from: y */
    public static View m16379y(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View m16379y = m16379y(viewGroup.getChildAt(i));
            if (m16379y != null) {
                return m16379y;
            }
        }
        return null;
    }

    /* renamed from: z */
    public static int m16380z(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    /* renamed from: A */
    public final int m16381A() {
        if (this.f26998b) {
            return this.f26974E;
        }
        return Math.max(this.f26973D, this.f27024s ? 0 : this.f27029x);
    }

    /* renamed from: B */
    public final int m16382B(int i) {
        if (i == 3) {
            return m16381A();
        }
        if (i == 4) {
            return this.f26977H;
        }
        if (i == 5) {
            return this.f26992W;
        }
        if (i == 6) {
            return this.f26975F;
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Invalid state to get top offset: "));
    }

    /* renamed from: C */
    public final boolean m16383C() {
        WeakReference weakReference = this.f26993X;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f26993X.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    public final boolean m16384D(View view) {
        Iterator it = this.f26994Y.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E */
    public final void m16385E(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view.isNestedScrollingEnabled()) {
            this.f26994Y.add(new WeakReference(view));
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m16385E(viewGroup.getChildAt(i));
            }
        }
    }

    /* renamed from: F */
    public final void m16386F(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f26973D = i;
        m16395O(this.f26984O, true);
    }

    /* renamed from: G */
    public final void m16387G(boolean z) {
        if (this.f26998b == z) {
            return;
        }
        this.f26998b = z;
        if (this.f26993X != null) {
            m16400u();
        }
        m16391K((this.f26998b && this.f26984O == 6) ? 3 : this.f26984O);
        m16395O(this.f26984O, true);
        m16394N();
    }

    /* renamed from: H */
    public final void m16388H(float f) {
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f26976G = f;
        if (this.f26993X != null) {
            this.f26975F = (int) ((1.0f - f) * this.f26992W);
        }
    }

    /* renamed from: I */
    public final void m16389I(int i) {
        if (i == -1) {
            if (this.f27008g) {
                return;
            } else {
                this.f27008g = true;
            }
        } else {
            if (!this.f27008g && this.f27006f == i) {
                return;
            }
            this.f27008g = false;
            this.f27006f = Math.max(0, i);
        }
        m16397Q();
    }

    /* renamed from: J */
    public final void m16390J(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4595l(i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally.", new StringBuilder("STATE_")));
        }
        if (!this.f26979J && i == 5) {
            AbstractC6925S.m30769z("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.f26998b && m16382B(i) <= this.f26974E) ? 3 : i;
        WeakReference weakReference = this.f26993X;
        if (weakReference == null || weakReference.get() == null) {
            m16391K(i);
            return;
        }
        View view = (View) this.f26993X.get();
        RunnableC1112Qf runnableC1112Qf = new RunnableC1112Qf(this, view, i2);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(runnableC1112Qf);
        } else {
            runnableC1112Qf.run();
        }
    }

    /* renamed from: K */
    public final void m16391K(int i) {
        View view;
        if (this.f26984O == i) {
            return;
        }
        this.f26984O = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z = this.f26979J;
        }
        WeakReference weakReference = this.f26993X;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            m16396P(true);
        } else if (i == 6 || i == 5 || i == 4) {
            m16396P(false);
        }
        m16395O(i, true);
        while (true) {
            ArrayList arrayList = this.f26995Z;
            if (i2 >= arrayList.size()) {
                m16394N();
                return;
            } else {
                ((AbstractC1126Qp) arrayList.get(i2)).mo3556b(i, view);
                i2++;
            }
        }
    }

    /* renamed from: L */
    public final boolean m16392L(View view, float f) {
        if (this.f26980K) {
            return true;
        }
        if (view.getTop() < this.f26977H) {
            return false;
        }
        return Math.abs(((f * this.f26989T) + ((float) view.getTop())) - ((float) this.f26977H)) / ((float) m16402w()) > 0.5f;
    }

    /* renamed from: M */
    public final void m16393M(View view, int i, boolean z) {
        int m16382B = m16382B(i);
        Dn2 dn2 = this.f26985P;
        if (dn2 == null || (!z ? dn2.m1640r(view, view.getLeft(), m16382B) : dn2.m1638p(view.getLeft(), m16382B))) {
            m16391K(i);
            return;
        }
        m16391K(2);
        m16395O(i, true);
        this.f26971B.m6790a(i);
    }

    /* renamed from: N */
    public final void m16394N() {
        View view;
        WeakReference weakReference = this.f26993X;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC13935xn2.m35854n(1048576, view);
        AbstractC13935xn2.m35850j(0, view);
        AbstractC13935xn2.m35854n(524288, view);
        AbstractC13935xn2.m35850j(0, view);
        AbstractC13935xn2.m35854n(262144, view);
        AbstractC13935xn2.m35850j(0, view);
        SparseIntArray sparseIntArray = this.f27011h0;
        int i = sparseIntArray.get(0, -1);
        if (i != -1) {
            AbstractC13935xn2.m35854n(i, view);
            AbstractC13935xn2.m35850j(0, view);
            sparseIntArray.delete(0);
        }
        SparseIntArray sparseIntArray2 = this.f27009g0;
        int i2 = sparseIntArray2.get(0, -1);
        if (i2 != -1) {
            AbstractC13935xn2.m35854n(i2, view);
            AbstractC13935xn2.m35850j(0, view);
            sparseIntArray2.delete(0);
        }
        SparseIntArray sparseIntArray3 = this.f27013i0;
        int i3 = sparseIntArray3.get(0, -1);
        if (i3 != -1) {
            AbstractC13935xn2.m35854n(i3, view);
            AbstractC13935xn2.m35850j(0, view);
            sparseIntArray3.delete(0);
        }
        if (!this.f26998b && this.f26984O != 6) {
            sparseIntArray2.put(0, m16398s(view, 2131951709, 6));
        }
        if (this.f26979J) {
            int i4 = 5;
            if (this.f26984O != 5) {
                AbstractC13935xn2.m35855o(view, C1267T2.f14337o, new C6454dm(this, i4, 2));
            }
        }
        int i5 = this.f26984O;
        if (i5 == 3) {
            sparseIntArray3.put(0, m16398s(view, 2131951705, 4));
            return;
        }
        if (i5 == 4) {
            sparseIntArray.put(0, m16398s(view, 2131951707, 3));
        } else {
            if (i5 != 6) {
                return;
            }
            sparseIntArray3.put(0, m16398s(view, 2131951705, 4));
            sparseIntArray.put(0, m16398s(view, 2131951707, 3));
        }
    }

    /* renamed from: O */
    public final void m16395O(int i, boolean z) {
        RW0 rw0;
        if (i == 2) {
            return;
        }
        boolean z2 = this.f26984O == 3 && (this.f27030y || m16383C());
        if (this.f26970A == z2 || (rw0 = this.f27014j) == null) {
            return;
        }
        this.f26970A = z2;
        ValueAnimator valueAnimator = this.f26972C;
        if (z && valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(rw0.f13172b.f11621i, z2 ? m16401v() : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float m16401v = this.f26970A ? m16401v() : 1.0f;
        PW0 pw0 = rw0.f13172b;
        if (pw0.f11621i != m16401v) {
            pw0.f11621i = m16401v;
            rw0.f13176f = true;
            rw0.f13177g = true;
            rw0.invalidateSelf();
        }
    }

    /* renamed from: P */
    public final void m16396P(boolean z) {
        WeakReference weakReference = this.f26993X;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.f27007f0 != null) {
                    return;
                } else {
                    this.f27007f0 = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.f26993X.get() && z) {
                    this.f27007f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.f27007f0 = null;
        }
    }

    /* renamed from: Q */
    public final void m16397Q() {
        View view;
        if (this.f26993X != null) {
            m16400u();
            if (this.f26984O != 4 || (view = (View) this.f26993X.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: c */
    public final void mo4686c(C1017PF c1017pf) {
        this.f26993X = null;
        this.f26985P = null;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: f */
    public final void mo4689f() {
        this.f26993X = null;
        this.f26985P = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fb, code lost:
    
        if (r1.get() != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0121, code lost:
    
        if (r18.m9566o(r6, (int) r20.getX(), (int) r20.getY()) != false) goto L85;
     */
    @Override // p000.AbstractC0822MF
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo4690g(androidx.coordinatorlayout.widget.CoordinatorLayout r18, android.view.View r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.mo4690g(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: h */
    public final boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i2 = 0;
        if (this.f26993X == null) {
            this.f27010h = coordinatorLayout.getResources().getDimensionPixelSize(2131165307);
            boolean z = (Build.VERSION.SDK_INT < 29 || this.f27020o || this.f27008g) ? false : true;
            if (this.f27021p || this.f27022q || this.f27023r || this.f27025t || this.f27026u || this.f27027v || z) {
                AbstractC11330hp2.m30128a(view, new C0990Op(this, z, i2));
            }
            AbstractC13935xn2.m35859s(view, new C9724Tw0(view));
            this.f26993X = new WeakReference(view);
            new PathInterpolator(0.1f, 0.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            Context context = view.getContext();
            AbstractC8978Ga2.m2691d0(context, 2130969594, C5651d.f40912a);
            AbstractC8978Ga2.m2691d0(context, 2130969599, FTPReply.FILE_STATUS_OK);
            AbstractC8978Ga2.m2691d0(context, 2130969598, 100);
            Resources resources = view.getResources();
            resources.getDimension(2131165411);
            resources.getDimension(2131165412);
            RW0 rw0 = this.f27014j;
            if (rw0 != null) {
                view.setBackground(rw0);
                float f = this.f26978I;
                if (f == -1.0f) {
                    f = view.getElevation();
                }
                rw0.m6416p(f);
            } else {
                ColorStateList colorStateList = this.f27016k;
                if (colorStateList != null) {
                    AbstractC12631pn2.m33420i(view, colorStateList);
                }
            }
            m16394N();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f26985P == null) {
            this.f26985P = new Dn2(coordinatorLayout.getContext(), coordinatorLayout, this.f27015j0);
        }
        int top = view.getTop();
        coordinatorLayout.m9568q(i, view);
        this.f26991V = coordinatorLayout.getWidth();
        this.f26992W = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f26990U = height;
        int i3 = this.f26992W;
        int i4 = i3 - height;
        int i5 = this.f27029x;
        if (i4 < i5) {
            if (this.f27024s) {
                int i6 = this.f27018m;
                if (i6 != -1) {
                    i3 = Math.min(i3, i6);
                }
                this.f26990U = i3;
            } else {
                int i7 = i3 - i5;
                int i8 = this.f27018m;
                if (i8 != -1) {
                    i7 = Math.min(i7, i8);
                }
                this.f26990U = i7;
            }
        }
        this.f26974E = Math.max(0, this.f26992W - this.f26990U);
        this.f26975F = (int) ((1.0f - this.f26976G) * this.f26992W);
        m16400u();
        int i9 = this.f26984O;
        if (i9 == 3) {
            int m16381A = m16381A();
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            view.offsetTopAndBottom(m16381A);
        } else if (i9 == 6) {
            int i10 = this.f26975F;
            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
            view.offsetTopAndBottom(i10);
        } else if (this.f26979J && i9 == 5) {
            int i11 = this.f26992W;
            WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
            view.offsetTopAndBottom(i11);
        } else if (i9 == 4) {
            int i12 = this.f26977H;
            WeakHashMap weakHashMap4 = AbstractC13935xn2.f60606a;
            view.offsetTopAndBottom(i12);
        } else if (i9 == 1 || i9 == 2) {
            int top2 = top - view.getTop();
            WeakHashMap weakHashMap5 = AbstractC13935xn2.f60606a;
            view.offsetTopAndBottom(top2);
        }
        m16395O(this.f26984O, false);
        ArrayList arrayList = this.f26994Y;
        arrayList.clear();
        if (this.f27004e) {
            m16385E(view);
        } else {
            arrayList.add(new WeakReference(m16379y(view)));
        }
        while (true) {
            ArrayList arrayList2 = this.f26995Z;
            if (i2 >= arrayList2.size()) {
                return true;
            }
            ((AbstractC1126Qp) arrayList2.get(i2)).getClass();
            i2++;
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: i */
    public final boolean mo4692i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m16380z(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.f27017l, marginLayoutParams.width), m16380z(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f27018m, marginLayoutParams.height));
        return true;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: j */
    public final boolean mo4693j(View view) {
        Iterator it = this.f26994Y.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((WeakReference) it.next()).get() != null) {
                if (!m16384D(view) || this.f26984O == 3 || this.f26983N) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: k */
    public final void mo4694k(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        boolean m16384D;
        if (i3 != 1 && (m16384D = m16384D(view2))) {
            int top = view.getTop();
            int i4 = top - i2;
            boolean z = this.f26982M;
            if (i2 > 0) {
                if (!this.f26988S && !z && m16384D && view2.canScrollVertically(1)) {
                    this.f26983N = true;
                    return;
                }
                if (i4 < m16381A()) {
                    int m16381A = top - m16381A();
                    iArr[1] = m16381A;
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    view.offsetTopAndBottom(-m16381A);
                    m16391K(3);
                } else {
                    if (!this.f26981L) {
                        return;
                    }
                    iArr[1] = i2;
                    WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                    view.offsetTopAndBottom(-i2);
                    m16391K(1);
                }
            } else if (i2 < 0) {
                boolean canScrollVertically = view2.canScrollVertically(-1);
                if (!this.f26988S && !z && m16384D && canScrollVertically) {
                    this.f26983N = true;
                    return;
                }
                if (!canScrollVertically) {
                    int i5 = this.f26977H;
                    if (i4 > i5 && !this.f26979J) {
                        int i6 = top - i5;
                        iArr[1] = i6;
                        WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
                        view.offsetTopAndBottom(-i6);
                        m16391K(4);
                    } else {
                        if (!this.f26981L) {
                            return;
                        }
                        iArr[1] = i2;
                        WeakHashMap weakHashMap4 = AbstractC13935xn2.f60606a;
                        view.offsetTopAndBottom(-i2);
                        m16391K(1);
                    }
                }
            }
            m16403x(view.getTop());
            this.f26987R = i2;
            this.f26988S = true;
            this.f26983N = false;
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: l */
    public final void mo4695l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: n */
    public final void mo4697n(View view, Parcelable parcelable) {
        C1190Rp c1190Rp = (C1190Rp) parcelable;
        int i = this.f26996a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f27006f = c1190Rp.f13371d;
            }
            if (i == -1 || (i & 2) == 2) {
                this.f26998b = c1190Rp.f13372e;
            }
            if (i == -1 || (i & 4) == 4) {
                this.f26979J = c1190Rp.f13373f;
            }
            if (i == -1 || (i & 8) == 8) {
                this.f26980K = c1190Rp.f13374g;
            }
        }
        int i2 = c1190Rp.f13370c;
        if (i2 == 1 || i2 == 2) {
            this.f26984O = 4;
        } else {
            this.f26984O = i2;
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: o */
    public final Parcelable mo4698o(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C1190Rp(this);
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: p */
    public final boolean mo4699p(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        this.f26987R = 0;
        this.f26988S = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r4.getTop() <= r2.f26975F) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f26974E) < java.lang.Math.abs(r3 - r2.f26977H)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007c, code lost:
    
        if (r3 < java.lang.Math.abs(r3 - r2.f26977H)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f26977H)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a8, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f26975F) < java.lang.Math.abs(r3 - r2.f26977H)) goto L48;
     */
    @Override // p000.AbstractC0822MF
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo4700q(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.m16381A()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.m16391K(r0)
            return
        Lf:
            boolean r3 = r2.m16384D(r5)
            if (r3 == 0) goto Lb1
            boolean r3 = r2.f26988S
            if (r3 != 0) goto L1b
            goto Lb1
        L1b:
            int r3 = r2.f26987R
            r5 = 6
            if (r3 <= 0) goto L30
            boolean r3 = r2.f26998b
            if (r3 == 0) goto L26
            goto Lab
        L26:
            int r3 = r4.getTop()
            int r6 = r2.f26975F
            if (r3 <= r6) goto Lab
            goto Laa
        L30:
            boolean r3 = r2.f26979J
            if (r3 == 0) goto L51
            android.view.VelocityTracker r3 = r2.f26997a0
            if (r3 != 0) goto L3a
            r3 = 0
            goto L49
        L3a:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.f27000c
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.f26997a0
            int r6 = r2.f26999b0
            float r3 = r3.getYVelocity(r6)
        L49:
            boolean r3 = r2.m16392L(r4, r3)
            if (r3 == 0) goto L51
            r0 = 5
            goto Lab
        L51:
            int r3 = r2.f26987R
            r6 = 4
            if (r3 != 0) goto L8f
            int r3 = r4.getTop()
            boolean r1 = r2.f26998b
            if (r1 == 0) goto L70
            int r5 = r2.f26974E
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f26977H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L93
            goto Lab
        L70:
            int r1 = r2.f26975F
            if (r3 >= r1) goto L7f
            int r6 = r2.f26977H
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto Laa
            goto Lab
        L7f:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f26977H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L93
            goto Laa
        L8f:
            boolean r3 = r2.f26998b
            if (r3 == 0) goto L95
        L93:
            r0 = r6
            goto Lab
        L95:
            int r3 = r4.getTop()
            int r0 = r2.f26975F
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f26977H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L93
        Laa:
            r0 = r5
        Lab:
            r3 = 0
            r2.m16393M(r4, r0, r3)
            r2.f26988S = r3
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.mo4700q(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: r */
    public final boolean mo4701r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.f26984O;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        Dn2 dn2 = this.f26985P;
        if (dn2 != null && (this.f26981L || i == 1)) {
            dn2.m1632j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f26999b0 = -1;
            this.f27001c0 = -1;
            this.f27003d0 = null;
            VelocityTracker velocityTracker = this.f26997a0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f26997a0 = null;
            }
        }
        if (this.f26997a0 == null) {
            this.f26997a0 = VelocityTracker.obtain();
        }
        this.f26997a0.addMovement(motionEvent);
        if (this.f26985P != null && ((this.f26981L || this.f26984O == 1) && actionMasked == 2 && !this.f26986Q)) {
            float abs = Math.abs(this.f27001c0 - motionEvent.getY());
            Dn2 dn22 = this.f26985P;
            if (abs > dn22.f2912b) {
                dn22.m1624b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.f26986Q;
    }

    /* renamed from: s */
    public final int m16398s(View view, int i, int i2) {
        int i3;
        String string = view.getResources().getString(i);
        C6454dm c6454dm = new C6454dm(this, i2, 2);
        ArrayList m35848h = AbstractC13935xn2.m35848h(view);
        int i4 = 0;
        while (true) {
            if (i4 >= m35848h.size()) {
                int i5 = 0;
                int i6 = -1;
                while (true) {
                    int[] iArr = AbstractC13935xn2.f60609d;
                    if (i5 >= 32 || i6 != -1) {
                        break;
                    }
                    int i7 = iArr[i5];
                    boolean z = true;
                    for (int i8 = 0; i8 < m35848h.size(); i8++) {
                        z &= ((C1267T2) m35848h.get(i8)).m6904a() != i7;
                    }
                    if (z) {
                        i6 = i7;
                    }
                    i5++;
                }
                i3 = i6;
            } else {
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((C1267T2) m35848h.get(i4)).f14342a).getLabel())) {
                    i3 = ((C1267T2) m35848h.get(i4)).m6904a();
                    break;
                }
                i4++;
            }
        }
        if (i3 != -1) {
            C1267T2 c1267t2 = new C1267T2(null, i3, string, c6454dm, null);
            C0134C2 m35845e = AbstractC13935xn2.m35845e(view);
            if (m35845e == null) {
                m35845e = new C0134C2();
            }
            AbstractC13935xn2.m35857q(view, m35845e);
            AbstractC13935xn2.m35854n(c1267t2.m6904a(), view);
            AbstractC13935xn2.m35848h(view).add(c1267t2);
            AbstractC13935xn2.m35850j(0, view);
        }
        return i3;
    }

    /* renamed from: t */
    public final void m16399t(AbstractC1126Qp abstractC1126Qp) {
        ArrayList arrayList = this.f26995Z;
        if (arrayList.contains(abstractC1126Qp)) {
            return;
        }
        arrayList.add(abstractC1126Qp);
    }

    /* renamed from: u */
    public final void m16400u() {
        int m16402w = m16402w();
        if (this.f26998b) {
            this.f26977H = Math.max(this.f26992W - m16402w, this.f26974E);
        } else {
            this.f26977H = this.f26992W - m16402w;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float m16401v() {
        /*
            r5 = this;
            RW0 r0 = r5.f27014j
            r1 = 0
            if (r0 == 0) goto L91
            java.lang.ref.WeakReference r0 = r5.f26993X
            if (r0 == 0) goto L91
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L91
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L91
            java.lang.ref.WeakReference r0 = r5.f26993X
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.m16383C()
            if (r2 == 0) goto L91
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L91
            RW0 r2 = r5.f27014j
            float[] r3 = r2.f13168C
            if (r3 == 0) goto L33
            r2 = 3
            r2 = r3[r2]
            goto L45
        L33:
            PW0 r3 = r2.f13172b
            BS1 r3 = r3.f11613a
            DS1 r3 = r3.mo631c()
            CG r3 = r3.f2682e
            android.graphics.RectF r2 = r2.m6407g()
            float r2 = r3.mo1136a(r2)
        L45:
            android.view.RoundedCorner r3 = p000.AbstractC6740i8.m30232g(r0)
            if (r3 == 0) goto L5a
            int r3 = p000.AbstractC9277Lo1.m4523d(r3)
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L5a
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L5a
            float r3 = r3 / r2
            goto L5b
        L5a:
            r3 = r1
        L5b:
            RW0 r2 = r5.f27014j
            float[] r4 = r2.f13168C
            if (r4 == 0) goto L65
            r2 = 0
            r2 = r4[r2]
            goto L77
        L65:
            PW0 r4 = r2.f13172b
            BS1 r4 = r4.f11613a
            DS1 r4 = r4.mo631c()
            CG r4 = r4.f2683f
            android.graphics.RectF r2 = r2.m6407g()
            float r2 = r4.mo1136a(r2)
        L77:
            android.view.RoundedCorner r0 = p000.AbstractC6740i8.m30224C(r0)
            if (r0 == 0) goto L8c
            int r0 = p000.AbstractC9277Lo1.m4523d(r0)
            float r0 = (float) r0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L8c
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L8c
            float r1 = r0 / r2
        L8c:
            float r0 = java.lang.Math.max(r3, r1)
            return r0
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.m16401v():float");
    }

    /* renamed from: w */
    public final int m16402w() {
        int i;
        return this.f27008g ? Math.min(Math.max(this.f27010h, this.f26992W - ((this.f26991V * 9) / 16)), this.f26990U) + this.f27028w : (this.f27020o || this.f27021p || (i = this.f27019n) <= 0) ? this.f27006f + this.f27028w : Math.max(this.f27006f, i + this.f27012i);
    }

    /* renamed from: x */
    public final void m16403x(int i) {
        float f;
        float f2;
        View view = (View) this.f26993X.get();
        if (view != null) {
            ArrayList arrayList = this.f26995Z;
            if (arrayList.isEmpty()) {
                return;
            }
            int i2 = this.f26977H;
            if (i > i2 || i2 == m16381A()) {
                int i3 = this.f26977H;
                f = i3 - i;
                f2 = this.f26992W - i3;
            } else {
                int i4 = this.f26977H;
                f = i4 - i;
                f2 = i4 - m16381A();
            }
            float f3 = f / f2;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((AbstractC1126Qp) arrayList.get(i5)).mo3555a(view, f3);
            }
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        this.f26996a = 0;
        this.f26998b = true;
        this.f27017l = -1;
        this.f27018m = -1;
        this.f26971B = new C1253Sp(this);
        this.f26976G = 0.5f;
        this.f26978I = -1.0f;
        this.f26981L = true;
        this.f26982M = true;
        this.f26984O = 4;
        this.f26989T = 0.1f;
        this.f26994Y = new ArrayList();
        this.f26995Z = new ArrayList();
        this.f27001c0 = -1;
        this.f27009g0 = new SparseIntArray();
        this.f27011h0 = new SparseIntArray();
        this.f27013i0 = new SparseIntArray();
        this.f27015j0 = new C1055Pp(this, 0);
        this.f27012i = context.getResources().getDimensionPixelSize(2131166194);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13484e);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f27016k = AbstractC1609YI.m8529k(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(23)) {
            this.f27031z = DS1.m1516g(context, attributeSet, 2130968736, 2132018304).m1190a();
        }
        DS1 ds1 = this.f27031z;
        if (ds1 != null) {
            RW0 rw0 = new RW0(ds1);
            this.f27014j = rw0;
            rw0.m6413m(context);
            ColorStateList colorStateList = this.f27016k;
            if (colorStateList != null) {
                this.f27014j.m6417q(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.f27014j.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(m16401v(), 1.0f);
        this.f26972C = ofFloat;
        ofFloat.setDuration(500L);
        this.f26972C.addUpdateListener(new C0923Np(this, 0));
        this.f26978I = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f27017l = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.f27018m = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(11);
        if (peekValue != null && (i = peekValue.data) == -1) {
            m16389I(i);
        } else {
            m16389I(obtainStyledAttributes.getDimensionPixelSize(11, -1));
        }
        boolean z = obtainStyledAttributes.getBoolean(9, false);
        if (this.f26979J != z) {
            this.f26979J = z;
            if (!z && this.f26984O == 5) {
                m16390J(4);
            }
            m16394N();
        }
        this.f27020o = obtainStyledAttributes.getBoolean(15, false);
        m16387G(obtainStyledAttributes.getBoolean(7, true));
        this.f26980K = obtainStyledAttributes.getBoolean(14, false);
        this.f26981L = obtainStyledAttributes.getBoolean(4, true);
        this.f26982M = obtainStyledAttributes.getBoolean(5, true);
        this.f26996a = obtainStyledAttributes.getInt(12, 0);
        m16388H(obtainStyledAttributes.getFloat(8, 0.5f));
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(6);
        if (peekValue2 != null && peekValue2.type == 16) {
            m16386F(peekValue2.data);
        } else {
            m16386F(obtainStyledAttributes.getDimensionPixelOffset(6, 0));
        }
        this.f27002d = obtainStyledAttributes.getInt(13, 500);
        this.f27004e = obtainStyledAttributes.getBoolean(10, false);
        this.f27021p = obtainStyledAttributes.getBoolean(19, false);
        this.f27022q = obtainStyledAttributes.getBoolean(20, false);
        this.f27023r = obtainStyledAttributes.getBoolean(21, false);
        this.f27024s = obtainStyledAttributes.getBoolean(22, true);
        this.f27025t = obtainStyledAttributes.getBoolean(16, false);
        this.f27026u = obtainStyledAttributes.getBoolean(17, false);
        this.f27027v = obtainStyledAttributes.getBoolean(18, false);
        this.f27030y = obtainStyledAttributes.getBoolean(25, true);
        obtainStyledAttributes.recycle();
        this.f27000c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
