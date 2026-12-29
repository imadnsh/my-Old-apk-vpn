package com.adapty.internal.data.serialization.extractors;

import com.adapty.models.AdaptyConfig;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor;", "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;", "Lcom/adapty/models/AdaptyConfig$ServerCluster;", "serverCluster", "<init>", "(Lcom/adapty/models/AdaptyConfig$ServerCluster;)V", "LgC0;", "jsonObject", "LPB0;", "extractInternal", "(LgC0;)LPB0;", "jsonElement", "extract", "(LPB0;)LPB0;", "Lcom/adapty/models/AdaptyConfig$ServerCluster;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NetConfigExtractor implements ResponseDataExtractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String apiEndpointsKey = "api_endpoints";

    @Deprecated
    public static final String dataKey = "data";

    @Deprecated
    public static final long defaultExpiresIn = 3600000;

    @Deprecated
    public static final long defaultRetryInterval = 1000;

    @Deprecated
    public static final String eventBlacklistKey = "event_blacklist";

    @Deprecated
    public static final String eventsExcludedFromRecordingKey = "events_excluded_from_recording";

    @Deprecated
    public static final String eventsExcludedFromSendingKey = "events_excluded_from_sending";

    @Deprecated
    public static final String expiresAtKey = "expires_at";

    @Deprecated
    public static final String expiresInKey = "expires_in";

    @Deprecated
    public static final String retryIntervalKey = "retry_interval";
    private final AdaptyConfig.ServerCluster serverCluster;

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/NetConfigExtractor$Companion;", "", "()V", "apiEndpointsKey", "", "dataKey", "defaultExpiresIn", "", "defaultRetryInterval", "eventBlacklistKey", "eventsExcludedFromRecordingKey", "eventsExcludedFromSendingKey", "expiresAtKey", "expiresInKey", "retryIntervalKey", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptyConfig.ServerCluster.values().length];
            try {
                iArr[AdaptyConfig.ServerCluster.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NetConfigExtractor(AdaptyConfig.ServerCluster serverCluster) {
        AbstractC10379bz0.m10865q(serverCluster, "serverCluster");
        this.serverCluster = serverCluster;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0140 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final p000.PB0 extractInternal(p000.C11071gC0 r8) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.serialization.extractors.NetConfigExtractor.extractInternal(gC0):PB0");
    }

    @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
    public PB0 extract(PB0 jsonElement) {
        Object m34972o;
        Object m34972o2;
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        try {
            m34972o = jsonElement.m5557j();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        C11071gC0 c11071gC0 = (C11071gC0) m34972o;
        if (c11071gC0 != null) {
            if (!c11071gC0.f45433a.containsKey("data")) {
                return extractInternal(c11071gC0);
            }
            try {
                m34972o2 = c11071gC0.m29755v("data");
            } catch (Throwable th2) {
                m34972o2 = AbstractC13426uh0.m34972o(th2);
            }
            if (m34972o2 instanceof C11411iI1) {
                m34972o2 = null;
            }
            C11071gC0 c11071gC02 = (C11071gC0) m34972o2;
            if (c11071gC02 != null) {
                return extractInternal(c11071gC02);
            }
        }
        return null;
    }
}
