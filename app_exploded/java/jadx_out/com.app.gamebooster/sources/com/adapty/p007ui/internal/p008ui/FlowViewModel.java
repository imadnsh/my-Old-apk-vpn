package com.adapty.p007ui.internal.p008ui;

import android.os.Looper;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.listeners.ContextAwareEventListener;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.event.EventDispatcher;
import com.adapty.p007ui.internal.script.ActionHandler;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.store.ConfigState;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.EffectHandler;
import com.adapty.p007ui.internal.store.FlowReducerKt;
import com.adapty.p007ui.internal.store.FlowRuntimeState;
import com.adapty.p007ui.internal.store.FlowState;
import com.adapty.p007ui.internal.store.FlowStateFactoryKt;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.store.NavigationState;
import com.adapty.p007ui.internal.store.UiState;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.adapty.p007ui.internal.text.TextResolver;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC12305no2;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.RunnableC1614YN;
import p000.Ti2;
import p000.V31;

@Metadata(m32049d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%J#\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0004\b+\u0010,J_\u00106\u001a\u0004\u0018\u00010*2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020.0-2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002000-2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002020-H\u0001¢\u0006\u0004\b4\u00105R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<R(\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001f\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010GR\"\u0010L\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010:\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010S\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR(\u0010Z\u001a\u0004\u0018\u00010\u00132\b\u0010Y\u001a\u0004\u0018\u00010\u00138\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010_\u001a\u00020^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0013\u0010h\u001a\u0004\u0018\u00010J8F¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0011\u0010i\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bi\u0010N¨\u0006j"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/FlowViewModel;", "Lno2;", "", "flowKey", "", "isObserverMode", "Lcom/adapty/ui/internal/text/TextResolver;", "textResolver", "Lcom/adapty/ui/internal/script/StateHandler;", "stateHandler", "<init>", "(Ljava/lang/String;ZLcom/adapty/ui/internal/text/TextResolver;Lcom/adapty/ui/internal/script/StateHandler;)V", "Lcom/adapty/ui/internal/store/Effect;", "effect", "LTi2;", "handleEffect", "(Lcom/adapty/ui/internal/store/Effect;)V", "onCleared", "()V", "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setContextAwareListener", "(Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;)V", "Lcom/adapty/ui/internal/store/Message;", "message", "dispatch", "(Lcom/adapty/ui/internal/store/Message;)V", "Lcom/adapty/ui/internal/ui/UserArgs;", "newData", "setNewData", "(Lcom/adapty/ui/internal/ui/UserArgs;)V", "Lcom/adapty/ui/internal/script/ActionHandler;", "handler", "setActionHandler", "(Lcom/adapty/ui/internal/script/ActionHandler;)V", "Lcom/adapty/ui/internal/script/StateAccessor;", "resolveState", "(LXB;I)Lcom/adapty/ui/internal/script/StateAccessor;", "Lcom/adapty/ui/internal/text/StringId;", "stringId", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "textAttrs", "Lcom/adapty/ui/internal/text/StringWrapper;", "resolveText", "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "texts", "Lcom/adapty/models/AdaptyPaywallProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", ViewConfigurationMapper.ASSETS, "resolveTextWith$adapty_ui_release", "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;", "resolveTextWith", "Ljava/lang/String;", "getFlowKey", "()Ljava/lang/String;", "Z", "Lcom/adapty/ui/internal/text/TextResolver;", "Lcom/adapty/ui/internal/script/StateHandler;", "", "Lcom/adapty/ui/internal/store/EffectHandler;", "effectHandlers", "Ljava/util/List;", "getEffectHandlers$adapty_ui_release", "()Ljava/util/List;", "setEffectHandlers$adapty_ui_release", "(Ljava/util/List;)V", "LV31;", "dataState", "LV31;", "getDataState", "()LV31;", "Lcom/adapty/ui/internal/store/FlowState;", "_state", "configChangeHandoffPending", "getConfigChangeHandoffPending", "()Z", "setConfigChangeHandoffPending", "(Z)V", "Lkotlin/Function0;", "Landroid/app/Activity;", "activityProvider", "Lte0;", "getActivityProvider", "()Lte0;", "setActivityProvider", "(Lte0;)V", "<set-?>", "contextAwareListener", "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;", "getContextAwareListener$adapty_ui_release", "()Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;", "Lcom/adapty/ui/internal/ui/event/EventDispatcher;", "eventDispatcher", "Lcom/adapty/ui/internal/ui/event/EventDispatcher;", "getEventDispatcher", "()Lcom/adapty/ui/internal/ui/event/EventDispatcher;", "", "closeNotificationDepth", "I", "getState", "()Lcom/adapty/ui/internal/store/FlowState;", "state", "isNotifyingClose", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FlowViewModel extends AbstractC12305no2 {
    private final V31 _state;
    private InterfaceC13254te0 activityProvider;
    private int closeNotificationDepth;
    private boolean configChangeHandoffPending;
    private ContextAwareEventListener contextAwareListener;
    private final V31 dataState;
    public List<? extends EffectHandler> effectHandlers;
    private final EventDispatcher eventDispatcher;
    private final String flowKey;
    private final boolean isObserverMode;
    private final StateHandler stateHandler;
    private final TextResolver textResolver;

    @Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.internal.ui.FlowViewModel$1 */
    public static final class C22551 extends EI0 implements InterfaceC13254te0 {
        public C22551() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public /* bridge */ /* synthetic */ Object invoke() {
            m36488invoke();
            return Ti2.f14964a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m36488invoke() {
            FlowViewModel.this.dispatch(Message.FlushPendingNavigation.INSTANCE);
        }
    }

    public FlowViewModel(String str, boolean z, TextResolver textResolver, StateHandler stateHandler) {
        AbstractC10379bz0.m10865q(str, "flowKey");
        AbstractC10379bz0.m10865q(textResolver, "textResolver");
        AbstractC10379bz0.m10865q(stateHandler, "stateHandler");
        this.flowKey = str;
        this.isObserverMode = z;
        this.textResolver = textResolver;
        this.stateHandler = stateHandler;
        stateHandler.setOnStateRefreshed(new C22551());
        this.dataState = AbstractC11621je0.m31648I(null);
        this._state = AbstractC11621je0.m31648I(null);
        this.eventDispatcher = new EventDispatcher();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatch$lambda$0(FlowViewModel flowViewModel, Message message) {
        AbstractC10379bz0.m10865q(flowViewModel, "this$0");
        AbstractC10379bz0.m10865q(message, "$message");
        flowViewModel.dispatch(message);
    }

    private final void handleEffect(Effect effect) {
        boolean z = (effect instanceof Effect.NotifyListener.ActionPerformed) && (((Effect.NotifyListener.ActionPerformed) effect).getAction() instanceof AdaptyUI.Action.Close);
        if (z) {
            this.closeNotificationDepth++;
        }
        try {
            Iterator<T> it = getEffectHandlers$adapty_ui_release().iterator();
            while (it.hasNext()) {
                ((EffectHandler) it.next()).handle(effect, new FlowViewModel$handleEffect$1$1(this));
            }
        } finally {
            if (z) {
                this.closeNotificationDepth--;
            }
        }
    }

    public final void dispatch(Message message) {
        AbstractC10379bz0.m10865q(message, "message");
        if (!AbstractC10379bz0.m10859k(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            UtilsKt.runOnMain(new RunnableC1614YN(8, this, message));
            return;
        }
        FlowState flowState = (FlowState) this._state.getValue();
        if (flowState == null) {
            com.adapty.p007ui.internal.utils.UtilsKt.log(AdaptyLogLevel.WARN, new FlowViewModel$dispatch$currentState$1$1(message));
            return;
        }
        Pair<FlowState, List<Effect>> reduce = FlowReducerKt.reduce(flowState, message);
        FlowState flowState2 = (FlowState) reduce.f51157a;
        List list = (List) reduce.f51158b;
        this._state.setValue(flowState2);
        if (!flowState2.getNavigation().getEntries().isEmpty() && (flowState2.getNavigation().getEntries() != flowState.getNavigation().getEntries() || flowState2.getUi().getTimerCommands() != flowState.getUi().getTimerCommands())) {
            FlowRuntimeState runtimeState = flowState2.getConfig().getViewConfig().getRuntimeState();
            runtimeState.setNavigation(new NavigationState(flowState2.getNavigation().getEntries(), null, null, 6, null));
            runtimeState.setTimerCommands(flowState2.getUi().getTimerCommands());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            handleEffect((Effect) it.next());
        }
    }

    public final InterfaceC13254te0 getActivityProvider() {
        return this.activityProvider;
    }

    public final boolean getConfigChangeHandoffPending() {
        return this.configChangeHandoffPending;
    }

    /* renamed from: getContextAwareListener$adapty_ui_release, reason: from getter */
    public final ContextAwareEventListener getContextAwareListener() {
        return this.contextAwareListener;
    }

    public final V31 getDataState() {
        return this.dataState;
    }

    public final List<EffectHandler> getEffectHandlers$adapty_ui_release() {
        List list = this.effectHandlers;
        if (list != null) {
            return list;
        }
        AbstractC10379bz0.m10851d0("effectHandlers");
        throw null;
    }

    public final EventDispatcher getEventDispatcher() {
        return this.eventDispatcher;
    }

    public final String getFlowKey() {
        return this.flowKey;
    }

    public final FlowState getState() {
        return (FlowState) this._state.getValue();
    }

    public final boolean isNotifyingClose() {
        return this.closeNotificationDepth > 0;
    }

    @Override // p000.AbstractC12305no2
    public void onCleared() {
        super.onCleared();
    }

    public final StateAccessor resolveState(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1711455838);
        StateAccessor observeState = this.stateHandler.observeState(c6548fC, 0);
        c6548fC.m29367p(false);
        return observeState;
    }

    public final StringWrapper resolveText(StringId stringId, BaseTextElement.Attributes attributes, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(stringId, "stringId");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-192714707);
        FlowState state = getState();
        if (state == null) {
            c6548fC.m29367p(false);
            return null;
        }
        StringWrapper resolve = this.textResolver.resolve(stringId, attributes, state.getTexts().getItems(), state.getProducts().getItems(), state.getAssets().getItems(), state.getConfig().getViewConfig().getLocale(), c6548fC, (i & 14) | 2396736);
        c6548fC.m29367p(false);
        return resolve;
    }

    public final StringWrapper resolveTextWith$adapty_ui_release(StringId stringId, BaseTextElement.Attributes attributes, Map<String, AdaptyUI.FlowConfiguration.TextItem> map, Map<String, AdaptyPaywallProduct> map2, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map3, InterfaceC1537XB interfaceC1537XB, int i) {
        Locale locale;
        AdaptyUI.FlowConfiguration viewConfig;
        ConfigState config;
        AdaptyUI.FlowConfiguration viewConfig2;
        AbstractC10379bz0.m10865q(stringId, "stringId");
        AbstractC10379bz0.m10865q(map, "texts");
        AbstractC10379bz0.m10865q(map2, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        AbstractC10379bz0.m10865q(map3, ViewConfigurationMapper.ASSETS);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-670438205);
        FlowState state = getState();
        if (state == null || (config = state.getConfig()) == null || (viewConfig2 = config.getViewConfig()) == null || (locale = viewConfig2.getLocale()) == null) {
            UserArgs userArgs = (UserArgs) this.dataState.getValue();
            locale = (userArgs == null || (viewConfig = userArgs.getViewConfig()) == null) ? Locale.getDefault() : viewConfig.getLocale();
        }
        Locale locale2 = locale;
        TextResolver textResolver = this.textResolver;
        AbstractC10379bz0.m10864p(locale2, "locale");
        StringWrapper resolve = textResolver.resolve(stringId, attributes, map, map2, map3, locale2, c6548fC, (i & 14) | 2396736);
        c6548fC.m29367p(false);
        return resolve;
    }

    public final void setActionHandler(ActionHandler handler) {
        this.stateHandler.setActionHandler(handler);
    }

    public final void setActivityProvider(InterfaceC13254te0 interfaceC13254te0) {
        this.activityProvider = interfaceC13254te0;
    }

    public final void setConfigChangeHandoffPending(boolean z) {
        this.configChangeHandoffPending = z;
    }

    public final void setContextAwareListener(ContextAwareEventListener listener) {
        this.contextAwareListener = listener;
    }

    public final void setEffectHandlers$adapty_ui_release(List<? extends EffectHandler> list) {
        AbstractC10379bz0.m10865q(list, "<set-?>");
        this.effectHandlers = list;
    }

    public final void setNewData(UserArgs newData) {
        ConfigState config;
        AbstractC10379bz0.m10865q(newData, "newData");
        FlowState flowState = (FlowState) this._state.getValue();
        if (((flowState == null || (config = flowState.getConfig()) == null) ? null : config.getViewConfig()) != newData.getViewConfig()) {
            FlowState buildInitialState = FlowStateFactoryKt.buildInitialState(newData, this.isObserverMode, null);
            FlowRuntimeState runtimeState = newData.getViewConfig().getRuntimeState();
            NavigationState restorableNavigation = runtimeState.getRestorableNavigation();
            if (restorableNavigation != null) {
                buildInitialState = FlowState.copy$default(buildInitialState, null, null, null, null, null, null, restorableNavigation, UiState.copy$default(buildInitialState.getUi(), false, false, null, runtimeState.getTimerCommands(), null, null, 0, null, TelnetCommand.f54355EC, null), 63, null);
            }
            this._state.setValue(buildInitialState);
        }
        this.dataState.setValue(newData);
        dispatch(new Message.DataUpdated(newData));
    }
}
