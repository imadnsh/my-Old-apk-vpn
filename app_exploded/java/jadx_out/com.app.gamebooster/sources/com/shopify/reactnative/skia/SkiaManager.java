package com.shopify.reactnative.skia;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.RuntimeExecutor;
import p000.InterfaceC7539kV;

@InterfaceC7539kV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SkiaManager {

    @InterfaceC7539kV
    private ReactContext mContext;

    @InterfaceC7539kV
    private HybridData mHybridData;

    @InterfaceC7539kV
    private PlatformContext mPlatformContext;

    @InterfaceC7539kV
    public SkiaManager(ReactContext reactContext) {
        this.mContext = reactContext;
        RuntimeExecutor runtimeExecutor = reactContext.getCatalystInstance().getRuntimeExecutor();
        this.mPlatformContext = new PlatformContext(reactContext);
        this.mHybridData = initHybrid(reactContext.getJavaScriptContextHolder().getContext(), runtimeExecutor, this.mPlatformContext);
        initializeRuntime();
    }

    private native HybridData initHybrid(long j, RuntimeExecutor runtimeExecutor, PlatformContext platformContext);

    private native void initializeRuntime();

    /* renamed from: a */
    public final void m27033a() {
        this.mHybridData.resetNative();
    }

    public native void invalidate();
}
