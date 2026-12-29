package com.adapty.p007ui.internal.p008ui.event;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u000e\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/DispatchedEvent;", "", "eventKey", "", "getEventKey", "()Ljava/lang/String;", "screenInstanceId", "getScreenInstanceId", "sequence", "", "getSequence", "()J", "transitionId", "getTransitionId", "Custom", "Lifecycle", "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;", "Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface DispatchedEvent {

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ:\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\n¨\u0006\""}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;", "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;", "customId", "", "screenInstanceId", "sequence", "", "epoch", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)V", "getCustomId", "()Ljava/lang/String;", "getEpoch", "()Ljava/lang/Long;", "Ljava/lang/Long;", "eventKey", "getEventKey", "getScreenInstanceId", "getSequence", "()J", "transitionId", "getTransitionId", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;)Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Custom;", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Custom implements DispatchedEvent {
        public static final int $stable = 0;
        private final String customId;
        private final Long epoch;
        private final String screenInstanceId;
        private final long sequence;

        public Custom(String str, String str2, long j, Long l) {
            AbstractC10379bz0.m10865q(str, "customId");
            this.customId = str;
            this.screenInstanceId = str2;
            this.sequence = j;
            this.epoch = l;
        }

        public static /* synthetic */ Custom copy$default(Custom custom, String str, String str2, long j, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = custom.customId;
            }
            if ((i & 2) != 0) {
                str2 = custom.getScreenInstanceId();
            }
            if ((i & 4) != 0) {
                j = custom.getSequence();
            }
            if ((i & 8) != 0) {
                l = custom.epoch;
            }
            Long l2 = l;
            return custom.copy(str, str2, j, l2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCustomId() {
            return this.customId;
        }

        public final String component2() {
            return getScreenInstanceId();
        }

        public final long component3() {
            return getSequence();
        }

        /* renamed from: component4, reason: from getter */
        public final Long getEpoch() {
            return this.epoch;
        }

        public final Custom copy(String customId, String screenInstanceId, long sequence, Long epoch) {
            AbstractC10379bz0.m10865q(customId, "customId");
            return new Custom(customId, screenInstanceId, sequence, epoch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Custom)) {
                return false;
            }
            Custom custom = (Custom) other;
            return AbstractC10379bz0.m10859k(this.customId, custom.customId) && AbstractC10379bz0.m10859k(getScreenInstanceId(), custom.getScreenInstanceId()) && getSequence() == custom.getSequence() && AbstractC10379bz0.m10859k(this.epoch, custom.epoch);
        }

        public final String getCustomId() {
            return this.customId;
        }

        public final Long getEpoch() {
            return this.epoch;
        }

        @Override // com.adapty.p007ui.internal.p008ui.event.DispatchedEvent
        public String getEventKey() {
            return this.customId;
        }

        @Override // com.adapty.p007ui.internal.p008ui.event.DispatchedEvent
        public String getScreenInstanceId() {
            return this.screenInstanceId;
        }

        @Override // com.adapty.p007ui.internal.p008ui.event.DispatchedEvent
        public long getSequence() {
            return this.sequence;
        }

        @Override // com.adapty.p007ui.internal.p008ui.event.DispatchedEvent
        public String getTransitionId() {
            return null;
        }

        public int hashCode() {
            int hashCode = (Long.hashCode(getSequence()) + (((this.customId.hashCode() * 31) + (getScreenInstanceId() == null ? 0 : getScreenInstanceId().hashCode())) * 31)) * 31;
            Long l = this.epoch;
            return hashCode + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            String str = this.customId;
            String screenInstanceId = getScreenInstanceId();
            long sequence = getSequence();
            Long l = this.epoch;
            StringBuilder m34593k = AbstractC13186t92.m34593k("Custom(customId=", str, ", screenInstanceId=", screenInstanceId, ", sequence=");
            m34593k.append(sequence);
            m34593k.append(", epoch=");
            m34593k.append(l);
            m34593k.append(")");
            return m34593k.toString();
        }
    }

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\""}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/DispatchedEvent$Lifecycle;", "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;", "phase", "Lcom/adapty/ui/internal/ui/event/LifecyclePhase;", "screenInstanceId", "", "transitionId", "sequence", "", "epoch", "(Lcom/adapty/ui/internal/ui/event/LifecyclePhase;Ljava/lang/String;Ljava/lang/String;JJ)V", "getEpoch", "()J", "eventKey", "getEventKey", "()Ljava/lang/String;", "getPhase", "()Lcom/adapty/ui/internal/ui/event/LifecyclePhase;", "getScreenInstanceId", "getSequence", "getTransitionId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Lifecycle implements DispatchedEvent {
        public static final int $stable = 0;
        private final long epoch;
        private final LifecyclePhase phase;
        private final String screenInstanceId;
        private final long sequence;
        private final String transitionId;

        public Lifecycle(LifecyclePhase lifecyclePhase, String str, String str2, long j, long j2) {
            AbstractC10379bz0.m10865q(lifecyclePhase, "phase");
            AbstractC10379bz0.m10865q(str, "screenInstanceId");
            this.phase = lifecyclePhase;
            this.screenInstanceId = str;
            this.transitionId = str2;
            this.sequence = j;
            this.epoch = j2;
        }

        public static /* synthetic */ Lifecycle copy$default(Lifecycle lifecycle, LifecyclePhase lifecyclePhase, String str, String str2, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                lifecyclePhase = lifecycle.phase;
            }
            if ((i & 2) != 0) {
                str = lifecycle.getScreenInstanceId();
            }
            if ((i & 4) != 0) {
                str2 = lifecycle.getTransitionId();
            }
            if ((i & 8) != 0) {
                j = lifecycle.getSequence();
            }
            if ((i & 16) != 0) {
                j2 = lifecycle.epoch;
            }
            long j3 = j2;
            String str3 = str2;
            return lifecycle.copy(lifecyclePhase, str, str3, j, j3);
        }

        /* renamed from: component1, reason: from getter */
        public final LifecyclePhase getPhase() {
            return this.phase;
        }

        public final String component2() {
            return getScreenInstanceId();
        }

        public final String component3() {
            return getTransitionId();
        }

        public final long component4() {
            return getSequence();
        }

        /* renamed from: component5, reason: from getter */
        public final long getEpoch() {
            return this.epoch;
        }

        public final Lifecycle copy(LifecyclePhase phase, String screenInstanceId, String transitionId, long sequence, long epoch) {
            AbstractC10379bz0.m10865q(phase, "phase");
            AbstractC10379bz0.m10865q(screenInstanceId, "screenInstanceId");
            return new Lifecycle(phase, screenInstanceId, transitionId, sequence, epoch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lifecycle)) {
                return false;
            }
            Lifecycle lifecycle = (Lifecycle) other;
            return this.phase == lifecycle.phase && AbstractC10379bz0.m10859k(getScreenInstanceId(), lifecycle.getScreenInstanceId()) && AbstractC10379bz0.m10859k(getTransitionId(), lifecycle.getTransitionId()) && getSequence() == lifecycle.getSequence() && this.epoch == lifecycle.epoch;
        }

        public final long getEpoch() {
            return this.epoch;
        }

        @Override // com.adapty.p007ui.internal.p008ui.event.DispatchedEvent
        public String getEventKey() {
            return this.phase.getKey();
        }

        public final LifecyclePhase getPhase() {
            return this.phase;
        }

        @Override // com.adapty.p007ui.internal.p008ui.event.DispatchedEvent
        public String getScreenInstanceId() {
            return this.screenInstanceId;
        }

        @Override // com.adapty.p007ui.internal.p008ui.event.DispatchedEvent
        public long getSequence() {
            return this.sequence;
        }

        @Override // com.adapty.p007ui.internal.p008ui.event.DispatchedEvent
        public String getTransitionId() {
            return this.transitionId;
        }

        public int hashCode() {
            return Long.hashCode(this.epoch) + ((Long.hashCode(getSequence()) + ((((getScreenInstanceId().hashCode() + (this.phase.hashCode() * 31)) * 31) + (getTransitionId() == null ? 0 : getTransitionId().hashCode())) * 31)) * 31);
        }

        public String toString() {
            return "Lifecycle(phase=" + this.phase + ", screenInstanceId=" + getScreenInstanceId() + ", transitionId=" + getTransitionId() + ", sequence=" + getSequence() + ", epoch=" + this.epoch + ")";
        }
    }

    String getEventKey();

    String getScreenInstanceId();

    long getSequence();

    String getTransitionId();
}
