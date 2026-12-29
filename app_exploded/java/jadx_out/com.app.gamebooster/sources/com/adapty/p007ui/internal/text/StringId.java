package com.adapty.p007ui.internal.text;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.utils.StringSource;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringId;", "", "()V", "Product", "Str", "Lcom/adapty/ui/internal/text/StringId$Product;", "Lcom/adapty/ui/internal/text/StringId$Str;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class StringId {
    public static final int $stable = 0;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringId$Product;", "Lcom/adapty/ui/internal/text/StringId;", "productIdSource", "Lcom/adapty/ui/internal/utils/StringSource;", "suffix", "", "(Lcom/adapty/ui/internal/utils/StringSource;Ljava/lang/String;)V", "getProductIdSource$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/StringSource;", "getSuffix$adapty_ui_release", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Product extends StringId {
        public static final int $stable = 0;
        private final StringSource productIdSource;
        private final String suffix;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Product(StringSource stringSource, String str) {
            super(null);
            AbstractC10379bz0.m10865q(stringSource, "productIdSource");
            this.productIdSource = stringSource;
            this.suffix = str;
        }

        /* renamed from: getProductIdSource$adapty_ui_release, reason: from getter */
        public final StringSource getProductIdSource() {
            return this.productIdSource;
        }

        /* renamed from: getSuffix$adapty_ui_release, reason: from getter */
        public final String getSuffix() {
            return this.suffix;
        }
    }

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/internal/text/StringId$Str;", "Lcom/adapty/ui/internal/text/StringId;", "source", "Lcom/adapty/ui/internal/utils/StringSource;", "tagValues", "", "", "Lcom/adapty/ui/internal/text/TagValueSource;", "(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Map;)V", "getSource$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/StringSource;", "getTagValues$adapty_ui_release", "()Ljava/util/Map;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Str extends StringId {
        public static final int $stable = 8;
        private final StringSource source;
        private final Map<String, TagValueSource> tagValues;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Str(StringSource stringSource, Map<String, ? extends TagValueSource> map) {
            super(null);
            AbstractC10379bz0.m10865q(stringSource, "source");
            this.source = stringSource;
            this.tagValues = map;
        }

        /* renamed from: getSource$adapty_ui_release, reason: from getter */
        public final StringSource getSource() {
            return this.source;
        }

        public final Map<String, TagValueSource> getTagValues$adapty_ui_release() {
            return this.tagValues;
        }
    }

    public /* synthetic */ StringId(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private StringId() {
    }
}
