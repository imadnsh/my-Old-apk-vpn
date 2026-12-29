package com.facebook.common.time;

import p000.InterfaceC7679mV;
import p000.O11;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class AwakeTimeSinceBootClock implements O11 {

    @InterfaceC7679mV
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @InterfaceC7679mV
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // p000.O11, p000.M11
    @InterfaceC7679mV
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // p000.O11, p000.M11
    @InterfaceC7679mV
    public long nowNanos() {
        return System.nanoTime();
    }
}
