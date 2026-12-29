package com.qmdeve.blurview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Trace;
import android.util.AttributeSet;
import com.qmdeve.blurview.C5495R;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC13263th0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ProgressiveBlurViewGroup extends BlurViewGroup {
    public static final int DIRECTION_BOTTOM_TO_TOP = 0;
    public static final int DIRECTION_LEFT_TO_RIGHT = 3;
    public static final int DIRECTION_RIGHT_TO_LEFT = 2;
    public static final int DIRECTION_TOP_TO_BOTTOM = 1;
    private final Paint mBlendPaint;
    private float mBlurRadius;
    private int mCachedIntensityDirection;
    private LinearGradient mCachedIntensityGradient;
    private int mCachedIntensityHeight;
    private int mCachedIntensityWidth;
    private int mCachedOverlayColor;
    private int mCachedOverlayDirection;
    private LinearGradient mCachedOverlayGradient;
    private int mCachedOverlayHeight;
    private int mCachedOverlayWidth;
    private final Path mClipPath;
    private final RectF mClipRect;
    private int mGradientDirection;
    private int mOverlayColor;
    private final Paint mOverlayPaint;
    private final Rect mRectDst;
    private final Rect mRectSrc;

    public ProgressiveBlurViewGroup(Context context) {
        this(context, null);
    }

    private void clipCanvasWithRoundedCorners(Canvas canvas, int i, int i2) {
        this.mClipRect.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, i2);
        this.mClipPath.reset();
        Utils.roundedRectPath(this.mClipRect, getTopLeftCornerRadius(), getTopRightCornerRadius(), getBottomLeftCornerRadius(), getBottomRightCornerRadius(), this.mClipPath);
        canvas.clipPath(this.mClipPath);
    }

    private LinearGradient createIntensityGradient(int i, int i2) {
        LinearGradient linearGradient = this.mCachedIntensityGradient;
        if (linearGradient != null && this.mCachedIntensityWidth == i && this.mCachedIntensityHeight == i2 && this.mCachedIntensityDirection == this.mGradientDirection) {
            return linearGradient;
        }
        int[] iArr = {Color.argb(0, 0, 0, 0), Color.argb(255, 0, 0, 0)};
        float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
        int i3 = this.mGradientDirection;
        if (i3 == 0) {
            this.mCachedIntensityGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, iArr, fArr, Shader.TileMode.CLAMP);
        } else if (i3 == 2) {
            this.mCachedIntensityGradient = new LinearGradient(i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, iArr, fArr, Shader.TileMode.CLAMP);
        } else if (i3 != 3) {
            this.mCachedIntensityGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2, iArr, fArr, Shader.TileMode.CLAMP);
        } else {
            this.mCachedIntensityGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, iArr, fArr, Shader.TileMode.CLAMP);
        }
        this.mCachedIntensityWidth = i;
        this.mCachedIntensityHeight = i2;
        this.mCachedIntensityDirection = this.mGradientDirection;
        return this.mCachedIntensityGradient;
    }

    private LinearGradient createOverlayGradient(int i, int i2) {
        LinearGradient linearGradient = this.mCachedOverlayGradient;
        if (linearGradient != null && this.mCachedOverlayWidth == i && this.mCachedOverlayHeight == i2 && this.mCachedOverlayDirection == this.mGradientDirection && this.mCachedOverlayColor == this.mOverlayColor) {
            return linearGradient;
        }
        int i3 = this.mOverlayColor;
        int i4 = 16777215 & i3;
        int i5 = this.mGradientDirection;
        if (i5 == 0) {
            this.mCachedOverlayGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new int[]{i4, i3}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP);
        } else if (i5 == 2) {
            this.mCachedOverlayGradient = new LinearGradient(i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new int[]{i4, i3}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP);
        } else if (i5 != 3) {
            this.mCachedOverlayGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i2, new int[]{i4, i3}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP);
        } else {
            this.mCachedOverlayGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new int[]{i4, i3}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f}, Shader.TileMode.CLAMP);
        }
        this.mCachedOverlayWidth = i;
        this.mCachedOverlayHeight = i2;
        this.mCachedOverlayDirection = this.mGradientDirection;
        this.mCachedOverlayColor = this.mOverlayColor;
        return this.mCachedOverlayGradient;
    }

    private void drawPreviewProgressiveBackground(Canvas canvas, int i, int i2) {
        this.mOverlayPaint.setShader(createOverlayGradient(i, i2));
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, i2, this.mOverlayPaint);
    }

    private void drawProgressiveBlur(Canvas canvas, int i, int i2) {
        Bitmap blurredBitmap = getBlurredBitmap();
        if (blurredBitmap == null) {
            return;
        }
        AbstractC13263th0.m34717h("ProgressiveBlurViewGroup.compositeGradient");
        float f = i;
        float f2 = i2;
        try {
            int saveLayer = canvas.saveLayer(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2, null);
            this.mRectSrc.set(0, 0, blurredBitmap.getWidth(), blurredBitmap.getHeight());
            this.mRectDst.set(0, 0, i, i2);
            canvas.drawBitmap(blurredBitmap, this.mRectSrc, this.mRectDst, (Paint) null);
            this.mBlendPaint.setShader(createIntensityGradient(i, i2));
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2, this.mBlendPaint);
            this.mOverlayPaint.setShader(createOverlayGradient(i, i2));
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2, this.mOverlayPaint);
            canvas.restoreToCount(saveLayer);
        } finally {
            Trace.endSection();
        }
    }

    private boolean hasAnyCornerRadius() {
        return getTopLeftCornerRadius() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || getTopRightCornerRadius() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || getBottomLeftCornerRadius() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || getBottomRightCornerRadius() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    private void init(Context context, AttributeSet attributeSet) {
        setCornerRadius(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.mGradientDirection = 1;
        this.mOverlayColor = -1426063361;
        this.mBlurRadius = Utils.dp2px(getResources(), 25.0f);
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

    private void invalidateGradientCache() {
        this.mCachedIntensityGradient = null;
        this.mCachedOverlayGradient = null;
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup
    public void drawBlurLayer(Canvas canvas, int i, int i2, boolean z, boolean z2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        boolean hasAnyCornerRadius = hasAnyCornerRadius();
        if (hasAnyCornerRadius) {
            canvas.save();
            clipCanvasWithRoundedCorners(canvas, i, i2);
        }
        if (z) {
            drawPreviewProgressiveBackground(canvas, i, i2);
        } else if (z2) {
            drawProgressiveBlur(canvas, i, i2);
        }
        if (hasAnyCornerRadius) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        invalidateGradientCache();
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup
    public void setBlurRadius(float f) {
        if (this.mBlurRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mBlurRadius = f;
        super.setBlurRadius(f);
        invalidate();
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup
    public void setCornerRadius(float f) {
        super.setCornerRadius(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public void setGradientDirection(int i) {
        if (i < 0 || i > 3 || this.mGradientDirection == i) {
            return;
        }
        this.mGradientDirection = i;
        invalidateGradientCache();
        invalidate();
    }

    @Override // com.qmdeve.blurview.widget.BlurViewGroup
    public void setOverlayColor(int i) {
        if (this.mOverlayColor != i) {
            this.mOverlayColor = i;
            this.mCachedOverlayGradient = null;
            invalidate();
        }
    }

    public void setOverlayColorRes(int i) {
        int color = getContext().getColor(i);
        if (this.mOverlayColor != color) {
            this.mOverlayColor = color;
            this.mCachedOverlayGradient = null;
            invalidate();
        }
    }

    public ProgressiveBlurViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRectSrc = new Rect();
        this.mRectDst = new Rect();
        this.mClipRect = new RectF();
        this.mClipPath = new Path();
        this.mBlendPaint = new Paint(1);
        this.mOverlayPaint = new Paint(1);
        this.mCachedIntensityWidth = -1;
        this.mCachedIntensityHeight = -1;
        this.mCachedIntensityDirection = -1;
        this.mCachedOverlayWidth = -1;
        this.mCachedOverlayHeight = -1;
        this.mCachedOverlayDirection = -1;
        this.mCachedOverlayColor = 0;
        this.mGradientDirection = 1;
        this.mOverlayColor = -1426063361;
        this.mBlurRadius = 25.0f;
        init(context, attributeSet);
    }
}
