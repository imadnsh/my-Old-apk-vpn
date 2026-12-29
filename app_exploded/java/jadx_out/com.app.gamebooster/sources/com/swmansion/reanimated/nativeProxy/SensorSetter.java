package com.swmansion.reanimated.nativeProxy;

import com.facebook.jni.HybridData;
import p000.InterfaceC7539kV;

@InterfaceC7539kV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class SensorSetter {

    @InterfaceC7539kV
    private final HybridData mHybridData;

    @InterfaceC7539kV
    private SensorSetter(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native void sensorSetter(float[] fArr, int i);
}
