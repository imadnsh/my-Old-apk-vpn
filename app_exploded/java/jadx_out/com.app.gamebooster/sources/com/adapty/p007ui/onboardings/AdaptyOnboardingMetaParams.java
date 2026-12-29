package com.adapty.p007ui.onboardings;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/onboardings/AdaptyOnboardingMetaParams;", "", "onboardingId", "", "screenClientId", "screenIndex", "", "totalScreens", "(Ljava/lang/String;Ljava/lang/String;II)V", "isLastScreen", "", "()Z", "getOnboardingId", "()Ljava/lang/String;", "getScreenClientId", "getScreenIndex", "()I", "getTotalScreens", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdaptyOnboardingMetaParams {
    public static final int $stable = 0;
    private final String onboardingId;
    private final String screenClientId;
    private final int screenIndex;
    private final int totalScreens;

    public AdaptyOnboardingMetaParams(String str, String str2, int i, int i2) {
        AbstractC10379bz0.m10865q(str, "onboardingId");
        AbstractC10379bz0.m10865q(str2, "screenClientId");
        this.onboardingId = str;
        this.screenClientId = str2;
        this.screenIndex = i;
        this.totalScreens = i2;
    }

    public final String getOnboardingId() {
        return this.onboardingId;
    }

    public final String getScreenClientId() {
        return this.screenClientId;
    }

    public final int getScreenIndex() {
        return this.screenIndex;
    }

    public final int getTotalScreens() {
        return this.totalScreens;
    }

    public final boolean isLastScreen() {
        return this.totalScreens - this.screenIndex == 1;
    }

    public String toString() {
        String str = this.onboardingId;
        String str2 = this.screenClientId;
        int i = this.screenIndex;
        int i2 = this.totalScreens;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AdaptyOnboardingMetaParams(onboardingId='", str, "', screenClientId='", str2, "', screenIndex=");
        m34593k.append(i);
        m34593k.append(", totalScreens=");
        m34593k.append(i2);
        m34593k.append(")");
        return m34593k.toString();
    }
}
