package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyWebPresentation;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/OpenUrlArgs;", "", "url", "", "openIn", "Lcom/adapty/models/AdaptyWebPresentation;", "(Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V", "getOpenIn", "()Lcom/adapty/models/AdaptyWebPresentation;", "getUrl", "()Ljava/lang/String;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class OpenUrlArgs {
    private final AdaptyWebPresentation openIn;
    private final String url;

    public OpenUrlArgs(String str, AdaptyWebPresentation adaptyWebPresentation) {
        AbstractC10379bz0.m10865q(str, "url");
        this.url = str;
        this.openIn = adaptyWebPresentation;
    }

    public final AdaptyWebPresentation getOpenIn() {
        return this.openIn;
    }

    public final String getUrl() {
        return this.url;
    }
}
