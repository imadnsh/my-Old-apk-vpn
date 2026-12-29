package com.facebook.jni;

import com.facebook.jni.annotations.DoNotStrip;
import p000.AbstractC10075a61;

@DoNotStrip
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ThreadScopeSupport {
    static {
        AbstractC10075a61.m9192o0("fbjni");
    }

    @DoNotStrip
    private static void runStdFunction(long j) {
        runStdFunctionImpl(j);
    }

    private static native void runStdFunctionImpl(long j);
}
