package com.google.firebase.platforminfo;

import p000.AI0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            return AI0.f141e.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
