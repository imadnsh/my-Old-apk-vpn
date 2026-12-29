package com.swmansion.worklets;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C6638gb;
import p000.InterfaceC7539kV;
import p000.RunnableC7512k5;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AndroidUIScheduler {

    /* renamed from: a */
    public final ReactApplicationContext f41336a;

    /* renamed from: b */
    public final AtomicBoolean f41337b = new AtomicBoolean(true);

    /* renamed from: c */
    public final RunnableC7512k5 f41338c = new RunnableC7512k5(this, 4);

    @InterfaceC7539kV
    private final HybridData mHybridData = initHybrid();

    public AndroidUIScheduler(ReactApplicationContext reactApplicationContext) {
        this.f41336a = reactApplicationContext;
    }

    private native HybridData initHybrid();

    @InterfaceC7539kV
    private void scheduleTriggerOnUI() {
        UiThreadUtil.runOnUiThread(new C6638gb(this, this.f41336a.getExceptionHandler()));
    }

    public native void invalidate();

    public native void triggerUI();
}
