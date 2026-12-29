package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0003\u001a\u001b\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0019\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, m32050d2 = {"Lcom/vungle/ads/AdConfig;", "", "<init>", "()V", "", "isBackButtonImmediatelyEnabled", "LTi2;", "setBackButtonImmediatelyEnabled", "(Z)V", "", "getSettings", "()I", "", "watermark", "setWatermark", "(Ljava/lang/String;)V", "getWatermark$vungle_ads_release", "()Ljava/lang/String;", "getWatermark", "c", "I", "getAdOrientation", "setAdOrientation", "(I)V", "getAdOrientation$annotations", "adOrientation", "Companion", "Orientation", "Settings", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AdConfig {
    public static final int AUTO_ROTATE = 2;
    public static final int IMMEDIATE_BACK = 2;
    public static final int LANDSCAPE = 1;
    public static final int PORTRAIT = 0;

    /* renamed from: b */
    public int f41412b;

    /* renamed from: a */
    public LinkedHashMap f41411a = new LinkedHashMap();

    /* renamed from: c, reason: from kotlin metadata */
    public int adOrientation = 2;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m32050d2 = {"Lcom/vungle/ads/AdConfig$Orientation;", "", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public @interface Orientation {
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m32050d2 = {"Lcom/vungle/ads/AdConfig$Settings;", "", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public @interface Settings {
    }

    @Orientation
    public static /* synthetic */ void getAdOrientation$annotations() {
    }

    public final int getAdOrientation() {
        return this.adOrientation;
    }

    /* renamed from: getSettings, reason: from getter */
    public final int getF41412b() {
        return this.f41412b;
    }

    public final String getWatermark$vungle_ads_release() {
        return (String) this.f41411a.get("WATERMARK");
    }

    public final void setAdOrientation(int i) {
        this.adOrientation = i;
    }

    public final void setBackButtonImmediatelyEnabled(boolean isBackButtonImmediatelyEnabled) {
        this.f41412b = isBackButtonImmediatelyEnabled ? this.f41412b | 2 : this.f41412b & (-3);
    }

    public final void setWatermark(String watermark) {
        AbstractC10379bz0.m10865q(watermark, "watermark");
        this.f41411a.put("WATERMARK", watermark);
    }
}
