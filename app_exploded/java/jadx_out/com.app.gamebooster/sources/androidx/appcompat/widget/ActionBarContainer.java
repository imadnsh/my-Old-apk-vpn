package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import p000.AbstractC10535cw1;
import p000.AbstractC12075mO1;
import p000.C8143t3;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a */
    public boolean f20416a;

    /* renamed from: b */
    public View f20417b;

    /* renamed from: c */
    public View f20418c;

    /* renamed from: d */
    public Drawable f20419d;

    /* renamed from: e */
    public Drawable f20420e;

    /* renamed from: f */
    public Drawable f20421f;

    /* renamed from: g */
    public final boolean f20422g;

    /* renamed from: h */
    public boolean f20423h;

    /* renamed from: i */
    public final int f20424i;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C8143t3(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42919a);
        boolean z = false;
        this.f20419d = obtainStyledAttributes.getDrawable(0);
        this.f20420e = obtainStyledAttributes.getDrawable(2);
        this.f20424i = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == 2131362552) {
            this.f20422g = true;
            this.f20421f = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f20422g ? !(this.f20419d != null || this.f20420e != null) : this.f20421f == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f20419d;
        if (drawable != null && drawable.isStateful()) {
            this.f20419d.setState(getDrawableState());
        }
        Drawable drawable2 = this.f20420e;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f20420e.setState(getDrawableState());
        }
        Drawable drawable3 = this.f20421f;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f20421f.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f20419d;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f20420e;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f20421f;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f20417b = findViewById(2131361857);
        this.f20418c = findViewById(2131361866);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f20416a || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (this.f20422g) {
            Drawable drawable = this.f20421f;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.f20419d == null) {
                z2 = false;
            } else if (this.f20417b.getVisibility() == 0) {
                this.f20419d.setBounds(this.f20417b.getLeft(), this.f20417b.getTop(), this.f20417b.getRight(), this.f20417b.getBottom());
            } else {
                View view = this.f20418c;
                if (view == null || view.getVisibility() != 0) {
                    this.f20419d.setBounds(0, 0, 0, 0);
                } else {
                    this.f20419d.setBounds(this.f20418c.getLeft(), this.f20418c.getTop(), this.f20418c.getRight(), this.f20418c.getBottom());
                }
            }
            this.f20423h = false;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.f20417b == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.f20424i) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.f20417b == null) {
            return;
        }
        View.MeasureSpec.getMode(i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f20419d;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f20419d);
        }
        this.f20419d = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f20417b;
            if (view != null) {
                this.f20419d.setBounds(view.getLeft(), this.f20417b.getTop(), this.f20417b.getRight(), this.f20417b.getBottom());
            }
        }
        boolean z = false;
        if (!this.f20422g ? !(this.f20419d != null || this.f20420e != null) : this.f20421f == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f20421f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f20421f);
        }
        this.f20421f = drawable;
        boolean z = this.f20422g;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z && (drawable2 = this.f20421f) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z ? !(this.f20419d != null || this.f20420e != null) : this.f20421f == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f20420e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f20420e);
        }
        this.f20420e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f20423h && this.f20420e != null) {
                throw null;
            }
        }
        boolean z = false;
        if (!this.f20422g ? !(this.f20419d != null || this.f20420e != null) : this.f20421f == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(AbstractC12075mO1 abstractC12075mO1) {
    }

    public void setTransitioning(boolean z) {
        this.f20416a = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f20419d;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.f20420e;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.f20421f;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f20419d;
        boolean z = this.f20422g;
        if (drawable == drawable2 && !z) {
            return true;
        }
        if (drawable == this.f20420e && this.f20423h) {
            return true;
        }
        return (drawable == this.f20421f && z) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }
}
