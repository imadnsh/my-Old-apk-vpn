package com.qmdeve.blurview.base;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.qmdeve.blurview.Blur;
import com.qmdeve.blurview.BlurNative;
import com.qmdeve.blurview.C5495R;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import p000.AbstractC13263th0;
import p000.PixelCopyOnPixelCopyFinishedListenerC6585fm;
import p000.RunnableC0042Ae;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class BaseBlurViewGroup {
    private Bitmap mBitmapToBlur;
    private final Blur mBlur;
    private float mBlurRadius;
    private Bitmap mBlurredBitmap;
    private Canvas mBlurringCanvas;
    private float mBottomLeftCornerRadius;
    private float mBottomRightCornerRadius;
    private final RectF mClipRect;
    private float mCornerRadius;
    private View mDecorView;
    private boolean mDifferentRoot;
    private boolean mFirstDraw;
    private boolean mForceRedraw;
    private final Path mG3Path;
    private final Handler mHandler;
    private View mHostView;
    private boolean mIsPixelCopyPending;
    private boolean mIsRendering;
    private int mOverlayColor;
    private Handler mPixelCopyHandler;
    private HandlerThread mPixelCopyThread;
    private int mPixelCopyTraceCookie;
    private boolean mSkipNextPreDraw;
    private float mTopLeftCornerRadius;
    private float mTopRightCornerRadius;
    private final ViewTreeObserver.OnPreDrawListener preDrawListener;
    private float mDownsampleFactor = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    private boolean mDirty = true;

    public BaseBlurViewGroup(Context context, AttributeSet attributeSet) {
        float f = this.mCornerRadius;
        this.mTopLeftCornerRadius = f;
        this.mTopRightCornerRadius = f;
        this.mBottomLeftCornerRadius = f;
        this.mBottomRightCornerRadius = f;
        this.mClipRect = new RectF();
        this.mG3Path = new Path();
        this.mFirstDraw = true;
        this.mForceRedraw = false;
        this.mSkipNextPreDraw = false;
        this.mIsPixelCopyPending = false;
        this.mPixelCopyTraceCookie = 0;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.preDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.qmdeve.blurview.base.BaseBlurViewGroup.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (BaseBlurViewGroup.this.mHostView != null && BaseBlurViewGroup.this.mHostView.isShown()) {
                    if (BaseBlurViewGroup.this.mSkipNextPreDraw) {
                        BaseBlurViewGroup.this.mSkipNextPreDraw = false;
                        return true;
                    }
                    BaseBlurViewGroup baseBlurViewGroup = BaseBlurViewGroup.this;
                    if (baseBlurViewGroup.performBlurSync(baseBlurViewGroup.mHostView.getWidth(), BaseBlurViewGroup.this.mHostView.getHeight())) {
                        BaseBlurViewGroup.this.mHostView.postInvalidateOnAnimation();
                    }
                }
                return true;
            }
        };
        this.mBlur = new BlurNative();
        initPixelCopyThread();
        initAttributes(context, attributeSet);
    }

    private void blur(Bitmap bitmap, Bitmap bitmap2) {
        try {
            this.mBlur.blur(Utils.ensureSoftwareBitmap(bitmap), bitmap2);
        } catch (IllegalArgumentException e) {
            if (e.getMessage() == null || !e.getMessage().contains("Software rendering doesn't support hardware bitmaps")) {
                throw e;
            }
            AbstractC6925S.m30751h(Utils.TAG, "Hardware bitmap error detected, converting and retrying");
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap copy = bitmap.copy(config, false);
            Bitmap copy2 = bitmap2.copy(config, false);
            if (copy == null || copy2 == null) {
                throw new RuntimeException("Failed to convert hardware bitmaps for blur processing", e);
            }
            this.mBlur.blur(copy, copy2);
        }
    }

    private View getActivityDecorView() {
        View view = this.mHostView;
        if (view == null) {
            return null;
        }
        Context context = view.getContext();
        for (int i = 0; i < 4 && !(context instanceof Activity) && (context instanceof ContextWrapper); i++) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return ((Activity) context).getWindow().getDecorView();
        }
        return null;
    }

    private Window getActivityWindow() {
        View view = this.mHostView;
        if (view == null) {
            return null;
        }
        Context context = view.getContext();
        for (int i = 0; i < 4 && !(context instanceof Activity) && (context instanceof ContextWrapper); i++) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return ((Activity) context).getWindow();
        }
        return null;
    }

    private boolean hasCornerRadius() {
        return this.mTopLeftCornerRadius > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || this.mTopRightCornerRadius > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || this.mBottomLeftCornerRadius > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || this.mBottomRightCornerRadius > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    private void initAttributes(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5495R.styleable.BlurView);
        this.mBlurRadius = obtainStyledAttributes.getDimension(C5495R.styleable.BlurView_blurRadius, TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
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

    private void initPixelCopyThread() {
        HandlerThread handlerThread = new HandlerThread("BlurViewGroupPixelCopy");
        this.mPixelCopyThread = handlerThread;
        handlerThread.start();
        this.mPixelCopyHandler = new Handler(this.mPixelCopyThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$performPixelCopyBlur$0(int i) {
        this.mIsPixelCopyPending = false;
        if (i != 0) {
            AbstractC6925S.m30769z(Utils.TAG, "PixelCopy fallback failed: " + i);
            return;
        }
        AbstractC13263th0.m34717h("BlurViewGroup.pixelCopyBlur");
        try {
            blur(this.mBitmapToBlur, this.mBlurredBitmap);
            View view = this.mHostView;
            if (view != null) {
                view.invalidate();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performPixelCopyBlur$1(int i, int i2) {
        AbstractC13263th0.m34725r("BlurViewGroup.pixelCopyAsync", i);
        this.mHandler.post(new RunnableC0042Ae(this, i2, 4));
    }

    private void performPixelCopyBlur(int i, int i2) {
        Window activityWindow;
        if (this.mIsPixelCopyPending || (activityWindow = getActivityWindow()) == null) {
            return;
        }
        AbstractC13263th0.m34717h("BlurViewGroup.pixelCopyRequest");
        try {
            int[] iArr = new int[2];
            this.mHostView.getLocationInWindow(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            Rect rect = new Rect(i3, i4, i + i3, i2 + i4);
            this.mIsPixelCopyPending = true;
            int i5 = this.mPixelCopyTraceCookie + 1;
            this.mPixelCopyTraceCookie = i5;
            AbstractC13263th0.m34716g("BlurViewGroup.pixelCopyAsync", i5);
            try {
                Handler handler = this.mPixelCopyHandler;
                if (handler == null) {
                    handler = this.mHandler;
                }
                PixelCopy.request(activityWindow, rect, this.mBitmapToBlur, new PixelCopyOnPixelCopyFinishedListenerC6585fm(this, i5, 1), handler);
            } catch (IllegalArgumentException e) {
                this.mIsPixelCopyPending = false;
                AbstractC13263th0.m34725r("BlurViewGroup.pixelCopyAsync", i5);
                AbstractC6925S.m30751h(Utils.TAG, "PixelCopy fallback exception: " + e.getMessage());
            }
        } finally {
            Trace.endSection();
        }
    }

    private boolean prepare(int i, int i2) {
        AbstractC13263th0.m34717h("BlurViewGroup.prepare");
        try {
            float f = this.mBlurRadius;
            if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                release();
                return false;
            }
            float f2 = this.mDownsampleFactor;
            float f3 = f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? f2 : 2.52f;
            float f4 = f / f3;
            if (f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f4 > 25.0f) {
                f3 *= f4 / 25.0f;
                f4 = 25.0f;
            }
            if (i != 0 && i2 != 0) {
                int max = Math.max(1, Math.round(i / f3));
                int max2 = Math.max(1, Math.round(i2 / f3));
                boolean z = this.mDirty;
                Bitmap bitmap = this.mBlurredBitmap;
                if (bitmap == null || bitmap.getWidth() != max || this.mBlurredBitmap.getHeight() != max2) {
                    releaseBitmap();
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    this.mBitmapToBlur = Bitmap.createBitmap(max, max2, config);
                    this.mBlurringCanvas = new Canvas(this.mBitmapToBlur);
                    this.mBlurredBitmap = Bitmap.createBitmap(max, max2, config);
                    this.mBitmapToBlur = Utils.ensureSoftwareBitmap(this.mBitmapToBlur);
                    this.mBlurredBitmap = Utils.ensureSoftwareBitmap(this.mBlurredBitmap);
                    z = true;
                }
                if (z && this.mBlur.prepare(this.mBitmapToBlur, f4)) {
                    this.mDirty = false;
                }
                return true;
            }
            return false;
        } catch (IllegalArgumentException | OutOfMemoryError unused) {
            release();
            return false;
        } finally {
            Trace.endSection();
        }
    }

    private void releaseBitmap() {
        Bitmap bitmap = this.mBitmapToBlur;
        if (bitmap != null) {
            bitmap.recycle();
            this.mBitmapToBlur = null;
        }
        Bitmap bitmap2 = this.mBlurredBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.mBlurredBitmap = null;
        }
        this.mBlurringCanvas = null;
    }

    private void updatePath(RectF rectF) {
        Utils.roundedRectPath(rectF, this.mTopLeftCornerRadius, this.mTopRightCornerRadius, this.mBottomLeftCornerRadius, this.mBottomRightCornerRadius, this.mG3Path);
    }

    public void clipCanvasWithRoundedCorner(Canvas canvas, int i, int i2) {
        this.mClipRect.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, i2);
        updatePath(this.mClipRect);
        canvas.clipPath(this.mG3Path);
    }

    public void drawBlurredBitmap(Canvas canvas, int i, int i2) {
        ensureBlurReady(i, i2);
        AbstractC13263th0.m34717h("BlurViewGroup.drawResult");
        try {
            if (this.mBlurredBitmap != null) {
                Rect rect = new Rect(0, 0, this.mBlurredBitmap.getWidth(), this.mBlurredBitmap.getHeight());
                Rect rect2 = new Rect(0, 0, i, i2);
                if (hasCornerRadius()) {
                    canvas.save();
                    this.mClipRect.set(rect2);
                    updatePath(this.mClipRect);
                    canvas.clipPath(this.mG3Path);
                    canvas.drawBitmap(this.mBlurredBitmap, rect, rect2, (Paint) null);
                    canvas.restore();
                } else {
                    canvas.drawBitmap(this.mBlurredBitmap, rect, rect2, (Paint) null);
                }
            }
            Paint paint = new Paint();
            paint.setColor(this.mOverlayColor);
            Rect rect3 = new Rect(0, 0, i, i2);
            if (hasCornerRadius()) {
                canvas.save();
                this.mClipRect.set(rect3);
                updatePath(this.mClipRect);
                canvas.clipPath(this.mG3Path);
                canvas.drawRect(rect3, paint);
                canvas.restore();
            } else {
                canvas.drawRect(rect3, paint);
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void drawPreviewBackground(Canvas canvas, int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.mOverlayColor);
        if (!hasCornerRadius()) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, i2, paint);
            return;
        }
        this.mClipRect.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i, i2);
        updatePath(this.mClipRect);
        canvas.drawPath(this.mG3Path, paint);
    }

    public void ensureBlurReady(int i, int i2) {
        if (this.mFirstDraw || this.mForceRedraw) {
            performBlurSync(i, i2);
            this.mFirstDraw = false;
            this.mForceRedraw = false;
        }
    }

    public int getBlurRounds() {
        Blur blur = this.mBlur;
        if (blur instanceof BlurNative) {
            return ((BlurNative) blur).getBlurRounds();
        }
        return -1;
    }

    public Bitmap getBlurredBitmap() {
        return this.mBlurredBitmap;
    }

    public float getBottomLeftCornerRadius() {
        return this.mBottomLeftCornerRadius;
    }

    public float getBottomRightCornerRadius() {
        return this.mBottomRightCornerRadius;
    }

    public float getCornerRadius() {
        return this.mCornerRadius;
    }

    public int getOverlayColor() {
        return this.mOverlayColor;
    }

    public float getTopLeftCornerRadius() {
        return this.mTopLeftCornerRadius;
    }

    public float getTopRightCornerRadius() {
        return this.mTopRightCornerRadius;
    }

    public boolean isRendering() {
        return this.mIsRendering;
    }

    public void onAttachedToWindow(View view) {
        this.mHostView = view;
        View activityDecorView = getActivityDecorView();
        this.mDecorView = activityDecorView;
        if (activityDecorView != null) {
            activityDecorView.getViewTreeObserver().addOnPreDrawListener(this.preDrawListener);
            this.mDifferentRoot = this.mDecorView.getRootView() != view.getRootView();
            this.mFirstDraw = true;
            this.mForceRedraw = true;
        }
    }

    public void onDetachedFromWindow() {
        View view = this.mDecorView;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.preDrawListener);
            this.mDecorView = null;
        }
        release();
        this.mHostView = null;
    }

    public boolean performBlurSync(int i, int i2) {
        View view = this.mHostView;
        if (view == null || !view.isShown() || this.mDecorView == null) {
            return false;
        }
        AbstractC13263th0.m34717h("BlurViewGroup.performBlurSync");
        try {
            if (!prepare(i, i2)) {
                return false;
            }
            if (this.mBlurredBitmap != null && this.mBitmapToBlur != null && this.mBlurringCanvas != null) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                this.mDecorView.getLocationOnScreen(iArr);
                this.mHostView.getLocationOnScreen(iArr2);
                int i3 = iArr2[0] - iArr[0];
                int i4 = iArr2[1] - iArr[1];
                this.mBitmapToBlur.eraseColor(0);
                int save = this.mBlurringCanvas.save();
                this.mIsRendering = true;
                Utils.sIsGlobalCapturing = true;
                try {
                    float width = (this.mBitmapToBlur.getWidth() * 1.0f) / i;
                    float height = (this.mBitmapToBlur.getHeight() * 1.0f) / i2;
                    this.mBlurringCanvas.scale(width, height);
                    float f = -i3;
                    float f2 = -i4;
                    this.mBlurringCanvas.translate(f, f2);
                    AbstractC13263th0.m34717h("BlurViewGroup.captureDecorView");
                    try {
                        try {
                            this.mDecorView.draw(this.mBlurringCanvas);
                        } finally {
                        }
                    } catch (IllegalArgumentException e) {
                        if (e.getMessage() == null || !e.getMessage().contains("Software rendering doesn't support hardware bitmaps")) {
                            throw e;
                        }
                        AbstractC6925S.m30769z(Utils.TAG, "Hardware bitmap detected during draw, converting and retrying");
                        Utils.disableHardwareBitmapsInView(this.mDecorView);
                        try {
                            this.mBlurringCanvas.restoreToCount(save);
                            save = this.mBlurringCanvas.save();
                            this.mBlurringCanvas.scale(width, height);
                            this.mBlurringCanvas.translate(f, f2);
                            this.mDecorView.draw(this.mBlurringCanvas);
                        } catch (Exception e2) {
                            AbstractC6925S.m30751h(Utils.TAG, "Retry after hardware bitmap conversion failed: " + e2.getMessage() + ". Switching to PixelCopy fallback.");
                            performPixelCopyBlur(i, i2);
                            Trace.endSection();
                            this.mIsRendering = false;
                            Utils.sIsGlobalCapturing = false;
                            try {
                                Canvas canvas = this.mBlurringCanvas;
                                if (canvas != null && save >= 0) {
                                    canvas.restoreToCount(save);
                                }
                            } catch (Exception e3) {
                                AbstractC6925S.m30769z(Utils.TAG, "error: " + e3.getMessage());
                            }
                            return false;
                        }
                    } catch (IndexOutOfBoundsException e4) {
                        AbstractC6925S.m30769z(Utils.TAG, "View hierarchy changed during blur operation: " + e4.getMessage());
                        performPixelCopyBlur(i, i2);
                        Trace.endSection();
                        this.mIsRendering = false;
                        Utils.sIsGlobalCapturing = false;
                        try {
                            Canvas canvas2 = this.mBlurringCanvas;
                            if (canvas2 != null && save >= 0) {
                                canvas2.restoreToCount(save);
                            }
                        } catch (Exception e5) {
                            AbstractC6925S.m30769z(Utils.TAG, "error: " + e5.getMessage());
                        }
                        return false;
                    }
                    Trace.endSection();
                    this.mIsRendering = false;
                    Utils.sIsGlobalCapturing = false;
                    try {
                        Canvas canvas3 = this.mBlurringCanvas;
                        if (canvas3 != null && save >= 0) {
                            canvas3.restoreToCount(save);
                        }
                    } catch (Exception e6) {
                        AbstractC6925S.m30769z(Utils.TAG, "error: " + e6.getMessage());
                    }
                    AbstractC13263th0.m34717h("BlurViewGroup.blur");
                    try {
                        blur(this.mBitmapToBlur, this.mBlurredBitmap);
                        Trace.endSection();
                        return this.mDifferentRoot || this.mForceRedraw;
                    } finally {
                    }
                } catch (Throwable th) {
                    this.mIsRendering = false;
                    Utils.sIsGlobalCapturing = false;
                    try {
                        Canvas canvas4 = this.mBlurringCanvas;
                        if (canvas4 != null && save >= 0) {
                            canvas4.restoreToCount(save);
                        }
                    } catch (Exception e7) {
                        AbstractC6925S.m30769z(Utils.TAG, "error: " + e7.getMessage());
                    }
                    throw th;
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void release() {
        releaseBitmap();
        this.mBlur.release();
        HandlerThread handlerThread = this.mPixelCopyThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.mPixelCopyThread = null;
            this.mPixelCopyHandler = null;
        }
    }

    public void setBlurRadius(float f) {
        if (this.mBlurRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mBlurRadius = f;
        this.mDirty = true;
        this.mForceRedraw = true;
        View view = this.mHostView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void setBlurRounds(int i) {
        Blur blur = this.mBlur;
        if (blur instanceof BlurNative) {
            ((BlurNative) blur).setBlurRounds(i);
            this.mDirty = true;
            this.mForceRedraw = true;
            View view = this.mHostView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void setBottomLeftCornerRadius(float f) {
        if (this.mBottomLeftCornerRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mBottomLeftCornerRadius = f;
        this.mForceRedraw = true;
        View view = this.mHostView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void setBottomRightCornerRadius(float f) {
        if (this.mBottomRightCornerRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mBottomRightCornerRadius = f;
        this.mForceRedraw = true;
        View view = this.mHostView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void setCornerRadius(float f) {
        if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if (this.mCornerRadius == f && this.mTopLeftCornerRadius == f && this.mTopRightCornerRadius == f && this.mBottomLeftCornerRadius == f && this.mBottomRightCornerRadius == f) {
                return;
            }
            this.mCornerRadius = f;
            this.mTopLeftCornerRadius = f;
            this.mTopRightCornerRadius = f;
            this.mBottomLeftCornerRadius = f;
            this.mBottomRightCornerRadius = f;
            this.mForceRedraw = true;
            View view = this.mHostView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void setDownsampleFactor(float f) {
        if (this.mDownsampleFactor == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mDownsampleFactor = f;
        this.mDirty = true;
        this.mForceRedraw = true;
        View view = this.mHostView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void setOverlayColor(int i) {
        if (this.mOverlayColor != i) {
            this.mOverlayColor = i;
            this.mForceRedraw = true;
            View view = this.mHostView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void setTopLeftCornerRadius(float f) {
        if (this.mTopLeftCornerRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mTopLeftCornerRadius = f;
        this.mForceRedraw = true;
        View view = this.mHostView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void setTopRightCornerRadius(float f) {
        if (this.mTopRightCornerRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mTopRightCornerRadius = f;
        this.mForceRedraw = true;
        View view = this.mHostView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void updateBlurImmediately() {
        View view = this.mHostView;
        if (view != null) {
            this.mForceRedraw = true;
            this.mSkipNextPreDraw = true;
            view.invalidate();
        }
    }
}
