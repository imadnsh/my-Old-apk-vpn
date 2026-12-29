package com.adapty.internal.data.cloud;

import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.utils.ErrorCallback;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J>\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J^\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010\u00132\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/AnalyticsManager;", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "eventRecorder", "Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;", "eventQueueDispatcher", "<init>", "(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;)V", "Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;", "customData", "Lkotlin/Function2;", "Lcom/adapty/internal/data/models/AnalyticsEvent;", "LyF;", "LTi2;", "", "onEventRegistered", "trackSystemEvent", "(Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;)V", "", C5126m4.i.f35978m0, "", "subMap", "Lcom/adapty/utils/ErrorCallback;", "completion", "trackEvent", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;)V", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "Lcom/adapty/internal/data/cloud/AnalyticsEventQueueDispatcher;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AnalyticsManager implements AnalyticsTracker {
    private final AnalyticsEventQueueDispatcher eventQueueDispatcher;
    private final AnalyticsTracker eventRecorder;

    public AnalyticsManager(AnalyticsTracker analyticsTracker, AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher) {
        AbstractC10379bz0.m10865q(analyticsTracker, "eventRecorder");
        AbstractC10379bz0.m10865q(analyticsEventQueueDispatcher, "eventQueueDispatcher");
        this.eventRecorder = analyticsTracker;
        this.eventQueueDispatcher = analyticsEventQueueDispatcher;
    }

    @Override // com.adapty.internal.data.cloud.AnalyticsTracker
    public void trackEvent(String eventName, Map<String, ? extends Object> subMap, Function2 onEventRegistered, ErrorCallback completion) {
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
        AbstractC10379bz0.m10865q(onEventRegistered, "onEventRegistered");
        this.eventRecorder.trackEvent(eventName, subMap, new AnalyticsManager$trackEvent$1(this, null), completion);
    }

    @Override // com.adapty.internal.data.cloud.AnalyticsTracker
    public void trackSystemEvent(AnalyticsEvent.CustomData customData, Function2 onEventRegistered) {
        AbstractC10379bz0.m10865q(customData, "customData");
        AbstractC10379bz0.m10865q(onEventRegistered, "onEventRegistered");
        this.eventRecorder.trackSystemEvent(customData, new AnalyticsManager$trackSystemEvent$1(this, null));
    }
}
