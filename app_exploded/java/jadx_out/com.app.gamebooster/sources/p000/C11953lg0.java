package p000;

import android.R;
import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: lg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11953lg0 {

    /* renamed from: o */
    public static final PointF f51705o = new PointF();

    /* renamed from: p */
    public static final float[] f51706p = new float[2];

    /* renamed from: q */
    public static final Matrix f51707q = new Matrix();

    /* renamed from: r */
    public static final float[] f51708r = new float[2];

    /* renamed from: s */
    public static final C8579za f51709s = new C8579za(14);

    /* renamed from: a */
    public final C9509Pw1 f51710a;

    /* renamed from: b */
    public final C9347Mw1 f51711b;

    /* renamed from: c */
    public final ViewGroup f51712c;

    /* renamed from: d */
    public float f51713d;

    /* renamed from: e */
    public final ArrayList f51714e;

    /* renamed from: f */
    public final ArrayList f51715f;

    /* renamed from: g */
    public final ArrayDeque f51716g;

    /* renamed from: h */
    public final ArrayList f51717h;

    /* renamed from: i */
    public final SparseArray f51718i;

    /* renamed from: j */
    public final HashSet f51719j;

    /* renamed from: k */
    public boolean f51720k;

    /* renamed from: l */
    public int f51721l;

    /* renamed from: m */
    public boolean f51722m;

    /* renamed from: n */
    public int f51723n;

    public C11953lg0(C9509Pw1 c9509Pw1, C9347Mw1 c9347Mw1, C13252td1 c13252td1, ViewGroup viewGroup) {
        AbstractC10379bz0.m10865q(c9347Mw1, "handlerRegistry");
        this.f51710a = c9509Pw1;
        this.f51711b = c9347Mw1;
        this.f51712c = viewGroup;
        this.f51714e = new ArrayList();
        this.f51715f = new ArrayList();
        this.f51716g = new ArrayDeque();
        this.f51717h = new ArrayList();
        this.f51718i = new SparseArray();
        this.f51719j = new HashSet();
    }

    /* renamed from: a */
    public final void m32250a() {
        ArrayList arrayList = this.f51715f;
        for (AbstractC11627jg0 abstractC11627jg0 : AbstractC8207tz.m34825u1(arrayList)) {
            if (!abstractC11627jg0.f50198G) {
                arrayList.remove(abstractC11627jg0);
                this.f51719j.remove(Integer.valueOf(abstractC11627jg0.f50203d));
            }
        }
    }

    /* renamed from: b */
    public final void m32251b() {
        ArrayList arrayList = this.f51714e;
        Iterator it = AbstractC8207tz.m34786H0(arrayList).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((GI1) it).f4875b;
            if (!listIterator.hasPrevious()) {
                AbstractC8539yz.m36248A0(arrayList, new C0301Eb(27));
                this.f51722m = false;
                return;
            }
            AbstractC11627jg0 abstractC11627jg0 = (AbstractC11627jg0) listIterator.previous();
            if (C8364wN.m35367k(abstractC11627jg0.f50205f) && !abstractC11627jg0.f50198G) {
                abstractC11627jg0.f50204e = null;
                abstractC11627jg0.f50225z = null;
                Arrays.fill(abstractC11627jg0.f50200a, -1);
                abstractC11627jg0.f50201b = 0;
                abstractC11627jg0.f50213n = 0;
                C11464ig0[] c11464ig0Arr = abstractC11627jg0.f50214o;
                AbstractC7626li.m32298q0(0, c11464ig0Arr.length, null, c11464ig0Arr);
                abstractC11627jg0.f50212m = 0;
                abstractC11627jg0.mo640y();
                abstractC11627jg0.f50197F = false;
                abstractC11627jg0.f50198G = false;
                abstractC11627jg0.f50196E = Integer.MAX_VALUE;
            }
        }
    }

    /* renamed from: c */
    public final boolean m32252c(View view, List list, float[] fArr) {
        EnumC9495Pp1 m34670g;
        boolean z;
        if (!m32258i(view) && (m34670g = C13252td1.m34670g(view)) != EnumC9495Pp1.f11903a) {
            if (!(view instanceof ViewGroup) || m34670g == EnumC9495Pp1.f11905c) {
                z = false;
            } else {
                ViewGroup viewGroup = (ViewGroup) view;
                z = false;
                for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    AbstractC10379bz0.m10862n(childAt);
                    if (childAt.getVisibility() == 0 && childAt.getAlpha() >= this.f51713d) {
                        float f = fArr[0];
                        float f2 = fArr[1];
                        PointF pointF = f51705o;
                        C8364wN.m35370n(f, f2, viewGroup, childAt, pointF);
                        if (!m32255f(childAt) || C8364wN.m35363M(childAt, pointF.x, pointF.y)) {
                            float f3 = fArr[0];
                            float f4 = fArr[1];
                            fArr[0] = pointF.x;
                            fArr[1] = pointF.y;
                            boolean m32252c = m32252c(childAt, list, fArr);
                            fArr[0] = f3;
                            fArr[1] = f4;
                            z = m32252c;
                            if (m32252c) {
                                break;
                            }
                        }
                    }
                }
            }
            boolean z2 = m34670g != EnumC9495Pp1.f11904b && C8364wN.m35363M(view, fArr[0], fArr[1]);
            if (z || z2) {
                if (!list.contains(view)) {
                    list.add(view);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r3 == r5) goto L13;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32253d(p000.AbstractC11627jg0 r17, android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11953lg0.m32253d(jg0, android.view.MotionEvent):void");
    }

    /* renamed from: e */
    public final boolean m32254e(ViewGroup viewGroup, float[] fArr, int i, MotionEvent motionEvent) {
        if (!m32258i(viewGroup)) {
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                AbstractC10379bz0.m10862n(childAt);
                if (childAt.getVisibility() == 0 && childAt.getAlpha() >= this.f51713d) {
                    float f = fArr[0];
                    float f2 = fArr[1];
                    PointF pointF = f51705o;
                    C8364wN.m35370n(f, f2, viewGroup, childAt, pointF);
                    float f3 = fArr[0];
                    float f4 = fArr[1];
                    fArr[0] = pointF.x;
                    fArr[1] = pointF.y;
                    boolean m32261l = (!m32255f(childAt) || C8364wN.m35363M(childAt, fArr[0], fArr[1])) ? m32261l(childAt, fArr, i, motionEvent) : false;
                    fArr[0] = f3;
                    fArr[1] = f4;
                    if (m32261l) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(((p000.KB1) r5).getOverflow(), "visible") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(((p000.ViewGroupOnHierarchyChangeListenerC8867Dz1) r5).getOverflow(), "visible") == false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0049 A[RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m32255f(android.view.View r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof android.view.ViewGroup
            r1 = 1
            if (r0 == 0) goto L4a
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            boolean r0 = r5.getClipChildren()
            r2 = 0
            if (r0 == 0) goto L10
        Le:
            r5 = r1
            goto L46
        L10:
            boolean r0 = r5 instanceof p000.KB1
            java.lang.String r3 = "visible"
            if (r0 == 0) goto L25
            KB1 r5 = (p000.KB1) r5
            java.lang.String r5 = r5.getOverflow()
            boolean r5 = p000.AbstractC10379bz0.m10859k(r5, r3)
            if (r5 != 0) goto L23
            goto Le
        L23:
            r5 = r2
            goto L46
        L25:
            boolean r0 = r5 instanceof p000.ViewGroupOnHierarchyChangeListenerC8867Dz1
            if (r0 == 0) goto L36
            Dz1 r5 = (p000.ViewGroupOnHierarchyChangeListenerC8867Dz1) r5
            java.lang.String r5 = r5.getOverflow()
            boolean r5 = p000.AbstractC10379bz0.m10859k(r5, r3)
            if (r5 != 0) goto L23
            goto Le
        L36:
            boolean r0 = r5 instanceof p000.TC1
            if (r0 == 0) goto L23
            TC1 r5 = (p000.TC1) r5
            java.lang.String r5 = r5.getOverflow()
            java.lang.String r0 = "hidden"
            boolean r5 = p000.AbstractC10379bz0.m10859k(r5, r0)
        L46:
            if (r5 == 0) goto L49
            goto L4a
        L49:
            return r2
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11953lg0.m32255f(android.view.View):boolean");
    }

    /* renamed from: g */
    public final void m32256g(AbstractC11627jg0 abstractC11627jg0, View view) {
        ArrayList arrayList = this.f51714e;
        if (arrayList.contains(abstractC11627jg0)) {
            return;
        }
        arrayList.add(abstractC11627jg0);
        abstractC11627jg0.f50197F = false;
        abstractC11627jg0.f50198G = false;
        abstractC11627jg0.f50196E = Integer.MAX_VALUE;
        int[] iArr = abstractC11627jg0.f50202c;
        if (abstractC11627jg0.f50204e != null || abstractC11627jg0.f50225z != null) {
            throw new IllegalStateException("Already prepared or hasn't been reset");
        }
        Arrays.fill(abstractC11627jg0.f50200a, -1);
        abstractC11627jg0.f50201b = 0;
        abstractC11627jg0.f50205f = 0;
        abstractC11627jg0.f50204e = view;
        abstractC11627jg0.f50225z = this;
        Activity m31707n = AbstractC11627jg0.m31707n(view.getContext());
        View findViewById = m31707n != null ? m31707n.findViewById(R.id.content) : null;
        if (findViewById != null) {
            findViewById.getLocationOnScreen(iArr);
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        abstractC11627jg0.mo4634x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v11, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* renamed from: h */
    public final boolean m32257h(View view, float[] fArr, int i, MotionEvent motionEvent) {
        boolean z;
        ArrayList m4856e = this.f51711b.m4856e(view);
        if (m4856e != null) {
            synchronized (m4856e) {
                Iterator it = m4856e.iterator();
                AbstractC10379bz0.m10864p(it, "iterator(...)");
                z = false;
                while (it.hasNext()) {
                    AbstractC11627jg0 abstractC11627jg0 = (AbstractC11627jg0) it.next();
                    if (abstractC11627jg0.f50208i && abstractC11627jg0.m31724r(view, fArr[0], fArr[1]) && ((abstractC11627jg0 instanceof C10990fl0) || (abstractC11627jg0 instanceof C9401Nw1) || !AbstractC10887f50.m29293a(motionEvent))) {
                        m32256g(abstractC11627jg0, view);
                        abstractC11627jg0.m31710H(i);
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        float width = view.getWidth();
        float f = fArr[0];
        if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f && f <= width) {
            float height = view.getHeight();
            float f2 = fArr[1];
            if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT <= f2 && f2 <= height) {
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup ? (ViewGroup) parent : null) != null) {
                    Matrix matrix = view.getMatrix();
                    float[] fArr2 = f51706p;
                    fArr2[0] = 0.0f;
                    fArr2[1] = 0.0f;
                    matrix.mapPoints(fArr2);
                    float left = fArr2[0] + view.getLeft();
                    float top = fArr2[1] + view.getTop();
                    if (left < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || left + view.getWidth() > r14.getWidth() || top < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || top + view.getHeight() > r14.getHeight()) {
                        boolean z2 = false;
                        for (C9509Pw1 c9509Pw1 = view.getParent(); c9509Pw1 != 0; c9509Pw1 = c9509Pw1.getParent()) {
                            if (c9509Pw1 instanceof ViewGroup) {
                                if ((c9509Pw1 instanceof C9509Pw1) && c9509Pw1.f12057a) {
                                    break;
                                }
                                ViewGroup viewGroup = c9509Pw1;
                                ArrayList m4856e2 = this.f51711b.m4856e(c9509Pw1);
                                if (m4856e2 != null) {
                                    synchronized (m4856e2) {
                                        Iterator it2 = m4856e2.iterator();
                                        AbstractC10379bz0.m10864p(it2, "iterator(...)");
                                        while (it2.hasNext()) {
                                            AbstractC11627jg0 abstractC11627jg02 = (AbstractC11627jg0) it2.next();
                                            if (abstractC11627jg02.f50208i && abstractC11627jg02.m31724r(view, fArr[0], fArr[1])) {
                                                m32256g(abstractC11627jg02, viewGroup);
                                                abstractC11627jg02.m31710H(i);
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        if (z2) {
                            return true;
                        }
                    }
                }
            }
        }
        return z;
    }

    /* renamed from: i */
    public final boolean m32258i(View view) {
        return (view instanceof C9509Pw1) && !view.equals(this.f51710a) && ((C9509Pw1) view).f12057a;
    }

    /* renamed from: j */
    public final void m32259j(View view, MotionEvent motionEvent) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!AbstractC10379bz0.m10859k(viewGroup, this.f51710a)) {
            m32259j(viewGroup, motionEvent);
        }
        if (viewGroup != null) {
            motionEvent.setLocation((motionEvent.getX() + viewGroup.getScrollX()) - view.getLeft(), (motionEvent.getY() + viewGroup.getScrollY()) - view.getTop());
        }
        if (view.getMatrix().isIdentity()) {
            return;
        }
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = f51707q;
        matrix.invert(matrix2);
        motionEvent.transform(matrix2);
    }

    /* renamed from: k */
    public final void m32260k(View view, PointF pointF) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!AbstractC10379bz0.m10859k(viewGroup, this.f51710a)) {
            m32260k(viewGroup, pointF);
        }
        if (viewGroup != null) {
            pointF.x += viewGroup.getScrollX() - view.getLeft();
            pointF.y += viewGroup.getScrollY() - view.getTop();
        }
        if (view.getMatrix().isIdentity()) {
            return;
        }
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = f51707q;
        matrix.invert(matrix2);
        float f = pointF.x;
        float[] fArr = f51708r;
        fArr[0] = f;
        fArr[1] = pointF.y;
        matrix2.mapPoints(fArr);
        pointF.x = fArr[0];
        pointF.y = fArr[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064 A[RETURN] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m32261l(android.view.View r5, float[] r6, int r7, android.view.MotionEvent r8) {
        /*
            r4 = this;
            boolean r0 = r4.m32258i(r5)
            r1 = 0
            if (r0 == 0) goto L9
            goto L7f
        L9:
            Pp1 r0 = p000.C13252td1.m34670g(r5)
            int r0 = r0.ordinal()
            if (r0 == 0) goto L7f
            r2 = 1
            if (r0 == r2) goto L65
            r3 = 2
            if (r0 == r3) goto L4a
            r3 = 3
            if (r0 != r3) goto L44
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto L28
            r3 = r5
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            boolean r3 = r4.m32254e(r3, r6, r7, r8)
            goto L29
        L28:
            r3 = r1
        L29:
            boolean r7 = r4.m32257h(r5, r6, r7, r8)
            if (r7 != 0) goto L64
            if (r3 != 0) goto L64
            if (r0 == 0) goto L39
            android.graphics.drawable.Drawable r7 = r5.getBackground()
            if (r7 == 0) goto L7f
        L39:
            r7 = r6[r1]
            r6 = r6[r2]
            boolean r5 = p000.C8364wN.m35363M(r5, r7, r6)
            if (r5 == 0) goto L7f
            goto L64
        L44:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L4a:
            boolean r7 = r4.m32257h(r5, r6, r7, r8)
            if (r7 != 0) goto L64
            boolean r7 = r5 instanceof android.view.ViewGroup
            if (r7 == 0) goto L5a
            android.graphics.drawable.Drawable r7 = r5.getBackground()
            if (r7 == 0) goto L7f
        L5a:
            r7 = r6[r1]
            r6 = r6[r2]
            boolean r5 = p000.C8364wN.m35363M(r5, r7, r6)
            if (r5 == 0) goto L7f
        L64:
            return r2
        L65:
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto L76
            r0 = r5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            boolean r0 = r4.m32254e(r0, r6, r7, r8)
            if (r0 == 0) goto L75
            r4.m32257h(r5, r6, r7, r8)
        L75:
            return r0
        L76:
            boolean r0 = r5 instanceof android.widget.EditText
            if (r0 == 0) goto L7f
            boolean r5 = r4.m32257h(r5, r6, r7, r8)
            return r5
        L7f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11953lg0.m32261l(android.view.View, float[], int, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x006c, code lost:
    
        r4 = null;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32262m(p000.AbstractC11627jg0 r9) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11953lg0.m32262m(jg0):void");
    }
}
