package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class E71 {

    /* renamed from: a */
    public ViewParent f3143a;

    /* renamed from: b */
    public ViewParent f3144b;

    /* renamed from: c */
    public final ViewGroup f3145c;

    /* renamed from: d */
    public boolean f3146d;

    /* renamed from: e */
    public int[] f3147e;

    public E71(ViewGroup viewGroup) {
        this.f3145c = viewGroup;
    }

    /* renamed from: a */
    public final boolean m1784a(float f, float f2, boolean z) {
        ViewParent m1788e;
        if (this.f3146d && (m1788e = m1788e(0)) != null) {
            try {
                return m1788e.onNestedFling(this.f3145c, f, f2, z);
            } catch (AbstractMethodError e) {
                AbstractC6925S.m30752i("ViewParentCompat", "ViewParent " + m1788e + " does not implement interface method onNestedFling", e);
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m1785b(float f, float f2) {
        ViewParent m1788e;
        if (this.f3146d && (m1788e = m1788e(0)) != null) {
            try {
                return m1788e.onNestedPreFling(this.f3145c, f, f2);
            } catch (AbstractMethodError e) {
                AbstractC6925S.m30752i("ViewParentCompat", "ViewParent " + m1788e + " does not implement interface method onNestedPreFling", e);
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m1786c(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent m1788e;
        int i4;
        int i5;
        if (!this.f3146d || (m1788e = m1788e(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f3145c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.f3147e == null) {
                this.f3147e = new int[2];
            }
            iArr = this.f3147e;
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (m1788e instanceof F71) {
            ((F71) m1788e).mo2112d(viewGroup, i, i2, iArr3, i3);
        } else if (i3 == 0) {
            try {
                m1788e.onNestedPreScroll(viewGroup, i, i2, iArr3);
            } catch (AbstractMethodError e) {
                AbstractC6925S.m30752i("ViewParentCompat", "ViewParent " + m1788e + " does not implement interface method onNestedPreScroll", e);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* renamed from: d */
    public final boolean m1787d(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent m1788e;
        int i6;
        int i7;
        int[] iArr3;
        if (this.f3146d && (m1788e = m1788e(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                ViewGroup viewGroup = this.f3145c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    if (this.f3147e == null) {
                        this.f3147e = new int[2];
                    }
                    int[] iArr4 = this.f3147e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (m1788e instanceof G71) {
                    ((G71) m1788e).mo2491g(viewGroup, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (m1788e instanceof F71) {
                        ((F71) m1788e).mo2113h(viewGroup, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            m1788e.onNestedScroll(viewGroup, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            AbstractC6925S.m30752i("ViewParentCompat", "ViewParent " + m1788e + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final ViewParent m1788e(int i) {
        if (i == 0) {
            return this.f3143a;
        }
        if (i != 1) {
            return null;
        }
        return this.f3144b;
    }

    /* renamed from: f */
    public final boolean m1789f(int i) {
        return m1788e(i) != null;
    }

    /* renamed from: g */
    public final boolean m1790g(int i, int i2) {
        boolean onStartNestedScroll;
        if (!m1789f(i2)) {
            if (this.f3146d) {
                View view = this.f3145c;
                View view2 = view;
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z = parent instanceof F71;
                    if (z) {
                        onStartNestedScroll = ((F71) parent).mo2114i(view2, view, i, i2);
                    } else {
                        if (i2 == 0) {
                            try {
                                onStartNestedScroll = parent.onStartNestedScroll(view2, view, i);
                            } catch (AbstractMethodError e) {
                                AbstractC6925S.m30752i("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                            }
                        }
                        onStartNestedScroll = false;
                    }
                    if (onStartNestedScroll) {
                        if (i2 == 0) {
                            this.f3143a = parent;
                        } else if (i2 == 1) {
                            this.f3144b = parent;
                        }
                        if (z) {
                            ((F71) parent).mo2111c(view2, view, i, i2);
                        } else if (i2 == 0) {
                            try {
                                parent.onNestedScrollAccepted(view2, view, i);
                            } catch (AbstractMethodError e2) {
                                AbstractC6925S.m30752i("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e2);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view2 = parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final void m1791h(int i) {
        ViewParent m1788e = m1788e(i);
        if (m1788e != null) {
            boolean z = m1788e instanceof F71;
            ViewGroup viewGroup = this.f3145c;
            if (z) {
                ((F71) m1788e).mo2110b(i, viewGroup);
            } else if (i == 0) {
                try {
                    m1788e.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError e) {
                    AbstractC6925S.m30752i("ViewParentCompat", "ViewParent " + m1788e + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i == 0) {
                this.f3143a = null;
            } else {
                if (i != 1) {
                    return;
                }
                this.f3144b = null;
            }
        }
    }
}
