package com.scottyab.rootbeer;

import p000.AbstractC13263th0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class RootBeerNative {

    /* renamed from: a */
    public static final boolean f41246a;

    static {
        try {
            System.loadLibrary("toolChecker");
            f41246a = true;
        } catch (UnsatisfiedLinkError e) {
            AbstractC13263th0.m34724p(e);
        }
    }

    public native int checkForRoot(Object[] objArr);

    public native int setLogDebugMessages(boolean z);
}
