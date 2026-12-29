package com.adapty.p007ui.internal.p008ui.event;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0002\b\u0011J\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0013J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/Trigger;", "", "events", "", "", "filter", "Lcom/adapty/ui/internal/ui/event/TriggerFilter;", "transitions", "(Ljava/util/List;Lcom/adapty/ui/internal/ui/event/TriggerFilter;Ljava/util/List;)V", "getEvents$adapty_ui_release", "()Ljava/util/List;", "getFilter$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/event/TriggerFilter;", "getTransitions$adapty_ui_release", "component1", "component1$adapty_ui_release", "component2", "component2$adapty_ui_release", "component3", "component3$adapty_ui_release", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* data */ class Trigger {
    public static final int $stable = 8;
    private final List<String> events;
    private final TriggerFilter filter;
    private final List<String> transitions;

    public Trigger(List<String> list, TriggerFilter triggerFilter, List<String> list2) {
        AbstractC10379bz0.m10865q(list, "events");
        this.events = list;
        this.filter = triggerFilter;
        this.transitions = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Trigger copy$default(Trigger trigger, List list, TriggerFilter triggerFilter, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = trigger.events;
        }
        if ((i & 2) != 0) {
            triggerFilter = trigger.filter;
        }
        if ((i & 4) != 0) {
            list2 = trigger.transitions;
        }
        return trigger.copy(list, triggerFilter, list2);
    }

    public final List<String> component1$adapty_ui_release() {
        return this.events;
    }

    /* renamed from: component2$adapty_ui_release, reason: from getter */
    public final TriggerFilter getFilter() {
        return this.filter;
    }

    public final List<String> component3$adapty_ui_release() {
        return this.transitions;
    }

    public final Trigger copy(List<String> events, TriggerFilter filter, List<String> transitions) {
        AbstractC10379bz0.m10865q(events, "events");
        return new Trigger(events, filter, transitions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Trigger)) {
            return false;
        }
        Trigger trigger = (Trigger) other;
        return AbstractC10379bz0.m10859k(this.events, trigger.events) && this.filter == trigger.filter && AbstractC10379bz0.m10859k(this.transitions, trigger.transitions);
    }

    public final List<String> getEvents$adapty_ui_release() {
        return this.events;
    }

    public final TriggerFilter getFilter$adapty_ui_release() {
        return this.filter;
    }

    public final List<String> getTransitions$adapty_ui_release() {
        return this.transitions;
    }

    public int hashCode() {
        int hashCode = this.events.hashCode() * 31;
        TriggerFilter triggerFilter = this.filter;
        int hashCode2 = (hashCode + (triggerFilter == null ? 0 : triggerFilter.hashCode())) * 31;
        List<String> list = this.transitions;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "Trigger(events=" + this.events + ", filter=" + this.filter + ", transitions=" + this.transitions + ")";
    }
}
