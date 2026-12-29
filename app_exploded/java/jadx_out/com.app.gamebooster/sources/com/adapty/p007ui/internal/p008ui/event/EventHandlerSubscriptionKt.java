package com.adapty.p007ui.internal.p008ui.event;

import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.event.DispatchedEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC13263th0;
import p000.AbstractC9028Gz0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.InterfaceC10548d02;
import p000.InterfaceC1537XB;
import p000.V31;

@Metadata(m32049d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u001a3\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\u0010\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0010\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0013\u001a#\u0010\u0018\u001a\u00020\u000f*\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0016*\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Ld02;", "Lcom/adapty/ui/internal/ui/event/AnimationPlayback;", "rememberActiveAnimations", "(Lcom/adapty/ui/internal/ui/element/BaseProps;Lkotlin/jvm/functions/Function1;LXB;I)Ld02;", "Lcom/adapty/ui/internal/ui/event/EventHandler;", "Lcom/adapty/ui/internal/ui/event/DispatchedEvent;", "event", "Lcom/adapty/ui/internal/ui/event/EventDispatcher;", "dispatcher", "", "matches", "(Lcom/adapty/ui/internal/ui/event/EventHandler;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z", "Lcom/adapty/ui/internal/ui/event/Trigger;", "(Lcom/adapty/ui/internal/ui/event/Trigger;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Lcom/adapty/ui/internal/ui/event/EventDispatcher;)Z", "", "ownInstanceId", "", "ownEpoch", "matchesScope", "(Lcom/adapty/ui/internal/ui/event/DispatchedEvent;Ljava/lang/String;J)Z", "totalAnimationDurationMillis", "(Lcom/adapty/ui/internal/ui/event/EventHandler;)Ljava/lang/Long;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EventHandlerSubscriptionKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TriggerFilter.values().length];
            try {
                iArr[TriggerFilter.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TriggerFilter.NOT_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Animation.RepeatMode.values().length];
            try {
                iArr2[Animation.RepeatMode.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Animation.RepeatMode.PingPong.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean matches(EventHandler eventHandler, DispatchedEvent dispatchedEvent, EventDispatcher eventDispatcher) {
        List<Trigger> triggers$adapty_ui_release = eventHandler.getTriggers$adapty_ui_release();
        if ((triggers$adapty_ui_release instanceof Collection) && triggers$adapty_ui_release.isEmpty()) {
            return false;
        }
        Iterator<T> it = triggers$adapty_ui_release.iterator();
        while (it.hasNext()) {
            if (matches((Trigger) it.next(), dispatchedEvent, eventDispatcher)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean matchesScope(DispatchedEvent dispatchedEvent, String str, long j) {
        Long epoch;
        if (dispatchedEvent instanceof DispatchedEvent.Lifecycle) {
            DispatchedEvent.Lifecycle lifecycle = (DispatchedEvent.Lifecycle) dispatchedEvent;
            return AbstractC10379bz0.m10859k(lifecycle.getScreenInstanceId(), str) && lifecycle.getEpoch() == j;
        }
        if (dispatchedEvent instanceof DispatchedEvent.Custom) {
            return dispatchedEvent.getScreenInstanceId() == null || (AbstractC10379bz0.m10859k(dispatchedEvent.getScreenInstanceId(), str) && (epoch = ((DispatchedEvent.Custom) dispatchedEvent).getEpoch()) != null && epoch.longValue() == j);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final InterfaceC10548d02 rememberActiveAnimations(BaseProps baseProps, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1213850107);
        List<EventHandler> eventHandlers$adapty_ui_release = baseProps.getEventHandlers$adapty_ui_release();
        Object m29325L = c6548fC.m29325L();
        if (m29325L == C1472WB.f16785a) {
            m29325L = AbstractC11621je0.m31648I(null);
            c6548fC.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        List<EventHandler> list = eventHandlers$adapty_ui_release;
        if (list == null || list.isEmpty()) {
            c6548fC.m29367p(false);
            return v31;
        }
        EventDispatcher eventDispatcher = (EventDispatcher) c6548fC.m29357j(EventDispatcherKt.getLocalEventDispatcher());
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
        String screenInstanceId = navigationEntry.getScreenInstanceId();
        long epoch = navigationEntry.getEpoch();
        AbstractC9028Gz0.m2885j(new Object[]{eventHandlers$adapty_ui_release, eventDispatcher, screenInstanceId, Long.valueOf(epoch)}, new EventHandlerSubscriptionKt$rememberActiveAnimations$1(eventDispatcher, screenInstanceId, epoch, (Set) C90.m1072X(new Object[0], AbstractC13263th0.m34688H(C2322x3720cd25.INSTANCE, C2323x3720cd26.INSTANCE), C2324x3720cd27.INSTANCE, c6548fC, 3144, 4), v31, eventHandlers$adapty_ui_release, function1, navigationEntry, null), c6548fC);
        c6548fC.m29367p(false);
        return v31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long totalAnimationDurationMillis(EventHandler eventHandler) {
        long j;
        long j2;
        long durationMillis;
        int repeatMaxCount;
        long durationMillis2;
        int repeatMaxCount2;
        if (eventHandler.getAnimations$adapty_ui_release().isEmpty()) {
            return 0L;
        }
        List<Animation<?>> animations$adapty_ui_release = eventHandler.getAnimations$adapty_ui_release();
        if (!(animations$adapty_ui_release instanceof Collection) || !animations$adapty_ui_release.isEmpty()) {
            Iterator<T> it = animations$adapty_ui_release.iterator();
            while (it.hasNext()) {
                Animation animation = (Animation) it.next();
                if (animation.getRepeatMode() != null && animation.getRepeatMaxCount() == Integer.MAX_VALUE) {
                    return null;
                }
            }
        }
        Iterator<T> it2 = eventHandler.getAnimations$adapty_ui_release().iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Animation animation2 = (Animation) it2.next();
        long startDelayMillis = animation2.getStartDelayMillis() + animation2.getDurationMillis();
        Animation.RepeatMode repeatMode = animation2.getRepeatMode();
        int i = repeatMode == null ? -1 : WhenMappings.$EnumSwitchMapping$1[repeatMode.ordinal()];
        if (i != -1) {
            if (i == 1) {
                durationMillis2 = animation2.getDurationMillis() + animation2.getRepeatDelayMillis();
                repeatMaxCount2 = animation2.getRepeatMaxCount();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                durationMillis2 = (animation2.getDurationMillis() * 2) + animation2.getPingPongDelayMillis();
                repeatMaxCount2 = animation2.getRepeatMaxCount();
            }
            j = durationMillis2 * repeatMaxCount2;
        } else {
            j = 0;
        }
        Long valueOf = Long.valueOf(startDelayMillis + j);
        while (it2.hasNext()) {
            Animation animation3 = (Animation) it2.next();
            long startDelayMillis2 = animation3.getStartDelayMillis() + animation3.getDurationMillis();
            Animation.RepeatMode repeatMode2 = animation3.getRepeatMode();
            int i2 = repeatMode2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[repeatMode2.ordinal()];
            if (i2 != -1) {
                if (i2 == 1) {
                    durationMillis = animation3.getDurationMillis() + animation3.getRepeatDelayMillis();
                    repeatMaxCount = animation3.getRepeatMaxCount();
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    durationMillis = (animation3.getDurationMillis() * 2) + animation3.getPingPongDelayMillis();
                    repeatMaxCount = animation3.getRepeatMaxCount();
                }
                j2 = durationMillis * repeatMaxCount;
            } else {
                j2 = 0;
            }
            Long valueOf2 = Long.valueOf(startDelayMillis2 + j2);
            if (valueOf.compareTo(valueOf2) < 0) {
                valueOf = valueOf2;
            }
        }
        return valueOf;
    }

    private static final boolean matches(Trigger trigger, DispatchedEvent dispatchedEvent, EventDispatcher eventDispatcher) {
        String transitionId;
        if (!trigger.getEvents$adapty_ui_release().contains(dispatchedEvent.getEventKey())) {
            return false;
        }
        List<String> transitions$adapty_ui_release = trigger.getTransitions$adapty_ui_release();
        List<String> list = transitions$adapty_ui_release;
        if (list != null && !list.isEmpty() && ((transitionId = dispatchedEvent.getTransitionId()) == null || !transitions$adapty_ui_release.contains(transitionId))) {
            return false;
        }
        TriggerFilter filter$adapty_ui_release = trigger.getFilter$adapty_ui_release();
        if (filter$adapty_ui_release != null) {
            int fireCount = eventDispatcher.fireCount(dispatchedEvent.getScreenInstanceId(), dispatchedEvent.getEventKey());
            int i = WhenMappings.$EnumSwitchMapping$0[filter$adapty_ui_release.ordinal()];
            if (i != 1) {
                if (i == 2 && fireCount <= 1) {
                    return false;
                }
            } else if (fireCount > 1) {
                return false;
            }
        }
        return true;
    }
}
