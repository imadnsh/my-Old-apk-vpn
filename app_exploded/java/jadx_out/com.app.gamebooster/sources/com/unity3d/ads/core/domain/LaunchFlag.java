package com.unity3d.ads.core.domain;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/LaunchFlag;", "", "value", "", HandleInvocationsFromAdViewer.KEY_FLAG_MIN_SDK, "<init>", "(II)V", "getValue", "()I", "getMinSdk", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "toString", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class LaunchFlag {
    private final int minSdk;
    private final int value;

    public LaunchFlag(int i, int i2) {
        this.value = i;
        this.minSdk = i2;
    }

    public static /* synthetic */ LaunchFlag copy$default(LaunchFlag launchFlag, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = launchFlag.value;
        }
        if ((i3 & 2) != 0) {
            i2 = launchFlag.minSdk;
        }
        return launchFlag.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMinSdk() {
        return this.minSdk;
    }

    public final LaunchFlag copy(int value, int minSdk) {
        return new LaunchFlag(value, minSdk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchFlag)) {
            return false;
        }
        LaunchFlag launchFlag = (LaunchFlag) other;
        return this.value == launchFlag.value && this.minSdk == launchFlag.minSdk;
    }

    public final int getMinSdk() {
        return this.minSdk;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return Integer.hashCode(this.minSdk) + (Integer.hashCode(this.value) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LaunchFlag(value=");
        sb.append(this.value);
        sb.append(", minSdk=");
        return AbstractC8323vk.m35204o(sb, this.minSdk, ')');
    }
}
