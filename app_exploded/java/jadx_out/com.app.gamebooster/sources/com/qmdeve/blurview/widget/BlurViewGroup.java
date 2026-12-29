package com.qmdeve.blurview.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.qmdeve.blurview.base.BaseBlurViewGroup;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class BlurViewGroup extends ViewGroup {
    private final BaseBlurViewGroup mBaseBlurViewGroup;

    public BlurViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
        this.mBaseBlurViewGroup = new BaseBlurViewGroup(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        drawBlurLayer(canvas, getWidth(), getHeight(), isInEditMode(), !Utils.sIsGlobalCapturing || this.mBaseBlurViewGroup.isRendering());
        drawChildrenWithClip(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.mBaseBlurViewGroup.isRendering()) {
            return;
        }
        super.draw(canvas);
    }

    public void drawBlurLayer(Canvas canvas, int i, int i2, boolean z, boolean z2) {
        if (!z && z2) {
            this.mBaseBlurViewGroup.drawBlurredBitmap(canvas, i, i2);
        } else if (z) {
            this.mBaseBlurViewGroup.drawPreviewBackground(canvas, i, i2);
        }
    }

    public void drawChildrenWithClip(Canvas canvas) {
        if (this.mBaseBlurViewGroup.getTopLeftCornerRadius() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.mBaseBlurViewGroup.getTopRightCornerRadius() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.mBaseBlurViewGroup.getBottomLeftCornerRadius() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.mBaseBlurViewGroup.getBottomRightCornerRadius() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        this.mBaseBlurViewGroup.clipCanvasWithRoundedCorner(canvas, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public int getBlurRounds() {
        return this.mBaseBlurViewGroup.getBlurRounds();
    }

    public Bitmap getBlurredBitmap() {
        return this.mBaseBlurViewGroup.getBlurredBitmap();
    }

    public float getBottomLeftCornerRadius() {
        return this.mBaseBlurViewGroup.getBottomLeftCornerRadius();
    }

    public float getBottomRightCornerRadius() {
        return this.mBaseBlurViewGroup.getBottomRightCornerRadius();
    }

    public int getOverlayColor() {
        return this.mBaseBlurViewGroup.getOverlayColor();
    }

    public float getTopLeftCornerRadius() {
        return this.mBaseBlurViewGroup.getTopLeftCornerRadius();
    }

    public float getTopRightCornerRadius() {
        return this.mBaseBlurViewGroup.getTopRightCornerRadius();
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return super.isInEditMode();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mBaseBlurViewGroup.onAttachedToWindow(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.mBaseBlurViewGroup.onDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int m4587d;
        int i5;
        int i6;
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = (i3 - i) - getPaddingRight();
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int i7 = paddingRight - paddingLeft;
        int i8 = paddingBottom - paddingTop;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i10 = layoutParams.gravity;
                if (i10 == -1) {
                    i10 = 8388659;
                }
                int i11 = i10 & 7;
                int i12 = i10 & 112;
                int m4587d2 = i11 != 1 ? i11 != 5 ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft : (paddingRight - measuredWidth) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (AbstractC0804Lz.m4587d(i7, measuredWidth, 2, paddingLeft) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (i12 == 16) {
                    m4587d = AbstractC0804Lz.m4587d(i8, measuredHeight, 2, paddingTop) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i5 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else if (i12 != 80) {
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                    int max = Math.max(paddingLeft, Math.min(m4587d2, paddingRight - Math.min(measuredWidth, i7)));
                    int max2 = Math.max(paddingTop, Math.min(i6, paddingBottom - Math.min(measuredHeight, i8)));
                    childAt.layout(max, max2, measuredWidth + max, measuredHeight + max2);
                } else {
                    m4587d = paddingBottom - measuredHeight;
                    i5 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                i6 = m4587d - i5;
                int max3 = Math.max(paddingLeft, Math.min(m4587d2, paddingRight - Math.min(measuredWidth, i7)));
                int max22 = Math.max(paddingTop, Math.min(i6, paddingBottom - Math.min(measuredHeight, i8)));
                childAt.layout(max3, max22, measuredWidth + max3, measuredHeight + max22);
            }
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int paddingTop;
        int paddingLeft;
        int paddingTop2;
        int paddingLeft2;
        boolean[] zArr;
        int i6;
        LayoutParams layoutParams;
        int childCount = getChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int[] iArr = new int[childCount];
        int[] iArr2 = new int[childCount];
        boolean[] zArr2 = new boolean[childCount];
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i3 = 8;
            if (i7 >= childCount) {
                break;
            }
            int[] iArr3 = iArr;
            View childAt = getChildAt(i7);
            int[] iArr4 = iArr2;
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                if (layoutParams2 instanceof LayoutParams) {
                    layoutParams = (LayoutParams) layoutParams2;
                    zArr = zArr2;
                } else {
                    ViewGroup.LayoutParams generateLayoutParams = generateLayoutParams(layoutParams2);
                    if (generateLayoutParams instanceof LayoutParams) {
                        layoutParams = (LayoutParams) generateLayoutParams;
                        zArr = zArr2;
                    } else {
                        zArr = zArr2;
                        layoutParams = new LayoutParams(generateLayoutParams.width, generateLayoutParams.height);
                    }
                    childAt.setLayoutParams(layoutParams);
                }
                i6 = i7;
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                iArr3[i6] = childAt.getMeasuredWidth();
                iArr4[i6] = childAt.getMeasuredHeight();
                zArr[i6] = true;
                i8 = Math.max(i8, iArr3[i6] + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                i9 = Math.max(i9, iArr4[i6] + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                i10 = View.combineMeasuredStates(i10, childAt.getMeasuredState());
            } else {
                zArr = zArr2;
                i6 = i7;
            }
            i7 = i6 + 1;
            iArr = iArr3;
            iArr2 = iArr4;
            zArr2 = zArr;
        }
        int[] iArr5 = iArr;
        int[] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        int paddingRight = getPaddingRight() + getPaddingLeft() + i8;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + i9;
        int max = Math.max(paddingRight, getSuggestedMinimumWidth());
        int max2 = Math.max(paddingBottom, getSuggestedMinimumHeight());
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(max, size) : max;
        }
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(max2, size2) : max2;
        }
        setMeasuredDimension(size, size2);
        int i11 = 0;
        while (i11 < childCount) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != i3 && zArr3[i11]) {
                LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) layoutParams3).width != -1 || (paddingLeft2 = (((size - getPaddingLeft()) - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin) <= 0 || paddingLeft2 == iArr5[i11]) {
                    i4 = 0;
                    z = false;
                } else {
                    i4 = View.MeasureSpec.makeMeasureSpec(paddingLeft2, 1073741824);
                    z = true;
                }
                if (((ViewGroup.MarginLayoutParams) layoutParams3).height != -1 || (paddingTop2 = (((size2 - getPaddingTop()) - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin) <= 0 || paddingTop2 == iArr6[i11]) {
                    i5 = 0;
                } else {
                    i5 = View.MeasureSpec.makeMeasureSpec(paddingTop2, 1073741824);
                    z = true;
                }
                int i12 = layoutParams3.gravity;
                if (i12 != -1) {
                    if ((i12 & 7) == 7 && ((ViewGroup.MarginLayoutParams) layoutParams3).width != -1 && (paddingLeft = (((size - getPaddingLeft()) - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin) > 0 && paddingLeft != iArr5[i11]) {
                        i4 = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
                        z = true;
                    }
                    if ((layoutParams3.gravity & 112) == 112 && ((ViewGroup.MarginLayoutParams) layoutParams3).height != -1 && (paddingTop = (((size2 - getPaddingTop()) - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin) > 0 && paddingTop != iArr6[i11]) {
                        i5 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                        z = true;
                    }
                }
                if (z) {
                    if (i4 == 0) {
                        i4 = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams3).width);
                    }
                    if (i5 == 0) {
                        i5 = ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams3).height);
                    }
                    childAt2.measure(i4, i5);
                }
            }
            i11++;
            i3 = 8;
        }
    }

    public void release() {
        this.mBaseBlurViewGroup.release();
    }

    public void setBlurRadius(float f) {
        this.mBaseBlurViewGroup.setBlurRadius(f);
    }

    public void setBlurRounds(int i) {
        this.mBaseBlurViewGroup.setBlurRounds(i);
    }

    public void setBottomLeftCornerRadius(float f) {
        this.mBaseBlurViewGroup.setBottomLeftCornerRadius(f);
    }

    public void setBottomRightCornerRadius(float f) {
        this.mBaseBlurViewGroup.setBottomRightCornerRadius(f);
    }

    public void setCornerRadius(float f) {
        this.mBaseBlurViewGroup.setCornerRadius(f);
    }

    public void setDownsampleFactor(float f) {
        this.mBaseBlurViewGroup.setDownsampleFactor(f);
    }

    public void setOverlayColor(int i) {
        this.mBaseBlurViewGroup.setOverlayColor(i);
    }

    public void setTopLeftCornerRadius(float f) {
        this.mBaseBlurViewGroup.setTopLeftCornerRadius(f);
    }

    public void setTopRightCornerRadius(float f) {
        this.mBaseBlurViewGroup.setTopRightCornerRadius(f);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int gravity;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.gravity = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_gravity});
            this.gravity = obtainStyledAttributes.getInt(0, -1);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.gravity = -1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.gravity = -1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.gravity = -1;
        }
    }
}
