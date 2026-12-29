package com.adapty.models;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/models/AdaptyWebPresentation;", "", "()V", "Companion", "ExternalBrowser", "InAppBrowser", "Lcom/adapty/models/AdaptyWebPresentation$ExternalBrowser;", "Lcom/adapty/models/AdaptyWebPresentation$InAppBrowser;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AdaptyWebPresentation {
    public static final AdaptyWebPresentation InAppBrowser = InAppBrowser.INSTANCE.create();
    public static final AdaptyWebPresentation ExternalBrowser = ExternalBrowser.INSTANCE.create();

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/models/AdaptyWebPresentation$ExternalBrowser;", "Lcom/adapty/models/AdaptyWebPresentation;", "()V", "toString", "", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ExternalBrowser extends AdaptyWebPresentation {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/models/AdaptyWebPresentation$ExternalBrowser$Companion;", "", "()V", "create", "Lcom/adapty/models/AdaptyWebPresentation$ExternalBrowser;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ExternalBrowser create() {
                return new ExternalBrowser(null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ ExternalBrowser(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public String toString() {
            return "ExternalBrowser";
        }

        private ExternalBrowser() {
            super(null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/models/AdaptyWebPresentation$InAppBrowser;", "Lcom/adapty/models/AdaptyWebPresentation;", "()V", "toString", "", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class InAppBrowser extends AdaptyWebPresentation {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/models/AdaptyWebPresentation$InAppBrowser$Companion;", "", "()V", "create", "Lcom/adapty/models/AdaptyWebPresentation$InAppBrowser;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final InAppBrowser create() {
                return new InAppBrowser(null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ InAppBrowser(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public String toString() {
            return "InAppBrowser";
        }

        private InAppBrowser() {
            super(null);
        }
    }

    public /* synthetic */ AdaptyWebPresentation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AdaptyWebPresentation() {
    }
}
