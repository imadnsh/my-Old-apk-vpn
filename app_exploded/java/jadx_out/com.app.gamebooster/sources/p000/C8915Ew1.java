package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.adjust.sdk.Constants;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Ew1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8915Ew1 extends ViewGroup implements J61, InterfaceC13354uB1 {

    /* renamed from: v */
    public static C8915Ew1 f3834v;

    /* renamed from: w */
    public static C8915Ew1 f3835w;

    /* renamed from: a */
    public Integer f3837a;

    /* renamed from: b */
    public Integer f3838b;

    /* renamed from: c */
    public boolean f3839c;

    /* renamed from: d */
    public boolean f3840d;

    /* renamed from: e */
    public float f3841e;

    /* renamed from: f */
    public float f3842f;

    /* renamed from: g */
    public float f3843g;

    /* renamed from: h */
    public float f3844h;

    /* renamed from: i */
    public float f3845i;

    /* renamed from: j */
    public float f3846j;

    /* renamed from: k */
    public Integer f3847k;

    /* renamed from: l */
    public String f3848l;

    /* renamed from: m */
    public boolean f3849m;

    /* renamed from: n */
    public EnumC9441Op1 f3850n;

    /* renamed from: o */
    public int f3851o;

    /* renamed from: p */
    public boolean f3852p;

    /* renamed from: q */
    public long f3853q;

    /* renamed from: r */
    public int f3854r;

    /* renamed from: s */
    public boolean f3855s;

    /* renamed from: t */
    public boolean f3856t;

    /* renamed from: u */
    public static final TypedValue f3833u = new TypedValue();

    /* renamed from: x */
    public static final ViewOnClickListenerC8861Dw1 f3836x = new ViewOnClickListenerC8861Dw1(0);

    private final boolean getHasBorderRadii() {
        return (this.f3841e == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.f3842f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.f3843g == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.f3844h == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.f3845i == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? false : true;
    }

    /* renamed from: k */
    public static boolean m2031k(C7826oi c7826oi) {
        Iterator it = c7826oi.iterator();
        while (true) {
            C6732i1 c6732i1 = (C6732i1) it;
            if (!c6732i1.hasNext()) {
                return false;
            }
            View view = (View) c6732i1.next();
            if (view instanceof C8915Ew1) {
                C8915Ew1 c8915Ew1 = (C8915Ew1) view;
                if (c8915Ew1.f3856t || c8915Ew1.isPressed()) {
                    return true;
                }
            }
            if ((view instanceof ViewGroup) && m2031k(new C7826oi((ViewGroup) view, 8))) {
                return true;
            }
        }
    }

    @Override // p000.J61
    /* renamed from: a */
    public final boolean mo2032a() {
        return false;
    }

    @Override // p000.J61
    /* renamed from: b */
    public final boolean mo2033b(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = false;
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1 && motionEvent.getActionMasked() != 6) {
            int i = 0;
            while (true) {
                if (i < getChildCount()) {
                    int i2 = i + 1;
                    View childAt = getChildAt(i);
                    if (childAt == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    if (childAt instanceof C8915Ew1) {
                        C8915Ew1 c8915Ew1 = (C8915Ew1) childAt;
                        if (!c8915Ew1.f3856t) {
                            if (c8915Ew1.isPressed()) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        C6732i1 c6732i1 = new C6732i1((ViewGroup) childAt, 10);
                        while (c6732i1.hasNext()) {
                            View view = (View) c6732i1.next();
                            if (view instanceof C8915Ew1) {
                                C8915Ew1 c8915Ew12 = (C8915Ew1) view;
                                if (!c8915Ew12.f3856t) {
                                    if (c8915Ew12.isPressed()) {
                                    }
                                }
                                z = true;
                                break;
                            }
                            if ((view instanceof ViewGroup) && m2031k(new C7826oi((ViewGroup) view, 8))) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                        if (z) {
                            break;
                        }
                    }
                    i = i2;
                } else {
                    C8915Ew1 c8915Ew13 = f3834v;
                    if (c8915Ew13 == null) {
                        f3834v = this;
                    } else if (!this.f3849m) {
                    }
                    z2 = true;
                }
            }
            if (z2) {
                this.f3856t = true;
            }
        }
        return z2;
    }

    @Override // p000.J61
    /* renamed from: c */
    public final boolean mo2034c() {
        return false;
    }

    @Override // p000.J61
    /* renamed from: d */
    public final boolean mo2035d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDrawableHotspotChanged(float f, float f2) {
    }

    @Override // android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        C8915Ew1 c8915Ew1 = f3834v;
        if (c8915Ew1 == null || c8915Ew1 == this) {
            super.drawableHotspotChanged(f, f2);
        }
    }

    @Override // p000.J61
    /* renamed from: f */
    public final Boolean mo2036f(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        return null;
    }

    @Override // p000.J61
    /* renamed from: g */
    public final Boolean mo2037g(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    public final float getBorderBottomLeftRadius() {
        return this.f3844h;
    }

    public final float getBorderBottomRightRadius() {
        return this.f3845i;
    }

    public final Integer getBorderColor() {
        return this.f3847k;
    }

    public final float getBorderRadius() {
        return this.f3841e;
    }

    public final String getBorderStyle() {
        return this.f3848l;
    }

    public final float getBorderTopLeftRadius() {
        return this.f3842f;
    }

    public final float getBorderTopRightRadius() {
        return this.f3843g;
    }

    public final float getBorderWidth() {
        return this.f3846j;
    }

    public final boolean getExclusive() {
        return this.f3849m;
    }

    @Override // p000.InterfaceC13354uB1
    public EnumC9441Op1 getPointerEvents() {
        return this.f3850n;
    }

    public final Integer getRippleColor() {
        return this.f3837a;
    }

    public final Integer getRippleRadius() {
        return this.f3838b;
    }

    public final boolean getUseBorderlessDrawable() {
        return this.f3840d;
    }

    public final boolean getUseDrawableOnForeground() {
        return this.f3839c;
    }

    @Override // p000.J61
    /* renamed from: h */
    public final void mo2038h(MotionEvent motionEvent) {
    }

    @Override // p000.J61
    /* renamed from: i */
    public final void mo2039i(MotionEvent motionEvent) {
        if (f3834v == this) {
            f3834v = null;
            f3835w = this;
        }
        this.f3856t = false;
    }

    /* renamed from: j */
    public final float[] m2040j() {
        float f = this.f3842f;
        float f2 = this.f3843g;
        float f3 = this.f3845i;
        float f4 = this.f3844h;
        float[] fArr = {f, f, f2, f2, f3, f3, f4, f4};
        ArrayList arrayList = new ArrayList(8);
        for (int i = 0; i < 8; i++) {
            float f5 = fArr[i];
            if (f5 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f5 = this.f3841e;
            }
            arrayList.add(Float.valueOf(f5));
        }
        return AbstractC8207tz.m34823s1(arrayList);
    }

    /* renamed from: l */
    public final void m2041l() {
        ColorStateList colorStateList;
        RippleDrawable rippleDrawable;
        PathEffect pathEffect;
        if (this.f3852p) {
            this.f3852p = false;
            if (this.f3851o == 0) {
                setBackground(null);
            }
            setForeground(null);
            Integer num = this.f3837a;
            if (num != null && num.intValue() == 0) {
                rippleDrawable = null;
            } else {
                int[][] iArr = {new int[]{R.attr.state_enabled}};
                Integer num2 = this.f3838b;
                Integer num3 = this.f3837a;
                if (num3 != null) {
                    colorStateList = new ColorStateList(iArr, new int[]{num3.intValue()});
                } else {
                    Resources.Theme theme = getContext().getTheme();
                    TypedValue typedValue = f3833u;
                    theme.resolveAttribute(R.attr.colorControlHighlight, typedValue, true);
                    colorStateList = new ColorStateList(iArr, new int[]{typedValue.data});
                }
                rippleDrawable = new RippleDrawable(colorStateList, null, this.f3840d ? null : new ShapeDrawable(new RectShape()));
                if (num2 != null) {
                    rippleDrawable.setRadius((int) AbstractC13263th0.m34703X(num2.intValue()));
                }
            }
            PaintDrawable paintDrawable = new PaintDrawable(0);
            if (getHasBorderRadii()) {
                paintDrawable.setCornerRadii(m2040j());
            }
            if (this.f3846j > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                Paint paint = paintDrawable.getPaint();
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(this.f3846j);
                Integer num4 = this.f3847k;
                paint.setColor(num4 != null ? num4.intValue() : -16777216);
                String str = this.f3848l;
                if (AbstractC10379bz0.m10859k(str, "dotted")) {
                    float f = this.f3846j;
                    pathEffect = new DashPathEffect(new float[]{f, f, f, f}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                } else if (AbstractC10379bz0.m10859k(str, "dashed")) {
                    float f2 = this.f3846j * 3;
                    pathEffect = new DashPathEffect(new float[]{f2, f2, f2, f2}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                } else {
                    pathEffect = null;
                }
                paint.setPathEffect(pathEffect);
            }
            if (getHasBorderRadii() && rippleDrawable != null) {
                PaintDrawable paintDrawable2 = new PaintDrawable(-1);
                paintDrawable2.setCornerRadii(m2040j());
                rippleDrawable.setDrawableByLayerId(R.id.mask, paintDrawable2);
            }
            if (this.f3839c) {
                setForeground(rippleDrawable);
                int i = this.f3851o;
                if (i != 0) {
                    m2042m(i, paintDrawable, null);
                    return;
                }
                return;
            }
            int i2 = this.f3851o;
            if (i2 == 0 && this.f3837a == null) {
                setBackground(new LayerDrawable(new Drawable[]{rippleDrawable, paintDrawable}));
            } else {
                m2042m(i2, paintDrawable, rippleDrawable);
            }
        }
    }

    /* renamed from: m */
    public final void m2042m(int i, PaintDrawable paintDrawable, RippleDrawable rippleDrawable) {
        PaintDrawable paintDrawable2 = new PaintDrawable(i);
        if (getHasBorderRadii()) {
            paintDrawable2.setCornerRadii(m2040j());
        }
        setBackground(new LayerDrawable(rippleDrawable != null ? new Drawable[]{paintDrawable2, rippleDrawable, paintDrawable} : new Drawable[]{paintDrawable2, paintDrawable}));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        AbstractC10379bz0.m10865q(accessibilityNodeInfo, Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH);
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Object tag = getTag(2131362458);
        if (tag instanceof String) {
            accessibilityNodeInfo.setViewIdResourceName((String) tag);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        if (super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        onTouchEvent(motionEvent);
        return isPressed();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.f3855s = true;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        long eventTime = motionEvent.getEventTime();
        int action = motionEvent.getAction();
        C8915Ew1 c8915Ew1 = f3834v;
        if (c8915Ew1 != null && c8915Ew1 != this && c8915Ew1.f3849m) {
            if (isPressed()) {
                setPressed(false);
            }
            this.f3853q = eventTime;
            this.f3854r = action;
            return false;
        }
        if (motionEvent.getAction() == 3 && f3834v == this) {
            f3834v = null;
            f3835w = this;
        }
        if (this.f3853q == eventTime && this.f3854r == action && action != 3) {
            return false;
        }
        this.f3853q = eventTime;
        this.f3854r = action;
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean performClick() {
        int i = 0;
        while (true) {
            boolean z = true;
            if (!(i < getChildCount())) {
                Context context = getContext();
                AbstractC10379bz0.m10864p(context, "getContext(...)");
                Object systemService = context.getSystemService("accessibility");
                AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                if (((AccessibilityManager) systemService).isTouchExplorationEnabled()) {
                    C9509Pw1 c9509Pw1 = null;
                    for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                        if (parent instanceof C9509Pw1) {
                            c9509Pw1 = (C9509Pw1) parent;
                        }
                    }
                    if (c9509Pw1 != null) {
                        c9509Pw1.m5773i(this);
                    }
                } else if (this.f3855s) {
                    C9509Pw1 c9509Pw12 = null;
                    for (ViewParent parent2 = getParent(); parent2 != null; parent2 = parent2.getParent()) {
                        if (parent2 instanceof C9509Pw1) {
                            c9509Pw12 = (C9509Pw1) parent2;
                        }
                    }
                    if (c9509Pw12 != null) {
                        c9509Pw12.m5773i(this);
                    }
                    this.f3855s = false;
                }
                if (f3835w != this) {
                    return false;
                }
                if (f3834v == this) {
                    f3834v = null;
                    f3835w = this;
                }
                f3835w = null;
                return super.performClick();
            }
            int i2 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt instanceof C8915Ew1) {
                C8915Ew1 c8915Ew1 = (C8915Ew1) childAt;
                if (c8915Ew1.f3856t || c8915Ew1.isPressed()) {
                    return false;
                }
            }
            if (childAt instanceof ViewGroup) {
                C6732i1 c6732i1 = new C6732i1((ViewGroup) childAt, 10);
                while (true) {
                    if (!c6732i1.hasNext()) {
                        z = false;
                        break;
                    }
                    View view = (View) c6732i1.next();
                    if (view instanceof C8915Ew1) {
                        C8915Ew1 c8915Ew12 = (C8915Ew1) view;
                        if (c8915Ew12.f3856t) {
                            break;
                        }
                        if (c8915Ew12.isPressed()) {
                            break;
                        }
                    }
                    if ((view instanceof ViewGroup) && m2031k(new C7826oi((ViewGroup) view, 8))) {
                        break;
                    }
                }
                if (z) {
                    return false;
                }
            }
            i = i2;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f3851o = i;
        this.f3852p = true;
    }

    public final void setBorderBottomLeftRadius(float f) {
        this.f3844h = f * getResources().getDisplayMetrics().density;
        this.f3852p = true;
    }

    public final void setBorderBottomRightRadius(float f) {
        this.f3845i = f * getResources().getDisplayMetrics().density;
        this.f3852p = true;
    }

    public final void setBorderColor(Integer num) {
        this.f3847k = num;
        this.f3852p = true;
    }

    public final void setBorderRadius(float f) {
        this.f3841e = f * getResources().getDisplayMetrics().density;
        this.f3852p = true;
    }

    public final void setBorderStyle(String str) {
        this.f3848l = str;
        this.f3852p = true;
    }

    public final void setBorderTopLeftRadius(float f) {
        this.f3842f = f * getResources().getDisplayMetrics().density;
        this.f3852p = true;
    }

    public final void setBorderTopRightRadius(float f) {
        this.f3843g = f * getResources().getDisplayMetrics().density;
        this.f3852p = true;
    }

    public final void setBorderWidth(float f) {
        this.f3846j = f * getResources().getDisplayMetrics().density;
        this.f3852p = true;
    }

    public final void setExclusive(boolean z) {
        this.f3849m = z;
    }

    public void setPointerEvents(EnumC9441Op1 enumC9441Op1) {
        AbstractC10379bz0.m10865q(enumC9441Op1, "<set-?>");
        this.f3850n = enumC9441Op1;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean z2;
        boolean z3;
        if (!this.f3849m) {
            C8915Ew1 c8915Ew1 = f3834v;
            z2 = true;
            if (c8915Ew1 == null || !c8915Ew1.f3849m) {
                int i = 0;
                while (true) {
                    if (!(i < getChildCount())) {
                        break;
                    }
                    int i2 = i + 1;
                    View childAt = getChildAt(i);
                    if (childAt == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    if (childAt instanceof C8915Ew1) {
                        C8915Ew1 c8915Ew12 = (C8915Ew1) childAt;
                        if (!c8915Ew12.f3856t) {
                            if (c8915Ew12.isPressed()) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (childAt instanceof ViewGroup) {
                        C6732i1 c6732i1 = new C6732i1((ViewGroup) childAt, 10);
                        while (c6732i1.hasNext()) {
                            View view = (View) c6732i1.next();
                            if (view instanceof C8915Ew1) {
                                C8915Ew1 c8915Ew13 = (C8915Ew1) view;
                                if (!c8915Ew13.f3856t) {
                                    if (c8915Ew13.isPressed()) {
                                    }
                                }
                                z3 = true;
                                break;
                            }
                            if ((view instanceof ViewGroup) && m2031k(new C7826oi((ViewGroup) view, 8))) {
                                z3 = true;
                                break;
                            }
                        }
                        z3 = false;
                        if (z3) {
                            break;
                        }
                    }
                    i = i2;
                }
            }
        }
        z2 = false;
        if (!z || f3834v == this || z2) {
            this.f3856t = z;
            super.setPressed(z);
        }
        if (z || f3834v != this) {
            return;
        }
        this.f3856t = false;
    }

    public final void setRippleColor(Integer num) {
        this.f3837a = num;
        this.f3852p = true;
    }

    public final void setRippleRadius(Integer num) {
        this.f3838b = num;
        this.f3852p = true;
    }

    public final void setTouched(boolean z) {
        this.f3856t = z;
    }

    public final void setUseBorderlessDrawable(boolean z) {
        this.f3840d = z;
    }

    public final void setUseDrawableOnForeground(boolean z) {
        this.f3839c = z;
        this.f3852p = true;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
