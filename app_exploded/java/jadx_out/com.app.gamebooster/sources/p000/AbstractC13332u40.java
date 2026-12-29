package p000;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: u40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13332u40 extends C0134C2 {

    /* renamed from: n */
    public static final Rect f58175n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o */
    public static final V81 f58176o = new V81(23);

    /* renamed from: p */
    public static final W81 f58177p = new W81(23);

    /* renamed from: h */
    public final AccessibilityManager f58182h;

    /* renamed from: i */
    public final View f58183i;

    /* renamed from: j */
    public C8418x8 f58184j;

    /* renamed from: d */
    public final Rect f58178d = new Rect();

    /* renamed from: e */
    public final Rect f58179e = new Rect();

    /* renamed from: f */
    public final Rect f58180f = new Rect();

    /* renamed from: g */
    public final int[] f58181g = new int[2];

    /* renamed from: k */
    public int f58185k = Integer.MIN_VALUE;

    /* renamed from: l */
    public int f58186l = Integer.MIN_VALUE;

    /* renamed from: m */
    public int f58187m = Integer.MIN_VALUE;

    public AbstractC13332u40(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f58183i = view;
        this.f58182h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // p000.C0134C2
    /* renamed from: b */
    public C0941O5 mo988b(View view) {
        if (this.f58184j == null) {
            this.f58184j = new C8418x8(this, 1);
        }
        return this.f58184j;
    }

    @Override // p000.C0134C2
    /* renamed from: d */
    public void mo990d(C1592Y2 c1592y2, View view) {
        this.f1542a.onInitializeAccessibilityNodeInfo(view, c1592y2.f18207a);
        mo34846t(c1592y2);
    }

    /* renamed from: j */
    public final boolean m34839j(int i) {
        if (this.f58186l != i) {
            return false;
        }
        this.f58186l = Integer.MIN_VALUE;
        mo3764v(i, false);
        m34848x(i, 8);
        return true;
    }

    /* renamed from: k */
    public final C1592Y2 m34840k(int i) {
        C1592Y2 m8359i = C1592Y2.m8359i();
        AccessibilityNodeInfo accessibilityNodeInfo = m8359i.f18207a;
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setFocusable(true);
        m8359i.m8371n("android.view.View");
        Rect rect = f58175n;
        m8359i.m8368k(rect);
        m8359i.m8369l(rect);
        m8359i.f18208b = -1;
        View view = this.f58183i;
        accessibilityNodeInfo.setParent(view);
        mo3763u(i, m8359i);
        if (m8359i.m8366h() == null && accessibilityNodeInfo.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f58179e;
        accessibilityNodeInfo.getBoundsInParent(rect2);
        Rect rect3 = this.f58178d;
        m8359i.m8365g(rect3);
        if (rect2.equals(rect) && rect3.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfo.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfo.setPackageName(view.getContext().getPackageName());
        m8359i.f18209c = i;
        accessibilityNodeInfo.setSource(view, i);
        if (this.f58185k == i) {
            accessibilityNodeInfo.setAccessibilityFocused(true);
            m8359i.m8360a(128);
        } else {
            accessibilityNodeInfo.setAccessibilityFocused(false);
            m8359i.m8360a(64);
        }
        boolean z = this.f58186l == i;
        if (z) {
            m8359i.m8360a(2);
        } else if (accessibilityNodeInfo.isFocusable()) {
            m8359i.m8360a(1);
        }
        accessibilityNodeInfo.setFocused(z);
        int[] iArr = this.f58181g;
        view.getLocationOnScreen(iArr);
        if (rect3.equals(rect)) {
            m8359i.m8368k(rect2);
            Rect rect4 = new Rect();
            rect4.set(rect2);
            if (m8359i.f18208b != -1) {
                C1592Y2 m8359i2 = C1592Y2.m8359i();
                AccessibilityNodeInfo accessibilityNodeInfo2 = m8359i2.f18207a;
                Rect rect5 = new Rect();
                for (int i2 = m8359i.f18208b; i2 != -1; i2 = m8359i2.f18208b) {
                    m8359i2.f18208b = -1;
                    accessibilityNodeInfo2.setParent(view, -1);
                    m8359i2.m8368k(rect);
                    mo3763u(i2, m8359i2);
                    accessibilityNodeInfo2.getBoundsInParent(rect5);
                    rect4.offset(rect5.left, rect5.top);
                }
            }
            view.getLocationOnScreen(iArr);
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            m8359i.m8369l(rect4);
            m8359i.m8365g(rect3);
        }
        Rect rect6 = this.f58180f;
        if (view.getLocalVisibleRect(rect6)) {
            rect6.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect6)) {
                m8359i.m8369l(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view2 = (View) parent;
                            if (view2.getAlpha() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || view2.getVisibility() != 0) {
                                break;
                            }
                            parent = view2.getParent();
                        } else if (parent != null) {
                            accessibilityNodeInfo.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return m8359i;
    }

    /* renamed from: l */
    public final boolean m34841l(MotionEvent motionEvent) {
        int i;
        AccessibilityManager accessibilityManager = this.f58182h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int mo3760n = mo3760n(motionEvent.getX(), motionEvent.getY());
            int i2 = this.f58187m;
            if (i2 != mo3760n) {
                this.f58187m = mo3760n;
                m34848x(mo3760n, 128);
                m34848x(i2, 256);
            }
            if (mo3760n == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i = this.f58187m) == Integer.MIN_VALUE) {
                return false;
            }
            if (i != Integer.MIN_VALUE) {
                this.f58187m = Integer.MIN_VALUE;
                m34848x(Integer.MIN_VALUE, 128);
                m34848x(i, 256);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: m */
    public final boolean m34842m(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i2 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i2 = 33;
                                } else if (keyCode == 21) {
                                    i2 = 17;
                                } else if (keyCode != 22) {
                                    i2 = Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i < repeatCount && m34843p(i2, null)) {
                                    i++;
                                    z = true;
                                }
                                return z;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i3 = this.f58186l;
                    if (i3 != Integer.MIN_VALUE) {
                        mo3762s(i3, 16);
                    }
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return m34843p(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m34843p(1, null);
                }
            }
        }
        return false;
    }

    /* renamed from: n */
    public abstract int mo3760n(float f, float f2);

    /* renamed from: o */
    public abstract void mo3761o(ArrayList arrayList);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00eb  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m34843p(int r19, android.graphics.Rect r20) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13332u40.m34843p(int, android.graphics.Rect):boolean");
    }

    /* renamed from: q */
    public final C1592Y2 m34844q(int i) {
        if (i != -1) {
            return m34840k(i);
        }
        View view = this.f58183i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
        C1592Y2 c1592y2 = new C1592Y2(obtain);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        mo3761o(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c1592y2.f18207a.addChild(view, ((Integer) arrayList.get(i2)).intValue());
        }
        return c1592y2;
    }

    /* renamed from: r */
    public final void m34845r(boolean z, int i, Rect rect) {
        int i2 = this.f58186l;
        if (i2 != Integer.MIN_VALUE) {
            m34839j(i2);
        }
        if (z) {
            m34843p(i, rect);
        }
    }

    /* renamed from: s */
    public abstract boolean mo3762s(int i, int i2);

    /* renamed from: t */
    public void mo34846t(C1592Y2 c1592y2) {
    }

    /* renamed from: u */
    public abstract void mo3763u(int i, C1592Y2 c1592y2);

    /* renamed from: v */
    public void mo3764v(int i, boolean z) {
    }

    /* renamed from: w */
    public final boolean m34847w(int i) {
        int i2;
        View view = this.f58183i;
        if ((!view.isFocused() && !view.requestFocus()) || (i2 = this.f58186l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            m34839j(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.f58186l = i;
        mo3764v(i, true);
        m34848x(i, 8);
        return true;
    }

    /* renamed from: x */
    public final void m34848x(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i == Integer.MIN_VALUE || !this.f58182h.isEnabled() || (parent = (view = this.f58183i).getParent()) == null) {
            return;
        }
        if (i != -1) {
            obtain = AccessibilityEvent.obtain(i2);
            C1592Y2 m34844q = m34844q(i);
            obtain.getText().add(m34844q.m8366h());
            AccessibilityNodeInfo accessibilityNodeInfo = m34844q.f18207a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            obtain.setClassName(accessibilityNodeInfo.getClassName());
            obtain.setSource(view, i);
            obtain.setPackageName(view.getContext().getPackageName());
        } else {
            obtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }
}
