package com.safedk.android.analytics.brandsafety.creatives;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.C5573c;
import com.safedk.android.analytics.brandsafety.C5628o;
import com.safedk.android.analytics.brandsafety.InterfaceC5571a;
import com.safedk.android.internal.C5649b;
import com.safedk.android.utils.C5673o;
import com.safedk.android.utils.Logger;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ScreenshotHelper {

    /* renamed from: a */
    private static final String f39431a = "ScreenshotHelper";

    /* renamed from: b */
    private static final ScheduledExecutorService f39432b = Executors.newScheduledThreadPool(1);

    @TargetApi(26)
    public static class DefaultOnPixelCopyFinishedListener implements PixelCopy.OnPixelCopyFinishedListener {
        final Activity activity;
        C5573c adInfo;
        Bitmap bitmap;

        private DefaultOnPixelCopyFinishedListener(Bitmap bitmap, C5573c adInfo, Activity activity) {
            this.bitmap = bitmap;
            this.adInfo = adInfo;
            this.activity = activity;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int copyResult) {
            if (copyResult == 0 && this.adInfo != null) {
                InterfaceC5571a m25114a = SafeDK.getInstance().m25114a(this.adInfo.f39161p);
                if (m25114a != null) {
                    Logger.m26788d(ScreenshotHelper.f39431a, "PC finished - Calling ", this.adInfo.f39161p, " finder handleScreenshotCompleted");
                    m25114a.mo25306a(this.bitmap, this.adInfo);
                    return;
                }
                return;
            }
            Logger.m26788d(ScreenshotHelper.f39431a, "PC finished NOT successfully. result= ", Integer.valueOf(copyResult));
        }
    }

    @TargetApi(26)
    public static class ImprovedOnPixelCopyFinishedListener implements PixelCopy.OnPixelCopyFinishedListener {
        private static int surfaceViewCount;
        private final C5573c adInfo;
        private Bitmap bitmap;
        private final Object onPixelCopyFinishedLock;
        private final float scalingFactor;
        private final Bitmap topViewBitmap;
        private final View view;

        private ImprovedOnPixelCopyFinishedListener(Bitmap bitmap, C5573c adInfo, View view, float scalingFactor, Bitmap topViewBitmap) {
            this.onPixelCopyFinishedLock = new Object();
            this.bitmap = bitmap;
            this.adInfo = adInfo;
            this.view = view;
            this.scalingFactor = scalingFactor;
            this.topViewBitmap = topViewBitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int copyResult) {
            if (this.adInfo == null || this.bitmap == null) {
                Logger.m26788d(ScreenshotHelper.f39431a, "PC finished successfully. adInfo: ", this.adInfo, ", bitmap: ", this.bitmap);
                return;
            }
            synchronized (this.onPixelCopyFinishedLock) {
                try {
                    InterfaceC5571a m25114a = SafeDK.getInstance().m25114a(this.adInfo.f39161p);
                    if (m25114a != null) {
                        if (copyResult == 0) {
                            if (this.topViewBitmap == null) {
                                surfaceViewCount = handleSurfaceViews(this.view, this.bitmap, this.adInfo);
                            } else {
                                surfaceViewCount--;
                                ScreenshotHelper.f39432b.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.ScreenshotHelper.ImprovedOnPixelCopyFinishedListener.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ImprovedOnPixelCopyFinishedListener.this.combineSurfaceViewAndTopViewBitmaps();
                                    }
                                });
                            }
                            Logger.m26788d(ScreenshotHelper.f39431a, "PC finished successfully. surface view count: ", Integer.valueOf(surfaceViewCount), ", bitmap: ", Integer.valueOf(this.bitmap.getWidth()), "x", Integer.valueOf(this.bitmap.getHeight()));
                        } else {
                            surfaceViewCount--;
                            Logger.m26788d(ScreenshotHelper.f39431a, "PC finished NOT successfully. result= ", Integer.valueOf(copyResult), ", surface view count: ", Integer.valueOf(surfaceViewCount));
                        }
                        if (surfaceViewCount <= 0) {
                            surfaceViewCount = 0;
                            scaleBitmap();
                            Logger.m26788d(ScreenshotHelper.f39431a, "PC finished - Calling ", this.adInfo.f39161p, " finder handleScreenshotCompleted");
                            m25114a.mo25306a(this.bitmap, this.adInfo);
                        }
                    }
                } catch (Throwable th) {
                    Logger.m26788d(ScreenshotHelper.f39431a, "PC finished - throwable on request: ", th);
                }
            }
        }

        private int handleSurfaceViews(View topView, Bitmap topViewBitmap, C5573c adInfo) {
            if (!(topView instanceof ViewGroup)) {
                return 0;
            }
            ViewGroup viewGroup = (ViewGroup) topView;
            int i = 0;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof SurfaceView) {
                    Logger.m26788d(ScreenshotHelper.f39431a, "handle SV - found: ", childAt);
                    i++;
                    ScreenshotHelper.m25968a(adInfo, (SurfaceView) childAt, this.scalingFactor, topViewBitmap);
                } else if (childAt instanceof ViewGroup) {
                    i += handleSurfaceViews(childAt, topViewBitmap, adInfo);
                }
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void combineSurfaceViewAndTopViewBitmaps() {
            Logger.m26788d(ScreenshotHelper.f39431a, "process screenshot, combine bitmap (", Integer.valueOf(this.bitmap.getWidth()), "x", Integer.valueOf(this.bitmap.getHeight()), ") with bitmap (", Integer.valueOf(this.topViewBitmap.getWidth()), "x", Integer.valueOf(this.topViewBitmap.getHeight()), ")");
            Canvas canvas = new Canvas(this.topViewBitmap);
            int[] iArr = new int[2];
            this.view.getLocationInWindow(iArr);
            canvas.drawBitmap(this.bitmap, (Rect) null, new Rect(iArr[0], iArr[1], iArr[0] + this.view.getWidth(), iArr[1] + this.view.getHeight()), (Paint) null);
        }

        private void scaleBitmap() {
            Bitmap bitmap = this.topViewBitmap != null ? this.topViewBitmap : this.bitmap;
            Pair<Bitmap, Float> m25963a = ScreenshotHelper.m25963a(bitmap.getWidth(), bitmap.getHeight(), this.scalingFactor);
            this.bitmap = (Bitmap) m25963a.first;
            float floatValue = ((Float) m25963a.second).floatValue();
            Canvas canvas = new Canvas(this.bitmap);
            float f = 1.0f / floatValue;
            canvas.scale(f, f);
            canvas.drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Paint) null);
        }
    }

    /* renamed from: a */
    public static Bitmap m25962a(View view, int i, C5573c c5573c) {
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            Logger.m26788d(f39431a, "Cannot save view to bitmap! view: ", view);
            return null;
        }
        Pair<Bitmap, Float> m25965a = m25965a(view, i);
        Bitmap bitmap = (Bitmap) m25965a.first;
        float floatValue = ((Float) m25965a.second).floatValue();
        if (bitmap != null) {
            Canvas canvas = new Canvas(bitmap);
            float f = 1.0f / floatValue;
            canvas.scale(f, f);
            try {
                view.draw(canvas);
            } catch (IllegalArgumentException e) {
                if (c5573c != null) {
                    Logger.m26788d(f39431a, "take screenshot - could not draw bit map. ad has hardware rendered view: ", c5573c);
                    c5573c.m25738d("image=no,husrd");
                    return null;
                }
            }
        }
        return bitmap;
    }

    /* renamed from: a */
    public static Pair<Bitmap, Float> m25963a(float f, float f2, float f3) {
        if (f3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f /= f3;
            f2 /= f3;
            Logger.m26788d(f39431a, "create bitmap for portrait view: (", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), "), scale: ", Float.valueOf(f3));
        } else {
            Logger.m26788d(f39431a, "create bitmap: ", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), ", scale: ", Float.valueOf(1.0f));
            f3 = 1.0f;
        }
        return new Pair<>(Bitmap.createBitmap((int) f, (int) f2, Bitmap.Config.ARGB_8888), Float.valueOf(f3));
    }

    /* renamed from: a */
    public static Pair<Bitmap, Float> m25964a(float f, float f2, int i) {
        float f3 = 1.0f;
        if (i <= 0) {
            Logger.m26788d(f39431a, "create bitmap: ", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), ", scale: ", Float.valueOf(1.0f));
        } else if (f > f2) {
            float f4 = i;
            if (f > f4) {
                f3 = f / f4;
                f2 = (f2 * f4) / f;
                f = f4;
            }
            Logger.m26788d(f39431a, "create bitmap for landscape view: (", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), "), scale: ", Float.valueOf(f3));
        } else {
            float f5 = i;
            if (f2 > f5) {
                f3 = f2 / f5;
                f = (f * f5) / f2;
                f2 = f5;
            }
            Logger.m26788d(f39431a, "create bitmap for portrait view: (", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), "), scale: ", Float.valueOf(f3));
        }
        return new Pair<>(Bitmap.createBitmap((int) f, (int) f2, Bitmap.Config.ARGB_8888), Float.valueOf(f3));
    }

    /* renamed from: a */
    private static Pair<Bitmap, Float> m25965a(View view, int i) {
        Logger.m26788d(f39431a, "create bitmap of view ", view);
        return m25964a(view.getWidth(), view.getHeight(), i);
    }

    /* renamed from: a */
    public static boolean m25971a(C5573c c5573c) {
        if (Build.VERSION.SDK_INT < 26) {
            Logger.m26788d(f39431a, "canTakeScreenshotWithPixelCopy - OS API version too low: ", Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (C5649b.getInstance().isInBackground()) {
            Logger.m26788d(f39431a, "canTakeScreenshotWithPixelCopy - app is in background, skipping");
            return false;
        }
        Activity m27029a = C5673o.m27029a((C5628o) c5573c);
        if (m27029a == null && CreativeInfoManager.m25904a(c5573c.m25735c(), AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false)) {
            Logger.m26788d(f39431a, "canTakeScreenshotWithPixelCopy - ad not in an activity, skipping activity checks.");
        } else {
            if (m27029a == null || m27029a.isFinishing() || m27029a.isDestroyed()) {
                Logger.m26788d(f39431a, "canTakeScreenshotWithPixelCopy - activity is null, finishing, or destroyed, skipping");
                return false;
            }
            View peekDecorView = m27029a.getWindow() != null ? m27029a.getWindow().peekDecorView() : null;
            if (peekDecorView == null || peekDecorView.getWindowToken() == null) {
                Logger.m26788d(f39431a, "canTakeScreenshotWithPixelCopy - window has no valid surface (decor view: ", peekDecorView, "), skipping");
                return false;
            }
            if (!peekDecorView.isAttachedToWindow() || peekDecorView.getWidth() <= 0 || peekDecorView.getHeight() <= 0) {
                Logger.m26788d(f39431a, "canTakeScreenshotWithPixelCopy - decor view not attached or has no size (attached: ", Boolean.valueOf(peekDecorView.isAttachedToWindow()), ", width: ", Integer.valueOf(peekDecorView.getWidth()), ", height: ", Integer.valueOf(peekDecorView.getHeight()), "), skipping");
                return false;
            }
            if ((peekDecorView instanceof ViewGroup) && !m25970a((ViewGroup) peekDecorView)) {
                Logger.m26788d(f39431a, "canTakeScreenshotWithPixelCopy - decor view has no child views, skipping");
                return false;
            }
            if (!m25969a(peekDecorView)) {
                Logger.m26788d(f39431a, "canTakeScreenshotWithPixelCopy - window surface is not valid, skipping");
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m25970a(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() == 0) {
            return false;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0 && childAt.getWidth() > 0 && childAt.getHeight() > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m25969a(View view) {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(view, new Object[0]);
            if (invoke == null) {
                Logger.m26788d(f39431a, "isWindowSurfaceValid - ViewRootImpl is null");
                return false;
            }
            Field declaredField = invoke.getClass().getDeclaredField("mSurface");
            declaredField.setAccessible(true);
            Surface surface = (Surface) declaredField.get(invoke);
            if (surface != null && surface.isValid()) {
                return true;
            }
            Logger.m26788d(f39431a, "isWindowSurfaceValid - surface is null or invalid");
            return false;
        } catch (Throwable th) {
            Logger.m26788d(f39431a, "isWindowSurfaceValid - reflection failed: ", th.getMessage());
            return true;
        }
    }

    @TargetApi(26)
    /* renamed from: a */
    public static void m25967a(Activity activity, C5573c c5573c, View view, float f) {
        PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            Logger.m26788d(f39431a, "Cannot save view to bitmap! view: ", view);
            return;
        }
        try {
            boolean z = CreativeInfoManager.m25904a(c5573c.m25735c(), AdNetworkConfiguration.SHOULD_CAPTURE_SURFACE_VIEW_WHEN_USING_PIXELCOPY, false) && SafeDK.getInstance().m25103O();
            Bitmap bitmap = (Bitmap) m25963a(view.getWidth(), view.getHeight(), z ? -1.0f : f).first;
            if (activity != null && bitmap != null) {
                DefaultOnPixelCopyFinishedListener defaultOnPixelCopyFinishedListener = new DefaultOnPixelCopyFinishedListener(bitmap, c5573c, activity);
                if (z) {
                    Logger.m26788d(f39431a, "take screenshot using PC - support improved capturing");
                    onPixelCopyFinishedListener = new ImprovedOnPixelCopyFinishedListener(bitmap, c5573c, view, f, null);
                } else {
                    onPixelCopyFinishedListener = defaultOnPixelCopyFinishedListener;
                }
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
                Object[] objArr = new Object[8];
                objArr[0] = "take screenshot using PC - window attributes : ";
                objArr[1] = activity.getWindow() != null ? activity.getWindow().getAttributes() : "";
                objArr[2] = ", Decor View : ";
                objArr[3] = activity.getWindow() != null ? activity.getWindow().getDecorView() : "";
                objArr[4] = ", rect : ";
                objArr[5] = rect;
                objArr[6] = ", bitmap : ";
                objArr[7] = Integer.valueOf(bitmap.getHeight());
                Logger.m26788d(f39431a, objArr);
                PixelCopy.request(activity.getWindow(), rect, bitmap, onPixelCopyFinishedListener, new Handler(Looper.getMainLooper()));
                return;
            }
            Logger.m26788d(f39431a, "take screenshot using PC - activity or bitmap is null, exiting");
        } catch (Throwable th) {
            Logger.m26788d(f39431a, "take screenshot using PC - throwable on request: ", th);
        }
    }

    /* renamed from: a */
    public static void m25968a(C5573c c5573c, SurfaceView surfaceView, float f, Bitmap bitmap) {
        if (surfaceView == null || surfaceView.getWidth() <= 0 || surfaceView.getHeight() <= 0) {
            Logger.m26788d(f39431a, "Cannot save view to bitmap! view: ", surfaceView);
            return;
        }
        try {
            Bitmap bitmap2 = (Bitmap) m25965a(surfaceView, 0).first;
            if (bitmap2 != null) {
                if (m25971a(c5573c)) {
                    Logger.m26788d(f39431a, "take screenshot using PC - surface view : ", surfaceView, ", bitmap : ", Integer.valueOf(bitmap2.getHeight()));
                    PixelCopy.request(surfaceView, bitmap2, new ImprovedOnPixelCopyFinishedListener(bitmap2, c5573c, surfaceView, f, bitmap), new Handler(Looper.getMainLooper()));
                } else {
                    Logger.m26788d(f39431a, "take screenshot using PC - cannot take screenshot, exiting");
                }
            }
        } catch (Throwable th) {
            Logger.m26788d(f39431a, "take screenshot using PC - throwable on PC request: ", th);
        }
    }
}
