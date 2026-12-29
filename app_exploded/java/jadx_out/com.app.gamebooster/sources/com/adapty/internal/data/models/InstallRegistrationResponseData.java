package com.adapty.internal.data.models;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "", "installId", "", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "(Ljava/lang/String;Ljava/lang/String;)V", "getInstallId", "()Ljava/lang/String;", "getPayload", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class InstallRegistrationResponseData {

    @JQ1("install_id")
    private final String installId;

    @JQ1(HandleInvocationsFromAdViewer.KEY_PAYLOAD)
    private final String payload;

    public InstallRegistrationResponseData(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "installId");
        this.installId = str;
        this.payload = str2;
    }

    public final String getInstallId() {
        return this.installId;
    }

    public final String getPayload() {
        return this.payload;
    }
}
