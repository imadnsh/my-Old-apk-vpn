package com.unity3d.ads.core.data.model;

import com.ironsource.C5266r2;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC8264us;
import p000.C6552fG;
import p000.C9050Hj0;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000fR\u001b\u0010%\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0014¨\u0006&"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;", "", "LHj0;", "token", "Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenType;", "tokenType", "Lcom/unity3d/ads/core/data/model/SessionTokenWait;", "sessionTokenWait", "<init>", "(LHj0;Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenType;Lcom/unity3d/ads/core/data/model/SessionTokenWait;)V", "component1", "()LHj0;", "component2", "()Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenType;", "component3", "()Lcom/unity3d/ads/core/data/model/SessionTokenWait;", "copy", "(LHj0;Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenType;Lcom/unity3d/ads/core/data/model/SessionTokenWait;)Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "LHj0;", "getToken", "Lcom/unity3d/ads/core/data/model/HeaderBiddingTokenType;", "getTokenType", "Lcom/unity3d/ads/core/data/model/SessionTokenWait;", "getSessionTokenWait", "value$delegate", "Lkotlin/Lazy;", "getValue", "value", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class HeaderBiddingTokenResult {
    private final SessionTokenWait sessionTokenWait;
    private final C9050Hj0 token;
    private final HeaderBiddingTokenType tokenType;

    /* renamed from: value$delegate, reason: from kotlin metadata */
    private final Lazy value;

    public HeaderBiddingTokenResult(C9050Hj0 c9050Hj0, HeaderBiddingTokenType headerBiddingTokenType, SessionTokenWait sessionTokenWait) {
        AbstractC10379bz0.m10865q(c9050Hj0, "token");
        AbstractC10379bz0.m10865q(headerBiddingTokenType, "tokenType");
        AbstractC10379bz0.m10865q(sessionTokenWait, "sessionTokenWait");
        this.token = c9050Hj0;
        this.tokenType = headerBiddingTokenType;
        this.sessionTokenWait = sessionTokenWait;
        this.value = AbstractC13019s81.m34078U(new C6552fG(this, 7));
    }

    public static /* synthetic */ HeaderBiddingTokenResult copy$default(HeaderBiddingTokenResult headerBiddingTokenResult, C9050Hj0 c9050Hj0, HeaderBiddingTokenType headerBiddingTokenType, SessionTokenWait sessionTokenWait, int i, Object obj) {
        if ((i & 1) != 0) {
            c9050Hj0 = headerBiddingTokenResult.token;
        }
        if ((i & 2) != 0) {
            headerBiddingTokenType = headerBiddingTokenResult.tokenType;
        }
        if ((i & 4) != 0) {
            sessionTokenWait = headerBiddingTokenResult.sessionTokenWait;
        }
        return headerBiddingTokenResult.copy(c9050Hj0, headerBiddingTokenType, sessionTokenWait);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String value_delegate$lambda$0(HeaderBiddingTokenResult headerBiddingTokenResult) {
        StringBuilder sb = new StringBuilder("2:");
        AbstractC8264us byteString = headerBiddingTokenResult.token.toByteString();
        AbstractC10379bz0.m10864p(byteString, "toByteString(...)");
        sb.append(ProtobufExtensionsKt.toBase64$default(byteString, false, 1, null));
        return sb.toString();
    }

    /* renamed from: component1, reason: from getter */
    public final C9050Hj0 getToken() {
        return this.token;
    }

    /* renamed from: component2, reason: from getter */
    public final HeaderBiddingTokenType getTokenType() {
        return this.tokenType;
    }

    /* renamed from: component3, reason: from getter */
    public final SessionTokenWait getSessionTokenWait() {
        return this.sessionTokenWait;
    }

    public final HeaderBiddingTokenResult copy(C9050Hj0 token, HeaderBiddingTokenType tokenType, SessionTokenWait sessionTokenWait) {
        AbstractC10379bz0.m10865q(token, "token");
        AbstractC10379bz0.m10865q(tokenType, "tokenType");
        AbstractC10379bz0.m10865q(sessionTokenWait, "sessionTokenWait");
        return new HeaderBiddingTokenResult(token, tokenType, sessionTokenWait);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderBiddingTokenResult)) {
            return false;
        }
        HeaderBiddingTokenResult headerBiddingTokenResult = (HeaderBiddingTokenResult) other;
        return AbstractC10379bz0.m10859k(this.token, headerBiddingTokenResult.token) && this.tokenType == headerBiddingTokenResult.tokenType && this.sessionTokenWait == headerBiddingTokenResult.sessionTokenWait;
    }

    public final SessionTokenWait getSessionTokenWait() {
        return this.sessionTokenWait;
    }

    public final C9050Hj0 getToken() {
        return this.token;
    }

    public final HeaderBiddingTokenType getTokenType() {
        return this.tokenType;
    }

    public final String getValue() {
        return (String) this.value.getValue();
    }

    public int hashCode() {
        return this.sessionTokenWait.hashCode() + ((this.tokenType.hashCode() + (this.token.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "HeaderBiddingTokenResult(token=" + this.token + ", tokenType=" + this.tokenType + ", sessionTokenWait=" + this.sessionTokenWait + ')';
    }
}
