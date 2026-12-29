package p000;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Dn2 {

    /* renamed from: y */
    public static final InterpolatorC12710qE1 f2910y = new InterpolatorC12710qE1(1);

    /* renamed from: a */
    public int f2911a;

    /* renamed from: b */
    public int f2912b;

    /* renamed from: d */
    public float[] f2914d;

    /* renamed from: e */
    public float[] f2915e;

    /* renamed from: f */
    public float[] f2916f;

    /* renamed from: g */
    public float[] f2917g;

    /* renamed from: h */
    public int[] f2918h;

    /* renamed from: i */
    public int[] f2919i;

    /* renamed from: j */
    public int[] f2920j;

    /* renamed from: k */
    public int f2921k;

    /* renamed from: l */
    public VelocityTracker f2922l;

    /* renamed from: m */
    public final float f2923m;

    /* renamed from: n */
    public float f2924n;

    /* renamed from: o */
    public int f2925o;

    /* renamed from: p */
    public final int f2926p;

    /* renamed from: q */
    public int f2927q;

    /* renamed from: r */
    public final OverScroller f2928r;

    /* renamed from: s */
    public final AbstractC12776qh2 f2929s;

    /* renamed from: t */
    public View f2930t;

    /* renamed from: u */
    public boolean f2931u;

    /* renamed from: v */
    public final ViewGroup f2932v;

    /* renamed from: w */
    public InterpolatorC12710qE1 f2933w;

    /* renamed from: c */
    public int f2913c = -1;

    /* renamed from: x */
    public final K82 f2934x = new K82(this, 7);

    public Dn2(Context context, ViewGroup viewGroup, AbstractC12776qh2 abstractC12776qh2) {
        if (abstractC12776qh2 == null) {
            throw new NullPointerException("Callback may not be null");
        }
        this.f2932v = viewGroup;
        this.f2929s = abstractC12776qh2;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f2926p = i;
        this.f2925o = i;
        this.f2912b = viewConfiguration.getScaledTouchSlop();
        this.f2923m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f2924n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2933w = f2910y;
        this.f2928r = new OverScroller(context, new Cn2(this));
    }

    /* renamed from: a */
    public final void m1623a() {
        this.f2913c = -1;
        float[] fArr = this.f2914d;
        if (fArr != null) {
            Arrays.fill(fArr, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Arrays.fill(this.f2915e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Arrays.fill(this.f2916f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Arrays.fill(this.f2917g, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Arrays.fill(this.f2918h, 0);
            Arrays.fill(this.f2919i, 0);
            Arrays.fill(this.f2920j, 0);
            this.f2921k = 0;
        }
        VelocityTracker velocityTracker = this.f2922l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2922l = null;
        }
    }

    /* renamed from: b */
    public final void m1624b(int i, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f2932v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f2930t = view;
        this.f2913c = i;
        this.f2929s.mo10542c0(i, view);
        m1637o(1);
    }

    /* renamed from: c */
    public final boolean m1625c(float f, int i, float f2, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.f2918h[i] & i2) != i2 || (this.f2927q & i2) == 0 || (this.f2920j[i] & i2) == i2 || (this.f2919i[i] & i2) == i2) {
            return false;
        }
        float f3 = this.f2912b;
        if (abs <= f3 && abs2 <= f3) {
            return false;
        }
        if (abs < abs2 * 0.5f) {
            this.f2929s.getClass();
        }
        return (this.f2919i[i] & i2) == 0 && abs > ((float) this.f2912b);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044 A[RETURN] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m1626d(android.view.View r4, float r5, float r6) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            goto L45
        L4:
            qh2 r1 = r3.f2929s
            int r4 = r1.mo5707T(r4)
            r2 = 1
            if (r4 <= 0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r0
        L10:
            int r1 = r1.mo5708U()
            if (r1 <= 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r0
        L19:
            if (r4 == 0) goto L29
            if (r1 == 0) goto L29
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r4 = r3.f2912b
            int r4 = r4 * r4
            float r4 = (float) r4
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L45
            goto L44
        L29:
            if (r4 == 0) goto L37
            float r4 = java.lang.Math.abs(r5)
            int r5 = r3.f2912b
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L45
            goto L44
        L37:
            if (r1 == 0) goto L45
            float r4 = java.lang.Math.abs(r6)
            int r5 = r3.f2912b
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L45
        L44:
            return r2
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Dn2.m1626d(android.view.View, float, float):boolean");
    }

    /* renamed from: e */
    public final void m1627e(int i) {
        float[] fArr = this.f2914d;
        if (fArr != null) {
            int i2 = this.f2921k;
            int i3 = 1 << i;
            if ((i2 & i3) != 0) {
                fArr[i] = 0.0f;
                this.f2915e[i] = 0.0f;
                this.f2916f[i] = 0.0f;
                this.f2917g[i] = 0.0f;
                this.f2918h[i] = 0;
                this.f2919i[i] = 0;
                this.f2920j[i] = 0;
                this.f2921k = (~i3) & i2;
            }
        }
    }

    /* renamed from: f */
    public final int m1628f(int i, int i2, int i3) {
        if (i == 0) {
            return 0;
        }
        float width = this.f2932v.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int abs = Math.abs(i2);
        return Math.min(abs > 0 ? Math.round(Math.abs(sin / abs) * 1000.0f) * 4 : (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: g */
    public final boolean m1629g() {
        if (this.f2911a == 2) {
            OverScroller overScroller = this.f2928r;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f2930t.getLeft();
            int top = currY - this.f2930t.getTop();
            if (left != 0) {
                View view = this.f2930t;
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f2930t;
                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f2929s.mo5710e0(this.f2930t, currX, currY);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f2932v.post(this.f2934x);
            }
        }
        return this.f2911a == 2;
    }

    /* renamed from: h */
    public final View m1630h(int i, int i2) {
        ViewGroup viewGroup = this.f2932v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f2929s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: i */
    public final boolean m1631i(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int left = this.f2930t.getLeft();
        int top = this.f2930t.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        OverScroller overScroller = this.f2928r;
        if (i5 == 0 && i6 == 0) {
            overScroller.abortAnimation();
            m1637o(0);
            return false;
        }
        View view = this.f2930t;
        int i7 = (int) this.f2924n;
        int i8 = (int) this.f2923m;
        int abs = Math.abs(i3);
        if (abs < i7) {
            i3 = 0;
        } else if (abs > i8) {
            i3 = i3 > 0 ? i8 : -i8;
        }
        int i9 = (int) this.f2924n;
        int abs2 = Math.abs(i4);
        if (abs2 < i9) {
            i4 = 0;
        } else if (abs2 > i8) {
            i4 = i4 > 0 ? i8 : -i8;
        }
        int abs3 = Math.abs(i5);
        int abs4 = Math.abs(i6);
        int abs5 = Math.abs(i3);
        int abs6 = Math.abs(i4);
        int i10 = abs5 + abs6;
        int i11 = abs3 + abs4;
        if (i3 != 0) {
            f = abs5;
            f2 = i10;
        } else {
            f = abs3;
            f2 = i11;
        }
        float f5 = f / f2;
        if (i4 != 0) {
            f3 = abs6;
            f4 = i10;
        } else {
            f3 = abs4;
            f4 = i11;
        }
        float f6 = f3 / f4;
        AbstractC12776qh2 abstractC12776qh2 = this.f2929s;
        this.f2933w = f2910y;
        overScroller.startScroll(left, top, i5, i6, (int) ((m1628f(i6, i4, abstractC12776qh2.mo5708U()) * f6) + (m1628f(i5, i3, abstractC12776qh2.mo5707T(view)) * f5)));
        m1637o(2);
        return true;
    }

    /* renamed from: j */
    public final void m1632j(MotionEvent motionEvent) {
        int findPointerIndex;
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m1623a();
        }
        if (this.f2922l == null) {
            this.f2922l = VelocityTracker.obtain();
        }
        this.f2922l.addMovement(motionEvent);
        AbstractC12776qh2 abstractC12776qh2 = this.f2929s;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View m1630h = m1630h((int) x, (int) y);
            m1635m(x, y, pointerId);
            m1641s(pointerId, m1630h);
            if ((this.f2918h[pointerId] & this.f2927q) != 0) {
                abstractC12776qh2.mo31587b0();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f2911a == 1) {
                m1633k();
            }
            m1623a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f2911a == 1) {
                int i2 = this.f2913c;
                if (((this.f2921k & (1 << i2)) != 0 ? 1 : 0) == 0 || (findPointerIndex = motionEvent.findPointerIndex(i2)) == -1) {
                    return;
                }
                float x2 = motionEvent.getX(findPointerIndex);
                float y2 = motionEvent.getY(findPointerIndex);
                float[] fArr = this.f2916f;
                int i3 = this.f2913c;
                int i4 = (int) (x2 - fArr[i3]);
                int i5 = (int) (y2 - this.f2917g[i3]);
                int left = this.f2930t.getLeft() + i4;
                int top = this.f2930t.getTop() + i5;
                int left2 = this.f2930t.getLeft();
                int top2 = this.f2930t.getTop();
                if (i4 != 0) {
                    left = abstractC12776qh2.mo1218r(left, this.f2930t);
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    this.f2930t.offsetLeftAndRight(left - left2);
                }
                if (i5 != 0) {
                    top = abstractC12776qh2.mo1219s(top, this.f2930t);
                    WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                    this.f2930t.offsetTopAndBottom(top - top2);
                }
                if (i4 != 0 || i5 != 0) {
                    abstractC12776qh2.mo5710e0(this.f2930t, left, top);
                }
            } else {
                int pointerCount = motionEvent.getPointerCount();
                for (int i6 = 0; i6 < pointerCount; i6++) {
                    int pointerId2 = motionEvent.getPointerId(i6);
                    if ((this.f2921k & (1 << pointerId2)) != 0) {
                        float x3 = motionEvent.getX(i6);
                        float y3 = motionEvent.getY(i6);
                        float f = x3 - this.f2914d[pointerId2];
                        float f2 = y3 - this.f2915e[pointerId2];
                        m1634l(f, f2, pointerId2);
                        if (this.f2911a == 1) {
                            break;
                        }
                        View m1630h2 = m1630h((int) x3, (int) y3);
                        if (m1626d(m1630h2, f, f2) && m1641s(pointerId2, m1630h2)) {
                            break;
                        }
                    }
                }
            }
            m1636n(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f2911a == 1) {
                this.f2931u = true;
                abstractC12776qh2.mo1217f0(this.f2930t, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                this.f2931u = false;
                if (this.f2911a == 1) {
                    m1637o(0);
                }
            }
            m1623a();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f2911a == 1 && pointerId3 == this.f2913c) {
                int pointerCount2 = motionEvent.getPointerCount();
                while (true) {
                    if (r3 >= pointerCount2) {
                        i = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(r3);
                    if (pointerId4 != this.f2913c) {
                        View m1630h3 = m1630h((int) motionEvent.getX(r3), (int) motionEvent.getY(r3));
                        View view = this.f2930t;
                        if (m1630h3 == view && m1641s(pointerId4, view)) {
                            i = this.f2913c;
                            break;
                        }
                    }
                    r3++;
                }
                if (i == -1) {
                    m1633k();
                }
            }
            m1627e(pointerId3);
            return;
        }
        int pointerId5 = motionEvent.getPointerId(actionIndex);
        float x4 = motionEvent.getX(actionIndex);
        float y4 = motionEvent.getY(actionIndex);
        m1635m(x4, y4, pointerId5);
        if (this.f2911a == 0) {
            m1641s(pointerId5, m1630h((int) x4, (int) y4));
            if ((this.f2918h[pointerId5] & this.f2927q) != 0) {
                abstractC12776qh2.mo31587b0();
                return;
            }
            return;
        }
        int i7 = (int) x4;
        int i8 = (int) y4;
        View view2 = this.f2930t;
        if (view2 != null && i7 >= view2.getLeft() && i7 < view2.getRight() && i8 >= view2.getTop() && i8 < view2.getBottom()) {
            r3 = 1;
        }
        if (r3 != 0) {
            m1641s(pointerId5, this.f2930t);
        }
    }

    /* renamed from: k */
    public final void m1633k() {
        VelocityTracker velocityTracker = this.f2922l;
        float f = this.f2923m;
        velocityTracker.computeCurrentVelocity(1000, f);
        float xVelocity = this.f2922l.getXVelocity(this.f2913c);
        float f2 = this.f2924n;
        float abs = Math.abs(xVelocity);
        if (abs < f2) {
            xVelocity = 0.0f;
        } else if (abs > f) {
            xVelocity = xVelocity > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? f : -f;
        }
        float yVelocity = this.f2922l.getYVelocity(this.f2913c);
        float f3 = this.f2924n;
        float abs2 = Math.abs(yVelocity);
        if (abs2 < f3) {
            f = 0.0f;
        } else if (abs2 <= f) {
            f = yVelocity;
        } else if (yVelocity <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = -f;
        }
        this.f2931u = true;
        this.f2929s.mo1217f0(this.f2930t, xVelocity, f);
        this.f2931u = false;
        if (this.f2911a == 1) {
            m1637o(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [qh2] */
    /* renamed from: l */
    public final void m1634l(float f, float f2, int i) {
        boolean m1625c = m1625c(f, i, f2, 1);
        boolean z = m1625c;
        if (m1625c(f2, i, f, 4)) {
            z = (m1625c ? 1 : 0) | 4;
        }
        boolean z2 = z;
        if (m1625c(f, i, f2, 2)) {
            z2 = (z ? 1 : 0) | 2;
        }
        ?? r0 = z2;
        if (m1625c(f2, i, f, 8)) {
            r0 = (z2 ? 1 : 0) | 8;
        }
        if (r0 != 0) {
            int[] iArr = this.f2919i;
            iArr[i] = iArr[i] | r0;
            this.f2929s.mo31586a0(r0, i);
        }
    }

    /* renamed from: m */
    public final void m1635m(float f, float f2, int i) {
        float[] fArr = this.f2914d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f2915e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f2916f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f2917g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f2918h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f2919i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f2920j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f2914d = fArr2;
            this.f2915e = fArr3;
            this.f2916f = fArr4;
            this.f2917g = fArr5;
            this.f2918h = iArr;
            this.f2919i = iArr2;
            this.f2920j = iArr3;
        }
        float[] fArr9 = this.f2914d;
        this.f2916f[i] = f;
        fArr9[i] = f;
        float[] fArr10 = this.f2915e;
        this.f2917g[i] = f2;
        fArr10[i] = f2;
        int[] iArr7 = this.f2918h;
        int i3 = (int) f;
        int i4 = (int) f2;
        ViewGroup viewGroup = this.f2932v;
        int i5 = i3 < viewGroup.getLeft() + this.f2925o ? 1 : 0;
        if (i4 < viewGroup.getTop() + this.f2925o) {
            i5 |= 4;
        }
        if (i3 > viewGroup.getRight() - this.f2925o) {
            i5 |= 2;
        }
        if (i4 > viewGroup.getBottom() - this.f2925o) {
            i5 |= 8;
        }
        iArr7[i] = i5;
        this.f2921k |= 1 << i;
    }

    /* renamed from: n */
    public final void m1636n(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if ((this.f2921k & (1 << pointerId)) != 0) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.f2916f[pointerId] = x;
                this.f2917g[pointerId] = y;
            }
        }
    }

    /* renamed from: o */
    public final void m1637o(int i) {
        this.f2932v.removeCallbacks(this.f2934x);
        if (this.f2911a != i) {
            this.f2911a = i;
            this.f2929s.mo5709d0(i);
            if (this.f2911a == 0) {
                this.f2930t = null;
            }
        }
    }

    /* renamed from: p */
    public final boolean m1638p(int i, int i2) {
        if (this.f2931u) {
            return m1631i(i, i2, (int) this.f2922l.getXVelocity(this.f2913c), (int) this.f2922l.getYVelocity(this.f2913c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cd, code lost:
    
        if (r13 != r12) goto L48;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m1639q(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Dn2.m1639q(android.view.MotionEvent):boolean");
    }

    /* renamed from: r */
    public final boolean m1640r(View view, int i, int i2) {
        this.f2930t = view;
        this.f2913c = -1;
        boolean m1631i = m1631i(i, i2, 0, 0);
        if (!m1631i && this.f2911a == 0 && this.f2930t != null) {
            this.f2930t = null;
        }
        return m1631i;
    }

    /* renamed from: s */
    public final boolean m1641s(int i, View view) {
        if (view == this.f2930t && this.f2913c == i) {
            return true;
        }
        if (view == null || !this.f2929s.mo1220u0(i, view)) {
            return false;
        }
        this.f2913c = i;
        m1624b(i, view);
        return true;
    }
}
