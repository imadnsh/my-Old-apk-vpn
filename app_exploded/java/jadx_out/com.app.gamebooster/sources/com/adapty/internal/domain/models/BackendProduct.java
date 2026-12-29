package com.adapty.internal.domain.models;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001:\u0001#BV\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b \u0010\u0014R \u0010\u000e\u001a\u00020\r8\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\"\u0010\u0014\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m32050d2 = {"Lcom/adapty/internal/domain/models/BackendProduct;", "", "", "id", "vendorProductId", "", "paywallProductIndex", "", "timestamp", "Lcom/adapty/internal/domain/models/ProductType;", "type", "accessLevelId", "declaredProductType", "LZX;", "duration", "flowProductId", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLcom/adapty/internal/domain/models/ProductType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getVendorProductId", "I", "getPaywallProductIndex", "()I", "J", "getTimestamp", "()J", "Lcom/adapty/internal/domain/models/ProductType;", "getType", "()Lcom/adapty/internal/domain/models/ProductType;", "getAccessLevelId", "getDeclaredProductType", "getDuration-UwyO8pc", "getFlowProductId", "SubscriptionData", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BackendProduct {
    private final String accessLevelId;
    private final String declaredProductType;
    private final long duration;
    private final String flowProductId;
    private final String id;
    private final int paywallProductIndex;
    private final long timestamp;
    private final ProductType type;
    private final String vendorProductId;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;", "", "basePlanId", "", "offerId", "(Ljava/lang/String;Ljava/lang/String;)V", "getBasePlanId", "()Ljava/lang/String;", "getOfferId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class SubscriptionData {
        private final String basePlanId;
        private final String offerId;

        public SubscriptionData(String str, String str2) {
            AbstractC10379bz0.m10865q(str, "basePlanId");
            this.basePlanId = str;
            this.offerId = str2;
        }

        public final String getBasePlanId() {
            return this.basePlanId;
        }

        public final String getOfferId() {
            return this.offerId;
        }
    }

    public /* synthetic */ BackendProduct(String str, String str2, int i, long j, ProductType productType, String str3, String str4, long j2, String str5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, j, productType, str3, str4, j2, str5);
    }

    public final String getAccessLevelId() {
        return this.accessLevelId;
    }

    public final String getDeclaredProductType() {
        return this.declaredProductType;
    }

    /* renamed from: getDuration-UwyO8pc, reason: not valid java name and from getter */
    public final long getDuration() {
        return this.duration;
    }

    public final String getFlowProductId() {
        return this.flowProductId;
    }

    public final String getId() {
        return this.id;
    }

    public final int getPaywallProductIndex() {
        return this.paywallProductIndex;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final ProductType getType() {
        return this.type;
    }

    public final String getVendorProductId() {
        return this.vendorProductId;
    }

    private BackendProduct(String str, String str2, int i, long j, ProductType productType, String str3, String str4, long j2, String str5) {
        this.id = str;
        this.vendorProductId = str2;
        this.paywallProductIndex = i;
        this.timestamp = j;
        this.type = productType;
        this.accessLevelId = str3;
        this.declaredProductType = str4;
        this.duration = j2;
        this.flowProductId = str5;
    }
}
