package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import p000.AO0;
import p000.AbstractC10432cI1;
import p000.AbstractC13737wc0;
import p000.AbstractC13739wc2;
import p000.AbstractC13935xn2;
import p000.C13566vZ0;
import p000.KZ0;
import p000.LB1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class NavigationMenuItemView extends AbstractC13737wc0 implements KZ0 {

    /* renamed from: G */
    public static final int[] f27129G = {R.attr.state_checked};

    /* renamed from: A */
    public FrameLayout f27130A;

    /* renamed from: B */
    public C13566vZ0 f27131B;

    /* renamed from: C */
    public ColorStateList f27132C;

    /* renamed from: D */
    public boolean f27133D;

    /* renamed from: E */
    public Drawable f27134E;

    /* renamed from: F */
    public final LB1 f27135F;

    /* renamed from: v */
    public int f27136v;

    /* renamed from: w */
    public boolean f27137w;

    /* renamed from: x */
    public boolean f27138x;

    /* renamed from: y */
    public final boolean f27139y;

    /* renamed from: z */
    public final CheckedTextView f27140z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27139y = true;
        LB1 lb1 = new LB1(this, 5);
        this.f27135F = lb1;
        setOrientation(0);
        LayoutInflater.from(context).inflate(2131558740, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(2131165317));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(2131362111);
        this.f27140z = checkedTextView;
        AbstractC13935xn2.m35857q(checkedTextView, lb1);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f27130A == null) {
                this.f27130A = (FrameLayout) ((ViewStub) findViewById(2131362110)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f27130A.removeAllViews();
            this.f27130A.addView(view);
        }
    }

    @Override // p000.KZ0
    /* renamed from: b */
    public final void mo4152b(C13566vZ0 c13566vZ0) {
        StateListDrawable stateListDrawable;
        this.f27131B = c13566vZ0;
        int i = c13566vZ0.f59115a;
        if (i > 0) {
            setId(i);
        }
        setVisibility(c13566vZ0.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(2130968880, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f27129G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            setBackground(stateListDrawable);
        }
        setCheckable(c13566vZ0.isCheckable());
        setChecked(c13566vZ0.isChecked());
        setEnabled(c13566vZ0.isEnabled());
        setTitle(c13566vZ0.f59119e);
        setIcon(c13566vZ0.getIcon());
        setActionView(c13566vZ0.getActionView());
        setContentDescription(c13566vZ0.f59131q);
        AbstractC13739wc2.m35482a(this, c13566vZ0.f59132r);
        C13566vZ0 c13566vZ02 = this.f27131B;
        CharSequence charSequence = c13566vZ02.f59119e;
        CheckedTextView checkedTextView = this.f27140z;
        if (charSequence == null && c13566vZ02.getIcon() == null && this.f27131B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f27130A;
            if (frameLayout != null) {
                AO0 ao0 = (AO0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) ao0).width = -1;
                this.f27130A.setLayoutParams(ao0);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f27130A;
        if (frameLayout2 != null) {
            AO0 ao02 = (AO0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) ao02).width = -2;
            this.f27130A.setLayoutParams(ao02);
        }
    }

    @Override // p000.KZ0
    public C13566vZ0 getItemData() {
        return this.f27131B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        C13566vZ0 c13566vZ0 = this.f27131B;
        if (c13566vZ0 != null && c13566vZ0.isCheckable() && this.f27131B.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f27129G);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f27138x != z) {
            this.f27138x = z;
            this.f27135F.mo994h(this.f27140z, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f27140z;
        checkedTextView.setChecked(z);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z && this.f27139y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f27133D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.f27132C);
            }
            int i = this.f27136v;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f27137w) {
            if (this.f27134E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
                Drawable drawable2 = resources.getDrawable(2131231266, theme);
                this.f27134E = drawable2;
                if (drawable2 != null) {
                    int i2 = this.f27136v;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f27134E;
        }
        this.f27140z.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f27140z.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f27136v = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f27132C = colorStateList;
        this.f27133D = colorStateList != null;
        C13566vZ0 c13566vZ0 = this.f27131B;
        if (c13566vZ0 != null) {
            setIcon(c13566vZ0.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f27140z.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f27137w = z;
    }

    public void setTextAppearance(int i) {
        this.f27140z.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f27140z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f27140z.setText(charSequence);
    }
}
