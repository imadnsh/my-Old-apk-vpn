package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.Collections;
import p000.AbstractC12602pe0;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.AbstractC6490eM;
import p000.AbstractC9615Rv1;
import p000.C10987fk0;
import p000.C12101mb0;
import p000.RW0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: c0 */
    public static final ImageView.ScaleType[] f26935c0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: U */
    public Integer f26936U;

    /* renamed from: V */
    public boolean f26937V;

    /* renamed from: W */
    public boolean f26938W;

    /* renamed from: a0 */
    public ImageView.ScaleType f26939a0;

    /* renamed from: b0 */
    public Boolean f26940b0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 2130970117, 2132018715), attributeSet, 0);
        Context context2 = getContext();
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context2, attributeSet, AbstractC9615Rv1.f13468A, 2130970117, 2132018715, new int[0]);
        if (m29064g0.hasValue(2)) {
            setNavigationIconTint(m29064g0.getColor(2, -1));
        }
        this.f26937V = m29064g0.getBoolean(4, false);
        this.f26938W = m29064g0.getBoolean(3, false);
        int i = m29064g0.getInt(1, -1);
        if (i >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f26935c0;
            if (i < scaleTypeArr.length) {
                this.f26939a0 = scaleTypeArr[i];
            }
        }
        if (m29064g0.hasValue(0)) {
            this.f26940b0 = Boolean.valueOf(m29064g0.getBoolean(0, false));
        }
        m29064g0.recycle();
        Drawable background = getBackground();
        ColorStateList valueOf = background == null ? ColorStateList.valueOf(0) : C10987fk0.m29538K(background);
        if (valueOf != null) {
            RW0 rw0 = new RW0();
            rw0.m6417q(valueOf);
            rw0.m6413m(context2);
            rw0.m6416p(getElevation());
            setBackground(rw0);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f26939a0;
    }

    public Integer getNavigationIconTint() {
        return this.f26936U;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof RW0) {
            AbstractC1676ZI.m8916P(this, (RW0) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        C12101mb0 c12101mb0 = AbstractC12602pe0.f54949f;
        int i5 = 0;
        ImageView imageView2 = null;
        if (this.f26937V || this.f26938W) {
            ArrayList m33326A = AbstractC12602pe0.m33326A(this, getTitle());
            TextView textView = m33326A.isEmpty() ? null : (TextView) Collections.min(m33326A, c12101mb0);
            ArrayList m33326A2 = AbstractC12602pe0.m33326A(this, getSubtitle());
            TextView textView2 = m33326A2.isEmpty() ? null : (TextView) Collections.max(m33326A2, c12101mb0);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i6 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i7 = 0; i7 < getChildCount(); i7++) {
                    View childAt = getChildAt(i7);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i6 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i6 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f26937V && textView != null) {
                    m16374w(textView, pair);
                }
                if (this.f26938W && textView2 != null) {
                    m16374w(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i5 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i5);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i5++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f26940b0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f26939a0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof RW0) {
            ((RW0) background).m6416p(f);
        }
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.f26940b0;
        if (bool == null || bool.booleanValue() != z) {
            this.f26940b0 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f26939a0 != scaleType) {
            this.f26939a0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f26936U != null) {
            drawable = drawable.mutate();
            drawable.setTint(this.f26936U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i) {
        this.f26936U = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.f26938W != z) {
            this.f26938W = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.f26937V != z) {
            this.f26937V = z;
            requestLayout();
        }
    }

    /* renamed from: w */
    public final void m16374w(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i += max;
            i2 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i, textView.getTop(), i2, textView.getBottom());
    }
}
