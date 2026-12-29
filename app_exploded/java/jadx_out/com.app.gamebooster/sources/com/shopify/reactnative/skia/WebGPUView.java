package com.shopify.reactnative.skia;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import p000.InterfaceC7539kV;
import p000.SurfaceHolderCallbackC12643pr2;
import p000.TC1;
import p000.TextureViewSurfaceTextureListenerC12806qr2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class WebGPUView extends TC1 {

    /* renamed from: a */
    public int f41251a;

    /* renamed from: b */
    public boolean f41252b;

    /* renamed from: c */
    public View f41253c;

    @InterfaceC7539kV
    private native void onSurfaceChanged(Surface surface, int i, float f, float f2);

    @InterfaceC7539kV
    private native void onSurfaceCreate(Surface surface, int i, float f, float f2);

    @InterfaceC7539kV
    private native void onViewDestroyed(int i);

    @InterfaceC7539kV
    private native void switchToOffscreenSurface(int i);

    public final void destroy() {
        onViewDestroyed(this.f41251a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.shopify", this, me);
        return super.dispatchTouchEvent(me);
    }

    /* renamed from: i */
    public final void m27034i(Surface surface) {
        float f = getResources().getDisplayMetrics().density;
        onSurfaceChanged(surface, this.f41251a, getWidth() / f, getHeight() / f);
    }

    /* renamed from: k */
    public final void m27035k(Surface surface) {
        float f = getResources().getDisplayMetrics().density;
        onSurfaceCreate(surface, this.f41251a, getWidth() / f, getHeight() / f);
    }

    /* renamed from: l */
    public final void m27036l() {
        switchToOffscreenSurface(this.f41251a);
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.f41253c;
        if (view != null) {
            view.layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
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

    public void setContextId(int i) {
        this.f41251a = i;
    }

    public void setTransparent(boolean z) {
        Context context = getContext();
        if (z != this.f41252b || this.f41253c == null) {
            View view = this.f41253c;
            if (view != null) {
                removeView(view);
            }
            this.f41252b = z;
            if (z) {
                TextureViewSurfaceTextureListenerC12806qr2 textureViewSurfaceTextureListenerC12806qr2 = new TextureViewSurfaceTextureListenerC12806qr2(context);
                textureViewSurfaceTextureListenerC12806qr2.f55821a = this;
                textureViewSurfaceTextureListenerC12806qr2.setOpaque(false);
                textureViewSurfaceTextureListenerC12806qr2.setSurfaceTextureListener(textureViewSurfaceTextureListenerC12806qr2);
                this.f41253c = textureViewSurfaceTextureListenerC12806qr2;
            } else {
                SurfaceHolderCallbackC12643pr2 surfaceHolderCallbackC12643pr2 = new SurfaceHolderCallbackC12643pr2(context);
                surfaceHolderCallbackC12643pr2.f55147a = this;
                surfaceHolderCallbackC12643pr2.getHolder().addCallback(surfaceHolderCallbackC12643pr2);
                this.f41253c = surfaceHolderCallbackC12643pr2;
            }
            addView(this.f41253c);
        }
    }
}
