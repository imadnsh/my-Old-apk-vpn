package com.adapty.internal.data.models;

import com.adapty.internal.data.serialization.extractors.NetConfigExtractor;
import com.adapty.models.AdaptyConfig;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C12994s00;
import p000.JQ1;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m32050d2 = {"Lcom/adapty/internal/data/models/NetConfig;", "", "", "", "eventsExcludedFromRecording", "eventsExcludedFromSending", "apiEndpoints", "", "expiresAt", "retryInterval", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;JJ)V", "LTi2;", "extend", "()V", "switch", "getCurrentEndpointOrNull", "()Ljava/lang/String;", "Ljava/util/List;", "getEventsExcludedFromRecording", "()Ljava/util/List;", "getEventsExcludedFromSending", "getApiEndpoints", "J", "getExpiresAt", "()J", "setExpiresAt", "(J)V", "getRetryInterval", "", "currentIndex", "I", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NetConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<Integer> SWITCHING_STATUSES = Uv2.m7484S(503, Integer.valueOf(IronSourceError.ERROR_NO_INTERNET_CONNECTION), Integer.valueOf(IronSourceError.ERROR_PLACEMENT_CAPPED), Integer.valueOf(IronSourceError.ERROR_CAPPED_PER_SESSION));

    @JQ1(NetConfigExtractor.apiEndpointsKey)
    private final List<String> apiEndpoints;
    private transient int currentIndex;

    @JQ1(NetConfigExtractor.eventsExcludedFromRecordingKey)
    private final List<String> eventsExcludedFromRecording;

    @JQ1(NetConfigExtractor.eventsExcludedFromSendingKey)
    private final List<String> eventsExcludedFromSending;

    @JQ1(NetConfigExtractor.expiresAtKey)
    private long expiresAt;

    @JQ1(NetConfigExtractor.retryIntervalKey)
    private final long retryInterval;

    @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/models/NetConfig$Companion;", "", "()V", "SWITCHING_STATUSES", "", "", "getSWITCHING_STATUSES", "()Ljava/util/List;", "createDefault", "Lcom/adapty/internal/data/models/NetConfig;", "serverCluster", "Lcom/adapty/models/AdaptyConfig$ServerCluster;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NetConfig createDefault(AdaptyConfig.ServerCluster serverCluster) {
            AbstractC10379bz0.m10865q(serverCluster, "serverCluster");
            long currentTimeMillis = System.currentTimeMillis();
            return new NetConfig(C12994s00.f56619a, Uv2.m7483R(AnalyticsEvent.SYSTEM_LOG), Uv2.m7483R(serverCluster.getBaseUrl()), currentTimeMillis, 1800000L);
        }

        public final List<Integer> getSWITCHING_STATUSES() {
            return NetConfig.SWITCHING_STATUSES;
        }

        private Companion() {
        }
    }

    public NetConfig(List<String> list, List<String> list2, List<String> list3, long j, long j2) {
        AbstractC10379bz0.m10865q(list, "eventsExcludedFromRecording");
        AbstractC10379bz0.m10865q(list2, "eventsExcludedFromSending");
        AbstractC10379bz0.m10865q(list3, "apiEndpoints");
        this.eventsExcludedFromRecording = list;
        this.eventsExcludedFromSending = list2;
        this.apiEndpoints = list3;
        this.expiresAt = j;
        this.retryInterval = j2;
    }

    public final void extend() {
        this.expiresAt += this.retryInterval;
    }

    public final List<String> getApiEndpoints() {
        return this.apiEndpoints;
    }

    public final String getCurrentEndpointOrNull() {
        return (String) AbstractC8207tz.m34798T0(this.currentIndex, this.apiEndpoints);
    }

    public final List<String> getEventsExcludedFromRecording() {
        return this.eventsExcludedFromRecording;
    }

    public final List<String> getEventsExcludedFromSending() {
        return this.eventsExcludedFromSending;
    }

    public final long getExpiresAt() {
        return this.expiresAt;
    }

    public final long getRetryInterval() {
        return this.retryInterval;
    }

    public final void setExpiresAt(long j) {
        this.expiresAt = j;
    }

    /* renamed from: switch, reason: not valid java name */
    public final void m36445switch() {
        if (this.apiEndpoints.size() > 1 && this.currentIndex < Uv2.m7475H(this.apiEndpoints)) {
            this.currentIndex++;
        }
    }
}
