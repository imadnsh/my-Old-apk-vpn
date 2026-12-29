package com.adapty.p007ui.onboardings.actions;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingSelectParams;", "", "id", "", "value", "label", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "getValue", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyOnboardingSelectParams {
    public static final int $stable = 0;
    private final String id;
    private final String label;
    private final String value;

    public AdaptyOnboardingSelectParams(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(str2, "value");
        AbstractC10379bz0.m10865q(str3, "label");
        this.id = str;
        this.value = str2;
        this.label = str3;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getValue() {
        return this.value;
    }

    public String toString() {
        return AbstractC0804Lz.m4595l(this.label, "')", AbstractC13186t92.m34593k("AdaptyOnboardingSelectParams(id='", this.id, "', value='", this.value, "', label='"));
    }
}
