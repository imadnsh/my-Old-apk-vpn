package com.qmdeve.blurview.widget;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.qmdeve.blurview.C5495R;
import com.qmdeve.blurview.util.Utils;
import com.qmdeve.blurview.widget.BlurTitlebarView;
import com.unity3d.services.UnityAdsConstants;
import p000.C6653gp;
import p000.RunnableC6588fp;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class BlurTitlebarView extends BlurView {
    private static final float FIXED_HEIGHT_DP = 55.0f;
    private Drawable mBackIcon;
    private int mBackIconTint;
    private final Rect mBackTouch;
    private boolean mCenterTitle;
    private float mContentTopOffset;
    private Drawable mMenuIcon;
    private int mMenuIconTint;
    private String mMenuText;
    private int mMenuTextColor;
    private final Paint mMenuTextPaint;
    private final Rect mMenuTouch;
    private OnBackClickListener mOnBackClickListener;
    private OnMenuClickListener mOnMenuClickListener;
    private boolean mShowBack;
    private float mStatusBarHeight;
    private String mSubtitle;
    private ValueAnimator mSubtitleAnimator;
    private int mSubtitleColor;
    private float mSubtitleOffsetX;
    private final Paint mSubtitlePaint;
    private final Rect mTextBounds;
    private String mTitle;
    private ValueAnimator mTitleAnimator;
    private int mTitleColor;
    private float mTitleOffsetX;
    private final Paint mTitlePaint;

    public interface OnBackClickListener {
        void onBackClick();
    }

    public interface OnMenuClickListener {
        void onMenuClick();
    }

    public BlurTitlebarView(Context context) {
        this(context, null);
    }

    private int adjustAlpha(int i, float f) {
        return (i & 16777215) | (Math.round(Color.alpha(i) * f) << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustForStatusBar() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        if (iArr[1] < getStatusBarHeight()) {
            this.mStatusBarHeight = getStatusBarHeight();
            getLayoutParams().height = (int) (Utils.dp2px(getResources(), FIXED_HEIGHT_DP) + this.mStatusBarHeight);
            requestLayout();
        }
        this.mContentTopOffset = this.mStatusBarHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: animateSubtitleToCenter, reason: merged with bridge method [inline-methods] */
    public void lambda$setCenterTitle$5(boolean z) {
        Resources resources;
        float f;
        String str = this.mSubtitle;
        if (str == null) {
            return;
        }
        this.mSubtitlePaint.getTextBounds(str, 0, str.length(), this.mTextBounds);
        float width = this.mTextBounds.width();
        if (this.mShowBack) {
            resources = getResources();
            f = 48.0f;
        } else {
            resources = getResources();
            f = 16.0f;
        }
        float width2 = z ? ((getWidth() / 2.0f) - (width / 2.0f)) - Utils.dp2px(resources, f) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ValueAnimator valueAnimator = this.mSubtitleAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mSubtitleAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.mSubtitleOffsetX, width2);
        this.mSubtitleAnimator = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
        this.mSubtitleAnimator.setDuration(300L);
        this.mSubtitleAnimator.addUpdateListener(new C6653gp(this, 1));
        this.mSubtitleAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: animateTitleToCenter, reason: merged with bridge method [inline-methods] */
    public void lambda$setCenterTitle$4(boolean z) {
        Resources resources;
        float f;
        String str = this.mTitle;
        if (str == null) {
            return;
        }
        int i = 0;
        this.mTitlePaint.getTextBounds(str, 0, str.length(), this.mTextBounds);
        float width = this.mTextBounds.width();
        if (this.mShowBack) {
            resources = getResources();
            f = 48.0f;
        } else {
            resources = getResources();
            f = 16.0f;
        }
        float width2 = z ? ((getWidth() / 2.0f) - (width / 2.0f)) - Utils.dp2px(resources, f) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ValueAnimator valueAnimator = this.mTitleAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mTitleAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.mTitleOffsetX, width2);
        this.mTitleAnimator = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
        this.mTitleAnimator.setDuration(300L);
        this.mTitleAnimator.addUpdateListener(new C6653gp(this, i));
        this.mTitleAnimator.start();
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void initAttrs(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5495R.styleable.BlurTitlebarView);
        this.mTitle = obtainStyledAttributes.getString(C5495R.styleable.BlurTitlebarView_titleText);
        this.mSubtitle = obtainStyledAttributes.getString(C5495R.styleable.BlurTitlebarView_subtitleText);
        this.mTitleColor = obtainStyledAttributes.getColor(C5495R.styleable.BlurTitlebarView_titleTextColor, 0);
        this.mSubtitleColor = obtainStyledAttributes.getColor(C5495R.styleable.BlurTitlebarView_subtitleTextColor, 0);
        this.mShowBack = obtainStyledAttributes.getBoolean(C5495R.styleable.BlurTitlebarView_showBack, false);
        boolean z = obtainStyledAttributes.getBoolean(C5495R.styleable.BlurTitlebarView_centerTitle, false);
        this.mCenterTitle = z;
        if (z) {
            if (getWidth() == 0 || this.mTitle == null) {
                post(new RunnableC6588fp(this, 0));
                post(new RunnableC6588fp(this, 1));
            } else {
                setTitlePositionImmediately(this.mCenterTitle);
                setSubtitlePositionImmediately(this.mCenterTitle);
            }
        }
        this.mBackIconTint = obtainStyledAttributes.getColor(C5495R.styleable.BlurTitlebarView_backIconTint, 0);
        this.mMenuIconTint = obtainStyledAttributes.getColor(C5495R.styleable.BlurTitlebarView_menuIconTint, 0);
        int resourceId = obtainStyledAttributes.getResourceId(C5495R.styleable.BlurTitlebarView_backIcon, 0);
        if (resourceId != 0) {
            this.mBackIcon = context.getDrawable(resourceId);
        }
        this.mMenuText = obtainStyledAttributes.getString(C5495R.styleable.BlurTitlebarView_menuText);
        this.mMenuTextColor = obtainStyledAttributes.getColor(C5495R.styleable.BlurTitlebarView_menuTextColor, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(C5495R.styleable.BlurTitlebarView_menuIcon, 0);
        if (resourceId2 != 0) {
            this.mMenuIcon = context.getDrawable(resourceId2);
        }
        obtainStyledAttributes.recycle();
        this.mTitlePaint.setTextSize(Utils.dp2px(getResources(), 18.0f));
        this.mTitlePaint.setFakeBoldText(true);
        this.mSubtitlePaint.setTextSize(Utils.dp2px(getResources(), 13.0f));
        this.mMenuTextPaint.setTextSize(Utils.dp2px(getResources(), 16.0f));
        this.mMenuTextPaint.setFakeBoldText(true);
        updateTextColorByOverlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateSubtitleToCenter$3(ValueAnimator valueAnimator) {
        this.mSubtitleOffsetX = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateTitleToCenter$2(ValueAnimator valueAnimator) {
        this.mTitleOffsetX = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAttrs$0() {
        setTitlePositionImmediately(this.mCenterTitle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAttrs$1() {
        setSubtitlePositionImmediately(this.mCenterTitle);
    }

    private void setSubtitlePositionImmediately(boolean z) {
        Resources resources;
        float f;
        String str = this.mSubtitle;
        if (str == null) {
            return;
        }
        this.mSubtitlePaint.getTextBounds(str, 0, str.length(), this.mTextBounds);
        float width = this.mTextBounds.width();
        if (this.mShowBack) {
            resources = getResources();
            f = 48.0f;
        } else {
            resources = getResources();
            f = 16.0f;
        }
        this.mSubtitleOffsetX = z ? ((getWidth() / 2.0f) - (width / 2.0f)) - Utils.dp2px(resources, f) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        invalidate();
    }

    private void setTitlePositionImmediately(boolean z) {
        Resources resources;
        float f;
        String str = this.mTitle;
        if (str == null) {
            return;
        }
        this.mTitlePaint.getTextBounds(str, 0, str.length(), this.mTextBounds);
        float width = this.mTextBounds.width();
        if (this.mShowBack) {
            resources = getResources();
            f = 48.0f;
        } else {
            resources = getResources();
            f = 16.0f;
        }
        this.mTitleOffsetX = z ? ((getWidth() / 2.0f) - (width / 2.0f)) - Utils.dp2px(resources, f) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        invalidate();
    }

    private void updateTextColorByOverlay() {
        int i = ((int) ((((double) Color.blue(getOverlayColor())) * 0.114d) + ((((double) Color.green(getOverlayColor())) * 0.587d) + (((double) Color.red(getOverlayColor())) * 0.299d)))) < 128 ? -1 : -16777216;
        if (this.mTitleColor == 0) {
            this.mTitleColor = i;
        }
        if (this.mSubtitleColor == 0) {
            this.mSubtitleColor = adjustAlpha(i, 0.7f);
        }
        if (this.mMenuTextColor == 0) {
            this.mMenuTextColor = i;
        }
        if (this.mBackIconTint == 0) {
            this.mBackIconTint = i;
        }
        if (this.mMenuIconTint == 0) {
            this.mMenuIconTint = i;
        }
        this.mTitlePaint.setColor(this.mTitleColor);
        this.mSubtitlePaint.setColor(this.mSubtitleColor);
        this.mMenuTextPaint.setColor(this.mMenuTextColor);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00b4  */
    @Override // com.qmdeve.blurview.widget.BlurView, com.qmdeve.blurview.base.BaseBlurView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDraw(android.graphics.Canvas r14) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qmdeve.blurview.widget.BlurTitlebarView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) (Utils.dp2px(getResources(), FIXED_HEIGHT_DP) + this.mStatusBarHeight));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (this.mShowBack && this.mBackTouch.contains(x, y)) {
                OnBackClickListener onBackClickListener = this.mOnBackClickListener;
                if (onBackClickListener != null) {
                    onBackClickListener.onBackClick();
                } else if (getContext() instanceof Activity) {
                    ((Activity) getContext()).onBackPressed();
                }
                return true;
            }
            if ((this.mMenuIcon != null || this.mMenuText != null) && this.mMenuTouch.contains(x, y)) {
                OnMenuClickListener onMenuClickListener = this.mOnMenuClickListener;
                if (onMenuClickListener != null) {
                    onMenuClickListener.onMenuClick();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBackIcon(Drawable drawable) {
        this.mBackIcon = drawable;
        invalidate();
    }

    public void setBackIconTint(int i) {
        this.mBackIconTint = i;
        invalidate();
    }

    public void setCenterTitle(final boolean z) {
        if (this.mCenterTitle == z) {
            return;
        }
        this.mCenterTitle = z;
        if (getWidth() != 0 && this.mTitle != null) {
            lambda$setCenterTitle$4(z);
            lambda$setCenterTitle$5(z);
        } else {
            final int i = 0;
            post(new Runnable(this) { // from class: hp

                /* renamed from: b */
                public final /* synthetic */ BlurTitlebarView f46613b;

                {
                    this.f46613b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            this.f46613b.lambda$setCenterTitle$4(z);
                            break;
                        default:
                            this.f46613b.lambda$setCenterTitle$5(z);
                            break;
                    }
                }
            });
            final int i2 = 1;
            post(new Runnable(this) { // from class: hp

                /* renamed from: b */
                public final /* synthetic */ BlurTitlebarView f46613b;

                {
                    this.f46613b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            this.f46613b.lambda$setCenterTitle$4(z);
                            break;
                        default:
                            this.f46613b.lambda$setCenterTitle$5(z);
                            break;
                    }
                }
            });
        }
    }

    public void setMenuIcon(Drawable drawable) {
        this.mMenuIcon = drawable;
        invalidate();
    }

    public void setMenuIconTint(int i) {
        this.mMenuIconTint = i;
        invalidate();
    }

    public void setMenuText(String str) {
        this.mMenuText = str;
        invalidate();
    }

    public void setOnBackClickListener(OnBackClickListener onBackClickListener) {
        this.mOnBackClickListener = onBackClickListener;
    }

    public void setOnMenuClickListener(OnMenuClickListener onMenuClickListener) {
        this.mOnMenuClickListener = onMenuClickListener;
    }

    public void setShowBack(boolean z) {
        this.mShowBack = z;
        invalidate();
    }

    public void setSubtitle(String str) {
        this.mSubtitle = str;
        invalidate();
    }

    public void setTitle(String str) {
        this.mTitle = str;
        invalidate();
    }

    public BlurTitlebarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTitlePaint = new Paint(1);
        this.mSubtitlePaint = new Paint(1);
        this.mMenuTextPaint = new Paint(1);
        this.mTextBounds = new Rect();
        this.mBackTouch = new Rect();
        this.mMenuTouch = new Rect();
        this.mTitleOffsetX = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.mSubtitleOffsetX = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        setClickable(true);
        setFocusable(true);
        initAttrs(context, attributeSet);
        setCornerRadius(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        post(new RunnableC6588fp(this, 2));
    }
}
