package com.unity3d.coherence;

import android.content.Context;
import p000.C1058Ps;
import p000.T41;
import p000.U51;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class CoherenceBridge {
    static {
        System.loadLibrary("unitycoherencenative");
        AbstractC5804g.f41390a = new C1058Ps(16);
        protectFromReflection(new Class[]{AbstractC5804g.class, Coherence.class, CoherenceBridge.class, T41.class, C5802e.class, U51.class});
    }

    private CoherenceBridge() {
    }

    public static native byte[] getCommonAttributes(long j, int i, int i2);

    public static native byte[] getVersions(long j);

    public static native long init(Coherence coherence, Context context, String str, int i);

    public static native boolean isInitialized(long j);

    public static native void postPlatformEvent(long j, int i, int i2, String str);

    public static native void protectFromReflection(Class<?>[] clsArr);

    public static native boolean reflectionDenied(Class<?> cls, String str);

    public static native void setExternalUserId(long j, String str);

    public static native void setLogHandler(LogHandler logHandler);

    public static native long vmCreate(long j, byte[] bArr);

    public static native void vmDrop(long j, long j2);

    public static native VmInvokeResult vmInvokeMain(long j, long j2, byte[] bArr);

    public static native String vmLastError(long j);

    public static native void warmPlugins(long j);
}
