package com.swmansion.reanimated.layoutReanimation;

import p000.ComponentCallbacks2C10185ao2;
import p000.N61;
import p000.Zv2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class ReanimatedNativeHierarchyManagerBase extends N61 {
    public ReanimatedNativeHierarchyManagerBase(ComponentCallbacks2C10185ao2 componentCallbacks2C10185ao2) {
        super(componentCallbacks2C10185ao2);
    }

    @Override // p000.N61
    public synchronized void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, Zv2 zv2) {
        try {
            super.updateLayout(i, i2, i3, i4, i5, i6, zv2);
            updateLayoutCommon(i, i2, i3, i4, i5, i6);
        } catch (Throwable th) {
            th = th;
            while (true) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }

    public abstract void updateLayoutCommon(int i, int i2, int i3, int i4, int i5, int i6);
}
