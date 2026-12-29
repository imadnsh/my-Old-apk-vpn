package com.adapty.p007ui.internal.p008ui;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.view.View;
import com.adapty.p007ui.AdaptyFlowInsets;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.listeners.ContextAwareEventListener;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.event.EventDispatcherKt;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.adapty.p007ui.internal.store.ClosingNavigator;
import com.adapty.p007ui.internal.store.FlowState;
import com.adapty.p007ui.internal.store.FocusCommand;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.store.NavigationState;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.adapty.p007ui.internal.utils.InsetWrapper;
import com.adapty.p007ui.internal.utils.InsetWrapperKt;
import com.adapty.p007ui.internal.utils.SafeAreaInsets;
import com.adapty.p007ui.internal.utils.ScreenDimensions;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.nntp.NNTPReply;
import p000.AbstractC0804Lz;
import p000.AbstractC1010P8;
import p000.AbstractC10379bz0;
import p000.AbstractC10695dv1;
import p000.AbstractC11621je0;
import p000.AbstractC1277TC;
import p000.AbstractC13386uQ1;
import p000.AbstractC13426uh0;
import p000.AbstractC9028Gz0;
import p000.AbstractC9309Md1;
import p000.BQ0;
import p000.C0432GV;
import p000.C1033PU;
import p000.C11021fv1;
import p000.C14084yj1;
import p000.C1472WB;
import p000.C1602YC;
import p000.C6548fC;
import p000.C6556fK;
import p000.C7560kq;
import p000.C90;
import p000.C9267Lj1;
import p000.C9670Sw0;
import p000.C9741Ud1;
import p000.D02;
import p000.EI0;
import p000.EnumC10270bJ0;
import p000.EnumC1281TG;
import p000.FB1;
import p000.IK1;
import p000.InterfaceC0966OU;
import p000.InterfaceC10548d02;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13400uX1;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;
import p000.InterfaceC6427dM;
import p000.InterfaceC7495jq;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.InterfaceC9094Ie0;
import p000.InterfaceC9624Sa0;
import p000.InterfaceC9795Vd1;
import p000.P32;
import p000.Ti2;
import p000.Ue2;
import p000.V31;
import p000.WE1;
import p000.Xt2;
import p000.Z81;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1 extends EI0 implements InterfaceC9040He0 {
    final /* synthetic */ InsetWrapper $insets;
    final /* synthetic */ V31 $insetsFallback$delegate;
    final /* synthetic */ UserArgs $userArgs;
    final /* synthetic */ AdaptyUI.FlowConfiguration $viewConfig;
    final /* synthetic */ FlowViewModel $viewModel;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11 */
    public static final class C223811 extends EI0 implements Function2 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ UserArgs $userArgs;
        final /* synthetic */ AdaptyUI.FlowConfiguration $viewConfig;
        final /* synthetic */ FlowViewModel $viewModel;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1, reason: invalid class name */
        public static final class AnonymousClass1 extends EI0 implements Function1 {
            final /* synthetic */ Context $context;
            final /* synthetic */ FlowViewModel $viewModel;

            @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C86061 extends EI0 implements InterfaceC13254te0 {
                final /* synthetic */ Context $context;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C86061(Context context) {
                    super(0);
                    this.$context = context;
                }

                @Override // p000.InterfaceC13254te0
                public final Activity invoke() {
                    Activity activityOrNull = UtilsKt.getActivityOrNull(this.$context);
                    AbstractC10379bz0.m10862n(activityOrNull);
                    return activityOrNull;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlowViewModel flowViewModel, Context context) {
                super(1);
                this.$viewModel = flowViewModel;
                this.$context = context;
            }

            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0966OU invoke(C1033PU c1033pu) {
                AbstractC10379bz0.m10865q(c1033pu, "$this$DisposableEffect");
                this.$viewModel.setActivityProvider(new C86061(this.$context));
                final FlowViewModel flowViewModel = this.$viewModel;
                return new InterfaceC0966OU() { // from class: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$invoke$$inlined$onDispose$1
                    @Override // p000.InterfaceC0966OU
                    public void dispose() {
                        FlowViewModel.this.setActivityProvider(null);
                        FlowViewModel.this.setContextAwareListener(null);
                    }
                };
            }
        }

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2, reason: invalid class name */
        public static final class AnonymousClass2 extends EI0 implements Function1 {
            final /* synthetic */ C9741Ud1 $backDispatcher;
            final /* synthetic */ Function1 $dispatch;
            final /* synthetic */ Map<String, AdaptyUI.FlowConfiguration.NavigatorConfig> $navigatorConfigs;
            final /* synthetic */ AdaptyUI.FlowConfiguration $viewConfig;
            final /* synthetic */ FlowViewModel $viewModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(C9741Ud1 c9741Ud1, FlowViewModel flowViewModel, AdaptyUI.FlowConfiguration flowConfiguration, Map<String, AdaptyUI.FlowConfiguration.NavigatorConfig> map, Function1 function1) {
                super(1);
                this.$backDispatcher = c9741Ud1;
                this.$viewModel = flowViewModel;
                this.$viewConfig = flowConfiguration;
                this.$navigatorConfigs = map;
                this.$dispatch = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [Md1, com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1] */
            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0966OU invoke(C1033PU c1033pu) {
                AbstractC10379bz0.m10865q(c1033pu, "$this$DisposableEffect");
                final FlowViewModel flowViewModel = this.$viewModel;
                final C9741Ud1 c9741Ud1 = this.$backDispatcher;
                final AdaptyUI.FlowConfiguration flowConfiguration = this.$viewConfig;
                final Map<String, AdaptyUI.FlowConfiguration.NavigatorConfig> map = this.$navigatorConfigs;
                final Function1 function1 = this.$dispatch;
                final ?? r1 = new AbstractC9309Md1() { // from class: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(true);
                    }

                    @Override // p000.AbstractC9309Md1
                    public void handleOnBackPressed() {
                        List<Action> onSystemBack;
                        Message backActionToMessage;
                        NavigationState navigation;
                        Map<String, NavigationEntry> entries;
                        Set<Map.Entry<String, NavigationEntry>> entrySet;
                        if (FlowViewModel.this.isNotifyingClose()) {
                            setEnabled(false);
                            C9741Ud1 c9741Ud12 = c9741Ud1;
                            if (c9741Ud12 != null) {
                                c9741Ud12.m7372d();
                            }
                            setEnabled(true);
                            return;
                        }
                        FlowState state = FlowViewModel.this.getState();
                        Ue2 ue2 = null;
                        Object obj = null;
                        ue2 = null;
                        ue2 = null;
                        ue2 = null;
                        if (state != null && (navigation = state.getNavigation()) != null && (entries = navigation.getEntries()) != null && (entrySet = entries.entrySet()) != null) {
                            Map<String, AdaptyUI.FlowConfiguration.NavigatorConfig> map2 = map;
                            ArrayList arrayList = new ArrayList();
                            Iterator<T> it = entrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                String str = (String) entry.getKey();
                                NavigationEntry navigationEntry = (NavigationEntry) entry.getValue();
                                AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig = map2.get(str);
                                Ue2 ue22 = navigatorConfig != null ? new Ue2(str, navigatorConfig, navigationEntry) : null;
                                if (ue22 != null) {
                                    arrayList.add(ue22);
                                }
                            }
                            Iterator it2 = arrayList.iterator();
                            if (it2.hasNext()) {
                                obj = it2.next();
                                if (it2.hasNext()) {
                                    int order = ((AdaptyUI.FlowConfiguration.NavigatorConfig) ((Ue2) obj).f15616b).getOrder();
                                    do {
                                        Object next = it2.next();
                                        int order2 = ((AdaptyUI.FlowConfiguration.NavigatorConfig) ((Ue2) next).f15616b).getOrder();
                                        if (order < order2) {
                                            obj = next;
                                            order = order2;
                                        }
                                    } while (it2.hasNext());
                                }
                            }
                            ue2 = (Ue2) obj;
                        }
                        if (ue2 != null) {
                            String str2 = (String) ue2.f15615a;
                            AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig2 = (AdaptyUI.FlowConfiguration.NavigatorConfig) ue2.f15616b;
                            AdaptyUI.FlowConfiguration.Screen screen = flowConfiguration.getScreens().getScreens().get(((NavigationEntry) ue2.f15617c).getScreenType());
                            if (screen == null || (onSystemBack = screen.getOnSystemBack$adapty_ui_release()) == null) {
                                onSystemBack = navigatorConfig2.getOnSystemBack();
                            }
                            if (onSystemBack != null) {
                                setEnabled(false);
                                Function1 function12 = function1;
                                Iterator<T> it3 = onSystemBack.iterator();
                                while (it3.hasNext()) {
                                    backActionToMessage = AdaptyFlowInternalKt.backActionToMessage((Action) it3.next(), str2);
                                    function12.invoke(backActionToMessage);
                                }
                                setEnabled(true);
                                return;
                            }
                        }
                        ContextAwareEventListener contextAwareListener = FlowViewModel.this.getContextAwareListener();
                        if (contextAwareListener != null ? contextAwareListener.onBackPressed(contextAwareListener.getContext()) : true) {
                            return;
                        }
                        setEnabled(false);
                        C9741Ud1 c9741Ud13 = c9741Ud1;
                        if (c9741Ud13 != null) {
                            c9741Ud13.m7372d();
                        }
                        setEnabled(true);
                    }
                };
                C9741Ud1 c9741Ud12 = this.$backDispatcher;
                if (c9741Ud12 != 0) {
                    c9741Ud12.m7370b(r1);
                }
                return new InterfaceC0966OU() { // from class: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$invoke$$inlined$onDispose$1
                    @Override // p000.InterfaceC0966OU
                    public void dispose() {
                        remove();
                    }
                };
            }
        }

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$4, reason: invalid class name */
        public static final class AnonymousClass4 extends EI0 implements InterfaceC13254te0 {
            final /* synthetic */ FlowViewModel $viewModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(FlowViewModel flowViewModel) {
                super(0);
                this.$viewModel = flowViewModel;
            }

            @Override // p000.InterfaceC13254te0
            public /* bridge */ /* synthetic */ Object invoke() {
                m36471invoke();
                return Ti2.f14964a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m36471invoke() {
                this.$viewModel.dispatch(Message.FlowEntered.INSTANCE);
            }
        }

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$5, reason: invalid class name */
        public static final class AnonymousClass5 extends EI0 implements InterfaceC13254te0 {
            final /* synthetic */ FlowViewModel $viewModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(FlowViewModel flowViewModel) {
                super(0);
                this.$viewModel = flowViewModel;
            }

            @Override // p000.InterfaceC13254te0
            public /* bridge */ /* synthetic */ Object invoke() {
                m36472invoke();
                return Ti2.f14964a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m36472invoke() {
                this.$viewModel.dispatch(Message.FlowExited.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223811(FlowViewModel flowViewModel, Function1 function1, AdaptyUI.FlowConfiguration flowConfiguration, UserArgs userArgs) {
            super(2);
            this.$viewModel = flowViewModel;
            this.$dispatch = function1;
            this.$viewConfig = flowConfiguration;
            this.$userArgs = userArgs;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map<String, NavigationEntry> invoke$lambda$2(InterfaceC10548d02 interfaceC10548d02) {
            return (Map) interfaceC10548d02.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map<String, ClosingNavigator> invoke$lambda$4(InterfaceC10548d02 interfaceC10548d02) {
            return (Map) interfaceC10548d02.getValue();
        }

        private static final List<VisibleNavigator> invoke$lambda$6(InterfaceC10548d02 interfaceC10548d02) {
            return (List) interfaceC10548d02.getValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
            if ((i & 11) == 2) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            D02 d02 = AbstractC1010P8.f11357b;
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            Context context = (Context) c6548fC2.m29357j(d02);
            Object m29325L = c6548fC2.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                m29325L = AbstractC9028Gz0.m2850H(c6548fC2);
                c6548fC2.m29358j0(m29325L);
            }
            FlowViewModel flowViewModel = this.$viewModel;
            UserArgs userArgs = this.$userArgs;
            boolean m29349f = c6548fC2.m29349f(flowViewModel);
            Object m29325L2 = c6548fC2.m29325L();
            if (m29349f || m29325L2 == z81) {
                m29325L2 = new ContextAwareEventListener(userArgs.getEventListener(), new C2240x9db1a05f(context));
                c6548fC2.m29358j0(m29325L2);
            }
            this.$viewModel.setContextAwareListener((ContextAwareEventListener) m29325L2);
            FlowViewModel flowViewModel2 = this.$viewModel;
            AbstractC9028Gz0.m2877e(flowViewModel2, new AnonymousClass1(flowViewModel2, context), c6548fC2);
            ScreenLayoutsKt.ForceAdjustResize(c6548fC2, 0);
            AdaptyFlowInternalKt.createActionHandler(this.$viewModel, this.$dispatch, c6548fC2, 8);
            Map navigators = this.$viewConfig.getNavigators();
            FlowViewModel flowViewModel3 = this.$viewModel;
            Object m29325L3 = c6548fC2.m29325L();
            if (m29325L3 == z81) {
                m29325L3 = AbstractC11621je0.m31691t(new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$navEntries$2$1(flowViewModel3));
                c6548fC2.m29358j0(m29325L3);
            }
            InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) m29325L3;
            FlowViewModel flowViewModel4 = this.$viewModel;
            Object m29325L4 = c6548fC2.m29325L();
            if (m29325L4 == z81) {
                m29325L4 = AbstractC11621je0.m31691t(new C2239x20d837f8(flowViewModel4));
                c6548fC2.m29358j0(m29325L4);
            }
            InterfaceC10548d02 interfaceC10548d022 = (InterfaceC10548d02) m29325L4;
            Object m29325L5 = c6548fC2.m29325L();
            if (m29325L5 == z81) {
                m29325L5 = AbstractC11621je0.m31691t(new C2241x63cd8a7(interfaceC10548d02, navigators, interfaceC10548d022));
                c6548fC2.m29358j0(m29325L5);
            }
            InterfaceC10548d02 interfaceC10548d023 = (InterfaceC10548d02) m29325L5;
            C1602YC c1602yc = BQ0.f1054a;
            c6548fC2.m29338Z(-2068013981);
            InterfaceC9795Vd1 interfaceC9795Vd1 = (InterfaceC9795Vd1) c6548fC2.m29357j(BQ0.f1054a);
            c6548fC2.m29338Z(1680121597);
            if (interfaceC9795Vd1 == null) {
                View view = (View) c6548fC2.m29357j(AbstractC1010P8.f11361f);
                AbstractC10379bz0.m10865q(view, "<this>");
                interfaceC9795Vd1 = (InterfaceC9795Vd1) AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC13386uQ1.m34896m0(view, C9267Lj1.f8843H), C9267Lj1.f8844I));
            }
            c6548fC2.m29367p(false);
            if (interfaceC9795Vd1 == null) {
                Object obj = (Context) c6548fC2.m29357j(d02);
                while (true) {
                    if (!(obj instanceof ContextWrapper)) {
                        obj = null;
                        break;
                    } else if (obj instanceof InterfaceC9795Vd1) {
                        break;
                    } else {
                        obj = ((ContextWrapper) obj).getBaseContext();
                    }
                }
                interfaceC9795Vd1 = (InterfaceC9795Vd1) obj;
            }
            c6548fC2.m29367p(false);
            C9741Ud1 onBackPressedDispatcher = interfaceC9795Vd1 != null ? interfaceC9795Vd1.getOnBackPressedDispatcher() : null;
            FlowViewModel flowViewModel5 = this.$viewModel;
            AbstractC9028Gz0.m2875d(onBackPressedDispatcher, flowViewModel5, new AnonymousClass2(onBackPressedDispatcher, flowViewModel5, this.$viewConfig, navigators, this.$dispatch), c6548fC2);
            c6548fC2.m29338Z(690375002);
            List<VisibleNavigator> invoke$lambda$6 = invoke$lambda$6(interfaceC10548d023);
            Function1 function1 = this.$dispatch;
            AdaptyUI.FlowConfiguration flowConfiguration = this.$viewConfig;
            for (VisibleNavigator visibleNavigator : invoke$lambda$6) {
                c6548fC2.m29334V(359646760, visibleNavigator.getNavId());
                AdaptyFlowInternalKt.NavigatorLayer(visibleNavigator, function1, flowConfiguration.getScreens(), c6548fC2, IronSourceError.ERROR_NO_INTERNET_CONNECTION);
                c6548fC2.m29367p(false);
            }
            c6548fC2.m29367p(false);
            AdaptyFlowInternalKt.OnScreenLifecycle(Ti2.f14964a, new AnonymousClass4(this.$viewModel), new AnonymousClass5(this.$viewModel), c6548fC2, 6);
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$2 */
    public static final class C22422 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ WE1 $maxHeightPxFromConstraints;
        final /* synthetic */ C9670Sw0 $rootInsets;
        final /* synthetic */ WE1 $screenHeightPxFromConfig;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22422(C9670Sw0 c9670Sw0, WE1 we1, WE1 we12) {
            super(0);
            this.$rootInsets = c9670Sw0;
            this.$screenHeightPxFromConfig = we1;
            this.$maxHeightPxFromConstraints = we12;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            C9670Sw0 c9670Sw0 = this.$rootInsets;
            int i = this.$screenHeightPxFromConfig.f16818a;
            int i2 = this.$maxHeightPxFromConstraints.f16818a;
            StringBuilder sb = new StringBuilder("UI v4.0.2: skipping (rootInsets: ");
            sb.append(c9670Sw0);
            sb.append("; ");
            sb.append(i);
            sb.append("; ");
            return AbstractC0804Lz.m4590g(i2, ")", sb);
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3", m28806f = "AdaptyFlowInternal.kt", m28807l = {148}, m28808m = "invokeSuspend")
    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3 */
    public static final class C22433 extends P32 implements Function2 {
        final /* synthetic */ V31 $insetsFallback$delegate;
        final /* synthetic */ EnumC10270bJ0 $layoutDirection;
        final /* synthetic */ View $view;
        int I$0;
        int I$1;
        int label;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3$2, reason: invalid class name */
        public static final class AnonymousClass2 extends EI0 implements InterfaceC13254te0 {
            final /* synthetic */ AdaptyFlowInsets $fallback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AdaptyFlowInsets adaptyFlowInsets) {
                super(0);
                this.$fallback = adaptyFlowInsets;
            }

            @Override // p000.InterfaceC13254te0
            public final String invoke() {
                return "UI v4.0.2: insets not delivered, falling back (" + this.$fallback + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22433(View view, EnumC10270bJ0 enumC10270bJ0, V31 v31, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$view = view;
            this.$layoutDirection = enumC10270bJ0;
            this.$insetsFallback$delegate = v31;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C22433(this.$view, this.$layoutDirection, this.$insetsFallback$delegate, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C22433) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003a -> B:5:0x003d). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC7556km
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                TG r0 = p000.EnumC1281TG.f14601a
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                int r1 = r5.I$1
                int r3 = r5.I$0
                p000.AbstractC13426uh0.m34954S(r6)
                goto L3d
            L11:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L19:
                p000.AbstractC13426uh0.m34954S(r6)
                android.view.View r6 = r5.$view
                r6.requestApplyInsets()
                r6 = 3
                r1 = 0
                r3 = r6
            L24:
                if (r1 >= r3) goto L3f
                com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3$1$1 r6 = com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3$1$1.INSTANCE
                r5.I$0 = r3
                r5.I$1 = r1
                r5.label = r2
                HG r4 = r5.get$context()
                N11 r4 = p000.IK1.m3480e0(r4)
                java.lang.Object r6 = r4.mo4880i(r6, r5)
                if (r6 != r0) goto L3d
                return r0
            L3d:
                int r1 = r1 + r2
                goto L24
            L3f:
                android.view.View r6 = r5.$view
                bJ0 r0 = r5.$layoutDirection
                com.adapty.ui.AdaptyFlowInsets r6 = com.adapty.p007ui.internal.utils.InsetWrapperKt.fallbackBarOrCutoutInsets(r6, r0)
                com.adapty.utils.AdaptyLogLevel r0 = com.adapty.utils.AdaptyLogLevel.VERBOSE
                com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3$2 r1 = new com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$3$2
                r1.<init>(r6)
                com.adapty.p007ui.internal.utils.UtilsKt.log(r0, r1)
                V31 r0 = r5.$insetsFallback$delegate
                com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt.access$AdaptyFlowInternal$lambda$2(r0, r6)
                Ti2 r6 = p000.Ti2.f14964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1.C22433.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$6", m28806f = "AdaptyFlowInternal.kt", m28807l = {169}, m28808m = "invokeSuspend")
    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$6 */
    public static final class C22446 extends P32 implements Function2 {
        final /* synthetic */ V31 $insetsFallback$delegate;
        final /* synthetic */ EnumC10270bJ0 $layoutDirection;
        final /* synthetic */ View $view;
        int label;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$6$1, reason: invalid class name */
        public static final class AnonymousClass1 extends EI0 implements Function1 {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            public final void invoke(long j) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return Ti2.f14964a;
            }
        }

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$6$2, reason: invalid class name */
        public static final class AnonymousClass2 extends EI0 implements InterfaceC13254te0 {
            final /* synthetic */ AdaptyFlowInsets $refreshed;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AdaptyFlowInsets adaptyFlowInsets) {
                super(0);
                this.$refreshed = adaptyFlowInsets;
            }

            @Override // p000.InterfaceC13254te0
            public final String invoke() {
                return "UI v4.0.2: refreshing fallback insets (" + this.$refreshed + ")";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22446(View view, EnumC10270bJ0 enumC10270bJ0, V31 v31, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$view = view;
            this.$layoutDirection = enumC10270bJ0;
            this.$insetsFallback$delegate = v31;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C22446(this.$view, this.$layoutDirection, this.$insetsFallback$delegate, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C22446) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            AdaptyFlowInsets AdaptyFlowInternal$lambda$1;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
                this.label = 1;
                if (IK1.m3480e0(get$context()).mo4880i(anonymousClass1, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            AdaptyFlowInsets fallbackBarOrCutoutInsets = InsetWrapperKt.fallbackBarOrCutoutInsets(this.$view, this.$layoutDirection);
            AdaptyFlowInternal$lambda$1 = AdaptyFlowInternalKt.AdaptyFlowInternal$lambda$1(this.$insetsFallback$delegate);
            if (!AbstractC10379bz0.m10859k(fallbackBarOrCutoutInsets, AdaptyFlowInternal$lambda$1)) {
                UtilsKt.log(AdaptyLogLevel.VERBOSE, new AnonymousClass2(fallbackBarOrCutoutInsets));
                this.$insetsFallback$delegate.setValue(fallbackBarOrCutoutInsets);
            }
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7", m28806f = "AdaptyFlowInternal.kt", m28807l = {NNTPReply.DEBUG_OUTPUT, 203}, m28808m = "invokeSuspend")
    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7 */
    public static final class C22457 extends P32 implements Function2 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ FocusCommand $focusCommand;
        final /* synthetic */ InterfaceC9624Sa0 $focusManager;
        final /* synthetic */ InterfaceC10548d02 $imeVisible;
        final /* synthetic */ InterfaceC13400uX1 $keyboardController;
        final /* synthetic */ FlowViewModel $viewModel;
        int I$0;
        int I$1;
        int label;

        @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$2", m28806f = "AdaptyFlowInternal.kt", m28807l = {204}, m28808m = "invokeSuspend")
        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$2, reason: invalid class name */
        public static final class AnonymousClass2 extends P32 implements Function2 {
            final /* synthetic */ InterfaceC10548d02 $imeVisible;
            int label;

            @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$2$1, reason: invalid class name */
            public static final class AnonymousClass1 extends EI0 implements InterfaceC13254te0 {
                final /* synthetic */ InterfaceC10548d02 $imeVisible;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(InterfaceC10548d02 interfaceC10548d02) {
                    super(0);
                    this.$imeVisible = interfaceC10548d02;
                }

                @Override // p000.InterfaceC13254te0
                public final Boolean invoke() {
                    return (Boolean) this.$imeVisible.getValue();
                }
            }

            @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$2$2", m28806f = "AdaptyFlowInternal.kt", m28807l = {}, m28808m = "invokeSuspend")
            @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$2$2, reason: invalid class name and collision with other inner class name */
            public static final class C86072 extends P32 implements Function2 {
                /* synthetic */ boolean Z$0;
                int label;

                public C86072(InterfaceC8489yF interfaceC8489yF) {
                    super(2, interfaceC8489yF);
                }

                @Override // p000.AbstractC7556km
                public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                    C86072 c86072 = new C86072(interfaceC8489yF);
                    c86072.Z$0 = ((Boolean) obj).booleanValue();
                    return c86072;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (InterfaceC8489yF) obj2);
                }

                @Override // p000.AbstractC7556km
                public final Object invokeSuspend(Object obj) {
                    EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                    return Boolean.valueOf(!this.Z$0);
                }

                public final Object invoke(boolean z, InterfaceC8489yF interfaceC8489yF) {
                    return ((C86072) create(Boolean.valueOf(z), interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(InterfaceC10548d02 interfaceC10548d02, InterfaceC8489yF interfaceC8489yF) {
                super(2, interfaceC8489yF);
                this.$imeVisible = interfaceC10548d02;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass2(this.$imeVisible, interfaceC8489yF);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                    return obj;
                }
                AbstractC13426uh0.m34954S(obj);
                C6556fK m31659T = AbstractC11621je0.m31659T(new AnonymousClass1(this.$imeVisible));
                C86072 c86072 = new C86072(null);
                this.label = 1;
                Object m1052D = C90.m1052D(m31659T, c86072, this);
                return m1052D == enumC1281TG ? enumC1281TG : m1052D;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22457(FocusCommand focusCommand, FlowViewModel flowViewModel, InterfaceC13400uX1 interfaceC13400uX1, InterfaceC9624Sa0 interfaceC9624Sa0, Function1 function1, InterfaceC10548d02 interfaceC10548d02, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$focusCommand = focusCommand;
            this.$viewModel = flowViewModel;
            this.$keyboardController = interfaceC13400uX1;
            this.$focusManager = interfaceC9624Sa0;
            this.$dispatch = function1;
            this.$imeVisible = interfaceC10548d02;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C22457(this.$focusCommand, this.$viewModel, this.$keyboardController, this.$focusManager, this.$dispatch, this.$imeVisible, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C22457) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
        
            if (p000.IK1.m3480e0(get$context()).mo4880i(r10, r9) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0084, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
        
            if (p000.C90.m1100m0(500, r10, r9) != r0) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0048 -> B:12:0x004b). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC7556km
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                TG r0 = p000.EnumC1281TG.f14601a
                int r1 = r9.label
                Ti2 r2 = p000.Ti2.f14964a
                r3 = 0
                r4 = 0
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L25
                if (r1 == r6) goto L1d
                if (r1 != r5) goto L15
                p000.AbstractC13426uh0.m34954S(r10)
                goto L85
            L15:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1d:
                int r1 = r9.I$1
                int r7 = r9.I$0
                p000.AbstractC13426uh0.m34954S(r10)
                goto L4b
            L25:
                p000.AbstractC13426uh0.m34954S(r10)
                com.adapty.ui.internal.store.FocusCommand r10 = r9.$focusCommand
                java.lang.String r10 = r10.getFocusId()
                if (r10 == 0) goto L6a
                r1 = r3
                r7 = r5
            L32:
                if (r1 >= r7) goto L4d
                com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1 r10 = com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$1$1.INSTANCE
                r9.I$0 = r7
                r9.I$1 = r1
                r9.label = r6
                HG r8 = r9.get$context()
                N11 r8 = p000.IK1.m3480e0(r8)
                java.lang.Object r10 = r8.mo4880i(r10, r9)
                if (r10 != r0) goto L4b
                goto L84
            L4b:
                int r1 = r1 + r6
                goto L32
            L4d:
                com.adapty.ui.internal.ui.FlowViewModel r10 = r9.$viewModel
                com.adapty.ui.internal.store.FlowState r10 = r10.getState()
                if (r10 == 0) goto L60
                com.adapty.ui.internal.store.UiState r10 = r10.getUi()
                if (r10 == 0) goto L60
                com.adapty.ui.internal.store.FocusCommand r10 = r10.getFocusCommand()
                goto L61
            L60:
                r10 = r4
            L61:
                com.adapty.ui.internal.store.FocusCommand r1 = r9.$focusCommand
                boolean r10 = p000.AbstractC10379bz0.m10859k(r10, r1)
                if (r10 != 0) goto L6a
                return r2
            L6a:
                uX1 r10 = r9.$keyboardController
                if (r10 == 0) goto L73
                PQ r10 = (p000.C1028PQ) r10
                r10.m5618a()
            L73:
                com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$2 r10 = new com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$7$2
                d02 r1 = r9.$imeVisible
                r10.<init>(r1, r4)
                r9.label = r5
                r4 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r10 = p000.C90.m1100m0(r4, r10, r9)
                if (r10 != r0) goto L85
            L84:
                return r0
            L85:
                Sa0 r10 = r9.$focusManager
                Va0 r10 = (p000.C9786Va0) r10
                r0 = 8
                r10.m7674b(r0, r3, r6)
                kotlin.jvm.functions.Function1 r10 = r9.$dispatch
                com.adapty.ui.internal.store.Message$FocusCommandConsumed r0 = com.adapty.ui.internal.store.Message.FocusCommandConsumed.INSTANCE
                r10.invoke(r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1.C22457.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$9 */
    public static final class C22469 extends EI0 implements InterfaceC9094Ie0 {
        final /* synthetic */ InterfaceC10548d02 $derivedAssets;
        final /* synthetic */ InterfaceC10548d02 $derivedProducts;
        final /* synthetic */ InterfaceC10548d02 $derivedTexts;
        final /* synthetic */ FlowViewModel $viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22469(FlowViewModel flowViewModel, InterfaceC10548d02 interfaceC10548d02, InterfaceC10548d02 interfaceC10548d022, InterfaceC10548d02 interfaceC10548d023) {
            super(4);
            this.$viewModel = flowViewModel;
            this.$derivedTexts = interfaceC10548d02;
            this.$derivedProducts = interfaceC10548d022;
            this.$derivedAssets = interfaceC10548d023;
        }

        @Override // p000.InterfaceC9094Ie0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return invoke((StringId) obj, (BaseTextElement.Attributes) obj2, (InterfaceC1537XB) obj3, ((Number) obj4).intValue());
        }

        public final StringWrapper invoke(StringId stringId, BaseTextElement.Attributes attributes, InterfaceC1537XB interfaceC1537XB, int i) {
            AbstractC10379bz0.m10865q(stringId, "stringId");
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(-1018203053);
            StringWrapper resolveTextWith$adapty_ui_release = this.$viewModel.resolveTextWith$adapty_ui_release(stringId, attributes, (Map) this.$derivedTexts.getValue(), (Map) this.$derivedProducts.getValue(), (Map) this.$derivedAssets.getValue(), c6548fC, (i & 14) | 299584);
            c6548fC.m29367p(false);
            return resolveTextWith$adapty_ui_release;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1(InsetWrapper insetWrapper, FlowViewModel flowViewModel, V31 v31, AdaptyUI.FlowConfiguration flowConfiguration, UserArgs userArgs) {
        super(3);
        this.$insets = insetWrapper;
        this.$viewModel = flowViewModel;
        this.$insetsFallback$delegate = v31;
        this.$viewConfig = flowConfiguration;
        this.$userArgs = userArgs;
    }

    private static final boolean invoke$lambda$2(V31 v31) {
        return ((Boolean) v31.getValue()).booleanValue();
    }

    private static final void invoke$lambda$3(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    @Override // p000.InterfaceC9040He0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
        return Ti2.f14964a;
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$10 */
    public static final class C223710 extends EI0 implements Function2 {
        final /* synthetic */ FlowViewModel $viewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223710(FlowViewModel flowViewModel) {
            super(2);
            this.$viewModel = flowViewModel;
        }

        public final StateAccessor invoke(InterfaceC1537XB interfaceC1537XB, int i) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(1358222400);
            StateAccessor resolveState = this.$viewModel.resolveState(c6548fC, 8);
            c6548fC.m29367p(false);
            return resolveState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        }
    }

    public final void invoke(InterfaceC7495jq interfaceC7495jq, InterfaceC1537XB interfaceC1537XB, int i) {
        AdaptyFlowInsets AdaptyFlowInternal$lambda$1;
        Function1 function1;
        boolean z;
        AbstractC10379bz0.m10865q(interfaceC7495jq, "$this$BoxWithConstraints");
        if ((((i & 14) == 0 ? i | (((C6548fC) interfaceC1537XB).m29349f(interfaceC7495jq) ? 4 : 2) : i) & 91) == 18) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h);
        Configuration configuration = (Configuration) c6548fC2.m29357j(AbstractC1010P8.f11356a);
        WE1 we1 = new WE1();
        WE1 we12 = new WE1();
        we1.f16818a = interfaceC2015cR.mo1649G(configuration.screenHeightDp);
        C7560kq c7560kq = (C7560kq) interfaceC7495jq;
        we12.f16818a = interfaceC2015cR.mo1649G(c7560kq.m32063a());
        Object m29325L = c6548fC2.m29325L();
        Object obj = C1472WB.f16785a;
        if (m29325L == obj) {
            m29325L = AbstractC11621je0.m31648I(Boolean.FALSE);
            c6548fC2.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        View view = (View) c6548fC2.m29357j(AbstractC1010P8.f11361f);
        EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) c6548fC2.m29357j(AbstractC1277TC.f14557n);
        if (this.$insets.isCustom()) {
            c6548fC2.m29338Z(485982549);
            if (!invoke$lambda$2(v31)) {
                AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
                InsetWrapper insetWrapper = this.$insets;
                boolean m29349f = c6548fC2.m29349f(insetWrapper);
                Object m29325L2 = c6548fC2.m29325L();
                if (m29349f || m29325L2 == obj) {
                    m29325L2 = new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$5$1(insetWrapper);
                    c6548fC2.m29358j0(m29325L2);
                }
                UtilsKt.log(adaptyLogLevel, (InterfaceC13254te0) m29325L2);
                invoke$lambda$3(v31, true);
            }
            c6548fC2.m29367p(false);
        } else {
            c6548fC2.m29338Z(485980774);
            boolean z2 = this.$insets.getTop(interfaceC2015cR) == 0 && this.$insets.getBottom(interfaceC2015cR) == 0 && this.$insets.getLeft(interfaceC2015cR, enumC10270bJ0) == 0 && this.$insets.getRight(interfaceC2015cR, enumC10270bJ0) == 0;
            C9670Sw0 rootBarOrCutoutInsets = z2 ? InsetWrapperKt.rootBarOrCutoutInsets(view) : null;
            if (z2 && (rootBarOrCutoutInsets != null ? !rootBarOrCutoutInsets.equals(C9670Sw0.f14251e) : we12.f16818a - we1.f16818a > 10)) {
                c6548fC2.m29338Z(485981498);
                UtilsKt.log(AdaptyLogLevel.VERBOSE, new C22422(rootBarOrCutoutInsets, we1, we12));
                AbstractC9028Gz0.m2883h(c6548fC2, Ti2.f14964a, new C22433(view, enumC10270bJ0, this.$insetsFallback$delegate, null));
                c6548fC2.m29367p(false);
                c6548fC2.m29367p(false);
                return;
            }
            c6548fC2.m29338Z(485982187);
            if (invoke$lambda$2(v31)) {
                z = false;
            } else {
                AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.VERBOSE;
                Object[] objArr = {this.$insets, interfaceC2015cR, Integer.valueOf(we1.f16818a), Integer.valueOf(we12.f16818a)};
                InsetWrapper insetWrapper2 = this.$insets;
                boolean z3 = false;
                for (int i2 = 0; i2 < 4; i2++) {
                    z3 |= c6548fC2.m29349f(objArr[i2]);
                }
                Object m29325L3 = c6548fC2.m29325L();
                if (z3 || m29325L3 == obj) {
                    m29325L3 = new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$4$1(insetWrapper2, interfaceC2015cR, we1, we12);
                    c6548fC2.m29358j0(m29325L3);
                }
                UtilsKt.log(adaptyLogLevel2, (InterfaceC13254te0) m29325L3);
                invoke$lambda$3(v31, true);
                z = false;
            }
            c6548fC2.m29367p(z);
            c6548fC2.m29367p(z);
        }
        c6548fC2.m29338Z(485982831);
        AdaptyFlowInternal$lambda$1 = AdaptyFlowInternalKt.AdaptyFlowInternal$lambda$1(this.$insetsFallback$delegate);
        if (AdaptyFlowInternal$lambda$1 != null) {
            AbstractC9028Gz0.m2885j(new Object[]{configuration, new C0432GV(c7560kq.m32064b()), new C0432GV(c7560kq.m32063a()), enumC10270bJ0}, new C22446(view, enumC10270bJ0, this.$insetsFallback$delegate, null), c6548fC2);
        }
        c6548fC2.m29367p(false);
        SafeAreaInsets computeSafeAreaInsets = InsetWrapperKt.computeSafeAreaInsets(interfaceC2015cR, enumC10270bJ0, c6548fC2, 0);
        ScreenDimensions screenDimensions = new ScreenDimensions(c7560kq.m32064b(), c7560kq.m32063a());
        FlowViewModel flowViewModel = this.$viewModel;
        Object m29325L4 = c6548fC2.m29325L();
        if (m29325L4 == obj) {
            m29325L4 = AbstractC11621je0.m31691t(new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedAssets$1$1(flowViewModel));
            c6548fC2.m29358j0(m29325L4);
        }
        InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) m29325L4;
        FlowViewModel flowViewModel2 = this.$viewModel;
        Object m29325L5 = c6548fC2.m29325L();
        if (m29325L5 == obj) {
            m29325L5 = AbstractC11621je0.m31691t(new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$derivedTexts$1$1(flowViewModel2));
            c6548fC2.m29358j0(m29325L5);
        }
        InterfaceC10548d02 interfaceC10548d022 = (InterfaceC10548d02) m29325L5;
        FlowViewModel flowViewModel3 = this.$viewModel;
        Object m29325L6 = c6548fC2.m29325L();
        if (m29325L6 == obj) {
            m29325L6 = AbstractC11621je0.m31691t(new C2249x31143839(flowViewModel3));
            c6548fC2.m29358j0(m29325L6);
        }
        InterfaceC10548d02 interfaceC10548d023 = (InterfaceC10548d02) m29325L6;
        FlowViewModel flowViewModel4 = this.$viewModel;
        Object m29325L7 = c6548fC2.m29325L();
        if (m29325L7 == obj) {
            m29325L7 = AbstractC11621je0.m31691t(new C2250x326507d(flowViewModel4));
            c6548fC2.m29358j0(m29325L7);
        }
        InterfaceC10548d02 interfaceC10548d024 = (InterfaceC10548d02) m29325L7;
        FlowViewModel flowViewModel5 = this.$viewModel;
        Object m29325L8 = c6548fC2.m29325L();
        if (m29325L8 == obj) {
            m29325L8 = AbstractC11621je0.m31691t(new C2251xd488c22c(flowViewModel5));
            c6548fC2.m29358j0(m29325L8);
        }
        InterfaceC10548d02 interfaceC10548d025 = (InterfaceC10548d02) m29325L8;
        FlowViewModel flowViewModel6 = this.$viewModel;
        Object m29325L9 = c6548fC2.m29325L();
        if (m29325L9 == obj) {
            m29325L9 = AbstractC11621je0.m31691t(new C2248x22e86128(flowViewModel6));
            c6548fC2.m29358j0(m29325L9);
        }
        InterfaceC10548d02 interfaceC10548d026 = (InterfaceC10548d02) m29325L9;
        FlowViewModel flowViewModel7 = this.$viewModel;
        Object m29325L10 = c6548fC2.m29325L();
        if (m29325L10 == obj) {
            m29325L10 = AbstractC11621je0.m31691t(new C2247x3bc98bef(flowViewModel7));
            c6548fC2.m29358j0(m29325L10);
        }
        InterfaceC10548d02 interfaceC10548d027 = (InterfaceC10548d02) m29325L10;
        FlowViewModel flowViewModel8 = this.$viewModel;
        boolean m29349f2 = c6548fC2.m29349f(flowViewModel8);
        Object m29325L11 = c6548fC2.m29325L();
        if (m29349f2 || m29325L11 == obj) {
            m29325L11 = new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$dispatch$1$1(flowViewModel8);
            c6548fC2.m29358j0(m29325L11);
        }
        Function1 function12 = (Function1) m29325L11;
        FocusCommand focusCommand = (FocusCommand) interfaceC10548d026.getValue();
        c6548fC2.m29338Z(485984519);
        if (focusCommand != null) {
            InterfaceC9624Sa0 interfaceC9624Sa0 = (InterfaceC9624Sa0) c6548fC2.m29357j(AbstractC1277TC.f14552i);
            InterfaceC13400uX1 interfaceC13400uX1 = (InterfaceC13400uX1) c6548fC2.m29357j(AbstractC1277TC.f14559p);
            WeakHashMap weakHashMap = Xt2.f18073w;
            Boolean bool = (Boolean) C14084yj1.m36203g(c6548fC2).f18076c.f5862d.getValue();
            bool.getClass();
            function1 = function12;
            AbstractC9028Gz0.m2883h(c6548fC2, focusCommand, new C22457(focusCommand, this.$viewModel, interfaceC13400uX1, interfaceC9624Sa0, function12, AbstractC11621je0.m31653N(bool, c6548fC2), null));
        } else {
            function1 = function12;
        }
        c6548fC2.m29367p(false);
        C11021fv1 mo1432a = InsetWrapperKt.getLocalSafeAreaInsets().mo1432a(computeSafeAreaInsets);
        C11021fv1 mo1432a2 = InsetWrapperKt.getLocalScreenDimensions().mo1432a(screenDimensions);
        C11021fv1 mo1432a3 = CompositionLocalUtilsKt.getLocalScrollCommand().mo1432a(interfaceC10548d024.getValue());
        C11021fv1 mo1432a4 = CompositionLocalUtilsKt.getLocalTimerCommands().mo1432a(interfaceC10548d025.getValue());
        C11021fv1 mo1432a5 = CompositionLocalUtilsKt.getLocalFocusCommand().mo1432a(interfaceC10548d026.getValue());
        C11021fv1 mo1432a6 = CompositionLocalUtilsKt.getLocalCurrentFocusId().mo1432a(interfaceC10548d027.getValue());
        C11021fv1 mo1432a7 = CompositionLocalUtilsKt.getLocalDispatch().mo1432a(function1);
        AbstractC10695dv1 localResolveAssets = CompositionLocalUtilsKt.getLocalResolveAssets();
        boolean m29349f3 = c6548fC2.m29349f(interfaceC10548d02);
        Object m29325L12 = c6548fC2.m29325L();
        if (m29349f3 || m29325L12 == obj) {
            m29325L12 = new AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$8$1(interfaceC10548d02);
            c6548fC2.m29358j0(m29325L12);
        }
        AbstractC9028Gz0.m2873c(new C11021fv1[]{mo1432a, mo1432a2, mo1432a3, mo1432a4, mo1432a5, mo1432a6, mo1432a7, localResolveAssets.mo1432a(m29325L12), CompositionLocalUtilsKt.getLocalTexts().mo1432a(interfaceC10548d022.getValue()), CompositionLocalUtilsKt.getLocalResolveText().mo1432a(new C22469(this.$viewModel, interfaceC10548d022, interfaceC10548d023, interfaceC10548d02)), CompositionLocalUtilsKt.getLocalResolveState().mo1432a(new C223710(this.$viewModel)), EventDispatcherKt.getLocalEventDispatcher().mo1432a(this.$viewModel.getEventDispatcher())}, FB1.m2147S(c6548fC2, 137965635, new C223811(this.$viewModel, function1, this.$viewConfig, this.$userArgs)), c6548fC2, 56);
    }
}
