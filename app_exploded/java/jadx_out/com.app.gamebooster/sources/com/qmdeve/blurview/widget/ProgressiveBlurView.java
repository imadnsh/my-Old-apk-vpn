package com.qmdeve.blurview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Trace;
import android.util.AttributeSet;
import com.qmdeve.blurview.C5495R;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC13263th0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ProgressiveBlurView extends BlurView {
    public static final int DIRECTION_BOTTOM_TO_TOP = 0;
    public static final int DIRECTION_LEFT_TO_RIGHT = 3;
    public static final int DIRECTION_RIGHT_TO_LEFT = 2;
    public static final int DIRECTION_TOP_TO_BOTTOM = 1;
    private final Paint mBlendPaint;
    private float mBlurRadius;
    private int mGradientDirection;
    private int mOverlayColor;
    private final Paint mOverlayPaint;
    private final Rect mRectDst;
    private final Rect mRectSrc;

    public ProgressiveBlurView(Context context) {
        this(context, null);
    }

    private LinearGradient createIntensityGradient(int i, int i2) {
        int[] iArr = {Color.argb(0, 0, 0, 0), Color.argb(255, 0, 0, 0)};
        float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
        int i3 = this.mGradientDirection;
        return i3 != 0 ? i3 != 2 ? i3 != 3 ? new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2, iArr, fArr, Shader.TileMode.CLAMP) : new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, iArr, fArr, Shader.TileMode.CLAMP) : new LinearGradient(i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, iArr, fArr, Shader.TileMode.CLAMP) : new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, iArr, fArr, Shader.TileMode.CLAMP);
    }

    private LinearGradient createOverlayGradient(int i, int i2) {
        int i3 = this.mOverlayColor;
        int i4 = 16777215 & i3;
        int i5 = this.mGradientDirection;
        return i5 != 0 ? i5 != 2 ? i5 != 3 ? new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2, new int[]{i4, i3}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP) : new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new int[]{i4, i3}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP) : new LinearGradient(i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new int[]{i4, i3}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP) : new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new int[]{i4, i3}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP);
    }

    private void drawPreviewProgressiveBackground(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        Paint paint = new Paint();
        paint.setShader(createOverlayGradient(width, height));
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, width, height, paint);
    }

    private void init(Context context, AttributeSet attributeSet) {
        setCornerRadius(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5495R.styleable.ProgressiveBlurView);
            this.mGradientDirection = obtainStyledAttributes.getInt(C5495R.styleable.ProgressiveBlurView_progressiveDirection, 1);
            this.mOverlayColor = obtainStyledAttributes.getInt(C5495R.styleable.ProgressiveBlurView_progressiveOverlayColor, -1426063361);
            this.mBlurRadius = obtainStyledAttributes.getDimension(C5495R.styleable.ProgressiveBlurView_progressiveBlurRadius, Utils.dp2px(getResources(), 25.0f));
            obtainStyledAttributes.recycle();
        }
        super.setBlurRadius(this.mBlurRadius);
        this.mBlendPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // com.qmdeve.blurview.widget.BlurView, com.qmdeve.blurview.base.BaseBlurView, android.view.View
    public void onDraw(Canvas canvas) {
        if (!Utils.sIsGlobalCapturing || this.mIsRendering) {
            if (isInEditMode()) {
                drawPreviewProgressiveBackground(canvas);
                return;
            }
            Bitmap blurredBitmap = getBlurredBitmap();
            if (blurredBitmap == null) {
                return;
            }
            int width = getWidth();
            int height = getHeight();
            if (width == 0 || height == 0) {
                return;
            }
            AbstractC13263th0.m34717h("ProgressiveBlurView.compositeGradient");
            float f = width;
            float f2 = height;
            try {
                int saveLayer = canvas.saveLayer(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2, null);
                this.mRectSrc.set(0, 0, blurredBitmap.getWidth(), blurredBitmap.getHeight());
                this.mRectDst.set(0, 0, width, height);
                canvas.drawBitmap(blurredBitmap, this.mRectSrc, this.mRectDst, (Paint) null);
                this.mBlendPaint.setShader(createIntensityGradient(width, height));
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2, this.mBlendPaint);
                this.mOverlayPaint.setShader(createOverlayGradient(width, height));
                canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2, this.mOverlayPaint);
                canvas.restoreToCount(saveLayer);
            } finally {
                Trace.endSection();
            }
        }
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView
    public void setBlurRadius(float f) {
        if (this.mBlurRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mBlurRadius = f;
        super.setBlurRadius(f);
        invalidate();
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView
    public void setCornerRadius(float f) {
        super.setCornerRadius(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public void setGradientDirection(int i) {
        if (i < 1 || i > 2 || this.mGradientDirection == i) {
            return;
        }
        this.mGradientDirection = i;
        invalidate();
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView
    public void setOverlayColor(int i) {
        if (this.mOverlayColor != i) {
            this.mOverlayColor = i;
            invalidate();
        }
    }

    public void setOverlayColorRes(int i) {
        int color = getContext().getColor(i);
        if (this.mOverlayColor != color) {
            this.mOverlayColor = color;
            invalidate();
        }
    }

    public ProgressiveBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRectSrc = new Rect();
        this.mRectDst = new Rect();
        this.mGradientDirection = 1;
        this.mBlendPaint = new Paint(1);
        this.mOverlayPaint = new Paint(1);
        this.mBlurRadius = 25.0f;
        init(context, attributeSet);
    }
}
