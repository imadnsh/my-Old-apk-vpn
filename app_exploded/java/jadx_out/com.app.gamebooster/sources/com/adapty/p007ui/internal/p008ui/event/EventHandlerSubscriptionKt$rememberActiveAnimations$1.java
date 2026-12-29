package com.adapty.p007ui.internal.p008ui.event;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.event.DispatchedEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC10216az0;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC7854ot;
import p000.AbstractC8207tz;
import p000.C1007P5;
import p000.C12994s00;
import p000.EnumC1281TG;
import p000.GV0;
import p000.InterfaceC12085mT1;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC8986Ge0;
import p000.InterfaceC9472Pe0;
import p000.P32;
import p000.Ti2;
import p000.V31;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.event.EventHandlerSubscriptionKt$rememberActiveAnimations$1", m28806f = "EventHandlerSubscription.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_FALLBACK_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EventHandlerSubscriptionKt$rememberActiveAnimations$1 extends P32 implements Function2 {
    final /* synthetic */ V31 $active;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ EventDispatcher $dispatcher;
    final /* synthetic */ NavigationEntry $entry;
    final /* synthetic */ List<EventHandler> $handlers;
    final /* synthetic */ long $ownEpoch;
    final /* synthetic */ String $ownInstanceId;
    final /* synthetic */ Set<Long> $processedSequences;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.event.EventHandlerSubscriptionKt$rememberActiveAnimations$1$2 */
    public /* synthetic */ class C23202 implements A90, InterfaceC9472Pe0 {
        final /* synthetic */ InterfaceC1218SG $$this$LaunchedEffect;
        final /* synthetic */ V31 $active;
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ EventDispatcher $dispatcher;
        final /* synthetic */ NavigationEntry $entry;
        final /* synthetic */ List<EventHandler> $handlers;
        final /* synthetic */ long $ownEpoch;
        final /* synthetic */ String $ownInstanceId;
        final /* synthetic */ Set<Long> $processedSequences;

        public C23202(String str, long j, Set<Long> set, V31 v31, List<EventHandler> list, EventDispatcher eventDispatcher, InterfaceC1218SG interfaceC1218SG, Function1 function1, NavigationEntry navigationEntry) {
            this.$ownInstanceId = str;
            this.$ownEpoch = j;
            this.$processedSequences = set;
            this.$active = v31;
            this.$handlers = list;
            this.$dispatcher = eventDispatcher;
            this.$$this$LaunchedEffect = interfaceC1218SG;
            this.$dispatch = function1;
            this.$entry = navigationEntry;
        }

        @Override // p000.A90
        public final Object emit(DispatchedEvent dispatchedEvent, InterfaceC8489yF interfaceC8489yF) {
            Object invokeSuspend$processEvent$6 = EventHandlerSubscriptionKt$rememberActiveAnimations$1.invokeSuspend$processEvent$6(this.$ownInstanceId, this.$ownEpoch, this.$processedSequences, this.$active, this.$handlers, this.$dispatcher, this.$$this$LaunchedEffect, this.$dispatch, this.$entry, dispatchedEvent, interfaceC8489yF);
            return invokeSuspend$processEvent$6 == EnumC1281TG.f14601a ? invokeSuspend$processEvent$6 : Ti2.f14964a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof A90) && (obj instanceof InterfaceC9472Pe0)) {
                return AbstractC10379bz0.m10859k(getFunctionDelegate(), ((InterfaceC9472Pe0) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p000.InterfaceC9472Pe0
        public final InterfaceC8986Ge0 getFunctionDelegate() {
            return new C1007P5(2, 4, AbstractC10216az0.class, AbstractC7854ot.NO_RECEIVER, "processEvent", "invokeSuspend$processEvent(Ljava/lang/String;JLjava/util/Set;Landroidx/compose/runtime/MutableState;Ljava/util/List;Lcom/adapty/ui/internal/ui/event/EventDispatcher;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/ui/NavigationEntry;Lcom/adapty/ui/internal/ui/event/DispatchedEvent;)V");
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventHandlerSubscriptionKt$rememberActiveAnimations$1(EventDispatcher eventDispatcher, String str, long j, Set<Long> set, V31 v31, List<EventHandler> list, Function1 function1, NavigationEntry navigationEntry, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$dispatcher = eventDispatcher;
        this.$ownInstanceId = str;
        this.$ownEpoch = j;
        this.$processedSequences = set;
        this.$active = v31;
        this.$handlers = list;
        this.$dispatch = function1;
        this.$entry = navigationEntry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [s00] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v6 */
    private static final void invokeSuspend$processEvent(String str, long j, Set<Long> set, V31 v31, List<EventHandler> list, EventDispatcher eventDispatcher, InterfaceC1218SG interfaceC1218SG, Function1 function1, NavigationEntry navigationEntry, DispatchedEvent dispatchedEvent) {
        boolean matchesScope;
        ?? r5;
        Map<Animation.Role, Long> sequenceByRole;
        List<Animation<?>> animations;
        boolean matches;
        Long l;
        Long l2;
        AnimationPlayback animationPlayback;
        matchesScope = EventHandlerSubscriptionKt.matchesScope(dispatchedEvent, str, j);
        if (matchesScope) {
            boolean contains = set.contains(Long.valueOf(dispatchedEvent.getSequence()));
            if (contains && (animationPlayback = (AnimationPlayback) v31.getValue()) != null && animationPlayback.getEventSequence() == dispatchedEvent.getSequence()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                r5 = 0;
                r5 = 0;
                if (!it.hasNext()) {
                    break;
                }
                EventHandler eventHandler = (EventHandler) it.next();
                matches = EventHandlerSubscriptionKt.matches(eventHandler, dispatchedEvent, eventDispatcher);
                if (matches) {
                    arrayList.addAll(eventHandler.getAnimations$adapty_ui_release());
                    List<Action> onAnimationsFinish$adapty_ui_release = eventHandler.getOnAnimationsFinish$adapty_ui_release();
                    List<Action> list2 = onAnimationsFinish$adapty_ui_release;
                    if (list2 == null || list2.isEmpty() || contains) {
                        l = null;
                    } else {
                        l2 = EventHandlerSubscriptionKt.totalAnimationDurationMillis(eventHandler);
                        l = l2;
                    }
                    if (l != null) {
                        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C2321x52eadf4c(l, function1, onAnimationsFinish$adapty_ui_release, navigationEntry, null), 3);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            AnimationPlayback animationPlayback2 = (AnimationPlayback) v31.getValue();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(((Animation) it2.next()).getRole());
            }
            if (animationPlayback2 != null && (animations = animationPlayback2.getAnimations()) != null) {
                r5 = new ArrayList();
                for (Object obj : animations) {
                    if (!linkedHashSet.contains(((Animation) obj).getRole())) {
                        r5.add(obj);
                    }
                }
            }
            if (r5 == 0) {
                r5 = C12994s00.f56619a;
            }
            GV0 gv0 = new GV0();
            if (animationPlayback2 != null && (sequenceByRole = animationPlayback2.getSequenceByRole()) != null) {
                for (Map.Entry<Animation.Role, Long> entry : sequenceByRole.entrySet()) {
                    Animation.Role key = entry.getKey();
                    long longValue = entry.getValue().longValue();
                    if (!linkedHashSet.contains(key)) {
                        gv0.put(key, Long.valueOf(longValue));
                    }
                }
            }
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                gv0.put((Animation.Role) it3.next(), Long.valueOf(dispatchedEvent.getSequence()));
            }
            v31.setValue(new AnimationPlayback(AbstractC8207tz.m34810f1(arrayList, (Collection) r5), dispatchedEvent.getSequence(), gv0.m2639b()));
            set.add(Long.valueOf(dispatchedEvent.getSequence()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$processEvent$6(String str, long j, Set set, V31 v31, List list, EventDispatcher eventDispatcher, InterfaceC1218SG interfaceC1218SG, Function1 function1, NavigationEntry navigationEntry, DispatchedEvent dispatchedEvent, InterfaceC8489yF interfaceC8489yF) {
        invokeSuspend$processEvent(str, j, set, v31, list, eventDispatcher, interfaceC1218SG, function1, navigationEntry, dispatchedEvent);
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        EventHandlerSubscriptionKt$rememberActiveAnimations$1 eventHandlerSubscriptionKt$rememberActiveAnimations$1 = new EventHandlerSubscriptionKt$rememberActiveAnimations$1(this.$dispatcher, this.$ownInstanceId, this.$ownEpoch, this.$processedSequences, this.$active, this.$handlers, this.$dispatch, this.$entry, interfaceC8489yF);
        eventHandlerSubscriptionKt$rememberActiveAnimations$1.L$0 = obj;
        return eventHandlerSubscriptionKt$rememberActiveAnimations$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((EventHandlerSubscriptionKt$rememberActiveAnimations$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.L$0;
            List<DispatchedEvent.Lifecycle> lifecycleHistoryFor = this.$dispatcher.lifecycleHistoryFor(this.$ownInstanceId, this.$ownEpoch);
            String str = this.$ownInstanceId;
            long j = this.$ownEpoch;
            Set<Long> set = this.$processedSequences;
            V31 v31 = this.$active;
            List<EventHandler> list = this.$handlers;
            EventDispatcher eventDispatcher = this.$dispatcher;
            Function1 function1 = this.$dispatch;
            NavigationEntry navigationEntry = this.$entry;
            Iterator<T> it = lifecycleHistoryFor.iterator();
            while (it.hasNext()) {
                invokeSuspend$processEvent(str, j, set, v31, list, eventDispatcher, interfaceC1218SG, function1, navigationEntry, (DispatchedEvent) it.next());
            }
            InterfaceC12085mT1 events = this.$dispatcher.getEvents();
            C23202 c23202 = new C23202(this.$ownInstanceId, this.$ownEpoch, this.$processedSequences, this.$active, this.$handlers, this.$dispatcher, interfaceC1218SG, this.$dispatch, this.$entry);
            this.label = 1;
            if (events.collect(c23202, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        throw new KotlinNothingValueException();
    }
}
