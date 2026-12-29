package com.shopify.reactnative.skia;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.jni.HybridData;
import com.facebook.jni.annotations.DoNotStrip;
import com.unity3d.services.UnityAdsConstants;
import p000.CV1;
import p000.GV1;
import p000.S92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class SkiaPictureView extends CV1 {

    /* renamed from: c */
    public final Paint f41249c;

    /* renamed from: d */
    public boolean f41250d;

    @DoNotStrip
    private HybridData mHybridData;

    public SkiaPictureView(S92 s92) {
        super(s92);
        this.f1951b = false;
        GV1 gv1 = new GV1(s92, this);
        this.f1950a = gv1;
        addView(gv1);
        this.f41249c = new Paint();
        this.f41250d = false;
        this.mHybridData = initHybrid(((RNSkiaModule) s92.getNativeModule(RNSkiaModule.class)).getSkiaManager());
    }

    private native HybridData initHybrid(SkiaManager skiaManager);

    public final void finalize() {
        super.finalize();
        this.mHybridData.resetNative();
    }

    public native int[] getBitmap(int i, int i2);

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int[] bitmap;
        super.onDraw(canvas);
        if (this.f41250d) {
            int width = getWidth();
            int height = getHeight();
            if (width <= 0 || height <= 0 || (bitmap = getBitmap(width, height)) == null || bitmap.length != width * height) {
                return;
            }
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, width, height, Bitmap.Config.ARGB_8888);
            Paint paint = this.f41249c;
            paint.setFilterBitmap(true);
            canvas.drawBitmap(createBitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p000.TC1, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // p000.CV1
    public native void registerView(int i);

    public void setAndroidWarmup(boolean z) {
        this.f41250d = z;
        setWillNotDraw(!z);
    }

    public native void setBgColor(int i);

    @Override // p000.CV1
    public native void setDebugMode(boolean z);

    public native void surfaceAvailable(Object obj, int i, int i2, boolean z, boolean z2);

    @Override // p000.CV1
    public native void surfaceDestroyed();

    public native void surfaceSizeChanged(Object obj, int i, int i2, boolean z, boolean z2);

    @Override // p000.CV1
    public native void unregisterView();
}
