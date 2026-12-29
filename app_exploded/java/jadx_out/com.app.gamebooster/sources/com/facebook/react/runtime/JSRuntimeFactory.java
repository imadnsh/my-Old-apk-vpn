package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;
import p000.AbstractC10379bz0;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class JSRuntimeFactory {

    @InterfaceC7539kV
    private final HybridData mHybridData;

    static {
        SoLoader.m16276m("rninstance");
    }

    public JSRuntimeFactory(HybridData hybridData) {
        AbstractC10379bz0.m10865q(hybridData, "mHybridData");
        this.mHybridData = hybridData;
    }
}
