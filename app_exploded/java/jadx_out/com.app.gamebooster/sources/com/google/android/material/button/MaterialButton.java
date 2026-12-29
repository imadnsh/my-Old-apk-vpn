package com.google.android.material.button;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000.AbstractC0677K8;
import p000.AbstractC11330hp2;
import p000.AbstractC12557pJ1;
import p000.AbstractC12602pe0;
import p000.AbstractC13426uh0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC6490eM;
import p000.AbstractC9615Rv1;
import p000.BS1;
import p000.BW0;
import p000.C12015m02;
import p000.C12178n02;
import p000.C1369Ue;
import p000.C13723wW0;
import p000.C13893xZ1;
import p000.C14048yW0;
import p000.C7647m;
import p000.CW0;
import p000.DS1;
import p000.EnumC14210zW0;
import p000.GD0;
import p000.InterfaceC10781eT1;
import p000.InterfaceC13886xW0;
import p000.JY1;
import p000.KY1;
import p000.RW0;
import p000.RunnableC0042Ae;
import p000.RunnableC12416oV0;
import p000.RunnableC13560vW0;
import p000.RunnableC1614YN;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MaterialButton extends C1369Ue implements Checkable, InterfaceC10781eT1 {

    /* renamed from: N */
    public static final int[] f27032N = {R.attr.state_checkable};

    /* renamed from: O */
    public static final int[] f27033O = {R.attr.state_checked};

    /* renamed from: P */
    public static final C13723wW0 f27034P = new C13723wW0();

    /* renamed from: A */
    public int f27035A;

    /* renamed from: B */
    public int f27036B;

    /* renamed from: C */
    public LinearLayout.LayoutParams f27037C;

    /* renamed from: D */
    public boolean f27038D;

    /* renamed from: E */
    public int f27039E;

    /* renamed from: F */
    public boolean f27040F;

    /* renamed from: G */
    public int f27041G;

    /* renamed from: H */
    public C12178n02 f27042H;

    /* renamed from: I */
    public int f27043I;

    /* renamed from: J */
    public EnumC14210zW0 f27044J;

    /* renamed from: K */
    public float f27045K;

    /* renamed from: L */
    public float f27046L;

    /* renamed from: M */
    public JY1 f27047M;

    /* renamed from: d */
    public final CW0 f27048d;

    /* renamed from: e */
    public final LinkedHashSet f27049e;

    /* renamed from: f */
    public InterfaceC13886xW0 f27050f;

    /* renamed from: g */
    public PorterDuff.Mode f27051g;

    /* renamed from: h */
    public ColorStateList f27052h;

    /* renamed from: i */
    public Drawable f27053i;

    /* renamed from: j */
    public PorterDuff.Mode f27054j;

    /* renamed from: k */
    public ColorStateList f27055k;

    /* renamed from: l */
    public Drawable f27056l;

    /* renamed from: m */
    public boolean f27057m;

    /* renamed from: n */
    public String f27058n;

    /* renamed from: o */
    public int f27059o;

    /* renamed from: p */
    public int f27060p;

    /* renamed from: q */
    public int f27061q;

    /* renamed from: r */
    public int f27062r;

    /* renamed from: s */
    public int f27063s;

    /* renamed from: t */
    public int f27064t;

    /* renamed from: u */
    public boolean f27065u;

    /* renamed from: v */
    public boolean f27066v;

    /* renamed from: w */
    public int f27067w;

    /* renamed from: x */
    public int f27068x;

    /* renamed from: y */
    public int f27069y;

    /* renamed from: z */
    public float f27070z;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34958W(2130969505, 2132018614, context, attributeSet, new int[]{2130969541}), attributeSet, 2130969505);
        this.f27049e = new LinkedHashSet();
        this.f27065u = false;
        this.f27066v = false;
        this.f27069y = Integer.MIN_VALUE;
        this.f27070z = -2.14748365E9f;
        this.f27035A = Integer.MIN_VALUE;
        this.f27036B = Integer.MIN_VALUE;
        this.f27041G = Integer.MIN_VALUE;
        this.f27044J = EnumC14210zW0.f61863d;
        Context context2 = getContext();
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context2, attributeSet, AbstractC9615Rv1.f13493n, 2130969505, 2132018614, new int[0]);
        this.f27062r = m29064g0.getDimensionPixelSize(13, 0);
        int i = m29064g0.getInt(16, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f27051g = AbstractC11330hp2.m30130c(i, mode);
        this.f27052h = AbstractC1609YI.m8529k(getContext(), m29064g0, 15);
        this.f27053i = AbstractC1609YI.m8530l(getContext(), m29064g0, 11);
        this.f27067w = m29064g0.getInteger(12, 1);
        this.f27059o = m29064g0.getDimensionPixelSize(14, 0);
        this.f27054j = AbstractC11330hp2.m30130c(m29064g0.getInt(22, -1), mode);
        this.f27055k = AbstractC1609YI.m8529k(getContext(), m29064g0, 21);
        this.f27068x = m29064g0.getInteger(20, 3);
        Drawable m8530l = AbstractC1609YI.m8530l(getContext(), m29064g0, 19);
        this.f27056l = m8530l;
        this.f27057m = m8530l == null;
        BS1 m32349f = C12015m02.m32349f(context2, m29064g0, 23);
        m32349f = m32349f == null ? DS1.m1516g(context2, attributeSet, 2130969505, 2132018614).m1190a() : m32349f;
        boolean z = m29064g0.getBoolean(17, false);
        CW0 cw0 = new CW0(this, m32349f);
        this.f27048d = cw0;
        cw0.f1958e = m29064g0.getDimensionPixelOffset(2, 0);
        cw0.f1959f = m29064g0.getDimensionPixelOffset(3, 0);
        cw0.f1960g = m29064g0.getDimensionPixelOffset(4, 0);
        cw0.f1961h = m29064g0.getDimensionPixelOffset(5, 0);
        if (m29064g0.hasValue(9)) {
            int dimensionPixelSize = m29064g0.getDimensionPixelSize(9, -1);
            cw0.f1962i = dimensionPixelSize;
            cw0.f1955b = cw0.f1955b.mo629a(dimensionPixelSize);
            cw0.m1224d();
            cw0.f1971r = true;
        }
        cw0.f1963j = m29064g0.getDimensionPixelSize(26, 0);
        cw0.f1964k = AbstractC11330hp2.m30130c(m29064g0.getInt(8, -1), mode);
        cw0.f1965l = AbstractC1609YI.m8529k(getContext(), m29064g0, 7);
        cw0.f1966m = AbstractC1609YI.m8529k(getContext(), m29064g0, 25);
        cw0.f1967n = AbstractC1609YI.m8529k(getContext(), m29064g0, 18);
        cw0.f1972s = m29064g0.getBoolean(6, false);
        cw0.f1975v = m29064g0.getDimensionPixelSize(10, 0);
        cw0.f1973t = m29064g0.getBoolean(27, true);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (m29064g0.hasValue(0)) {
            cw0.f1970q = true;
            setSupportBackgroundTintList(cw0.f1965l);
            setSupportBackgroundTintMode(cw0.f1964k);
        } else {
            cw0.m1223c();
        }
        setPaddingRelative(paddingStart + cw0.f1958e, paddingTop + cw0.f1960g, paddingEnd + cw0.f1959f, paddingBottom + cw0.f1961h);
        setCheckedInternal(m29064g0.getBoolean(1, false));
        if (m32349f instanceof C12015m02) {
            cw0.f1956c = m16409f();
            if (cw0.f1955b instanceof C12015m02) {
                cw0.m1224d();
            }
        }
        setOpticalCenterEnabled(z);
        m29064g0.recycle();
        setCompoundDrawablePadding(this.f27062r);
        m16424u(this.f27053i != null);
        m16427x(this.f27056l != null);
    }

    /* renamed from: a */
    public static /* synthetic */ void m16404a(MaterialButton materialButton) {
        materialButton.f27039E = materialButton.getOpticalCenterShift();
        materialButton.m16426w();
        materialButton.invalidate();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.f27045K;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        RW0 m1221a;
        if (this.f27038D && this.f27040F && (m1221a = this.f27048d.m1221a(false)) != null) {
            return (int) (m1221a.m6408h() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (int i = 0; i < lineCount; i++) {
            f = Math.max(f, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(f);
    }

    private void setCheckedInternal(boolean z) {
        if (!m16414k() || this.f27065u == z) {
            return;
        }
        this.f27065u = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z2 = this.f27065u;
            if (!materialButtonToggleGroup.f27073n) {
                materialButtonToggleGroup.m16429l(getId(), z2);
            }
        }
        if (this.f27066v) {
            return;
        }
        this.f27066v = true;
        Iterator it = this.f27049e.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        this.f27066v = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f) {
        if (this.f27045K != f) {
            this.f27045K = f;
            m16426w();
            invalidate();
            if (getParent() instanceof BW0) {
                BW0 bw0 = (BW0) getParent();
                int i = (int) this.f27045K;
                int indexOfChild = bw0.indexOfChild(this);
                if (indexOfChild < 0) {
                    return;
                }
                MaterialButton m658h = bw0.m658h(indexOfChild);
                MaterialButton m657g = bw0.m657g(indexOfChild);
                if (m658h == null && m657g == null) {
                    return;
                }
                if (m658h == null) {
                    m657g.setDisplayedWidthDecrease(i);
                }
                if (m657g == null) {
                    m658h.setDisplayedWidthDecrease(i);
                }
                if (m658h == null || m657g == null) {
                    return;
                }
                m658h.setDisplayedWidthDecrease(i / 2);
                m657g.setDisplayedWidthDecrease((i + 1) / 2);
            }
        }
    }

    /* renamed from: d */
    public final boolean m16407d() {
        if (m16416m() && m16419p()) {
            return true;
        }
        if (m16415l() && m16418o()) {
            return true;
        }
        return m16417n() && m16420q();
    }

    /* renamed from: e */
    public final boolean m16408e(int i) {
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        return i == 1 || i == 3 || (i == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE);
    }

    /* renamed from: f */
    public final KY1 m16409f() {
        Context context = getContext();
        TypedValue m4026f0 = AbstractC0677K8.m4026f0(2130969628, context);
        int[] iArr = AbstractC9615Rv1.f13503x;
        TypedArray obtainStyledAttributes = m4026f0 == null ? context.obtainStyledAttributes(null, iArr, 0, 2132017568) : context.obtainStyledAttributes(m4026f0.resourceId, iArr);
        KY1 ky1 = new KY1();
        try {
            float f = obtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
            if (f == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f2 = obtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
            if (f2 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            ky1.m4150b(f);
            ky1.m4149a(f2);
            return ky1;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: g */
    public final int m16410g(int i, int i2) {
        int i3;
        int i4;
        Drawable drawable = this.f27053i;
        if (drawable != null) {
            i3 = this.f27059o;
            if (i3 == 0) {
                i3 = drawable.getIntrinsicWidth();
            }
        } else {
            i3 = 0;
        }
        Drawable drawable2 = this.f27056l;
        if (drawable2 != null) {
            i4 = this.f27059o;
            if (i4 == 0) {
                i4 = drawable2.getIntrinsicWidth();
            }
        } else {
            i4 = 0;
        }
        int textLayoutWidth = (((((i - getTextLayoutWidth()) - getPaddingEnd()) - i3) - i4) - this.f27062r) - getPaddingStart();
        if (getActualTextAlignment() == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        return (getLayoutDirection() == 1) != (i2 == 4) ? -textLayoutWidth : textLayoutWidth;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f27058n)) {
            return (m16414k() ? CompoundButton.class : Button.class).getName();
        }
        return this.f27058n;
    }

    public int getAllowedWidthDecrease() {
        return this.f27041G;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m16421r()) {
            return this.f27048d.f1962i;
        }
        return 0;
    }

    public KY1 getCornerSpringForce() {
        return this.f27048d.f1956c;
    }

    public Drawable getIcon() {
        return this.f27053i;
    }

    public int getIconGravity() {
        return this.f27067w;
    }

    public int getIconPadding() {
        return this.f27062r;
    }

    public int getIconSize() {
        return this.f27059o;
    }

    public ColorStateList getIconTint() {
        return this.f27052h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f27051g;
    }

    public int getInsetBottom() {
        return this.f27048d.f1961h;
    }

    public int getInsetTop() {
        return this.f27048d.f1960g;
    }

    public ColorStateList getRippleColor() {
        if (m16421r()) {
            return this.f27048d.f1967n;
        }
        return null;
    }

    public Drawable getSecondaryIcon() {
        return this.f27056l;
    }

    public int getSecondaryIconGravity() {
        return this.f27068x;
    }

    public ColorStateList getSecondaryIconTint() {
        return this.f27055k;
    }

    public PorterDuff.Mode getSecondaryIconTintMode() {
        return this.f27054j;
    }

    public BS1 getShapeAppearance() {
        if (m16421r()) {
            return this.f27048d.f1955b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.");
    }

    public DS1 getShapeAppearanceModel() {
        if (m16421r()) {
            return this.f27048d.f1955b.mo631c();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m16421r()) {
            return this.f27048d.f1966m;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m16421r()) {
            return this.f27048d.f1963j;
        }
        return 0;
    }

    @Override // p000.C1369Ue
    public ColorStateList getSupportBackgroundTintList() {
        return m16421r() ? this.f27048d.f1965l : super.getSupportBackgroundTintList();
    }

    @Override // p000.C1369Ue
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m16421r() ? this.f27048d.f1964k : super.getSupportBackgroundTintMode();
    }

    /* renamed from: h */
    public final int m16411h(int i, int i2) {
        return Math.max(0, (((((i - getTextHeight()) - getPaddingTop()) - i2) - this.f27062r) - getPaddingBottom()) / 2);
    }

    /* renamed from: i */
    public final Drawable m16412i(int i) {
        if (i == 0) {
            if (this.f27056l == null || !m16419p()) {
                return null;
            }
            return this.f27056l;
        }
        if (i == 1) {
            if (this.f27056l == null || !m16420q()) {
                return null;
            }
            return this.f27056l;
        }
        if (i == 2 && this.f27056l != null && m16418o()) {
            return this.f27056l;
        }
        return null;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f27065u;
    }

    /* renamed from: j */
    public final Drawable m16413j(int i) {
        if (i == 0) {
            if (this.f27053i == null || !m16416m()) {
                return null;
            }
            return this.f27053i;
        }
        if (i == 1) {
            if (this.f27053i == null || !m16415l()) {
                return null;
            }
            return this.f27053i;
        }
        if (i == 2 && this.f27053i != null && m16415l()) {
            return this.f27053i;
        }
        return null;
    }

    /* renamed from: k */
    public final boolean m16414k() {
        CW0 cw0 = this.f27048d;
        return cw0 != null && cw0.f1972s;
    }

    /* renamed from: l */
    public final boolean m16415l() {
        int i = this.f27067w;
        return i == 3 || i == 4;
    }

    /* renamed from: m */
    public final boolean m16416m() {
        int i = this.f27067w;
        return i == 1 || i == 2;
    }

    /* renamed from: n */
    public final boolean m16417n() {
        int i = this.f27067w;
        return i == 16 || i == 32;
    }

    /* renamed from: o */
    public final boolean m16418o() {
        int i = this.f27068x;
        return i == 3 || i == 4;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m16421r()) {
            AbstractC1676ZI.m8916P(this, this.f27048d.m1221a(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (m16414k()) {
            View.mergeDrawableStates(onCreateDrawableState, f27032N);
        }
        if (this.f27065u) {
            View.mergeDrawableStates(onCreateDrawableState, f27033O);
        }
        return onCreateDrawableState;
    }

    @Override // p000.C1369Ue, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f27065u);
    }

    @Override // p000.C1369Ue, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m16414k());
        accessibilityNodeInfo.setChecked(this.f27065u);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // p000.C1369Ue, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        m16425v(getMeasuredWidth(), getMeasuredHeight());
        m16428y(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.f27069y != i6) {
            this.f27069y = i6;
            this.f27070z = -2.14748365E9f;
        }
        if (this.f27070z == -2.14748365E9f) {
            this.f27070z = getMeasuredWidth();
            if (this.f27037C == null && (getParent() instanceof BW0) && ((BW0) getParent()).getButtonSizeChange() != null) {
                this.f27037C = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f27037C);
                layoutParams.width = (int) this.f27070z;
                setLayoutParams(layoutParams);
            }
        }
        boolean z2 = false;
        if (this.f27041G == Integer.MIN_VALUE) {
            if (this.f27053i == null) {
                i5 = 0;
            } else {
                int iconPadding = getIconPadding();
                int i7 = this.f27059o;
                if (i7 == 0) {
                    i7 = this.f27053i.getIntrinsicWidth();
                }
                i5 = iconPadding + i7;
            }
            this.f27041G = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.f27035A == Integer.MIN_VALUE) {
            this.f27035A = getPaddingStart();
        }
        if (this.f27036B == Integer.MIN_VALUE) {
            this.f27036B = getPaddingEnd();
        }
        if ((getParent() instanceof BW0) && ((BW0) getParent()).getOrientation() == 0) {
            z2 = true;
        }
        this.f27040F = z2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C14048yW0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C14048yW0 c14048yW0 = (C14048yW0) parcelable;
        super.onRestoreInstanceState(c14048yW0.f58132a);
        setChecked(c14048yW0.f61226c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C14048yW0 c14048yW0 = new C14048yW0(super.onSaveInstanceState());
        c14048yW0.f61226c = this.f27065u;
        return c14048yW0;
    }

    @Override // p000.C1369Ue, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        m16425v(getMeasuredWidth(), getMeasuredHeight());
        m16428y(getMeasuredWidth(), getMeasuredHeight());
    }

    /* renamed from: p */
    public final boolean m16419p() {
        int i = this.f27068x;
        return i == 1 || i == 2;
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean z;
        if (isEnabled() && this.f27048d.f1973t) {
            toggle();
            z = true;
        } else {
            z = false;
        }
        boolean performClick = super.performClick();
        if (z && !performClick) {
            playSoundEffect(0);
        }
        return performClick;
    }

    /* renamed from: q */
    public final boolean m16420q() {
        int i = this.f27068x;
        return i == 16 || i == 32;
    }

    /* renamed from: r */
    public final boolean m16421r() {
        CW0 cw0 = this.f27048d;
        return (cw0 == null || cw0.f1970q) ? false : true;
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f27053i != null) {
            if (this.f27053i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0084, code lost:
    
        if (r4 == 2) goto L41;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m16422s(boolean r11) {
        /*
            r10 = this;
            n02 r0 = r10.f27042H
            if (r0 != 0) goto L6
            goto L98
        L6:
            JY1 r0 = r10.f27047M
            if (r0 != 0) goto L19
            JY1 r0 = new JY1
            wW0 r1 = com.google.android.material.button.MaterialButton.f27034P
            r0.<init>(r10, r1)
            r10.f27047M = r0
            KY1 r1 = r10.m16409f()
            r0.f7232m = r1
        L19:
            boolean r0 = r10.f27040F
            if (r0 == 0) goto L98
            zW0 r0 = r10.f27044J
            int r0 = r0.ordinal()
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r2) goto L32
            if (r0 == r1) goto L32
            r4 = 3
            if (r0 == r4) goto L2f
            r0 = r3
            goto L35
        L2f:
            int r0 = r10.f27043I
            goto L35
        L32:
            int r0 = r10.f27043I
            int r0 = r0 / r1
        L35:
            n02 r4 = r10.f27042H
            int[] r5 = r10.getDrawableState()
            int[][] r6 = r4.f52861c
            r7 = r3
        L3e:
            int r8 = r4.f52859a
            r9 = -1
            if (r7 >= r8) goto L4f
            r8 = r6[r7]
            boolean r8 = android.util.StateSet.stateSetMatches(r8, r5)
            if (r8 == 0) goto L4c
            goto L50
        L4c:
            int r7 = r7 + 1
            goto L3e
        L4f:
            r7 = r9
        L50:
            if (r7 >= 0) goto L69
            int[] r5 = android.util.StateSet.WILD_CARD
            int[][] r6 = r4.f52861c
            r7 = r3
        L57:
            int r8 = r4.f52859a
            if (r7 >= r8) goto L68
            r8 = r6[r7]
            boolean r8 = android.util.StateSet.stateSetMatches(r8, r5)
            if (r8 == 0) goto L65
            r9 = r7
            goto L68
        L65:
            int r7 = r7 + 1
            goto L57
        L68:
            r7 = r9
        L69:
            if (r7 >= 0) goto L6e
            T41 r4 = r4.f52860b
            goto L72
        L6e:
            T41[] r4 = r4.f52862d
            r4 = r4[r7]
        L72:
            java.lang.Object r4 = r4.f14375b
            XJ0 r4 = (p000.XJ0) r4
            int r5 = r10.getWidth()
            float r6 = r4.f17590b
            int r4 = r4.f17589a
            if (r4 != r2) goto L84
            float r1 = (float) r5
            float r6 = r6 * r1
        L82:
            int r3 = (int) r6
            goto L87
        L84:
            if (r4 != r1) goto L87
            goto L82
        L87:
            int r0 = java.lang.Math.min(r0, r3)
            JY1 r1 = r10.f27047M
            float r0 = (float) r0
            r1.m3826a(r0)
            if (r11 == 0) goto L98
            JY1 r11 = r10.f27047M
            r11.m3830f()
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.m16422s(boolean):void");
    }

    public void setA11yClassName(String str) {
        this.f27058n = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!m16421r()) {
            super.setBackgroundColor(i);
            return;
        }
        CW0 cw0 = this.f27048d;
        if (cw0.m1221a(false) != null) {
            cw0.m1221a(false).setTint(i);
        }
    }

    @Override // p000.C1369Ue, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m16421r()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        AbstractC6925S.m30769z("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        CW0 cw0 = this.f27048d;
        cw0.f1970q = true;
        MaterialButton materialButton = cw0.f1954a;
        materialButton.setSupportBackgroundTintList(cw0.f1965l);
        materialButton.setSupportBackgroundTintMode(cw0.f1964k);
        super.setBackgroundDrawable(drawable);
    }

    @Override // p000.C1369Ue, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? AbstractC12602pe0.m33386y(i, getContext()) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (m16421r()) {
            this.f27048d.f1972s = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInternal(z);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int i) {
        if (getCompoundDrawablePadding() != i) {
            this.f27070z = -2.14748365E9f;
        }
        super.setCompoundDrawablePadding(i);
    }

    public void setCornerRadius(int i) {
        if (m16421r()) {
            CW0 cw0 = this.f27048d;
            if (cw0.f1971r && cw0.f1962i == i) {
                return;
            }
            cw0.f1962i = i;
            cw0.f1971r = true;
            cw0.f1955b = cw0.f1955b.mo629a(i);
            cw0.m1224d();
        }
    }

    public void setCornerRadiusResource(int i) {
        if (m16421r()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCornerSpringForce(KY1 ky1) {
        CW0 cw0 = this.f27048d;
        cw0.f1956c = ky1;
        if (cw0.f1955b instanceof C12015m02) {
            cw0.m1224d();
        }
    }

    public void setDisplayedWidthDecrease(int i) {
        this.f27046L = Math.min(i, this.f27041G);
        m16426w();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (m16421r()) {
            this.f27048d.m1221a(false).m6416p(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f27053i == drawable || m16423t(new RunnableC13560vW0(this, drawable, 1))) {
            return;
        }
        this.f27070z = -2.14748365E9f;
        this.f27053i = drawable;
        m16424u(true);
        m16425v(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setIconGravity(int i) {
        if (this.f27067w != i) {
            if (this.f27053i != null && this.f27056l != null && m16407d()) {
                throw new IllegalArgumentException("iconGravity cannot have the same alignment as secondaryIconGravity");
            }
            this.f27067w = i;
            m16425v(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.f27062r != i) {
            this.f27062r = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? AbstractC12602pe0.m33386y(i, getContext()) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f27059o == i || m16423t(new RunnableC0042Ae(this, i, 7))) {
            return;
        }
        this.f27070z = -2.14748365E9f;
        this.f27059o = i;
        m16424u(true);
        m16427x(true);
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f27052h != colorStateList) {
            this.f27052h = colorStateList;
            m16424u(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f27051g != mode) {
            this.f27051g = mode;
            m16424u(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(AbstractC6490eM.m29040I(i, getContext()));
    }

    public void setInsetBottom(int i) {
        CW0 cw0 = this.f27048d;
        cw0.m1222b(cw0.f1960g, i);
    }

    public void setInsetTop(int i) {
        CW0 cw0 = this.f27048d;
        cw0.m1222b(i, cw0.f1961h);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC13886xW0 interfaceC13886xW0) {
        this.f27050f = interfaceC13886xW0;
    }

    public void setOpticalCenterEnabled(boolean z) {
        if (this.f27038D != z) {
            this.f27038D = z;
            CW0 cw0 = this.f27048d;
            if (z) {
                C7647m c7647m = new C7647m(this, 29);
                cw0.f1957d = c7647m;
                RW0 m1221a = cw0.m1221a(false);
                if (m1221a != null) {
                    m1221a.f13170E = c7647m;
                }
            } else {
                cw0.f1957d = null;
                RW0 m1221a2 = cw0.m1221a(false);
                if (m1221a2 != null) {
                    m1221a2.f13170E = null;
                }
            }
            post(new RunnableC12416oV0(this, 1));
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        InterfaceC13886xW0 interfaceC13886xW0 = this.f27050f;
        if (interfaceC13886xW0 != null) {
            ((MaterialButtonToggleGroup) ((C13893xZ1) interfaceC13886xW0).f60442b).invalidate();
        }
        super.setPressed(z);
        m16422s(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m16421r()) {
            CW0 cw0 = this.f27048d;
            MaterialButton materialButton = cw0.f1954a;
            if (cw0.f1967n != colorStateList) {
                cw0.f1967n = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(AbstractC12557pJ1.m33213b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (m16421r()) {
            setRippleColor(AbstractC6490eM.m29040I(i, getContext()));
        }
    }

    public void setSecondaryIcon(Drawable drawable) {
        if (this.f27056l == drawable || m16423t(new RunnableC13560vW0(this, drawable, 0))) {
            return;
        }
        this.f27070z = -2.14748365E9f;
        this.f27056l = drawable;
        this.f27057m = false;
        m16427x(true);
        m16428y(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setSecondaryIconGravity(int i) {
        if (this.f27068x != i) {
            if (this.f27056l != null && this.f27053i != null && m16407d()) {
                throw new IllegalArgumentException("secondaryIconGravity cannot have the same alignment as iconGravity");
            }
            this.f27068x = i;
            m16428y(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setSecondaryIconResource(int i) {
        setSecondaryIcon(i != 0 ? AbstractC12602pe0.m33386y(i, getContext()) : null);
    }

    public void setSecondaryIconTint(ColorStateList colorStateList) {
        if (this.f27055k != colorStateList) {
            this.f27055k = colorStateList;
            m16427x(false);
        }
    }

    public void setSecondaryIconTintMode(PorterDuff.Mode mode) {
        if (this.f27054j != mode) {
            this.f27054j = mode;
            m16427x(false);
        }
    }

    public void setSecondaryIconTintResource(int i) {
        setSecondaryIconTint(AbstractC6490eM.m29040I(i, getContext()));
    }

    public void setShapeAppearance(BS1 bs1) {
        if (!m16421r()) {
            throw new IllegalStateException("Attempted to set ShapeAppearance on a MaterialButton which has an overwritten background.");
        }
        CW0 cw0 = this.f27048d;
        if (cw0.f1956c == null && bs1.mo633j()) {
            cw0.f1956c = m16409f();
            if (cw0.f1955b instanceof C12015m02) {
                cw0.m1224d();
            }
        }
        cw0.f1955b = bs1;
        cw0.m1224d();
    }

    @Override // p000.InterfaceC10781eT1
    public void setShapeAppearanceModel(DS1 ds1) {
        if (!m16421r()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        CW0 cw0 = this.f27048d;
        cw0.f1955b = ds1;
        cw0.m1224d();
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (m16421r()) {
            CW0 cw0 = this.f27048d;
            cw0.f1969p = z;
            cw0.m1225e();
        }
    }

    public void setSizeChange(C12178n02 c12178n02) {
        if (this.f27042H != c12178n02) {
            this.f27042H = c12178n02;
            m16422s(true);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m16421r()) {
            CW0 cw0 = this.f27048d;
            if (cw0.f1966m != colorStateList) {
                cw0.f1966m = colorStateList;
                cw0.m1225e();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (m16421r()) {
            setStrokeColor(AbstractC6490eM.m29040I(i, getContext()));
        }
    }

    public void setStrokeWidth(int i) {
        if (m16421r()) {
            CW0 cw0 = this.f27048d;
            if (cw0.f1963j != i) {
                cw0.f1963j = i;
                cw0.m1225e();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (m16421r()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // p000.C1369Ue
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!m16421r()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        CW0 cw0 = this.f27048d;
        if (cw0.f1965l != colorStateList) {
            cw0.f1965l = colorStateList;
            if (cw0.m1221a(false) != null) {
                cw0.m1221a(false).setTintList(cw0.f1965l);
            }
        }
    }

    @Override // p000.C1369Ue
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!m16421r()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        CW0 cw0 = this.f27048d;
        if (cw0.f1964k != mode) {
            cw0.f1964k = mode;
            if (cw0.m1221a(false) == null || cw0.f1964k == null) {
                return;
            }
            cw0.m1221a(false).setTintMode(cw0.f1964k);
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f27070z = -2.14748365E9f;
        super.setText(charSequence, bufferType);
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        m16425v(getMeasuredWidth(), getMeasuredHeight());
        m16428y(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // p000.C1369Ue, android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        this.f27070z = -2.14748365E9f;
        super.setTextAppearance(context, i);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        this.f27070z = -2.14748365E9f;
        super.setTextSize(i, f);
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.f27048d.f1973t = z;
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        this.f27070z = -2.14748365E9f;
        super.setWidth(i);
    }

    public void setWidthChangeDirection(EnumC14210zW0 enumC14210zW0) {
        if (this.f27044J != enumC14210zW0) {
            this.f27044J = enumC14210zW0;
            m16422s(true);
        }
    }

    public void setWidthChangeMax(int i) {
        if (this.f27043I != i) {
            this.f27043I = i;
            m16422s(true);
        }
    }

    /* renamed from: t */
    public final boolean m16423t(Runnable runnable) {
        JY1 jy1 = this.f27047M;
        if (jy1 == null || !jy1.f7225f) {
            return false;
        }
        post(new RunnableC1614YN(25, this, runnable));
        return true;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f27065u);
    }

    /* renamed from: u */
    public final void m16424u(boolean z) {
        Drawable drawable = this.f27053i;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f27053i = mutate;
            mutate.setTintList(this.f27052h);
            PorterDuff.Mode mode = this.f27051g;
            if (mode != null) {
                this.f27053i.setTintMode(mode);
            }
            int i = this.f27059o;
            if (i == 0) {
                i = this.f27053i.getIntrinsicWidth();
            }
            int i2 = this.f27059o;
            if (i2 == 0) {
                i2 = this.f27053i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f27053i;
            int i3 = this.f27060p;
            int i4 = this.f27061q;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
            this.f27053i.setVisible(true, z);
        }
        if (this.f27053i != null && this.f27056l != null && m16407d()) {
            throw new IllegalArgumentException("iconGravity cannot have the same alignment as secondaryIconGravity");
        }
        if (this.f27053i == null && this.f27056l != null && m16407d()) {
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = (m16416m() && compoundDrawablesRelative[0] != this.f27053i) || (m16415l() && compoundDrawablesRelative[2] != this.f27053i) || (m16417n() && compoundDrawablesRelative[1] != this.f27053i);
        if (z || z2) {
            if (m16416m()) {
                setCompoundDrawablesRelative(this.f27053i, m16412i(1), m16412i(2), null);
            } else if (m16415l()) {
                setCompoundDrawablesRelative(m16412i(0), m16412i(1), this.f27053i, null);
            } else if (m16417n()) {
                setCompoundDrawablesRelative(m16412i(0), this.f27053i, m16412i(2), null);
            }
        }
    }

    /* renamed from: v */
    public final void m16425v(int i, int i2) {
        if (this.f27053i == null || getLayout() == null) {
            return;
        }
        if (m16416m() || m16415l()) {
            this.f27061q = 0;
            if (m16408e(this.f27067w)) {
                this.f27060p = 0;
                m16424u(false);
                return;
            }
            int m16410g = m16410g(i, this.f27067w);
            if (this.f27060p != m16410g) {
                this.f27060p = m16410g;
                m16424u(false);
                return;
            }
            return;
        }
        if (m16417n()) {
            this.f27060p = 0;
            if (this.f27067w == 16) {
                this.f27061q = 0;
                m16424u(false);
                return;
            }
            int i3 = this.f27059o;
            if (i3 == 0) {
                i3 = this.f27053i.getIntrinsicHeight();
            }
            int m16411h = m16411h(i2, i3);
            if (this.f27061q != m16411h) {
                this.f27061q = m16411h;
                m16424u(false);
            }
        }
    }

    /* renamed from: w */
    public final void m16426w() {
        int i = (int) (this.f27045K - this.f27046L);
        int i2 = (i / 2) + this.f27039E;
        getLayoutParams().width = (int) (this.f27070z + i);
        setPaddingRelative(this.f27035A + i2, getPaddingTop(), (this.f27036B + i) - i2, getPaddingBottom());
    }

    /* renamed from: x */
    public final void m16427x(boolean z) {
        Drawable drawable = this.f27056l;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f27056l = mutate;
            mutate.setTintList(this.f27055k);
            PorterDuff.Mode mode = this.f27054j;
            if (mode != null) {
                this.f27056l.setTintMode(mode);
            }
            int i = this.f27059o;
            if (i == 0) {
                i = this.f27056l.getIntrinsicWidth();
            }
            int i2 = this.f27059o;
            if (i2 == 0) {
                i2 = this.f27056l.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f27056l;
            int i3 = this.f27063s;
            int i4 = this.f27064t;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
            this.f27056l.setVisible(true, z);
        }
        if (this.f27056l != null && this.f27053i != null && m16407d()) {
            throw new IllegalArgumentException("secondaryIconGravity cannot have the same alignment as iconGravity");
        }
        if (this.f27056l == null) {
            if (this.f27057m) {
                return;
            }
            if (this.f27053i != null && m16407d()) {
                return;
            }
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = (m16419p() && compoundDrawablesRelative[0] != this.f27056l) || (m16418o() && compoundDrawablesRelative[2] != this.f27056l) || (m16420q() && compoundDrawablesRelative[1] != this.f27056l);
        if (z || z2) {
            if (m16419p()) {
                setCompoundDrawablesRelative(this.f27056l, m16413j(1), m16413j(2), null);
            } else if (m16418o()) {
                setCompoundDrawablesRelative(m16413j(0), m16413j(1), this.f27056l, null);
            } else if (m16420q()) {
                setCompoundDrawablesRelative(m16413j(0), this.f27056l, m16413j(2), null);
            }
        }
    }

    /* renamed from: y */
    public final void m16428y(int i, int i2) {
        if (this.f27056l == null || getLayout() == null) {
            return;
        }
        if (m16419p() || m16418o()) {
            this.f27064t = 0;
            if (m16408e(this.f27068x)) {
                this.f27063s = 0;
                m16427x(false);
                return;
            }
            int m16410g = m16410g(i, this.f27068x);
            if (this.f27063s != m16410g) {
                this.f27063s = m16410g;
                m16427x(false);
                return;
            }
            return;
        }
        if (m16420q()) {
            this.f27063s = 0;
            if (this.f27068x == 16) {
                this.f27064t = 0;
                m16427x(false);
                return;
            }
            int i3 = this.f27059o;
            if (i3 == 0) {
                i3 = this.f27056l.getIntrinsicHeight();
            }
            int m16411h = m16411h(i2, i3);
            if (this.f27064t != m16411h) {
                this.f27064t = m16411h;
                m16427x(false);
            }
        }
    }
}
