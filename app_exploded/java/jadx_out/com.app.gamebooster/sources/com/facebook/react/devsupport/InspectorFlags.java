package com.facebook.react.devsupport;

import com.facebook.soloader.SoLoader;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC7539kV;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 ¨\u0006\u0007"}, m32050d2 = {"Lcom/facebook/react/devsupport/InspectorFlags;", "", "<init>", "()V", "getFuseboxEnabled", "", "getIsProfilingBuild", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class InspectorFlags {
    static {
        new InspectorFlags();
        SoLoader.m16276m("react_devsupportjni");
    }

    private InspectorFlags() {
    }

    @InterfaceC7539kV
    public static final native boolean getFuseboxEnabled();

    @InterfaceC7539kV
    public static final native boolean getIsProfilingBuild();
}
