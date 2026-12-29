package com.adapty.errors;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B'\b\u0000\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/errors/AdaptyError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "originalError", "", "message", "", "adaptyErrorCode", "Lcom/adapty/errors/AdaptyErrorCode;", "(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;)V", "getAdaptyErrorCode", "()Lcom/adapty/errors/AdaptyErrorCode;", "getOriginalError", "()Ljava/lang/Throwable;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AdaptyError extends Exception {
    private final AdaptyErrorCode adaptyErrorCode;
    private final Throwable originalError;

    public AdaptyError() {
        this(null, null, null, 7, null);
    }

    public final AdaptyErrorCode getAdaptyErrorCode() {
        return this.adaptyErrorCode;
    }

    public final Throwable getOriginalError() {
        return this.originalError;
    }

    public /* synthetic */ AdaptyError(Throwable th, String str, AdaptyErrorCode adaptyErrorCode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? AdaptyErrorCode.UNKNOWN : adaptyErrorCode);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyError(Throwable th, String str, AdaptyErrorCode adaptyErrorCode) {
        super(str, th);
        AbstractC10379bz0.m10865q(str, "message");
        AbstractC10379bz0.m10865q(adaptyErrorCode, "adaptyErrorCode");
        this.originalError = th;
        this.adaptyErrorCode = adaptyErrorCode;
    }
}
