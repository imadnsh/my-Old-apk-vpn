package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.material.chip.Chip;
import com.safedk.android.analytics.reporters.AbstractC5643b;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.Locale;
import p000.A72;
import p000.AbstractC0677K8;
import p000.AbstractC12557pJ1;
import p000.AbstractC12602pe0;
import p000.AbstractC13426uh0;
import p000.AbstractC13935xn2;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC6490eM;
import p000.AbstractC9615Rv1;
import p000.C0379Fn;
import p000.C0990Op;
import p000.C10716e21;
import p000.C1502We;
import p000.C8204tw;
import p000.C8269uw;
import p000.C8336vw;
import p000.C8468xw;
import p000.D72;
import p000.DS1;
import p000.Hv2;
import p000.InterfaceC10781eT1;
import p000.InterfaceC8399ww;
import p000.LW0;
import p000.S62;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Chip extends C1502We implements InterfaceC8399ww, InterfaceC10781eT1, Checkable {

    /* renamed from: w */
    public static final Rect f27081w = new Rect();

    /* renamed from: x */
    public static final int[] f27082x = {R.attr.state_selected};

    /* renamed from: y */
    public static final int[] f27083y = {R.attr.state_checkable};

    /* renamed from: e */
    public C8468xw f27084e;

    /* renamed from: f */
    public InsetDrawable f27085f;

    /* renamed from: g */
    public RippleDrawable f27086g;

    /* renamed from: h */
    public View.OnClickListener f27087h;

    /* renamed from: i */
    public CompoundButton.OnCheckedChangeListener f27088i;

    /* renamed from: j */
    public boolean f27089j;

    /* renamed from: k */
    public boolean f27090k;

    /* renamed from: l */
    public boolean f27091l;

    /* renamed from: m */
    public boolean f27092m;

    /* renamed from: n */
    public boolean f27093n;

    /* renamed from: o */
    public int f27094o;

    /* renamed from: p */
    public int f27095p;

    /* renamed from: q */
    public CharSequence f27096q;

    /* renamed from: r */
    public final C8336vw f27097r;

    /* renamed from: s */
    public boolean f27098s;

    /* renamed from: t */
    public final Rect f27099t;

    /* renamed from: u */
    public final RectF f27100u;

    /* renamed from: v */
    public final C8204tw f27101v;

    public Chip(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 2130968832, 2132018629), attributeSet, 2130968832);
        int resourceId;
        int resourceId2;
        int resourceId3;
        this.f27099t = new Rect();
        this.f27100u = new RectF();
        this.f27101v = new C8204tw(this, 0);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", AppStateModule.APP_STATE_BACKGROUND) != null) {
                AbstractC6925S.m30769z("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", AbstractC5643b.f40788d, 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                AbstractC6925S.m30769z("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        C8468xw c8468xw = new C8468xw(context2, attributeSet);
        Context context3 = c8468xw.f60805o0;
        int[] iArr = AbstractC9615Rv1.f13486g;
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context3, attributeSet, iArr, 2130968832, 2132018629, new int[0]);
        c8468xw.f60779O0 = m29064g0.hasValue(39);
        Context context4 = c8468xw.f60805o0;
        ColorStateList m8529k = AbstractC1609YI.m8529k(context4, m29064g0, 25);
        if (c8468xw.f60764H != m8529k) {
            c8468xw.f60764H = m8529k;
            c8468xw.onStateChange(c8468xw.getState());
        }
        ColorStateList m8529k2 = AbstractC1609YI.m8529k(context4, m29064g0, 12);
        if (c8468xw.f60766I != m8529k2) {
            c8468xw.f60766I = m8529k2;
            c8468xw.onStateChange(c8468xw.getState());
        }
        float dimension = m29064g0.getDimension(20, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (c8468xw.f60768J != dimension) {
            c8468xw.f60768J = dimension;
            c8468xw.invalidateSelf();
            c8468xw.m35898D();
        }
        if (m29064g0.hasValue(13)) {
            c8468xw.m35904J(m29064g0.getDimension(13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        }
        c8468xw.m35909O(AbstractC1609YI.m8529k(context4, m29064g0, 23));
        c8468xw.m35910P(m29064g0.getDimension(24, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        c8468xw.m35920Z(AbstractC1609YI.m8529k(context4, m29064g0, 38));
        String text = m29064g0.getText(5);
        text = text == null ? "" : text;
        boolean equals = TextUtils.equals(c8468xw.f60778O, text);
        D72 d72 = c8468xw.f60811u0;
        if (!equals) {
            c8468xw.f60778O = text;
            d72.f2451e = true;
            c8468xw.invalidateSelf();
            c8468xw.m35898D();
        }
        S62 s62 = (!m29064g0.hasValue(0) || (resourceId3 = m29064g0.getResourceId(0, 0)) == 0) ? null : new S62(context4, resourceId3);
        s62.f13660l = m29064g0.getDimension(1, s62.f13660l);
        int i = m29064g0.hasValue(34) ? 34 : 7;
        if (m29064g0.hasValue(i)) {
            s62.f13651c = m29064g0.getString(i);
        }
        d72.m1467b(s62, context4);
        int i2 = m29064g0.getInt(3, 0);
        if (i2 == 1) {
            c8468xw.f60773L0 = TextUtils.TruncateAt.START;
        } else if (i2 == 2) {
            c8468xw.f60773L0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i2 == 3) {
            c8468xw.f60773L0 = TextUtils.TruncateAt.END;
        }
        c8468xw.m35908N(m29064g0.getBoolean(19, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            c8468xw.m35908N(m29064g0.getBoolean(16, false));
        }
        c8468xw.m35905K(AbstractC1609YI.m8530l(context4, m29064g0, 15));
        if (m29064g0.hasValue(18)) {
            c8468xw.m35907M(AbstractC1609YI.m8529k(context4, m29064g0, 18));
        }
        c8468xw.m35906L(m29064g0.getDimension(17, -1.0f));
        c8468xw.m35917W(m29064g0.getBoolean(32, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            c8468xw.m35917W(m29064g0.getBoolean(27, false));
        }
        c8468xw.m35911Q(AbstractC1609YI.m8530l(context4, m29064g0, 26));
        c8468xw.m35916V(AbstractC1609YI.m8529k(context4, m29064g0, 31));
        c8468xw.m35913S(m29064g0.getDimension(29, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        c8468xw.m35900F(m29064g0.getBoolean(6, false));
        c8468xw.m35903I(m29064g0.getBoolean(11, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            c8468xw.m35903I(m29064g0.getBoolean(9, false));
        }
        c8468xw.m35901G(AbstractC1609YI.m8530l(context4, m29064g0, 8));
        if (m29064g0.hasValue(10)) {
            c8468xw.m35902H(AbstractC1609YI.m8529k(context4, m29064g0, 10));
        }
        c8468xw.f60795e0 = (!m29064g0.hasValue(41) || (resourceId2 = m29064g0.getResourceId(41, 0)) == 0) ? null : C10716e21.m28995a(resourceId2, context4);
        c8468xw.f60796f0 = (!m29064g0.hasValue(35) || (resourceId = m29064g0.getResourceId(35, 0)) == 0) ? null : C10716e21.m28995a(resourceId, context4);
        float dimension2 = m29064g0.getDimension(22, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (c8468xw.f60797g0 != dimension2) {
            c8468xw.f60797g0 = dimension2;
            c8468xw.invalidateSelf();
            c8468xw.m35898D();
        }
        c8468xw.m35919Y(m29064g0.getDimension(37, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        c8468xw.m35918X(m29064g0.getDimension(36, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        float dimension3 = m29064g0.getDimension(43, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (c8468xw.f60800j0 != dimension3) {
            c8468xw.f60800j0 = dimension3;
            c8468xw.invalidateSelf();
            c8468xw.m35898D();
        }
        float dimension4 = m29064g0.getDimension(42, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (c8468xw.f60801k0 != dimension4) {
            c8468xw.f60801k0 = dimension4;
            c8468xw.invalidateSelf();
            c8468xw.m35898D();
        }
        c8468xw.m35914T(m29064g0.getDimension(30, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        c8468xw.m35912R(m29064g0.getDimension(28, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        float dimension5 = m29064g0.getDimension(14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (c8468xw.f60804n0 != dimension5) {
            c8468xw.f60804n0 = dimension5;
            c8468xw.invalidateSelf();
            c8468xw.m35898D();
        }
        c8468xw.f60777N0 = m29064g0.getDimensionPixelSize(4, Integer.MAX_VALUE);
        m29064g0.recycle();
        AbstractC6490eM.m29072l(context2, attributeSet, 2130968832, 2132018629);
        AbstractC6490eM.m29078o(context2, attributeSet, iArr, 2130968832, 2132018629, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 2130968832, 2132018629);
        this.f27093n = obtainStyledAttributes.getBoolean(33, false);
        TypedValue m4026f0 = AbstractC0677K8.m4026f0(2130969576, context2);
        this.f27095p = (int) Math.ceil(obtainStyledAttributes.getDimension(21, (int) ((m4026f0 == null || m4026f0.type != 5) ? context2.getResources().getDimension(2131166194) : m4026f0.getDimension(context2.getResources().getDisplayMetrics()))));
        obtainStyledAttributes.recycle();
        setChipDrawable(c8468xw);
        c8468xw.m6416p(getElevation());
        AbstractC6490eM.m29072l(context2, attributeSet, 2130968832, 2132018629);
        AbstractC6490eM.m29078o(context2, attributeSet, iArr, 2130968832, 2132018629, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, 2130968832, 2132018629);
        boolean hasValue = obtainStyledAttributes2.hasValue(39);
        obtainStyledAttributes2.recycle();
        this.f27097r = new C8336vw(this, this);
        m16439e();
        if (!hasValue) {
            setOutlineProvider(new C8269uw(this));
        }
        setChecked(this.f27089j);
        setText(c8468xw.f60778O);
        setEllipsize(c8468xw.f60773L0);
        m16442h();
        if (!this.f27084e.f60775M0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m16441g();
        if (this.f27093n) {
            setMinHeight(this.f27095p);
        }
        this.f27094o = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: sw
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = Chip.this.f27088i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f27100u;
        rectF.setEmpty();
        if (m16438d() && this.f27087h != null) {
            C8468xw c8468xw = this.f27084e;
            Rect bounds = c8468xw.getBounds();
            rectF.setEmpty();
            if (c8468xw.m35923c0()) {
                float f = c8468xw.f60804n0 + c8468xw.f60803m0 + c8468xw.f60789Y + c8468xw.f60802l0 + c8468xw.f60801k0;
                if (c8468xw.getLayoutDirection() == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f27099t;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private S62 getTextAppearance() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60811u0.f2453g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.f27091l != z) {
            this.f27091l = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f27090k != z) {
            this.f27090k = z;
            refreshDrawableState();
        }
    }

    /* renamed from: c */
    public final void m16437c(int i) {
        this.f27095p = i;
        if (!this.f27093n) {
            InsetDrawable insetDrawable = this.f27085f;
            if (insetDrawable == null) {
                m16440f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f27085f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    m16440f();
                    return;
                }
                return;
            }
        }
        int max = Math.max(0, i - ((int) this.f27084e.f60768J));
        int max2 = Math.max(0, i - this.f27084e.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.f27085f;
            if (insetDrawable2 == null) {
                m16440f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f27085f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    m16440f();
                    return;
                }
                return;
            }
        }
        int i2 = max2 > 0 ? max2 / 2 : 0;
        int i3 = max > 0 ? max / 2 : 0;
        if (this.f27085f != null) {
            Rect rect = new Rect();
            this.f27085f.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                m16440f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.f27085f = new InsetDrawable((Drawable) this.f27084e, i2, i3, i2, i3);
        m16440f();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011 A[RETURN] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m16438d() {
        /*
            r2 = this;
            xw r0 = r2.f27084e
            if (r0 == 0) goto L13
            android.graphics.drawable.Drawable r0 = r0.f60786V
            if (r0 == 0) goto Le
            boolean r1 = r0 instanceof p000.Hv2
            if (r1 == 0) goto Lf
            Hv2 r0 = (p000.Hv2) r0
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L13
            r0 = 1
            return r0
        L13:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.m16438d():boolean");
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.f27098s ? super.dispatchHoverEvent(motionEvent) : this.f27097r.m34841l(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f27098s) {
            return super.dispatchKeyEvent(keyEvent);
        }
        C8336vw c8336vw = this.f27097r;
        if (!c8336vw.m34842m(keyEvent) || c8336vw.f58186l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // p000.C1502We, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C8468xw c8468xw = this.f27084e;
        boolean z = false;
        int i = 0;
        z = false;
        if (c8468xw != null && C8468xw.m35895C(c8468xw.f60786V)) {
            C8468xw c8468xw2 = this.f27084e;
            ?? isEnabled = isEnabled();
            int i2 = isEnabled;
            if (this.f27092m) {
                i2 = isEnabled + 1;
            }
            int i3 = i2;
            if (this.f27091l) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.f27090k) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.f27092m) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.f27091l) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.f27090k) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            z = c8468xw2.m35915U(iArr);
        }
        if (z) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m16439e() {
        C8468xw c8468xw;
        if (!m16438d() || (c8468xw = this.f27084e) == null || !c8468xw.f60785U || this.f27087h == null) {
            AbstractC13935xn2.m35857q(this, null);
            this.f27098s = false;
        } else {
            AbstractC13935xn2.m35857q(this, this.f27097r);
            this.f27098s = true;
        }
    }

    /* renamed from: f */
    public final void m16440f() {
        this.f27086g = new RippleDrawable(AbstractC12557pJ1.m33213b(this.f27084e.f60776N), getBackgroundDrawable(), null);
        this.f27084e.getClass();
        setBackground(this.f27086g);
        m16441g();
    }

    /* renamed from: g */
    public final void m16441g() {
        C8468xw c8468xw;
        if (TextUtils.isEmpty(getText()) || (c8468xw = this.f27084e) == null) {
            return;
        }
        int m35927z = (int) (c8468xw.m35927z() + c8468xw.f60804n0 + c8468xw.f60801k0);
        C8468xw c8468xw2 = this.f27084e;
        int m35926y = (int) (c8468xw2.m35926y() + c8468xw2.f60797g0 + c8468xw2.f60800j0);
        if (this.f27085f != null) {
            Rect rect = new Rect();
            this.f27085f.getPadding(rect);
            m35926y += rect.left;
            m35927z += rect.right;
        }
        setPaddingRelative(m35926y, getPaddingTop(), m35927z, getPaddingBottom());
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f27096q)) {
            return this.f27096q;
        }
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || !c8468xw.f60791a0) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f27085f;
        return insetDrawable == null ? this.f27084e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60793c0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60794d0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60766I;
        }
        return null;
    }

    public float getChipCornerRadius() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c8468xw.m35897A()) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public Drawable getChipDrawable() {
        return this.f27084e;
    }

    public float getChipEndPadding() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60804n0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || (drawable = c8468xw.f60781Q) == 0) {
            return null;
        }
        if (!(drawable instanceof Hv2)) {
            return drawable;
        }
        return null;
    }

    public float getChipIconSize() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60783S : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public ColorStateList getChipIconTint() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60782R;
        }
        return null;
    }

    public float getChipMinHeight() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60768J : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public float getChipStartPadding() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60797g0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public ColorStateList getChipStrokeColor() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60772L;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60774M : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || (drawable = c8468xw.f60786V) == 0) {
            return null;
        }
        if (!(drawable instanceof Hv2)) {
            return drawable;
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60790Z;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60803m0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public float getCloseIconSize() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60789Y : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public float getCloseIconStartPadding() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60802l0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public ColorStateList getCloseIconTint() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60788X;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60773L0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f27098s) {
            C8336vw c8336vw = this.f27097r;
            if (c8336vw.f58186l == 1 || c8336vw.f58185k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null) {
            return super.getFontVariationSettings();
        }
        S62 s62 = c8468xw.f60811u0.f2453g;
        if (s62 != null) {
            return s62.f13651c;
        }
        return null;
    }

    public C10716e21 getHideMotionSpec() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60796f0;
        }
        return null;
    }

    public float getIconEndPadding() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60799i0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public float getIconStartPadding() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60798h0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public ColorStateList getRippleColor() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60776N;
        }
        return null;
    }

    public DS1 getShapeAppearanceModel() {
        return this.f27084e.m6409i();
    }

    public C10716e21 getShowMotionSpec() {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            return c8468xw.f60795e0;
        }
        return null;
    }

    public float getTextEndPadding() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60801k0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public float getTextStartPadding() {
        C8468xw c8468xw = this.f27084e;
        return c8468xw != null ? c8468xw.f60800j0 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: h */
    public final void m16442h() {
        TextPaint paint = getPaint();
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            paint.drawableState = c8468xw.getState();
        }
        S62 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m6642d(getContext(), paint, this.f27101v);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC1676ZI.m8916P(this, this.f27084e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f27082x);
        }
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null && c8468xw.f60791a0) {
            View.mergeDrawableStates(onCreateDrawableState, f27083y);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.f27098s) {
            this.f27097r.m34845r(z, i, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        C8468xw c8468xw = this.f27084e;
        accessibilityNodeInfo.setCheckable(c8468xw != null && c8468xw.f60791a0);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.f27094o != i) {
            this.f27094o = i;
            m16441g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.f27090k
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L51
        L2c:
            boolean r0 = r5.f27090k
            if (r0 == 0) goto L45
            r5.playSoundEffect(r3)
            android.view.View$OnClickListener r0 = r5.f27087h
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.f27098s
            if (r0 == 0) goto L43
            vw r0 = r5.f27097r
            r0.m34848x(r2, r2)
        L43:
            r0 = r2
            goto L46
        L45:
            r0 = r3
        L46:
            r5.setCloseIconPressed(r3)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r2)
            goto L2a
        L50:
            r0 = r3
        L51:
            if (r0 != 0) goto L5b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L5a
            goto L5b
        L5a:
            return r3
        L5b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f27096q = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f27086g) {
            super.setBackground(drawable);
        } else {
            AbstractC6925S.m30769z("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        AbstractC6925S.m30769z("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // p000.C1502We, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f27086g) {
            super.setBackgroundDrawable(drawable);
        } else {
            AbstractC6925S.m30769z("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // p000.C1502We, android.view.View
    public void setBackgroundResource(int i) {
        AbstractC6925S.m30769z("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        AbstractC6925S.m30769z("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        AbstractC6925S.m30769z("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35900F(z);
        }
    }

    public void setCheckableResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35900F(c8468xw.f60805o0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null) {
            this.f27089j = z;
        } else if (c8468xw.f60791a0) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35901G(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35901G(AbstractC12602pe0.m33386y(i, c8468xw.f60805o0));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35902H(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35902H(AbstractC6490eM.m29040I(i, c8468xw.f60805o0));
        }
    }

    public void setCheckedIconVisible(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35903I(c8468xw.f60805o0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || c8468xw.f60766I == colorStateList) {
            return;
        }
        c8468xw.f60766I = colorStateList;
        c8468xw.onStateChange(c8468xw.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList m29040I;
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || c8468xw.f60766I == (m29040I = AbstractC6490eM.m29040I(i, c8468xw.f60805o0))) {
            return;
        }
        c8468xw.f60766I = m29040I;
        c8468xw.onStateChange(c8468xw.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35904J(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35904J(c8468xw.f60805o0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(C8468xw c8468xw) {
        C8468xw c8468xw2 = this.f27084e;
        if (c8468xw2 != c8468xw) {
            if (c8468xw2 != null) {
                c8468xw2.f60771K0 = new WeakReference(null);
            }
            this.f27084e = c8468xw;
            c8468xw.f60775M0 = false;
            c8468xw.f60771K0 = new WeakReference(this);
            m16437c(this.f27095p);
        }
    }

    public void setChipEndPadding(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || c8468xw.f60804n0 == f) {
            return;
        }
        c8468xw.f60804n0 = f;
        c8468xw.invalidateSelf();
        c8468xw.m35898D();
    }

    public void setChipEndPaddingResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            float dimension = c8468xw.f60805o0.getResources().getDimension(i);
            if (c8468xw.f60804n0 != dimension) {
                c8468xw.f60804n0 = dimension;
                c8468xw.invalidateSelf();
                c8468xw.m35898D();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35905K(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35905K(AbstractC12602pe0.m33386y(i, c8468xw.f60805o0));
        }
    }

    public void setChipIconSize(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35906L(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35906L(c8468xw.f60805o0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35907M(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35907M(AbstractC6490eM.m29040I(i, c8468xw.f60805o0));
        }
    }

    public void setChipIconVisible(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35908N(c8468xw.f60805o0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || c8468xw.f60768J == f) {
            return;
        }
        c8468xw.f60768J = f;
        c8468xw.invalidateSelf();
        c8468xw.m35898D();
    }

    public void setChipMinHeightResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            float dimension = c8468xw.f60805o0.getResources().getDimension(i);
            if (c8468xw.f60768J != dimension) {
                c8468xw.f60768J = dimension;
                c8468xw.invalidateSelf();
                c8468xw.m35898D();
            }
        }
    }

    public void setChipStartPadding(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || c8468xw.f60797g0 == f) {
            return;
        }
        c8468xw.f60797g0 = f;
        c8468xw.invalidateSelf();
        c8468xw.m35898D();
    }

    public void setChipStartPaddingResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            float dimension = c8468xw.f60805o0.getResources().getDimension(i);
            if (c8468xw.f60797g0 != dimension) {
                c8468xw.f60797g0 = dimension;
                c8468xw.invalidateSelf();
                c8468xw.m35898D();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35909O(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35909O(AbstractC6490eM.m29040I(i, c8468xw.f60805o0));
        }
    }

    public void setChipStrokeWidth(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35910P(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35910P(c8468xw.f60805o0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35911Q(drawable);
        }
        m16439e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || c8468xw.f60790Z == charSequence) {
            return;
        }
        String str = C0379Fn.f4517b;
        C0379Fn c0379Fn = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C0379Fn.f4520e : C0379Fn.f4519d;
        c0379Fn.getClass();
        C0990Op c0990Op = A72.f74a;
        c8468xw.f60790Z = c0379Fn.m2383c(charSequence);
        c8468xw.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35912R(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35912R(c8468xw.f60805o0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35911Q(AbstractC12602pe0.m33386y(i, c8468xw.f60805o0));
        }
        m16439e();
    }

    public void setCloseIconSize(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35913S(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35913S(c8468xw.f60805o0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35914T(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35914T(c8468xw.f60805o0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35916V(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35916V(AbstractC6490eM.m29040I(i, c8468xw.f60805o0));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // p000.C1502We, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // p000.C1502We, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m6416p(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f27084e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.f60773L0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.f27093n = z;
        m16437c(this.f27095p);
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        super.setFontVariationSettings(str);
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null) {
            return false;
        }
        S62 s62 = c8468xw.f60811u0.f2453g;
        if (s62 != null) {
            s62.f13651c = str;
        }
        m16442h();
        return true;
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            AbstractC6925S.m30769z("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(C10716e21 c10716e21) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.f60796f0 = c10716e21;
        }
    }

    public void setHideMotionSpecResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.f60796f0 = C10716e21.m28995a(i, c8468xw.f60805o0);
        }
    }

    public void setIconEndPadding(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35918X(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35918X(c8468xw.f60805o0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35919Y(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35919Y(c8468xw.f60805o0.getResources().getDimension(i));
        }
    }

    public void setInternalOnCheckedChangeListener(LW0 lw0) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f27084e == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.f60777N0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f27088i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f27087h = onClickListener;
        m16439e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35920Z(colorStateList);
        }
        this.f27084e.getClass();
        m16440f();
    }

    public void setRippleColorResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35920Z(AbstractC6490eM.m29040I(i, c8468xw.f60805o0));
            this.f27084e.getClass();
            m16440f();
        }
    }

    @Override // p000.InterfaceC10781eT1
    public void setShapeAppearanceModel(DS1 ds1) {
        this.f27084e.setShapeAppearanceModel(ds1);
    }

    public void setShowMotionSpec(C10716e21 c10716e21) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.f60795e0 = c10716e21;
        }
    }

    public void setShowMotionSpecResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.f60795e0 = C10716e21.m28995a(i, c8468xw.f60805o0);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c8468xw.f60775M0 ? null : charSequence, bufferType);
        C8468xw c8468xw2 = this.f27084e;
        if (c8468xw2 == null || TextUtils.equals(c8468xw2.f60778O, charSequence)) {
            return;
        }
        c8468xw2.f60778O = charSequence;
        c8468xw2.f60811u0.f2451e = true;
        c8468xw2.invalidateSelf();
        c8468xw2.m35898D();
    }

    public void setTextAppearance(S62 s62) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.f60811u0.m1467b(s62, c8468xw.f60805o0);
        }
        m16442h();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || c8468xw.f60801k0 == f) {
            return;
        }
        c8468xw.f60801k0 = f;
        c8468xw.invalidateSelf();
        c8468xw.m35898D();
    }

    public void setTextEndPaddingResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            float dimension = c8468xw.f60805o0.getResources().getDimension(i);
            if (c8468xw.f60801k0 != dimension) {
                c8468xw.f60801k0 = dimension;
                c8468xw.invalidateSelf();
                c8468xw.m35898D();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            float applyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            D72 d72 = c8468xw.f60811u0;
            S62 s62 = d72.f2453g;
            if (s62 != null) {
                s62.f13660l = applyDimension;
                d72.f2447a.setTextSize(applyDimension);
                c8468xw.mo1005a();
            }
        }
        m16442h();
    }

    public void setTextStartPadding(float f) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw == null || c8468xw.f60800j0 == f) {
            return;
        }
        c8468xw.f60800j0 = f;
        c8468xw.invalidateSelf();
        c8468xw.m35898D();
    }

    public void setTextStartPaddingResource(int i) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            float dimension = c8468xw.f60805o0.getResources().getDimension(i);
            if (c8468xw.f60800j0 != dimension) {
                c8468xw.f60800j0 = dimension;
                c8468xw.invalidateSelf();
                c8468xw.m35898D();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35917W(z);
        }
        m16439e();
    }

    public void setCheckedIconVisible(boolean z) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35903I(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            c8468xw.m35908N(z);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            Context context2 = c8468xw.f60805o0;
            c8468xw.f60811u0.m1467b(new S62(context2, i), context2);
        }
        m16442h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        C8468xw c8468xw = this.f27084e;
        if (c8468xw != null) {
            Context context = c8468xw.f60805o0;
            c8468xw.f60811u0.m1467b(new S62(context, i), context);
        }
        m16442h();
    }
}
