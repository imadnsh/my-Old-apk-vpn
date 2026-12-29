package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class BO0 extends ViewGroup {

    /* renamed from: a */
    public boolean f1029a;

    /* renamed from: b */
    public int f1030b;

    /* renamed from: c */
    public int f1031c;

    /* renamed from: d */
    public int f1032d;

    /* renamed from: e */
    public int f1033e;

    /* renamed from: f */
    public int f1034f;

    /* renamed from: g */
    public float f1035g;

    /* renamed from: h */
    public boolean f1036h;

    /* renamed from: i */
    public int[] f1037i;

    /* renamed from: j */
    public int[] f1038j;

    /* renamed from: k */
    public Drawable f1039k;

    /* renamed from: l */
    public int f1040l;

    /* renamed from: m */
    public int f1041m;

    /* renamed from: n */
    public int f1042n;

    /* renamed from: o */
    public int f1043o;

    public BO0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1029a = true;
        this.f1030b = -1;
        this.f1031c = 0;
        this.f1033e = 8388659;
        int[] iArr = AbstractC10535cw1.f42932n;
        C12555pI1 m33194n = C12555pI1.m33194n(i, 0, context, attributeSet, iArr);
        AbstractC13935xn2.m35856p(this, context, iArr, attributeSet, (TypedArray) m33194n.f54707c, i, 0);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        int i2 = typedArray.getInt(1, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = typedArray.getInt(0, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z = typedArray.getBoolean(2, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.f1035g = typedArray.getFloat(4, -1.0f);
        this.f1030b = typedArray.getInt(3, -1);
        this.f1036h = typedArray.getBoolean(7, false);
        setDividerDrawable(m33194n.m33197h(5));
        this.f1042n = typedArray.getInt(8, 0);
        this.f1043o = typedArray.getDimensionPixelSize(6, 0);
        m33194n.m33204p();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof AO0;
    }

    /* renamed from: d */
    public final void m530d(Canvas canvas, int i) {
        this.f1039k.setBounds(getPaddingLeft() + this.f1043o, i, (getWidth() - getPaddingRight()) - this.f1043o, this.f1041m + i);
        this.f1039k.draw(canvas);
    }

    /* renamed from: e */
    public final void m531e(Canvas canvas, int i) {
        this.f1039k.setBounds(i, getPaddingTop() + this.f1043o, this.f1040l + i, (getHeight() - getPaddingBottom()) - this.f1043o);
        this.f1039k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public AO0 generateDefaultLayoutParams() {
        int i = this.f1032d;
        if (i == 0) {
            return new AO0(-2, -2);
        }
        if (i == 1) {
            return new AO0(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AO0 generateLayoutParams(AttributeSet attributeSet) {
        return new AO0(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f1030b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f1030b;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f1030b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i3 = this.f1031c;
        if (this.f1032d == 1 && (i = this.f1033e & 112) != 48) {
            if (i == 16) {
                i3 = AbstractC0804Lz.m4587d(((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom(), this.f1034f, 2, i3);
            } else if (i == 80) {
                i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f1034f;
            }
        }
        return i3 + ((LinearLayout.LayoutParams) ((AO0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1030b;
    }

    public Drawable getDividerDrawable() {
        return this.f1039k;
    }

    public int getDividerPadding() {
        return this.f1043o;
    }

    public int getDividerWidth() {
        return this.f1040l;
    }

    public int getGravity() {
        return this.f1033e;
    }

    public int getOrientation() {
        return this.f1032d;
    }

    public int getShowDividers() {
        return this.f1042n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f1035g;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public AO0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof AO0 ? new AO0((AO0) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new AO0((ViewGroup.MarginLayoutParams) layoutParams) : new AO0(layoutParams);
    }

    /* renamed from: i */
    public final boolean m535i(int i) {
        if (i == 0) {
            return (this.f1042n & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f1042n & 4) != 0;
        }
        if ((this.f1042n & 2) != 0) {
            for (int i2 = i - 1; i2 >= 0; i2--) {
                if (getChildAt(i2).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        if (this.f1039k == null) {
            return;
        }
        int i2 = 0;
        if (this.f1032d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i2 < virtualChildCount) {
                View childAt = getChildAt(i2);
                if (childAt != null && childAt.getVisibility() != 8 && m535i(i2)) {
                    m530d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((AO0) childAt.getLayoutParams())).topMargin) - this.f1041m);
                }
                i2++;
            }
            if (m535i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                m530d(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f1041m : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((AO0) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z = getLayoutDirection() == 1;
        while (i2 < virtualChildCount2) {
            View childAt3 = getChildAt(i2);
            if (childAt3 != null && childAt3.getVisibility() != 8 && m535i(i2)) {
                AO0 ao0 = (AO0) childAt3.getLayoutParams();
                m531e(canvas, z ? childAt3.getRight() + ((LinearLayout.LayoutParams) ao0).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) ao0).leftMargin) - this.f1040l);
            }
            i2++;
        }
        if (m535i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                AO0 ao02 = (AO0) childAt4.getLayoutParams();
                if (z) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) ao02).leftMargin;
                    i = this.f1040l;
                    right = left - i;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) ao02).rightMargin;
                }
            } else if (z) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.f1040l;
                right = left - i;
            }
            m531e(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0193  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.BO0.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0148  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 2150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.BO0.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z) {
        this.f1029a = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f1030b = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f1039k) {
            return;
        }
        this.f1039k = drawable;
        if (drawable != null) {
            this.f1040l = drawable.getIntrinsicWidth();
            this.f1041m = drawable.getIntrinsicHeight();
        } else {
            this.f1040l = 0;
            this.f1041m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.f1043o = i;
    }

    public void setGravity(int i) {
        if (this.f1033e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f1033e = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f1033e;
        if ((8388615 & i3) != i2) {
            this.f1033e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.f1036h = z;
    }

    public void setOrientation(int i) {
        if (this.f1032d != i) {
            this.f1032d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.f1042n) {
            requestLayout();
        }
        this.f1042n = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f1033e;
        if ((i3 & 112) != i2) {
            this.f1033e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f1035g = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
