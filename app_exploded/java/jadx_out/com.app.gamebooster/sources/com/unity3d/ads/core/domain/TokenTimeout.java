package com.unity3d.ads.core.domain;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/TokenTimeout;", "", "ms", "", "source", "Lcom/unity3d/ads/core/domain/TokenTimeoutSource;", "<init>", "(ILcom/unity3d/ads/core/domain/TokenTimeoutSource;)V", "getMs", "()I", "getSource", "()Lcom/unity3d/ads/core/domain/TokenTimeoutSource;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "toString", "", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* data */ class TokenTimeout {
    private final int ms;
    private final TokenTimeoutSource source;

    public TokenTimeout(int i, TokenTimeoutSource tokenTimeoutSource) {
        AbstractC10379bz0.m10865q(tokenTimeoutSource, "source");
        this.ms = i;
        this.source = tokenTimeoutSource;
    }

    public static /* synthetic */ TokenTimeout copy$default(TokenTimeout tokenTimeout, int i, TokenTimeoutSource tokenTimeoutSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tokenTimeout.ms;
        }
        if ((i2 & 2) != 0) {
            tokenTimeoutSource = tokenTimeout.source;
        }
        return tokenTimeout.copy(i, tokenTimeoutSource);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMs() {
        return this.ms;
    }

    /* renamed from: component2, reason: from getter */
    public final TokenTimeoutSource getSource() {
        return this.source;
    }

    public final TokenTimeout copy(int ms, TokenTimeoutSource source) {
        AbstractC10379bz0.m10865q(source, "source");
        return new TokenTimeout(ms, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenTimeout)) {
            return false;
        }
        TokenTimeout tokenTimeout = (TokenTimeout) other;
        return this.ms == tokenTimeout.ms && this.source == tokenTimeout.source;
    }

    public final int getMs() {
        return this.ms;
    }

    public final TokenTimeoutSource getSource() {
        return this.source;
    }

    public int hashCode() {
        return this.source.hashCode() + (Integer.hashCode(this.ms) * 31);
    }

    public String toString() {
        return "TokenTimeout(ms=" + this.ms + ", source=" + this.source + ')';
    }
}
