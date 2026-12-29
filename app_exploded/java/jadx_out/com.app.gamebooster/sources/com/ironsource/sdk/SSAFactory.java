package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.C5053ia;
import com.ironsource.InterfaceC3355De;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SSAFactory {
    public static InterfaceC3355De getPublisherInstance(Activity activity) throws Exception {
        return C5053ia.m22031b((Context) activity);
    }

    public static InterfaceC3355De getPublisherTestInstance(Activity activity, int i) throws Exception {
        return C5053ia.m22025a(activity, i);
    }
}
