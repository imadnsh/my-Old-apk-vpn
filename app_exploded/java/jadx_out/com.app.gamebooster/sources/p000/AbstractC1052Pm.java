package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* renamed from: Pm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1052Pm extends FrameLayout {

    /* renamed from: i */
    public static final ViewOnTouchListenerC0987Om f11861i = new ViewOnTouchListenerC0987Om();

    /* renamed from: a */
    public final DS1 f11862a;

    /* renamed from: b */
    public int f11863b;

    /* renamed from: c */
    public final float f11864c;

    /* renamed from: d */
    public final float f11865d;

    /* renamed from: e */
    public final int f11866e;

    /* renamed from: f */
    public final int f11867f;

    /* renamed from: g */
    public ColorStateList f11868g;

    /* renamed from: h */
    public PorterDuff.Mode f11869h;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1052Pm(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 0, 0), attributeSet);
        GradientDrawable gradientDrawable;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13475H);
        if (obtainStyledAttributes.hasValue(6)) {
            setElevation(obtainStyledAttributes.getDimensionPixelSize(6, 0));
        }
        this.f11863b = obtainStyledAttributes.getInt(2, 0);
        if (obtainStyledAttributes.hasValue(8) || obtainStyledAttributes.hasValue(9)) {
            this.f11862a = DS1.m1516g(context2, attributeSet, 0, 0).m1190a();
        }
        this.f11864c = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(AbstractC1609YI.m8529k(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(AbstractC11330hp2.m30130c(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f11865d = obtainStyledAttributes.getFloat(1, 1.0f);
        this.f11866e = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f11867f = obtainStyledAttributes.getDimensionPixelSize(7, -1);
        obtainStyledAttributes.recycle();
        getPaddingEnd();
        setOnTouchListener(f11861i);
        setFocusable(true);
        if (getBackground() == null) {
            int m4357M = LV1.m4357M(getBackgroundOverlayColorAlpha(), LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968922, this)), LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968899, this)));
            DS1 ds1 = this.f11862a;
            if (ds1 != null) {
                int i = AbstractC1123Qm.f12660a;
                RW0 rw0 = new RW0(ds1);
                rw0.m6417q(ColorStateList.valueOf(m4357M));
                gradientDrawable = rw0;
            } else {
                Resources resources = getResources();
                int i2 = AbstractC1123Qm.f12660a;
                float dimension = resources.getDimension(2131166241);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(dimension);
                gradientDrawable2.setColor(m4357M);
                gradientDrawable = gradientDrawable2;
            }
            ColorStateList colorStateList = this.f11868g;
            if (colorStateList != null) {
                gradientDrawable.setTintList(colorStateList);
            }
            setBackground(gradientDrawable);
        }
    }

    private void setBaseTransientBottomBar(AbstractC1123Qm abstractC1123Qm) {
    }

    public float getActionTextColorAlpha() {
        return this.f11865d;
    }

    public int getAnimationMode() {
        return this.f11863b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f11864c;
    }

    public int getMaxInlineActionWidth() {
        return this.f11867f;
    }

    public int getMaxWidth() {
        return this.f11866e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f11866e;
        if (i3 <= 0 || getMeasuredWidth() <= i3) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }

    public void setAnimationMode(int i) {
        this.f11863b = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f11868g != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f11868g);
            drawable.setTintMode(this.f11869h);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f11868g = colorStateList;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintList(colorStateList);
            mutate.setTintMode(this.f11869h);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f11869h = mode;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintMode(mode);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f11861i);
        super.setOnClickListener(onClickListener);
    }
}
