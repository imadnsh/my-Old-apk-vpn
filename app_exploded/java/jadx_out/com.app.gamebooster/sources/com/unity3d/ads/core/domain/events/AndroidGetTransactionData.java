package com.unity3d.ads.core.domain.events;

import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3091j;
import com.unity3d.ads.core.domain.GetByteStringId;
import com.unity3d.ads.core.extensions.TimestampExtensionsKt;
import com.unity3d.ads.core.extensions.TransactionStateExtensionsKt;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.services.store.gpbl.bridges.PurchaseBridge;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;
import p000.C12272nd2;
import p000.C12437od2;
import p000.EnumC13090sd2;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/AndroidGetTransactionData;", "Lcom/unity3d/ads/core/domain/events/GetTransactionData;", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "getByteStringId", "<init>", "(Lcom/unity3d/ads/core/domain/GetByteStringId;)V", "Lcom/unity3d/services/store/gpbl/bridges/PurchaseBridge;", "purchaseDetail", "", "productDetailJson", "Lod2;", "invoke", "(Lcom/unity3d/services/store/gpbl/bridges/PurchaseBridge;Ljava/lang/String;)Lod2;", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidGetTransactionData implements GetTransactionData {
    private final GetByteStringId getByteStringId;

    public AndroidGetTransactionData(GetByteStringId getByteStringId) {
        AbstractC10379bz0.m10865q(getByteStringId, "getByteStringId");
        this.getByteStringId = getByteStringId;
    }

    @Override // com.unity3d.ads.core.domain.events.GetTransactionData
    public C12437od2 invoke(PurchaseBridge purchaseDetail, String productDetailJson) {
        AbstractC10379bz0.m10865q(purchaseDetail, "purchaseDetail");
        AbstractC10379bz0.m10865q(productDetailJson, "productDetailJson");
        C12272nd2 m33027m = C12437od2.m33027m();
        AbstractC10379bz0.m10864p(m33027m, "newBuilder(...)");
        String obj = purchaseDetail.getOriginalJson().get(InAppPurchaseMetaData.KEY_PRODUCT_ID).toString();
        AbstractC10379bz0.m10865q(obj, "value");
        m33027m.m32770d(obj);
        AbstractC8264us invoke = this.getByteStringId.invoke();
        AbstractC10379bz0.m10865q(invoke, "value");
        m33027m.m32768b(invoke);
        Object obj2 = purchaseDetail.getOriginalJson().get("purchaseTime");
        AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Long");
        C3091j fromMillis = TimestampExtensionsKt.fromMillis(((Long) obj2).longValue());
        AbstractC10379bz0.m10865q(fromMillis, "value");
        m33027m.m32772f(fromMillis);
        String obj3 = purchaseDetail.getOriginalJson().get("orderId").toString();
        AbstractC10379bz0.m10865q(obj3, "value");
        m33027m.m32774h(obj3);
        m33027m.m32769c(productDetailJson);
        String jSONObject = purchaseDetail.getOriginalJson().toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        m33027m.m32773g(jSONObject);
        String signature = purchaseDetail.getSignature();
        AbstractC10379bz0.m10864p(signature, "getSignature(...)");
        m33027m.m32771e(signature);
        Object obj4 = purchaseDetail.getOriginalJson().get("purchaseState");
        AbstractC10379bz0.m10863o(obj4, "null cannot be cast to non-null type kotlin.Int");
        EnumC13090sd2 fromPurchaseState = TransactionStateExtensionsKt.fromPurchaseState(((Integer) obj4).intValue());
        AbstractC10379bz0.m10865q(fromPurchaseState, "value");
        m33027m.m32775i(fromPurchaseState);
        AbstractC3086e build = m33027m.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C12437od2) build;
    }
}
