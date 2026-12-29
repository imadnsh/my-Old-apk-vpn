package com.google.firebase.components;

import java.util.List;
import p000.C1058Ps;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface ComponentRegistrarProcessor {
    public static final ComponentRegistrarProcessor NOOP = new C1058Ps(23);

    List<Component<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}
