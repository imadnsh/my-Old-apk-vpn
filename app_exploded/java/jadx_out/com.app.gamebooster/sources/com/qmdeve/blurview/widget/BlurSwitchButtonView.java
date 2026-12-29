package com.qmdeve.blurview.widget;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.qmdeve.blurview.C5495R;
import com.unity3d.services.UnityAdsConstants;
import p000.C6521ep;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class BlurSwitchButtonView extends BlurView {
    private static final long BASE_ANIM_DURATION = 200;
    private static final float DRAG_THRESHOLD = 4.0f;
    private static final float WIDTH_HEIGHT_RATIO = 2.0f;
    private final ArgbEvaluator argbEvaluator;
    private boolean dimensionsCalculated;
    private float dragStartX;
    private boolean dragStarted;
    private boolean isChecked;
    private boolean isDragging;
    private float lastTouchX;
    private OnCheckedChangeListener listener;
    private int mBaseColor;
    private ValueAnimator mColorAnimator;
    private int mCurrentTrackColor;
    private float mHighlightAlpha;
    private final Paint mHighlightPaint;
    private int mSolidOffColor;
    private int mSolidOnColor;
    private ValueAnimator mSpringAnimator;
    private ValueAnimator mThumbAnimator;
    private final Paint mThumbPaint;
    private final Path mThumbPath;
    private int mTrackOffColor;
    private int mTrackOnColor;
    private final Paint mTrackPaint;
    private final Path mTrackPath;
    private boolean mUseSolidColorMode;
    private float thumbCenterX;
    private float thumbEndX;
    private float thumbRadius;
    private float thumbStartX;

    public interface OnCheckedChangeListener {
        void onCheckedChanged(boolean z);
    }

    public static class SpringInterpolator implements Interpolator {
        private final float factor;
        private final float overshoot;

        public SpringInterpolator(float f, float f2) {
            this.factor = f;
            this.overshoot = f2;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) ((Math.sin(((f - (r2 / BlurSwitchButtonView.DRAG_THRESHOLD)) * 6.283185307179586d) / this.factor) * (-Math.pow(2.0d, (-10.0f) * f))) + 1.0d + (Math.min(f, 0.5f) * this.overshoot));
        }
    }

    public BlurSwitchButtonView(Context context) {
        this(context, null);
    }

    private void calculateBlurColors() {
        int i = this.mBaseColor;
        if (Color.alpha(i) < 255) {
            i = this.mBaseColor | (-16777216);
        }
        this.mTrackOnColor = (16777215 & i) | (-1879048192);
        this.mTrackOffColor = makeColorDarkerAndTransparent(i);
    }

    private void calculateColors() {
        if (this.mUseSolidColorMode) {
            calculateSolidColors();
        } else {
            calculateBlurColors();
        }
    }

    private void calculateDimensions(float f, float f2) {
        float f3 = (f2 / 2.0f) * 0.75f;
        this.thumbRadius = f3;
        float f4 = f2 * 0.15f;
        this.thumbStartX = f4 + f3;
        this.thumbEndX = (f - f4) - f3;
    }

    private void calculateSolidColors() {
        int i = this.mBaseColor;
        if (Color.alpha(i) < 255) {
            i = this.mBaseColor | (-16777216);
        }
        this.mSolidOnColor = i;
        this.mSolidOffColor = makeColorLighterGray(i);
    }

    private void cancelAnimations() {
        ValueAnimator valueAnimator = this.mThumbAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mThumbAnimator = null;
        }
        ValueAnimator valueAnimator2 = this.mColorAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.mColorAnimator = null;
        }
        ValueAnimator valueAnimator3 = this.mSpringAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.mSpringAnimator = null;
        }
    }

    private Path createG3RoundedCirclePath(float f, float f2, float f3) {
        Path path = new Path();
        if (f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            path.addCircle(f, f2, 1.0f, Path.Direction.CW);
            return path;
        }
        float f4 = f3 * 0.5522848f;
        float f5 = f2 - f3;
        path.moveTo(f, f5);
        float f6 = f + f4;
        float f7 = f + f3;
        float f8 = f2 - f4;
        path.cubicTo(f6, f5, f7, f8, f7, f2);
        float f9 = f2 + f4;
        float f10 = f2 + f3;
        path.cubicTo(f7, f9, f6, f10, f, f10);
        float f11 = f - f4;
        float f12 = f - f3;
        path.cubicTo(f11, f10, f12, f9, f12, f2);
        path.cubicTo(f12, f8, f11, f5, f, f5);
        path.close();
        return path;
    }

    private Path createG3RoundedRectPath(float f, float f2, float f3) {
        Path path = new Path();
        if (f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            path.addRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2, Path.Direction.CW);
            return path;
        }
        float min = Math.min(f3, Math.min((f - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) / 2.0f, (f2 - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) / 2.0f));
        float f4 = 0.5522848f * min;
        float f5 = min + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        path.moveTo(f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float f6 = f - min;
        path.lineTo(f6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float f7 = f6 + f4;
        float f8 = f5 - f4;
        path.cubicTo(f7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f8, f, f5);
        float f9 = f2 - min;
        path.lineTo(f, f9);
        float f10 = f9 + f4;
        path.cubicTo(f, f10, f7, f2, f6, f2);
        path.lineTo(f5, f2);
        path.cubicTo(f8, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f9);
        path.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
        path.cubicTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f8, f8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        path.close();
        return path;
    }

    private ValueAnimator createSpringAnimator(float f, float f2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setInterpolator(new SpringInterpolator(0.4f, 1.2f));
        ofFloat.setDuration(250L);
        ofFloat.addUpdateListener(new C6521ep(this, 0));
        return ofFloat;
    }

    private int getTargetTrackColor() {
        return this.mUseSolidColorMode ? this.isChecked ? this.mSolidOnColor : this.mSolidOffColor : this.isChecked ? this.mTrackOnColor : this.mTrackOffColor;
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5495R.styleable.BlurSwitchButtonView);
        this.mBaseColor = obtainStyledAttributes.getColor(C5495R.styleable.BlurSwitchButtonView_baseColor, -16686606);
        this.mUseSolidColorMode = obtainStyledAttributes.getBoolean(C5495R.styleable.BlurSwitchButtonView_useSolidColorMode, false);
        int color = obtainStyledAttributes.getColor(C5495R.styleable.BlurSwitchButtonView_solidOnColor, 0);
        int color2 = obtainStyledAttributes.getColor(C5495R.styleable.BlurSwitchButtonView_solidOffColor, 0);
        setBlurRadius(16.0f);
        setCornerRadius(100.0f);
        setOverlayColor(285212671);
        calculateColors();
        if (this.mUseSolidColorMode) {
            if (color != 0) {
                this.mSolidOnColor = color;
            }
            if (color2 != 0) {
                this.mSolidOffColor = color2;
            }
        }
        Paint paint = this.mTrackPaint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mThumbPaint.setStyle(style);
        this.mHighlightPaint.setStyle(style);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createSpringAnimator$3(ValueAnimator valueAnimator) {
        this.thumbCenterX = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSwitchAnimation$0(ValueAnimator valueAnimator) {
        this.thumbCenterX = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSwitchAnimation$1(ValueAnimator valueAnimator) {
        this.mCurrentTrackColor = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSwitchAnimation$2(ValueAnimator valueAnimator) {
        this.mHighlightAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    private int makeColorDarkerAndTransparent(int i) {
        return Color.argb(102, Math.min(255, Math.max(0, (int) (Color.red(i) * 0.75f))), Math.min(255, Math.max(0, (int) (Color.green(i) * 0.75f))), Math.min(255, Math.max(0, (int) (Color.blue(i) * 0.75f))));
    }

    private int makeColorLighterGray(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        fArr[1] = fArr[1] * 0.2f;
        fArr[2] = Math.min(1.0f, fArr[2] * 1.1f);
        return (Color.HSVToColor(fArr) & 16777215) | (-872415232);
    }

    private void startSwitchAnimation() {
        if (this.dimensionsCalculated) {
            float f = this.thumbCenterX;
            float f2 = this.isChecked ? this.thumbEndX : this.thumbStartX;
            int i = this.mCurrentTrackColor;
            int targetTrackColor = getTargetTrackColor();
            cancelAnimations();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
            this.mThumbAnimator = ofFloat;
            ofFloat.setInterpolator(new DecelerateInterpolator());
            this.mThumbAnimator.setDuration(BASE_ANIM_DURATION);
            this.mThumbAnimator.addUpdateListener(new C6521ep(this, 1));
            ValueAnimator ofObject = ValueAnimator.ofObject(this.argbEvaluator, Integer.valueOf(i), Integer.valueOf(targetTrackColor));
            this.mColorAnimator = ofObject;
            ofObject.setDuration(BASE_ANIM_DURATION);
            this.mColorAnimator.addUpdateListener(new C6521ep(this, 2));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            ofFloat2.setDuration(280L);
            ofFloat2.addUpdateListener(new C6521ep(this, 3));
            this.mSpringAnimator = createSpringAnimator(f, f2);
            this.mThumbAnimator.start();
            this.mColorAnimator.start();
            ofFloat2.start();
        }
    }

    private void updateThumbPositionToCurrentState(boolean z) {
        if (this.dimensionsCalculated) {
            float f = this.isChecked ? this.thumbEndX : this.thumbStartX;
            int targetTrackColor = getTargetTrackColor();
            if (z) {
                startSwitchAnimation();
                return;
            }
            this.thumbCenterX = f;
            this.mCurrentTrackColor = targetTrackColor;
            invalidate();
        }
    }

    public int getSolidOffColor() {
        return this.mSolidOffColor;
    }

    public int getSolidOnColor() {
        return this.mSolidOnColor;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public boolean isUseSolidColorMode() {
        return this.mUseSolidColorMode;
    }

    @Override // com.qmdeve.blurview.widget.BlurView, com.qmdeve.blurview.base.BaseBlurView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || height == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        if (!this.dimensionsCalculated) {
            calculateDimensions(width, height);
            this.dimensionsCalculated = true;
        }
        if (this.thumbCenterX == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.thumbCenterX = this.isChecked ? this.thumbEndX : this.thumbStartX;
            this.mCurrentTrackColor = getTargetTrackColor();
        }
        float f = this.thumbCenterX;
        float f2 = this.thumbStartX;
        if (f < f2) {
            this.thumbCenterX = f2;
        }
        float f3 = this.thumbCenterX;
        float f4 = this.thumbEndX;
        if (f3 > f4) {
            this.thumbCenterX = f4;
        }
        float f5 = height / 2.0f;
        this.mTrackPath.reset();
        this.mTrackPath.set(createG3RoundedRectPath(width, height, f5));
        this.mTrackPaint.setColor(this.mCurrentTrackColor);
        canvas.drawPath(this.mTrackPath, this.mTrackPaint);
        this.mThumbPath.reset();
        this.mThumbPath.set(createG3RoundedCirclePath(this.thumbCenterX, f5, this.thumbRadius));
        this.mThumbPaint.setColor(-1073741825);
        canvas.drawPath(this.mThumbPath, this.mThumbPaint);
        float f6 = this.thumbRadius;
        if (f6 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f7 = this.thumbCenterX;
            this.mHighlightPaint.setShader(new LinearGradient(f7 - (f6 * 0.6f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (f6 * 0.6f) + f7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new int[]{16777215, 872415231, 16777215}, (float[]) null, Shader.TileMode.CLAMP));
            this.mHighlightPaint.setAlpha((int) (this.mHighlightAlpha * 255.0f));
            canvas.drawPath(this.mThumbPath, this.mHighlightPaint);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() <= 0 || getHeight() <= 0 || this.dimensionsCalculated) {
            return;
        }
        calculateDimensions(getWidth(), getHeight());
        updateThumbPositionToCurrentState(false);
        this.dimensionsCalculated = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            float f = size2 * 2.0f;
            float f2 = size;
            float f3 = f2 / 2.0f;
            if (f <= f2) {
                size = (int) f;
            } else {
                size2 = (int) f3;
            }
        } else if (mode == 1073741824) {
            size2 = (int) (size / 2.0f);
        } else {
            if (mode2 != 1073741824) {
                int i3 = (int) (getResources().getDisplayMetrics().density * 60.0f);
                size = mode == Integer.MIN_VALUE ? Math.min(i3, size) : i3;
                int i4 = (int) (size / 2.0f);
                if (mode2 != Integer.MIN_VALUE || i4 <= size2) {
                    size2 = i4;
                }
            }
            size = (int) (size2 * 2.0f);
        }
        if (size <= 0) {
            size = 1;
        }
        if (size2 <= 0) {
            size2 = 1;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        calculateDimensions(i, i2);
        updateThumbPositionToCurrentState(false);
        this.dimensionsCalculated = true;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.dimensionsCalculated) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.lastTouchX = x;
            this.dragStartX = x;
            this.dragStarted = false;
            this.isDragging = false;
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float f = x - this.lastTouchX;
                if (!this.dragStarted && Math.abs(x - this.dragStartX) > DRAG_THRESHOLD) {
                    this.dragStarted = true;
                    this.isDragging = true;
                    cancelAnimations();
                }
                if (this.isDragging) {
                    float f2 = this.thumbCenterX + f;
                    this.thumbCenterX = f2;
                    float max = Math.max(this.thumbStartX, Math.min(this.thumbEndX, f2));
                    this.thumbCenterX = max;
                    float f3 = this.thumbStartX;
                    float f4 = (max - f3) / (this.thumbEndX - f3);
                    if (this.mUseSolidColorMode) {
                        this.mCurrentTrackColor = ((Integer) this.argbEvaluator.evaluate(f4, Integer.valueOf(this.mSolidOffColor), Integer.valueOf(this.mSolidOnColor))).intValue();
                    } else {
                        this.mCurrentTrackColor = ((Integer) this.argbEvaluator.evaluate(f4, Integer.valueOf(this.mTrackOffColor), Integer.valueOf(this.mTrackOnColor))).intValue();
                    }
                    invalidate();
                }
                this.lastTouchX = x;
                return true;
            }
            if (action != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        if (this.isDragging) {
            boolean z = this.thumbCenterX > (this.thumbStartX + this.thumbEndX) / 2.0f;
            if (this.isChecked != z) {
                this.isChecked = z;
                OnCheckedChangeListener onCheckedChangeListener = this.listener;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(z);
                }
            }
            updateThumbPositionToCurrentState(true);
        } else {
            toggle();
        }
        this.isDragging = false;
        this.dragStarted = false;
        return true;
    }

    public void setBaseColor(int i) {
        this.mBaseColor = i;
        calculateColors();
        this.mCurrentTrackColor = getTargetTrackColor();
        invalidate();
    }

    public void setChecked(boolean z, boolean z2) {
        if (this.isChecked == z) {
            return;
        }
        this.isChecked = z;
        updateThumbPositionToCurrentState(z2);
        OnCheckedChangeListener onCheckedChangeListener = this.listener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(this.isChecked);
        }
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener onCheckedChangeListener) {
        this.listener = onCheckedChangeListener;
    }

    public void setSolidColors(int i, int i2) {
        this.mSolidOnColor = i;
        this.mSolidOffColor = i2;
        if (this.mUseSolidColorMode) {
            this.mCurrentTrackColor = getTargetTrackColor();
            invalidate();
        }
    }

    public void setUseSolidColorMode(boolean z) {
        if (this.mUseSolidColorMode != z) {
            this.mUseSolidColorMode = z;
            calculateColors();
            this.mCurrentTrackColor = getTargetTrackColor();
            invalidate();
        }
    }

    public void toggle() {
        setChecked(!this.isChecked, true);
    }

    public BlurSwitchButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isChecked = false;
        this.mTrackPaint = new Paint(1);
        this.mThumbPaint = new Paint(1);
        this.mHighlightPaint = new Paint(1);
        this.mTrackPath = new Path();
        this.mThumbPath = new Path();
        this.thumbCenterX = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.thumbRadius = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.thumbStartX = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.thumbEndX = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.mBaseColor = -16686606;
        this.mHighlightAlpha = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.argbEvaluator = new ArgbEvaluator();
        this.isDragging = false;
        this.dragStarted = false;
        this.dimensionsCalculated = false;
        this.mUseSolidColorMode = false;
        init(context, attributeSet);
    }
}
