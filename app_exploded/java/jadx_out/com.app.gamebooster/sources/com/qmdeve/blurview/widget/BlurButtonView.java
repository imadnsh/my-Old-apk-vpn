package com.qmdeve.blurview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.qmdeve.blurview.C5495R;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC0804Lz;
import p000.AbstractC10432cI1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class BlurButtonView extends BlurView {
    private static final int DEFAULT_HORIZONTAL_PADDING = 16;
    private static final int DEFAULT_ICON_PADDING = 8;
    private static final int DEFAULT_ICON_SIZE = 24;
    private static final int DEFAULT_TEXT_COLOR = -16777216;
    private static final float DEFAULT_TEXT_SIZE = 16.0f;
    private static final int DEFAULT_VERTICAL_PADDING = 12;
    private long mAnimationStartTime;
    private float mButtonCornerRadius;
    private final Rect mContentBounds;
    private int mContentHeight;
    private int mContentWidth;
    private float mCurrentScale;
    private int mGravity;
    private Drawable mIcon;
    private final Rect mIconBounds;
    private int mIconPadding;
    private int mIconSize;
    private ColorStateList mIconTint;
    private final Interpolator mInterpolator;
    private boolean mIsAnimating;
    private boolean mIsInButtonBounds;
    private boolean mIsPressed;
    private View.OnClickListener mOnClickListener;
    private final float mPressedScale;
    private float mTargetScale;
    private CharSequence mText;
    private boolean mTextBold;
    private final Rect mTextBounds;
    private int mTextColor;
    private int mTextColorDisabled;
    private int mTextColorPressed;
    private TextPaint mTextPaint;
    private float mTextSize;
    private float mTouchDownX;
    private float mTouchDownY;
    private final int mTouchSlop;

    public BlurButtonView(Context context) {
        this(context, null);
    }

    private int applyAlpha(int i) {
        return Color.argb(Math.round(Color.alpha(i) * 0.5f), Color.red(i), Color.green(i), Color.blue(i));
    }

    private void calculateContentBounds() {
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = (width - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (height - getPaddingTop()) - getPaddingBottom();
        int paddingLeft2 = getPaddingLeft();
        int paddingTop2 = getPaddingTop();
        int i = this.mGravity;
        int i2 = i & 7;
        if (i2 == 1) {
            paddingLeft2 = AbstractC0804Lz.m4587d(paddingLeft, this.mContentWidth, 2, paddingLeft2);
        } else if (i2 == 5) {
            paddingLeft2 += paddingLeft - this.mContentWidth;
        }
        int i3 = i & 112;
        if (i3 == 16) {
            paddingTop2 = AbstractC0804Lz.m4587d(paddingTop, this.mContentHeight, 2, paddingTop2);
        } else if (i3 == 80) {
            paddingTop2 += paddingTop - this.mContentHeight;
        }
        this.mContentBounds.set(paddingLeft2, paddingTop2, this.mContentWidth + paddingLeft2, this.mContentHeight + paddingTop2);
        if (this.mIcon != null) {
            Rect rect = this.mContentBounds;
            int i4 = rect.left;
            int i5 = rect.top;
            int height2 = rect.height();
            int i6 = this.mIconSize;
            int m4587d = AbstractC0804Lz.m4587d(height2, i6, 2, i5);
            this.mIconBounds.set(i4, m4587d, i4 + i6, i6 + m4587d);
        }
        if (TextUtils.isEmpty(this.mText)) {
            return;
        }
        Rect rect2 = this.mContentBounds;
        int i7 = rect2.left;
        if (this.mIcon != null) {
            i7 += this.mIconSize + this.mIconPadding;
        }
        int height3 = ((rect2.height() - this.mTextBounds.height()) / 2) + rect2.top;
        this.mTextBounds.set(i7, height3, (int) (this.mTextPaint.measureText(this.mText.toString()) + i7), this.mTextBounds.height() + height3);
    }

    private void calculateContentSize() {
        float f;
        float f2;
        if (TextUtils.isEmpty(this.mText)) {
            f = 0.0f;
            f2 = 0.0f;
        } else {
            this.mTextPaint.getTextBounds(this.mText.toString(), 0, this.mText.length(), this.mTextBounds);
            f = this.mTextPaint.measureText(this.mText.toString());
            Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
            f2 = fontMetrics.descent - fontMetrics.ascent;
        }
        int i = this.mIcon != null ? this.mIconSize : 0;
        int i2 = i;
        int i3 = ((int) f) + i;
        this.mContentWidth = i3;
        if (i > 0 && f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.mContentWidth = i3 + this.mIconPadding;
        }
        this.mContentHeight = Math.max((int) f2, i2);
    }

    private void drawButtonContent(Canvas canvas) {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        calculateContentBounds();
        drawIcon(canvas);
        drawText(canvas);
    }

    private void drawIcon(Canvas canvas) {
        Drawable drawable = this.mIcon;
        if (drawable == null) {
            return;
        }
        if (this.mIconTint != null) {
            Drawable mutate = drawable.mutate();
            mutate.setTintList(this.mIconTint);
            this.mIcon = mutate;
        }
        this.mIcon.setBounds(this.mIconBounds);
        this.mIcon.draw(canvas);
    }

    private void drawText(Canvas canvas) {
        if (TextUtils.isEmpty(this.mText)) {
            return;
        }
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        float f = fontMetrics.descent - fontMetrics.ascent;
        Rect rect = this.mContentBounds;
        float f2 = fontMetrics.ascent;
        float abs = (Math.abs(f2) * 0.1f) + ((((rect.height() - f) / 2.0f) + rect.top) - f2);
        float f3 = this.mContentBounds.left;
        if (this.mIcon != null) {
            f3 += this.mIconSize + this.mIconPadding;
        }
        canvas.drawText(this.mText.toString(), f3, abs, this.mTextPaint);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5495R.styleable.BlurButtonView);
        this.mText = obtainStyledAttributes.getText(C5495R.styleable.BlurButtonView_android_text);
        this.mTextSize = obtainStyledAttributes.getDimension(C5495R.styleable.BlurButtonView_android_textSize, (int) Utils.sp2px(getResources(), 16.0f));
        int color = obtainStyledAttributes.getColor(C5495R.styleable.BlurButtonView_android_textColor, DEFAULT_TEXT_COLOR);
        this.mTextColor = color;
        this.mTextColorPressed = obtainStyledAttributes.getColor(C5495R.styleable.BlurButtonView_buttonTextColorPressed, color);
        this.mTextColorDisabled = obtainStyledAttributes.getColor(C5495R.styleable.BlurButtonView_buttonTextColorDisabled, applyAlpha(this.mTextColor));
        this.mTextBold = obtainStyledAttributes.getBoolean(C5495R.styleable.BlurButtonView_buttonTextBold, true);
        this.mIcon = obtainStyledAttributes.getDrawable(C5495R.styleable.BlurButtonView_android_icon);
        this.mIconSize = obtainStyledAttributes.getDimensionPixelSize(C5495R.styleable.BlurButtonView_buttonIconSize, (int) Utils.dp2px(getResources(), 24.0f));
        this.mIconPadding = obtainStyledAttributes.getDimensionPixelSize(C5495R.styleable.BlurButtonView_buttonIconPadding, (int) Utils.dp2px(getResources(), 8.0f));
        this.mIconTint = obtainStyledAttributes.getColorStateList(C5495R.styleable.BlurButtonView_buttonIconTint);
        this.mGravity = obtainStyledAttributes.getInt(C5495R.styleable.BlurButtonView_android_gravity, 17);
        this.mButtonCornerRadius = obtainStyledAttributes.getDimension(C5495R.styleable.BlurButtonView_buttonCornerRadius, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        obtainStyledAttributes.recycle();
        updateTextStyle();
        setClickable(true);
        setFocusable(true);
        setCornerRadius(this.mButtonCornerRadius);
        int dp2px = (int) Utils.dp2px(getResources(), 16.0f);
        int dp2px2 = (int) Utils.dp2px(getResources(), 12.0f);
        setPadding(dp2px, dp2px2, dp2px, dp2px2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFixedMargin() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int dp2px = (int) Utils.dp2px(getResources(), 3.0f);
            if (marginLayoutParams.leftMargin == 0) {
                marginLayoutParams.leftMargin = dp2px;
            }
            if (marginLayoutParams.topMargin == 0) {
                marginLayoutParams.topMargin = dp2px;
            }
            if (marginLayoutParams.rightMargin == 0) {
                marginLayoutParams.rightMargin = dp2px;
            }
            if (marginLayoutParams.bottomMargin == 0) {
                marginLayoutParams.bottomMargin = dp2px;
            }
            setLayoutParams(marginLayoutParams);
        }
    }

    private void startScaleAnimation(boolean z) {
        this.mTargetScale = z ? 0.94f : 1.0f;
        this.mAnimationStartTime = AnimationUtils.currentAnimationTimeMillis();
        this.mIsAnimating = true;
        if (!z && this.mCurrentScale == 1.0f) {
            this.mIsAnimating = false;
        } else if (!z || this.mCurrentScale > 0.94f) {
            invalidate();
        } else {
            this.mIsAnimating = false;
        }
    }

    private void updateScaleAnimation() {
        if (this.mIsAnimating) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.mAnimationStartTime;
            if (currentAnimationTimeMillis >= 140) {
                this.mCurrentScale = this.mTargetScale;
                this.mIsAnimating = false;
                invalidate();
            } else {
                float interpolation = this.mInterpolator.getInterpolation(currentAnimationTimeMillis / 140.0f);
                float f = this.mTargetScale;
                float f2 = f == 0.94f ? 1.0f : 0.94f;
                this.mCurrentScale = AbstractC0804Lz.m4586c(f, f2, interpolation, f2);
                invalidate();
            }
        }
    }

    private void updateTextColor() {
        if (!isEnabled()) {
            this.mTextPaint.setColor(this.mTextColorDisabled);
        } else if (this.mIsPressed) {
            this.mTextPaint.setColor(this.mTextColorPressed);
        } else {
            this.mTextPaint.setColor(this.mTextColor);
        }
    }

    private void updateTextStyle() {
        this.mTextPaint.setTextSize(this.mTextSize);
        this.mTextPaint.setFakeBoldText(this.mTextBold);
        updateTextColor();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mIsAnimating) {
            updateScaleAnimation();
        }
    }

    public CharSequence getText() {
        return this.mText;
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setFixedMargin();
    }

    @Override // com.qmdeve.blurview.widget.BlurView, com.qmdeve.blurview.base.BaseBlurView, android.view.View
    public void onDraw(Canvas canvas) {
        setCornerRadius(this.mButtonCornerRadius);
        if (this.mCurrentScale == 1.0f) {
            super.onDraw(canvas);
            drawButtonContent(canvas);
            return;
        }
        canvas.save();
        float f = this.mCurrentScale;
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.onDraw(canvas);
        drawButtonContent(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        calculateContentSize();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.mContentWidth;
            size = mode == Integer.MIN_VALUE ? Math.min(paddingRight, size) : paddingRight;
        }
        if (mode2 != 1073741824) {
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.mContentHeight;
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(paddingBottom, size2) : paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        if (!isEnabled() || !isClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z = x >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && x <= ((float) getWidth()) && y >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && y <= ((float) getHeight());
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mTouchDownX = x;
            this.mTouchDownY = y;
            this.mIsInButtonBounds = true;
            this.mIsPressed = true;
            startScaleAnimation(true);
            updateTextColor();
        } else if (action == 1) {
            if (this.mIsPressed && this.mIsInButtonBounds && (onClickListener = this.mOnClickListener) != null) {
                onClickListener.onClick(this);
            }
            this.mIsPressed = false;
            this.mIsInButtonBounds = false;
            startScaleAnimation(false);
            updateTextColor();
        } else if (action != 2) {
            if (action == 3) {
                this.mIsPressed = false;
                this.mIsInButtonBounds = false;
                startScaleAnimation(false);
                updateTextColor();
            }
        } else if (this.mIsInButtonBounds) {
            float abs = Math.abs(x - this.mTouchDownX);
            float abs2 = Math.abs(y - this.mTouchDownY);
            int i = this.mTouchSlop;
            if (abs > i || abs2 > i) {
                this.mIsInButtonBounds = z;
                startScaleAnimation(z);
            }
        } else if (z) {
            this.mIsInButtonBounds = true;
            startScaleAnimation(true);
        }
        return true;
    }

    public void setButtonCornerRadius(float f) {
        if (this.mButtonCornerRadius != f) {
            this.mButtonCornerRadius = f;
            setCornerRadius(f);
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateTextColor();
        if (!z) {
            this.mIsPressed = false;
            this.mIsInButtonBounds = false;
            startScaleAnimation(false);
        }
        invalidate();
    }

    public void setGravity(int i) {
        if (this.mGravity != i) {
            this.mGravity = i;
            invalidate();
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.mIcon != drawable) {
            this.mIcon = drawable;
            requestLayout();
            invalidate();
        }
    }

    public void setIconPadding(int i) {
        int dp2px = (int) Utils.dp2px(getResources(), i);
        if (this.mIconPadding != dp2px) {
            this.mIconPadding = dp2px;
            requestLayout();
            invalidate();
        }
    }

    public void setIconResource(int i) {
        Resources resources = getResources();
        Resources.Theme theme = getContext().getTheme();
        ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
        setIcon(resources.getDrawable(i, theme));
    }

    public void setIconSize(int i) {
        int dp2px = (int) Utils.dp2px(getResources(), i);
        if (this.mIconSize != dp2px) {
            this.mIconSize = dp2px;
            requestLayout();
            invalidate();
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.mIconTint != colorStateList) {
            this.mIconTint = colorStateList;
            invalidate();
        }
    }

    public void setIconTintColor(int i) {
        setIconTint(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
        setClickable(onClickListener != null);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        requestLayout();
    }

    public void setText(CharSequence charSequence) {
        if (TextUtils.equals(this.mText, charSequence)) {
            return;
        }
        this.mText = charSequence;
        requestLayout();
        invalidate();
    }

    public void setTextBold(boolean z) {
        if (this.mTextBold != z) {
            this.mTextBold = z;
            this.mTextPaint.setFakeBoldText(z);
            requestLayout();
            invalidate();
        }
    }

    public void setTextColor(int i) {
        if (this.mTextColor != i) {
            this.mTextColor = i;
            updateTextColor();
            invalidate();
        }
    }

    public void setTextColorPressed(int i) {
        if (this.mTextColorPressed != i) {
            this.mTextColorPressed = i;
            updateTextColor();
            invalidate();
        }
    }

    public void setTextSize(float f) {
        float sp2px = Utils.sp2px(getResources(), f);
        if (this.mTextSize != sp2px) {
            this.mTextSize = sp2px;
            this.mTextPaint.setTextSize(sp2px);
            requestLayout();
            invalidate();
        }
    }

    public BlurButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTextBounds = new Rect();
        this.mIconBounds = new Rect();
        this.mContentBounds = new Rect();
        this.mIsPressed = false;
        this.mContentWidth = 0;
        this.mContentHeight = 0;
        this.mPressedScale = 0.94f;
        this.mCurrentScale = 1.0f;
        this.mTargetScale = 1.0f;
        this.mAnimationStartTime = 0L;
        this.mIsAnimating = false;
        this.mInterpolator = new DecelerateInterpolator();
        this.mIsInButtonBounds = false;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        init(context, attributeSet);
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.qmdeve.blurview.widget.BlurButtonView.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                BlurButtonView.this.setFixedMargin();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
            }
        });
    }
}
