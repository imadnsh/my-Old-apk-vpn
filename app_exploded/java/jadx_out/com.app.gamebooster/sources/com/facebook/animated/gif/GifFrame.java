package com.facebook.animated.gif;

import android.graphics.Bitmap;
import p000.InterfaceC7679mV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class GifFrame {

    @InterfaceC7679mV
    private long mNativeContext;

    @InterfaceC7679mV
    public GifFrame(long j) {
        this.mNativeContext = j;
    }

    @InterfaceC7679mV
    private native void nativeDispose();

    @InterfaceC7679mV
    private native void nativeFinalize();

    @InterfaceC7679mV
    private native int nativeGetDisposalMode();

    @InterfaceC7679mV
    private native int nativeGetDurationMs();

    @InterfaceC7679mV
    private native int nativeGetHeight();

    @InterfaceC7679mV
    private native int nativeGetTransparentPixelColor();

    @InterfaceC7679mV
    private native int nativeGetWidth();

    @InterfaceC7679mV
    private native int nativeGetXOffset();

    @InterfaceC7679mV
    private native int nativeGetYOffset();

    @InterfaceC7679mV
    private native boolean nativeHasTransparency();

    @InterfaceC7679mV
    private native void nativeRenderFrame(int i, int i2, Bitmap bitmap);

    /* renamed from: a */
    public final void m16090a() {
        nativeDispose();
    }

    /* renamed from: b */
    public final int m16091b() {
        return nativeGetDisposalMode();
    }

    /* renamed from: c */
    public final int m16092c() {
        return nativeGetHeight();
    }

    /* renamed from: d */
    public final int m16093d() {
        return nativeGetWidth();
    }

    /* renamed from: e */
    public final int m16094e() {
        return nativeGetXOffset();
    }

    /* renamed from: f */
    public final int m16095f() {
        return nativeGetYOffset();
    }

    public final void finalize() {
        nativeFinalize();
    }

    /* renamed from: g */
    public final void m16096g(int i, int i2, Bitmap bitmap) {
        nativeRenderFrame(i, i2, bitmap);
    }
}
