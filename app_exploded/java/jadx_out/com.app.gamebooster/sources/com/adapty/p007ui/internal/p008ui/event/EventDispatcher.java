package com.adapty.p007ui.internal.p008ui.event;

import com.adapty.p007ui.internal.p008ui.event.DispatchedEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C12577pT1;
import p000.C12994s00;
import p000.C13034sD1;
import p000.InterfaceC12085mT1;
import p000.S31;
import p000.U51;

@Metadata(m32049d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R,\u0010&\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040%\u0012\u0004\u0012\u00020\u00180$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R2\u0010)\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120(0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/EventDispatcher;", "", "<init>", "()V", "", "screenInstanceId", "eventId", "LTi2;", "incrementFireCount", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/adapty/ui/internal/ui/event/LifecyclePhase;", "phase", "transitionId", "", "epoch", "publishLifecycle", "(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;J)V", "", "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;", "lifecycleHistoryFor", "(Ljava/lang/String;J)Ljava/util/List;", "customId", "publishCustom", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "", "fireCount", "(Ljava/lang/String;Ljava/lang/String;)I", "LS31;", "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;", "_events", "LS31;", "LmT1;", "events", "LmT1;", "getEvents", "()LmT1;", "", "Lkotlin/Pair;", "fireCounts", "Ljava/util/Map;", "", "lifecycleHistoryByScope", "sequenceCounter", "J", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EventDispatcher {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int EXTRA_BUFFER_CAPACITY = 16;

    @Deprecated
    public static final int REPLAY_SIZE = 16;
    private final S31 _events;
    private final InterfaceC12085mT1 events;
    private final Map<Pair<String, String>, Integer> fireCounts;
    private final Map<Pair<String, Long>, List<DispatchedEvent.Lifecycle>> lifecycleHistoryByScope;
    private volatile long sequenceCounter;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/EventDispatcher$Companion;", "", "()V", "EXTRA_BUFFER_CAPACITY", "", "REPLAY_SIZE", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public EventDispatcher() {
        C12577pT1 m7245d = U51.m7245d(16, 16, null, 4);
        this._events = m7245d;
        this.events = new C13034sD1(m7245d);
        this.fireCounts = new LinkedHashMap();
        this.lifecycleHistoryByScope = new LinkedHashMap();
    }

    private final void incrementFireCount(String screenInstanceId, String eventId) {
        if (screenInstanceId == null) {
            screenInstanceId = "";
        }
        Pair<String, String> pair = new Pair<>(screenInstanceId, eventId);
        Map<Pair<String, String>, Integer> map = this.fireCounts;
        Integer num = map.get(pair);
        map.put(pair, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    public final synchronized int fireCount(String screenInstanceId, String eventId) {
        Integer num;
        try {
            AbstractC10379bz0.m10865q(eventId, "eventId");
            Map<Pair<String, String>, Integer> map = this.fireCounts;
            if (screenInstanceId == null) {
                screenInstanceId = "";
            }
            num = map.get(new Pair(screenInstanceId, eventId));
        } catch (Throwable th) {
            throw th;
        }
        return num != null ? num.intValue() : 0;
    }

    public final InterfaceC12085mT1 getEvents() {
        return this.events;
    }

    public final synchronized List<DispatchedEvent.Lifecycle> lifecycleHistoryFor(String screenInstanceId, long epoch) {
        List<DispatchedEvent.Lifecycle> m34825u1;
        try {
            AbstractC10379bz0.m10865q(screenInstanceId, "screenInstanceId");
            List<DispatchedEvent.Lifecycle> list = this.lifecycleHistoryByScope.get(new Pair(screenInstanceId, Long.valueOf(epoch)));
            m34825u1 = list != null ? AbstractC8207tz.m34825u1(list) : null;
            if (m34825u1 == null) {
                m34825u1 = C12994s00.f56619a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return m34825u1;
    }

    public final synchronized void publishCustom(String customId, String screenInstanceId, Long epoch) {
        AbstractC10379bz0.m10865q(customId, "customId");
        incrementFireCount(screenInstanceId, customId);
        S31 s31 = this._events;
        long j = this.sequenceCounter;
        this.sequenceCounter = 1 + j;
        s31.mo6630b(new DispatchedEvent.Custom(customId, screenInstanceId, j, epoch));
    }

    public final synchronized void publishLifecycle(LifecyclePhase phase, String screenInstanceId, String transitionId, long epoch) {
        try {
            AbstractC10379bz0.m10865q(phase, "phase");
            AbstractC10379bz0.m10865q(screenInstanceId, "screenInstanceId");
            incrementFireCount(screenInstanceId, phase.getKey());
            long j = this.sequenceCounter;
            this.sequenceCounter = 1 + j;
            DispatchedEvent.Lifecycle lifecycle = new DispatchedEvent.Lifecycle(phase, screenInstanceId, transitionId, j, epoch);
            this._events.mo6630b(lifecycle);
            Pair<String, Long> pair = new Pair<>(screenInstanceId, Long.valueOf(epoch));
            if (phase == LifecyclePhase.DID_DISAPPEAR) {
                this.lifecycleHistoryByScope.remove(pair);
            } else {
                Map<Pair<String, Long>, List<DispatchedEvent.Lifecycle>> map = this.lifecycleHistoryByScope;
                List<DispatchedEvent.Lifecycle> list = map.get(pair);
                if (list == null) {
                    list = new ArrayList<>();
                    map.put(pair, list);
                }
                list.add(lifecycle);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
