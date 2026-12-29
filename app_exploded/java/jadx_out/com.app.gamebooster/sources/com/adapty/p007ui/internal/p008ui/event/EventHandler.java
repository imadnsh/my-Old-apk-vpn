package com.adapty.p007ui.internal.p008ui.event;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0013J?\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001e\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/EventHandler;", "", "triggers", "", "Lcom/adapty/ui/internal/ui/event/Trigger;", "animations", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "onAnimationsFinish", "Lcom/adapty/ui/internal/ui/element/Action;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAnimations$adapty_ui_release", "()Ljava/util/List;", "getOnAnimationsFinish$adapty_ui_release", "getTriggers$adapty_ui_release", "component1", "component1$adapty_ui_release", "component2", "component2$adapty_ui_release", "component3", "component3$adapty_ui_release", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class EventHandler {
    public static final int $stable = 8;
    private final List<Animation<?>> animations;
    private final List<Action> onAnimationsFinish;
    private final List<Trigger> triggers;

    /* JADX WARN: Multi-variable type inference failed */
    public EventHandler(List<Trigger> list, List<? extends Animation<?>> list2, List<Action> list3) {
        AbstractC10379bz0.m10865q(list, "triggers");
        AbstractC10379bz0.m10865q(list2, "animations");
        this.triggers = list;
        this.animations = list2;
        this.onAnimationsFinish = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventHandler copy$default(EventHandler eventHandler, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = eventHandler.triggers;
        }
        if ((i & 2) != 0) {
            list2 = eventHandler.animations;
        }
        if ((i & 4) != 0) {
            list3 = eventHandler.onAnimationsFinish;
        }
        return eventHandler.copy(list, list2, list3);
    }

    public final List<Trigger> component1$adapty_ui_release() {
        return this.triggers;
    }

    public final List<Animation<?>> component2$adapty_ui_release() {
        return this.animations;
    }

    public final List<Action> component3$adapty_ui_release() {
        return this.onAnimationsFinish;
    }

    public final EventHandler copy(List<Trigger> triggers, List<? extends Animation<?>> animations, List<Action> onAnimationsFinish) {
        AbstractC10379bz0.m10865q(triggers, "triggers");
        AbstractC10379bz0.m10865q(animations, "animations");
        return new EventHandler(triggers, animations, onAnimationsFinish);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventHandler)) {
            return false;
        }
        EventHandler eventHandler = (EventHandler) other;
        return AbstractC10379bz0.m10859k(this.triggers, eventHandler.triggers) && AbstractC10379bz0.m10859k(this.animations, eventHandler.animations) && AbstractC10379bz0.m10859k(this.onAnimationsFinish, eventHandler.onAnimationsFinish);
    }

    public final List<Animation<?>> getAnimations$adapty_ui_release() {
        return this.animations;
    }

    public final List<Action> getOnAnimationsFinish$adapty_ui_release() {
        return this.onAnimationsFinish;
    }

    public final List<Trigger> getTriggers$adapty_ui_release() {
        return this.triggers;
    }

    public int hashCode() {
        int m34586d = AbstractC13186t92.m34586d(this.triggers.hashCode() * 31, 31, this.animations);
        List<Action> list = this.onAnimationsFinish;
        return m34586d + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "EventHandler(triggers=" + this.triggers + ", animations=" + this.animations + ", onAnimationsFinish=" + this.onAnimationsFinish + ")";
    }
}
