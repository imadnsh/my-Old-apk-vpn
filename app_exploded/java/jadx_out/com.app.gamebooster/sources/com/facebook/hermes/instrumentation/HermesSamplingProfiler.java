package com.facebook.hermes.instrumentation;

import com.facebook.soloader.SoLoader;
import com.ironsource.mediationsdk.metadata.C5173a;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0087 ¢\u0006\u0004\b\u0005\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 ¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/facebook/hermes/instrumentation/HermesSamplingProfiler;", "", "LTi2;", C5173a.f36474k, "()V", "disable", "", "filename", "dumpSampledTraceToFile", "(Ljava/lang/String;)V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class HermesSamplingProfiler {
    static {
        SoLoader.m16276m("jsijniprofiler");
    }

    public static final native void disable();

    public static final native void dumpSampledTraceToFile(String filename);

    public static final native void enable();
}
