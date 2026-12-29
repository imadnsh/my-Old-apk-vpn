package com.adapty.internal.crossplatform.p005ui;

import com.safedk.android.utils.C5668j;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/ShowDialogArgs;", "", "id", "", C5668j.f41191c, "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;", "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;)V", "getConfiguration", "()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;", "getId", "()Ljava/lang/String;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ShowDialogArgs {
    private final AdaptyUiDialogConfig configuration;
    private final String id;

    public ShowDialogArgs(String str, AdaptyUiDialogConfig adaptyUiDialogConfig) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(adaptyUiDialogConfig, C5668j.f41191c);
        this.id = str;
        this.configuration = adaptyUiDialogConfig;
    }

    public final AdaptyUiDialogConfig getConfiguration() {
        return this.configuration;
    }

    public final String getId() {
        return this.id;
    }
}
