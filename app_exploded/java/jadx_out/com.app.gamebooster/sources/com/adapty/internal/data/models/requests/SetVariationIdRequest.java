package com.adapty.internal.data.models.requests;

import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/SetVariationIdRequest;", "", "data", "Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Data;", "(Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Data;)V", "getData", "()Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Data;", "Companion", AnalyticsEventTypeAdapter.DATA, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class SetVariationIdRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JQ1("data")
    private final Data data;

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/requests/SetVariationIdRequest;", "transactionId", "", "variationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final SetVariationIdRequest create(String transactionId, String variationId) {
            AbstractC10379bz0.m10865q(transactionId, "transactionId");
            AbstractC10379bz0.m10865q(variationId, "variationId");
            return new SetVariationIdRequest(new Data(null, new Data.Attributes(transactionId, variationId), 1, 0 == true ? 1 : 0));
        }

        private Companion() {
        }
    }

    public SetVariationIdRequest(Data data) {
        AbstractC10379bz0.m10865q(data, "data");
        this.data = data;
    }

    public final Data getData() {
        return this.data;
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Data;", "", "type", "", "attributes", "Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Data$Attributes;", "(Ljava/lang/String;Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Data$Attributes;)V", "getAttributes", "()Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Data$Attributes;", "getType", "()Ljava/lang/String;", "Attributes", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Data {

        @JQ1("attributes")
        private final Attributes attributes;

        @JQ1("type")
        private final String type;

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/SetVariationIdRequest$Data$Attributes;", "", "transactionId", "", "variationId", "(Ljava/lang/String;Ljava/lang/String;)V", "getTransactionId", "()Ljava/lang/String;", "getVariationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Attributes {

            @JQ1("transaction_id")
            private final String transactionId;

            @JQ1("variation_id")
            private final String variationId;

            public Attributes(String str, String str2) {
                AbstractC10379bz0.m10865q(str, "transactionId");
                AbstractC10379bz0.m10865q(str2, "variationId");
                this.transactionId = str;
                this.variationId = str2;
            }

            public final String getTransactionId() {
                return this.transactionId;
            }

            public final String getVariationId() {
                return this.variationId;
            }
        }

        public Data(String str, Attributes attributes) {
            AbstractC10379bz0.m10865q(str, "type");
            AbstractC10379bz0.m10865q(attributes, "attributes");
            this.type = str;
            this.attributes = attributes;
        }

        public final Attributes getAttributes() {
            return this.attributes;
        }

        public final String getType() {
            return this.type;
        }

        public /* synthetic */ Data(String str, Attributes attributes, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "adapty_analytics_transaction_variation_id" : str, attributes);
        }
    }
}
