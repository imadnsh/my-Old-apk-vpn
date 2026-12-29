package com.qmdeve.blurview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.qmdeve.blurview.C5495R;
import com.qmdeve.blurview.base.BaseBlurView;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class BlurView extends BaseBlurView {
    public BlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView
    public void initAttributes(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5495R.styleable.BlurView);
        this.mBlurRadius = obtainStyledAttributes.getDimension(C5495R.styleable.BlurView_blurRadius, Utils.dp2px(getResources(), 25.0f));
        this.mOverlayColor = obtainStyledAttributes.getColor(C5495R.styleable.BlurView_overlayColor, -1426063361);
        float dimension = obtainStyledAttributes.getDimension(C5495R.styleable.BlurView_cornerRadius, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.mCornerRadius = dimension;
        this.mTopLeftCornerRadius = obtainStyledAttributes.getDimension(C5495R.styleable.BlurView_topLeftCornerRadius, dimension);
        this.mTopRightCornerRadius = obtainStyledAttributes.getDimension(C5495R.styleable.BlurView_topRightCornerRadius, this.mCornerRadius);
        this.mBottomLeftCornerRadius = obtainStyledAttributes.getDimension(C5495R.styleable.BlurView_bottomLeftCornerRadius, this.mCornerRadius);
        this.mBottomRightCornerRadius = obtainStyledAttributes.getDimension(C5495R.styleable.BlurView_bottomRightCornerRadius, this.mCornerRadius);
        this.mDownsampleFactor = obtainStyledAttributes.getFloat(C5495R.styleable.BlurView_downsampleFactor, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        obtainStyledAttributes.recycle();
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView, android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            drawPreviewBackground(canvas);
        } else {
            super.onDraw(canvas);
        }
    }
}
