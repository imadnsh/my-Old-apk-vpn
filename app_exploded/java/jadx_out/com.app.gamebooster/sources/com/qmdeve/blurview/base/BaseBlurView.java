package com.qmdeve.blurview.base;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ImageView;
import com.qmdeve.blurview.Blur;
import com.qmdeve.blurview.BlurNative;
import com.qmdeve.blurview.base.BaseBlurView;
import com.qmdeve.blurview.util.Utils;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import p000.AbstractC13263th0;
import p000.PixelCopyOnPixelCopyFinishedListenerC6585fm;
import p000.RunnableC0042Ae;
import p000.RunnableC6535f;
import p000.ViewTreeObserverOnPreDrawListenerC6715hm;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class BaseBlurView extends View {
    private static final String TAG = "BaseBlurView";
    protected Bitmap mBitmapToBlur;
    protected final Blur mBlur;
    protected float mBlurRadius;
    public Bitmap mBlurredBitmap;
    protected Canvas mBlurringCanvas;
    public float mBottomLeftCornerRadius;
    public float mBottomRightCornerRadius;
    public final RectF mClipRect;
    private final Set<SurfaceView> mConfiguredSurfaceViews;
    public float mCornerRadius;
    public View mDecorView;
    public boolean mDifferentRoot;
    protected boolean mDirty;
    protected float mDownsampleFactor;
    private boolean mFirstDraw;
    private boolean mForceRedraw;
    public final Path mG3Path;
    private final Handler mHandler;
    private boolean mIsPixelCopyPending;
    protected boolean mIsRendering;
    protected int mOverlayColor;
    protected final Paint mPaint;
    private final Map<SurfaceView, Boolean> mPendingPixelCopies;
    private Handler mPixelCopyHandler;
    private HandlerThread mPixelCopyThread;
    private int mPixelCopyTraceCookie;
    public final Rect mRectDst;
    public final Rect mRectSrc;
    private final Map<SurfaceView, Bitmap> mSurfaceViewBitmaps;
    private boolean mSurfaceViewWarningLogged;
    public float mTopLeftCornerRadius;
    public float mTopRightCornerRadius;
    private boolean mUsePixelCopyFallback;
    public final ViewTreeObserver.OnPreDrawListener preDrawListener;

    public BaseBlurView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDownsampleFactor = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.mDirty = true;
        this.mPaint = new Paint(2);
        this.mRectSrc = new Rect();
        this.mRectDst = new Rect();
        this.mClipRect = new RectF();
        this.mG3Path = new Path();
        this.mSurfaceViewBitmaps = new WeakHashMap();
        this.mPendingPixelCopies = new WeakHashMap();
        this.mConfiguredSurfaceViews = Collections.newSetFromMap(new WeakHashMap());
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mFirstDraw = true;
        this.mForceRedraw = false;
        this.mSurfaceViewWarningLogged = false;
        this.mUsePixelCopyFallback = false;
        this.mIsPixelCopyPending = false;
        this.mPixelCopyTraceCookie = 0;
        this.preDrawListener = new ViewTreeObserverOnPreDrawListenerC6715hm(this, 0);
        this.mBlur = new BlurNative();
        initPixelCopyThread();
        initAttributes(context, attributeSet);
    }

    private void disableHardwareBitmapsInView(View view) {
        Bitmap bitmap;
        if (view != null) {
            try {
                if (view instanceof ImageView) {
                    ImageView imageView = (ImageView) view;
                    Drawable drawable = imageView.getDrawable();
                    if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                        Log.d("BaseBlurView", "Converting hardware bitmap in ImageView to software");
                        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                        if (copy != null) {
                            imageView.setImageBitmap(copy);
                        }
                    }
                }
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        disableHardwareBitmapsInView(viewGroup.getChildAt(i));
                    }
                }
            } catch (Exception e) {
                AbstractC6925S.m30751h("BaseBlurView", "Error disabling hardware bitmaps: " + e.getMessage());
            }
        }
    }

    private void drawLiveViews(View view, Canvas canvas) {
        if (view instanceof TextureView) {
            TextureView textureView = (TextureView) view;
            if (textureView.getVisibility() == 0 && textureView.isAvailable()) {
                int[] iArr = new int[2];
                this.mDecorView.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                textureView.getLocationOnScreen(iArr2);
                int i = iArr2[0] - iArr[0];
                int i2 = iArr2[1] - iArr[1];
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    Bitmap ensureSoftwareBitmap = ensureSoftwareBitmap(bitmap);
                    canvas.save();
                    canvas.translate(i, i2);
                    canvas.drawBitmap(ensureSoftwareBitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Paint) null);
                    canvas.restore();
                    ensureSoftwareBitmap.recycle();
                    return;
                }
                return;
            }
            return;
        }
        if (!(view instanceof SurfaceView)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    drawLiveViews(viewGroup.getChildAt(i3), canvas);
                }
                return;
            }
            return;
        }
        final SurfaceView surfaceView = (SurfaceView) view;
        if (surfaceView.getVisibility() == 0) {
            if (!this.mConfiguredSurfaceViews.contains(surfaceView)) {
                try {
                    surfaceView.setZOrderMediaOverlay(true);
                    Log.i("BaseBlurView", "Automatically configured SurfaceView with setZOrderMediaOverlay(true) for proper blur rendering");
                    this.mConfiguredSurfaceViews.add(surfaceView);
                } catch (Exception e) {
                    AbstractC6925S.m30751h("BaseBlurView", "Failed to auto-configure SurfaceView: " + e.getMessage());
                }
            }
            if (!this.mSurfaceViewWarningLogged) {
                Log.i("BaseBlurView", "SurfaceView detected and automatically configured for blur. Note: There may be a slight lag (1-2 frames) due to asynchronous PixelCopy.");
                this.mSurfaceViewWarningLogged = true;
            }
            Bitmap bitmap2 = this.mSurfaceViewBitmaps.get(surfaceView);
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                int[] iArr3 = new int[2];
                this.mDecorView.getLocationOnScreen(iArr3);
                int[] iArr4 = new int[2];
                surfaceView.getLocationOnScreen(iArr4);
                int i4 = iArr4[0] - iArr3[0];
                int i5 = iArr4[1] - iArr3[1];
                canvas.save();
                canvas.translate(i4, i5);
                canvas.drawBitmap(bitmap2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Paint) null);
                canvas.restore();
            }
            Boolean bool = Boolean.TRUE;
            if (bool.equals(this.mPendingPixelCopies.get(surfaceView)) || surfaceView.getWidth() <= 0 || surfaceView.getHeight() <= 0) {
                return;
            }
            if (surfaceView.getHolder().getSurface() == null || !surfaceView.getHolder().getSurface().isValid()) {
                postInvalidateDelayed(100L);
                return;
            }
            final Bitmap createBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
            this.mPendingPixelCopies.put(surfaceView, bool);
            try {
                Handler handler = this.mPixelCopyHandler;
                if (handler == null) {
                    handler = this.mHandler;
                }
                PixelCopy.request(surfaceView, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: gm
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i6) {
                        BaseBlurView.this.lambda$drawLiveViews$1(surfaceView, createBitmap, i6);
                    }
                }, handler);
            } catch (IllegalArgumentException e2) {
                AbstractC6925S.m30751h("BaseBlurView", "PixelCopy request failed: " + e2.getMessage() + ". Make sure surfaceView.setZOrderMediaOverlay(true) is called.");
                this.mPendingPixelCopies.put(surfaceView, Boolean.FALSE);
                createBitmap.recycle();
            }
        }
    }

    private Bitmap ensureSoftwareBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            Log.d("BaseBlurView", "Converting hardware bitmap to software bitmap for blur processing");
            try {
                return bitmap.copy(Bitmap.Config.ARGB_8888, false);
            } catch (Exception e) {
                AbstractC6925S.m30751h("BaseBlurView", "Failed to convert hardware bitmap: " + e.getMessage());
            }
        }
        return bitmap;
    }

    private Window getActivityWindow() {
        Context context = getContext();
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

    private void initPixelCopyThread() {
        HandlerThread handlerThread = new HandlerThread("BlurViewPixelCopy");
        this.mPixelCopyThread = handlerThread;
        handlerThread.start();
        this.mPixelCopyHandler = new Handler(this.mPixelCopyThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$drawLiveViews$0(SurfaceView surfaceView, int i, Bitmap bitmap) {
        this.mPendingPixelCopies.put(surfaceView, Boolean.FALSE);
        if (i == 0) {
            Bitmap put = this.mSurfaceViewBitmaps.put(surfaceView, bitmap);
            if (put != null) {
                put.recycle();
            }
            invalidate();
            return;
        }
        AbstractC6925S.m30769z("BaseBlurView", "PixelCopy failed. Result: " + i);
        if (i == 3 || i == 1 || i == 2) {
            postInvalidateDelayed(100L);
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$drawLiveViews$1(SurfaceView surfaceView, Bitmap bitmap, int i) {
        this.mHandler.post(new RunnableC6535f(i, 2, this, surfaceView, bitmap));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$4() {
        if (!isShown()) {
            return true;
        }
        if (performBlurSync()) {
            postInvalidateOnAnimation();
        }
        this.mForceRedraw = false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$performPixelCopyBlur$2(int i) {
        this.mIsPixelCopyPending = false;
        if (i != 0) {
            AbstractC6925S.m30769z("BaseBlurView", "PixelCopy fallback failed: " + i);
        } else {
            AbstractC13263th0.m34717h("BlurView.pixelCopyBlur");
            try {
                blur(this.mBitmapToBlur, this.mBlurredBitmap);
                invalidate();
            } finally {
                Trace.endSection();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performPixelCopyBlur$3(int i, int i2) {
        AbstractC13263th0.m34725r("BlurView.pixelCopyAsync", i);
        this.mHandler.post(new RunnableC0042Ae(this, i2, 3));
    }

    private boolean performBlurSync() {
        if (!isShown() || this.mDecorView == null) {
            return false;
        }
        AbstractC13263th0.m34717h("BlurView.performBlurSync");
        try {
            Bitmap bitmap = this.mBlurredBitmap;
            if (!prepare()) {
                return false;
            }
            boolean z = this.mBlurredBitmap != bitmap;
            if (this.mUsePixelCopyFallback) {
                performPixelCopyBlur();
                return z || this.mDifferentRoot || this.mForceRedraw;
            }
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.mDecorView.getLocationOnScreen(iArr);
            getLocationOnScreen(iArr2);
            int i = iArr2[0] - iArr[0];
            int i2 = iArr2[1] - iArr[1];
            this.mBitmapToBlur.eraseColor(0);
            int save = this.mBlurringCanvas.save();
            this.mIsRendering = true;
            Utils.sIsGlobalCapturing = true;
            try {
                float width = (this.mBitmapToBlur.getWidth() * 1.0f) / getWidth();
                float height = (this.mBitmapToBlur.getHeight() * 1.0f) / getHeight();
                this.mBlurringCanvas.scale(width, height);
                float f = -i;
                float f2 = -i2;
                this.mBlurringCanvas.translate(f, f2);
                AbstractC13263th0.m34717h("BlurView.captureDecorView");
                try {
                    try {
                        try {
                            this.mDecorView.draw(this.mBlurringCanvas);
                        } catch (IllegalArgumentException e) {
                            if (e.getMessage() == null || !e.getMessage().contains("Software rendering doesn't support hardware bitmaps")) {
                                throw e;
                            }
                            AbstractC6925S.m30769z("BaseBlurView", "Hardware bitmap detected during draw, converting and retrying");
                            Utils.disableHardwareBitmapsInView(this.mDecorView);
                            try {
                                this.mBlurringCanvas.restoreToCount(save);
                                save = this.mBlurringCanvas.save();
                                this.mBlurringCanvas.scale(width, height);
                                this.mBlurringCanvas.translate(f, f2);
                                this.mDecorView.draw(this.mBlurringCanvas);
                            } catch (Exception e2) {
                                AbstractC6925S.m30751h("BaseBlurView", "Retry after hardware bitmap conversion failed: " + e2.getMessage() + ". Switching to PixelCopy fallback.");
                                this.mUsePixelCopyFallback = true;
                                performPixelCopyBlur();
                                Trace.endSection();
                                this.mIsRendering = false;
                                Utils.sIsGlobalCapturing = false;
                                try {
                                    Canvas canvas = this.mBlurringCanvas;
                                    if (canvas != null && save >= 0) {
                                        canvas.restoreToCount(save);
                                    }
                                } catch (Exception e3) {
                                    AbstractC6925S.m30769z("BaseBlurView", "error: " + e3.getMessage());
                                }
                                return false;
                            }
                        }
                        AbstractC13263th0.m34717h("BlurView.compositeSpecialViews");
                        try {
                            drawLiveViews(this.mDecorView, this.mBlurringCanvas);
                            Trace.endSection();
                            this.mIsRendering = false;
                            Utils.sIsGlobalCapturing = false;
                            try {
                                Canvas canvas2 = this.mBlurringCanvas;
                                if (canvas2 != null && save >= 0) {
                                    canvas2.restoreToCount(save);
                                }
                            } catch (Exception e4) {
                                AbstractC6925S.m30769z("BaseBlurView", "error: " + e4.getMessage());
                            }
                            AbstractC13263th0.m34717h("BlurView.blur");
                            try {
                                blur(this.mBitmapToBlur, this.mBlurredBitmap);
                                Trace.endSection();
                                return z || this.mDifferentRoot || this.mForceRedraw;
                            } finally {
                            }
                        } finally {
                        }
                    } catch (IndexOutOfBoundsException e5) {
                        AbstractC6925S.m30769z("BaseBlurView", "View hierarchy changed during blur operation: " + e5.getMessage());
                        this.mUsePixelCopyFallback = true;
                        performPixelCopyBlur();
                        Trace.endSection();
                        return false;
                    }
                } finally {
                }
            } finally {
                this.mIsRendering = false;
                Utils.sIsGlobalCapturing = false;
                try {
                    Canvas canvas3 = this.mBlurringCanvas;
                    if (canvas3 != null && save >= 0) {
                        canvas3.restoreToCount(save);
                    }
                } catch (Exception e6) {
                    AbstractC6925S.m30769z("BaseBlurView", "error: " + e6.getMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void performPixelCopyBlur() {
        Window activityWindow;
        if (this.mIsPixelCopyPending || (activityWindow = getActivityWindow()) == null) {
            return;
        }
        AbstractC13263th0.m34717h("BlurView.pixelCopyRequest");
        try {
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            int i = iArr[0];
            Rect rect = new Rect(i, iArr[1], getWidth() + i, iArr[1] + getHeight());
            this.mIsPixelCopyPending = true;
            int i2 = this.mPixelCopyTraceCookie + 1;
            this.mPixelCopyTraceCookie = i2;
            AbstractC13263th0.m34716g("BlurView.pixelCopyAsync", i2);
            try {
                Handler handler = this.mPixelCopyHandler;
                if (handler == null) {
                    handler = this.mHandler;
                }
                PixelCopy.request(activityWindow, rect, this.mBitmapToBlur, new PixelCopyOnPixelCopyFinishedListenerC6585fm(this, i2, 0), handler);
            } catch (IllegalArgumentException e) {
                this.mIsPixelCopyPending = false;
                AbstractC13263th0.m34725r("BlurView.pixelCopyAsync", i2);
                AbstractC6925S.m30751h("BaseBlurView", "PixelCopy fallback exception: " + e.getMessage());
            }
        } finally {
            Trace.endSection();
        }
    }

    private void updatePath(RectF rectF) {
        Utils.roundedRectPath(rectF, this.mTopLeftCornerRadius, this.mTopRightCornerRadius, this.mBottomLeftCornerRadius, this.mBottomRightCornerRadius, this.mG3Path);
    }

    public void blur(Bitmap bitmap, Bitmap bitmap2) {
        try {
            this.mBlur.blur(Utils.ensureSoftwareBitmap(bitmap), bitmap2);
        } catch (IllegalArgumentException e) {
            if (e.getMessage() == null || !e.getMessage().contains("Software rendering doesn't support hardware bitmaps")) {
                throw e;
            }
            AbstractC6925S.m30751h("BaseBlurView", "Hardware bitmap error detected, converting and retrying");
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap copy = bitmap.copy(config, false);
            Bitmap copy2 = bitmap2.copy(config, false);
            if (copy == null || copy2 == null) {
                throw new RuntimeException("Failed to convert hardware bitmaps for blur processing", e);
            }
            this.mBlur.blur(copy, copy2);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.mIsRendering) {
            return;
        }
        if (this.mFirstDraw || this.mForceRedraw) {
            performBlurSync();
            this.mFirstDraw = false;
            this.mForceRedraw = false;
        }
        super.draw(canvas);
    }

    public void drawBlurredBitmap(Canvas canvas) {
        if (!Utils.sIsGlobalCapturing || this.mIsRendering) {
            AbstractC13263th0.m34717h("BlurView.drawResult");
            try {
                this.mRectDst.set(0, 0, getWidth(), getHeight());
                boolean hasCornerRadius = hasCornerRadius();
                if (hasCornerRadius) {
                    canvas.save();
                    this.mClipRect.set(this.mRectDst);
                    AbstractC13263th0.m34717h("BlurView.drawResult.clipPath");
                    try {
                        updatePath(this.mClipRect);
                        canvas.clipPath(this.mG3Path);
                        Trace.endSection();
                    } finally {
                    }
                }
                AbstractC13263th0.m34717h("BlurView.drawResult.bitmap");
                try {
                    Bitmap bitmap = this.mBlurredBitmap;
                    if (bitmap != null) {
                        this.mRectSrc.set(0, 0, bitmap.getWidth(), this.mBlurredBitmap.getHeight());
                        canvas.drawBitmap(this.mBlurredBitmap, this.mRectSrc, this.mRectDst, (Paint) null);
                    }
                    Trace.endSection();
                    AbstractC13263th0.m34717h("BlurView.drawResult.overlay");
                    try {
                        this.mPaint.setColor(this.mOverlayColor);
                        canvas.drawRect(this.mRectDst, this.mPaint);
                        Trace.endSection();
                        if (hasCornerRadius) {
                            canvas.restore();
                        }
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void drawPreviewBackground(Canvas canvas) {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.mOverlayColor);
        if (!hasCornerRadius()) {
            canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getWidth(), getHeight(), paint);
            return;
        }
        this.mClipRect.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getWidth(), getHeight());
        updatePath(this.mClipRect);
        canvas.drawPath(this.mG3Path, paint);
    }

    public View getActivityDecorView() {
        Context context = getContext();
        for (int i = 0; i < 4 && !(context instanceof Activity) && (context instanceof ContextWrapper); i++) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof Activity) {
            return ((Activity) context).getWindow().getDecorView();
        }
        return null;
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

    public void initAttributes(Context context, AttributeSet attributeSet) {
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return super.isInEditMode();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View activityDecorView = getActivityDecorView();
        this.mDecorView = activityDecorView;
        if (activityDecorView != null) {
            activityDecorView.getViewTreeObserver().addOnPreDrawListener(this.preDrawListener);
            this.mDifferentRoot = this.mDecorView.getRootView() != getRootView();
            this.mFirstDraw = true;
            this.mForceRedraw = true;
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        View view = this.mDecorView;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.preDrawListener);
            this.mDecorView = null;
        }
        release();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawBlurredBitmap(canvas);
    }

    public boolean prepare() {
        AbstractC13263th0.m34717h("BlurView.prepare");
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
            int width = getWidth();
            int height = getHeight();
            if (width != 0 && height != 0) {
                int max = Math.max(1, Math.round(width / f3));
                int max2 = Math.max(1, Math.round(height / f3));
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
        } catch (OutOfMemoryError unused) {
            release();
            return false;
        } finally {
            Trace.endSection();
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

    public void releaseBitmap() {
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

    public void setBlurRadius(float f) {
        if (this.mBlurRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mBlurRadius = f;
        this.mDirty = true;
        this.mForceRedraw = true;
        invalidate();
    }

    public void setBlurRounds(int i) {
        Blur blur = this.mBlur;
        if (blur instanceof BlurNative) {
            ((BlurNative) blur).setBlurRounds(i);
            this.mDirty = true;
            this.mForceRedraw = true;
            invalidate();
        }
    }

    public void setBottomLeftCornerRadius(float f) {
        if (this.mBottomLeftCornerRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mBottomLeftCornerRadius = f;
        this.mForceRedraw = true;
        invalidate();
    }

    public void setBottomRightCornerRadius(float f) {
        if (this.mBottomRightCornerRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mBottomRightCornerRadius = f;
        this.mForceRedraw = true;
        invalidate();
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
            invalidate();
        }
    }

    public void setDownsampleFactor(float f) {
        if (this.mDownsampleFactor == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mDownsampleFactor = f;
        this.mDirty = true;
        this.mForceRedraw = true;
        invalidate();
    }

    public void setOverlayColor(int i) {
        if (this.mOverlayColor != i) {
            this.mOverlayColor = i;
            this.mForceRedraw = true;
            invalidate();
        }
    }

    public void setTopLeftCornerRadius(float f) {
        if (this.mTopLeftCornerRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mTopLeftCornerRadius = f;
        this.mForceRedraw = true;
        invalidate();
    }

    public void setTopRightCornerRadius(float f) {
        if (this.mTopRightCornerRadius == f || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        this.mTopRightCornerRadius = f;
        this.mForceRedraw = true;
        invalidate();
    }
}
