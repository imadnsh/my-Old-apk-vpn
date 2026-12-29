package com.qmdeve.blurview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.qmdeve.blurview.C5495R;
import com.qmdeve.blurview.util.Utils;
import p000.RunnableC1976bp;
import p000.ViewOnLongClickListenerC6390cp;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class BlurFloatingButtonView extends BlurView {
    public static final int POSITION_LEFT = 0;
    public static final int POSITION_RIGHT = 1;
    private float mButtonSize;
    private Drawable mIconDrawable;
    private float mIconSize;
    private int mIconTint;
    private OnLongPressListener mLongPressListener;
    private int mPosition;
    private float mRippleCornerRadius;

    public interface OnLongPressListener {
        void onLongPress(BlurFloatingButtonView blurFloatingButtonView);
    }

    public BlurFloatingButtonView(Context context) {
        this(context, null);
    }

    private void applyIconTint() {
        Drawable drawable = this.mIconDrawable;
        if (drawable != null) {
            drawable.mutate();
            this.mIconDrawable.setColorFilter(this.mIconTint, PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyRippleEffect() {
        float f = this.mRippleCornerRadius;
        setForeground(new RippleDrawable(ColorStateList.valueOf(570425344), null, new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null))));
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.qmdeve.blurview.widget.BlurFloatingButtonView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), BlurFloatingButtonView.this.mRippleCornerRadius);
            }
        });
        setClipToOutline(true);
    }

    private void init(Context context) {
        this.mIconDrawable = context.getDrawable(C5495R.drawable.ic_add);
        setClickable(true);
        setFocusable(true);
        setLongClickable(true);
        float dp2px = Utils.dp2px(getResources(), 12.0f);
        this.mRippleCornerRadius = dp2px;
        setCornerRadius(dp2px);
        setBlurRadius(Utils.dp2px(getResources(), 16.0f));
        setOverlayColor(-1);
        setElevation(Utils.dp2px(getResources(), 5.0f));
        applyRippleEffect();
        super.setOnLongClickListener(new ViewOnLongClickListenerC6390cp(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$init$0(View view) {
        OnLongPressListener onLongPressListener = this.mLongPressListener;
        if (onLongPressListener == null) {
            return false;
        }
        onLongPressListener.onLongPress(this);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAttachedToWindow$1() {
        View view = (View) getParent();
        if (view != null) {
            int height = view.getHeight();
            int width = view.getWidth();
            float dp2px = Utils.dp2px(getResources(), 32.0f) + Utils.getNavigationBarHeight(this);
            float dp2px2 = Utils.dp2px(getResources(), 34.0f);
            if (this.mPosition == 1) {
                dp2px2 = (width - getWidth()) - dp2px2;
            }
            setX(dp2px2);
            setY((height - getHeight()) - dp2px);
        }
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new RunnableC1976bp(this, 1));
    }

    @Override // com.qmdeve.blurview.widget.BlurView, com.qmdeve.blurview.base.BaseBlurView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mIconDrawable != null) {
            int dp2px = (int) Utils.dp2px(getResources(), this.mIconSize);
            int width = (getWidth() - dp2px) / 2;
            int height = (getHeight() - dp2px) / 2;
            this.mIconDrawable.setBounds(width, height, width + dp2px, dp2px + height);
            this.mIconDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int dp2px = (int) Utils.dp2px(getResources(), this.mButtonSize);
        setMeasuredDimension(dp2px, dp2px);
    }

    public void setButtonSize(float f) {
        this.mButtonSize = f;
        requestLayout();
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView
    public void setCornerRadius(float f) {
        super.setCornerRadius(f);
        this.mRippleCornerRadius = f;
        post(new RunnableC1976bp(this, 0));
    }

    public void setIcon(int i) {
        this.mIconDrawable = getContext().getDrawable(i);
        applyIconTint();
        invalidate();
    }

    public void setIconDrawable(Drawable drawable) {
        this.mIconDrawable = drawable;
        applyIconTint();
        invalidate();
    }

    public void setIconSize(float f) {
        this.mIconSize = f;
        invalidate();
    }

    public void setIconTint(int i) {
        this.mIconTint = (i & 16777215) | (-872415232);
        applyIconTint();
        invalidate();
    }

    public void setOnLongPressListener(OnLongPressListener onLongPressListener) {
        this.mLongPressListener = onLongPressListener;
    }

    @Override // com.qmdeve.blurview.base.BaseBlurView
    public void setOverlayColor(int i) {
        super.setOverlayColor((i & 16777215) | (-1224736768));
    }

    public void setPosition(int i) {
        this.mPosition = i == 0 ? 0 : 1;
        requestLayout();
    }

    public BlurFloatingButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPosition = 1;
        this.mButtonSize = 55.0f;
        this.mIconSize = 30.0f;
        this.mIconTint = -13421773;
        this.mRippleCornerRadius = 30.0f;
        init(context);
    }
}
