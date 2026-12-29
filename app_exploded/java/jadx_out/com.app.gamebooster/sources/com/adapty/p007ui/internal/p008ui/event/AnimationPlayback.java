package com.adapty.p007ui.internal.p008ui.event;

import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\u0010\nJ\u0013\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J=\u0010\u0014\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/AnimationPlayback;", "", "animations", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "eventSequence", "", "sequenceByRole", "", "Lcom/adapty/ui/internal/ui/attributes/Animation$Role;", "(Ljava/util/List;JLjava/util/Map;)V", "getAnimations", "()Ljava/util/List;", "getEventSequence", "()J", "getSequenceByRole", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class AnimationPlayback {
    private final List<Animation<?>> animations;
    private final long eventSequence;
    private final Map<Animation.Role, Long> sequenceByRole;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimationPlayback(List<? extends Animation<?>> list, long j, Map<Animation.Role, Long> map) {
        AbstractC10379bz0.m10865q(list, "animations");
        AbstractC10379bz0.m10865q(map, "sequenceByRole");
        this.animations = list;
        this.eventSequence = j;
        this.sequenceByRole = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnimationPlayback copy$default(AnimationPlayback animationPlayback, List list, long j, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = animationPlayback.animations;
        }
        if ((i & 2) != 0) {
            j = animationPlayback.eventSequence;
        }
        if ((i & 4) != 0) {
            map = animationPlayback.sequenceByRole;
        }
        return animationPlayback.copy(list, j, map);
    }

    public final List<Animation<?>> component1() {
        return this.animations;
    }

    /* renamed from: component2, reason: from getter */
    public final long getEventSequence() {
        return this.eventSequence;
    }

    public final Map<Animation.Role, Long> component3() {
        return this.sequenceByRole;
    }

    public final AnimationPlayback copy(List<? extends Animation<?>> animations, long eventSequence, Map<Animation.Role, Long> sequenceByRole) {
        AbstractC10379bz0.m10865q(animations, "animations");
        AbstractC10379bz0.m10865q(sequenceByRole, "sequenceByRole");
        return new AnimationPlayback(animations, eventSequence, sequenceByRole);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimationPlayback)) {
            return false;
        }
        AnimationPlayback animationPlayback = (AnimationPlayback) other;
        return AbstractC10379bz0.m10859k(this.animations, animationPlayback.animations) && this.eventSequence == animationPlayback.eventSequence && AbstractC10379bz0.m10859k(this.sequenceByRole, animationPlayback.sequenceByRole);
    }

    public final List<Animation<?>> getAnimations() {
        return this.animations;
    }

    public final long getEventSequence() {
        return this.eventSequence;
    }

    public final Map<Animation.Role, Long> getSequenceByRole() {
        return this.sequenceByRole;
    }

    public int hashCode() {
        return this.sequenceByRole.hashCode() + AbstractC9327Mm1.m4799f(this.animations.hashCode() * 31, 31, this.eventSequence);
    }

    public String toString() {
        return "AnimationPlayback(animations=" + this.animations + ", eventSequence=" + this.eventSequence + ", sequenceByRole=" + this.sequenceByRole + ")";
    }
}
