package com.adapty.internal.data.models.requests;

import com.adapty.internal.data.models.RestoreProductInfo;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00052\u00020\u0001:\u0002\u0005\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest;", "", "data", "Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest$Data;", "(Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest$Data;)V", "Companion", AnalyticsEventTypeAdapter.DATA, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RestoreReceiptRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JQ1("data")
    private final Data data;

    @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest;", "profileId", "", "restoreItems", "", "Lcom/adapty/internal/data/models/RestoreProductInfo;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final RestoreReceiptRequest create(String profileId, List<RestoreProductInfo> restoreItems) {
            AbstractC10379bz0.m10865q(profileId, "profileId");
            AbstractC10379bz0.m10865q(restoreItems, "restoreItems");
            return new RestoreReceiptRequest(new Data(null, new Data.Attributes(profileId, restoreItems), 1, 0 == true ? 1 : 0));
        }

        private Companion() {
        }
    }

    public RestoreReceiptRequest(Data data) {
        AbstractC10379bz0.m10865q(data, "data");
        this.data = data;
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest$Data;", "", "type", "", "attributes", "Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest$Data$Attributes;", "(Ljava/lang/String;Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest$Data$Attributes;)V", "getAttributes", "()Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest$Data$Attributes;", "getType", "()Ljava/lang/String;", "Attributes", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Data {

        @JQ1("attributes")
        private final Attributes attributes;

        @JQ1("type")
        private final String type;

        @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/RestoreReceiptRequest$Data$Attributes;", "", "profileId", "", "restoreItems", "", "Lcom/adapty/internal/data/models/RestoreProductInfo;", "(Ljava/lang/String;Ljava/util/List;)V", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Attributes {

            @JQ1(AnalyticsEventTypeAdapter.PROFILE_ID)
            private final String profileId;

            @JQ1("items")
            private final List<RestoreProductInfo> restoreItems;

            public Attributes(String str, List<RestoreProductInfo> list) {
                AbstractC10379bz0.m10865q(str, "profileId");
                AbstractC10379bz0.m10865q(list, "restoreItems");
                this.profileId = str;
                this.restoreItems = list;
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
            this((i & 1) != 0 ? "google_receipt_validation_result" : str, attributes);
        }
    }
}
