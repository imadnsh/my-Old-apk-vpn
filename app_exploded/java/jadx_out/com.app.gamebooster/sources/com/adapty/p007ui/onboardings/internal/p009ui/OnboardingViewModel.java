package com.adapty.p007ui.onboardings.internal.p009ui;

import com.adapty.Adapty;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adapty.p007ui.onboardings.AdaptyOnboardingConfiguration;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingLoadedAction;
import com.adapty.p007ui.onboardings.errors.AdaptyOnboardingError;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.adapty.p007ui.onboardings.internal.serialization.OnboardingCommonDeserializer;
import com.adapty.p007ui.onboardings.internal.util.OneOf;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.AbstractC12305no2;
import p000.C11574jI1;
import p000.C12577pT1;
import p000.C13034sD1;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.S31;
import p000.Ti2;
import p000.U51;

@Metadata(m32049d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R \u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010 R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0!8\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010%R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010 R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020,0!8\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%R$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00109\u001a\u0004\b?\u0010;\"\u0004\b@\u0010=¨\u0006A"}, m32050d2 = {"Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;", "Lno2;", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;", "deserializer", "<init>", "(Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;)V", "Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;", "event", "LTi2;", "handleAnalyticsEvent", "(Lcom/adapty/ui/onboardings/events/AdaptyOnboardingAnalyticsEvent;)V", "", "message", "processMessage", "(Ljava/lang/String;)V", "Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;", "error", "emitError", "(Lcom/adapty/ui/onboardings/errors/AdaptyOnboardingError;)V", "clearState", "()V", "Lcom/adapty/ui/onboardings/internal/serialization/OnboardingCommonDeserializer;", "Ljava/util/concurrent/atomic/AtomicLong;", "sessionCounter", "Ljava/util/concurrent/atomic/AtomicLong;", "", "currentSessionId", "J", "LS31;", "Lcom/adapty/ui/onboardings/internal/ui/SessionedEmission;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;", "_actions", "LS31;", "Ly90;", "actions", "Ly90;", "getActions", "()Ly90;", "_analytics", "analytics", "getAnalytics", "_errors", BackendInternalErrorDeserializer.ERRORS, "getErrors", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;", "_onboardingLoaded", "onboardingLoaded", "getOnboardingLoaded", "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "onboardingConfig", "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "getOnboardingConfig", "()Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "setOnboardingConfig", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;)V", "", "hasFinishedLoading", "Z", "getHasFinishedLoading", "()Z", "setHasFinishedLoading", "(Z)V", "safeAreaPaddings", "getSafeAreaPaddings", "setSafeAreaPaddings", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OnboardingViewModel extends AbstractC12305no2 {
    private final S31 _actions;
    private final S31 _analytics;
    private final S31 _errors;
    private final S31 _onboardingLoaded;
    private final InterfaceC13999y90 actions;
    private final InterfaceC13999y90 analytics;
    private long currentSessionId;
    private final OnboardingCommonDeserializer deserializer;
    private final InterfaceC13999y90 errors;
    private boolean hasFinishedLoading;
    private AdaptyOnboardingConfiguration onboardingConfig;
    private final InterfaceC13999y90 onboardingLoaded;
    private boolean safeAreaPaddings;
    private final AtomicLong sessionCounter;

    public OnboardingViewModel(OnboardingCommonDeserializer onboardingCommonDeserializer) {
        AbstractC10379bz0.m10865q(onboardingCommonDeserializer, "deserializer");
        this.deserializer = onboardingCommonDeserializer;
        AtomicLong atomicLong = new AtomicLong(0L);
        this.sessionCounter = atomicLong;
        this.currentSessionId = atomicLong.incrementAndGet();
        C12577pT1 m7245d = U51.m7245d(0, 1, null, 5);
        this._actions = m7245d;
        final C13034sD1 c13034sD1 = new C13034sD1(m7245d);
        final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$1$2 */
            public static final class C23392<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ OnboardingViewModel this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$1$2", m28806f = "OnboardingViewModel.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C23392.this.emit(null, this);
                    }
                }

                public C23392(A90 a90, OnboardingViewModel onboardingViewModel) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = onboardingViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, p000.InterfaceC8489yF r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$1.C23392.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$1$2$1 r0 = (com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$1.C23392.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$1$2$1 r0 = new com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$1$2$1
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L4e
                    L27:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r10)
                        A90 r10 = r8.$this_unsafeFlow
                        r2 = r9
                        com.adapty.ui.onboardings.internal.ui.SessionedEmission r2 = (com.adapty.p007ui.onboardings.internal.p009ui.SessionedEmission) r2
                        long r4 = r2.getSessionId()
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel r2 = r8.this$0
                        long r6 = com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel.access$getCurrentSessionId$p(r2)
                        int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                        if (r2 != 0) goto L4e
                        r0.label = r3
                        java.lang.Object r9 = r10.emit(r9, r0)
                        if (r9 != r1) goto L4e
                        return r1
                    L4e:
                        Ti2 r9 = p000.Ti2.f14964a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$1.C23392.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C23392(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        this.actions = new InterfaceC13999y90() { // from class: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$1$2 */
            public static final class C23432<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$1$2", m28806f = "OnboardingViewModel.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C23432.this.emit(null, this);
                    }
                }

                public C23432(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$1.C23432.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$1$2$1 r0 = (com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$1.C23432.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$1$2$1 r0 = new com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L43
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        com.adapty.ui.onboardings.internal.ui.SessionedEmission r5 = (com.adapty.p007ui.onboardings.internal.p009ui.SessionedEmission) r5
                        java.lang.Object r5 = r5.getValue()
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L43
                        return r1
                    L43:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$1.C23432.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C23432(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        C12577pT1 m7245d2 = U51.m7245d(0, 1, null, 5);
        this._analytics = m7245d2;
        final C13034sD1 c13034sD12 = new C13034sD1(m7245d2);
        final InterfaceC13999y90 interfaceC13999y902 = new InterfaceC13999y90() { // from class: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$2

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$2$2 */
            public static final class C23402<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ OnboardingViewModel this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$2$2", m28806f = "OnboardingViewModel.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C23402.this.emit(null, this);
                    }
                }

                public C23402(A90 a90, OnboardingViewModel onboardingViewModel) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = onboardingViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, p000.InterfaceC8489yF r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$2.C23402.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$2$2$1 r0 = (com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$2.C23402.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$2$2$1 r0 = new com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$2$2$1
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L4e
                    L27:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r10)
                        A90 r10 = r8.$this_unsafeFlow
                        r2 = r9
                        com.adapty.ui.onboardings.internal.ui.SessionedEmission r2 = (com.adapty.p007ui.onboardings.internal.p009ui.SessionedEmission) r2
                        long r4 = r2.getSessionId()
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel r2 = r8.this$0
                        long r6 = com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel.access$getCurrentSessionId$p(r2)
                        int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                        if (r2 != 0) goto L4e
                        r0.label = r3
                        java.lang.Object r9 = r10.emit(r9, r0)
                        if (r9 != r1) goto L4e
                        return r1
                    L4e:
                        Ti2 r9 = p000.Ti2.f14964a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$2.C23402.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C23402(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        this.analytics = new InterfaceC13999y90() { // from class: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$2

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$2$2 */
            public static final class C23442<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$2$2", m28806f = "OnboardingViewModel.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C23442.this.emit(null, this);
                    }
                }

                public C23442(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$2.C23442.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$2$2$1 r0 = (com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$2.C23442.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$2$2$1 r0 = new com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$2$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L43
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        com.adapty.ui.onboardings.internal.ui.SessionedEmission r5 = (com.adapty.p007ui.onboardings.internal.p009ui.SessionedEmission) r5
                        java.lang.Object r5 = r5.getValue()
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L43
                        return r1
                    L43:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$2.C23442.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C23442(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        C12577pT1 m7245d3 = U51.m7245d(0, 1, null, 5);
        this._errors = m7245d3;
        final C13034sD1 c13034sD13 = new C13034sD1(m7245d3);
        final InterfaceC13999y90 interfaceC13999y903 = new InterfaceC13999y90() { // from class: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$3

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$3$2 */
            public static final class C23412<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ OnboardingViewModel this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$3$2", m28806f = "OnboardingViewModel.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$3$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C23412.this.emit(null, this);
                    }
                }

                public C23412(A90 a90, OnboardingViewModel onboardingViewModel) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = onboardingViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, p000.InterfaceC8489yF r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$3.C23412.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$3$2$1 r0 = (com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$3.C23412.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$3$2$1 r0 = new com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$3$2$1
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L4e
                    L27:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r10)
                        A90 r10 = r8.$this_unsafeFlow
                        r2 = r9
                        com.adapty.ui.onboardings.internal.ui.SessionedEmission r2 = (com.adapty.p007ui.onboardings.internal.p009ui.SessionedEmission) r2
                        long r4 = r2.getSessionId()
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel r2 = r8.this$0
                        long r6 = com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel.access$getCurrentSessionId$p(r2)
                        int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                        if (r2 != 0) goto L4e
                        r0.label = r3
                        java.lang.Object r9 = r10.emit(r9, r0)
                        if (r9 != r1) goto L4e
                        return r1
                    L4e:
                        Ti2 r9 = p000.Ti2.f14964a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$3.C23412.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C23412(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        this.errors = new InterfaceC13999y90() { // from class: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$3

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$3$2 */
            public static final class C23452<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$3$2", m28806f = "OnboardingViewModel.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$3$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C23452.this.emit(null, this);
                    }
                }

                public C23452(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$3.C23452.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$3$2$1 r0 = (com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$3.C23452.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$3$2$1 r0 = new com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$3$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L43
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        com.adapty.ui.onboardings.internal.ui.SessionedEmission r5 = (com.adapty.p007ui.onboardings.internal.p009ui.SessionedEmission) r5
                        java.lang.Object r5 = r5.getValue()
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L43
                        return r1
                    L43:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$3.C23452.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C23452(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        C12577pT1 m7245d4 = U51.m7245d(0, 1, null, 5);
        this._onboardingLoaded = m7245d4;
        final C13034sD1 c13034sD14 = new C13034sD1(m7245d4);
        final InterfaceC13999y90 interfaceC13999y904 = new InterfaceC13999y90() { // from class: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$4

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$4$2 */
            public static final class C23422<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ OnboardingViewModel this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$4$2", m28806f = "OnboardingViewModel.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$4$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C23422.this.emit(null, this);
                    }
                }

                public C23422(A90 a90, OnboardingViewModel onboardingViewModel) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = onboardingViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, p000.InterfaceC8489yF r10) {
                    /*
                        r8 = this;
                        boolean r0 = r10 instanceof com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$4.C23422.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r10
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$4$2$1 r0 = (com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$4.C23422.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$4$2$1 r0 = new com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$filter$4$2$1
                        r0.<init>(r10)
                    L18:
                        java.lang.Object r10 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r10)
                        goto L4e
                    L27:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r10)
                        A90 r10 = r8.$this_unsafeFlow
                        r2 = r9
                        com.adapty.ui.onboardings.internal.ui.SessionedEmission r2 = (com.adapty.p007ui.onboardings.internal.p009ui.SessionedEmission) r2
                        long r4 = r2.getSessionId()
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel r2 = r8.this$0
                        long r6 = com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel.access$getCurrentSessionId$p(r2)
                        int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                        if (r2 != 0) goto L4e
                        r0.label = r3
                        java.lang.Object r9 = r10.emit(r9, r0)
                        if (r9 != r1) goto L4e
                        return r1
                    L4e:
                        Ti2 r9 = p000.Ti2.f14964a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$filter$4.C23422.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C23422(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        this.onboardingLoaded = new InterfaceC13999y90() { // from class: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$4

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$4$2 */
            public static final class C23462<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$4$2", m28806f = "OnboardingViewModel.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$4$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C23462.this.emit(null, this);
                    }
                }

                public C23462(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$4.C23462.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$4$2$1 r0 = (com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$4.C23462.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$4$2$1 r0 = new com.adapty.ui.onboardings.internal.ui.OnboardingViewModel$special$$inlined$map$4$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L43
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        com.adapty.ui.onboardings.internal.ui.SessionedEmission r5 = (com.adapty.p007ui.onboardings.internal.p009ui.SessionedEmission) r5
                        java.lang.Object r5 = r5.getValue()
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L43
                        return r1
                    L43:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel$special$$inlined$map$4.C23462.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C23462(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        this.safeAreaPaddings = true;
    }

    private final void handleAnalyticsEvent(AdaptyOnboardingAnalyticsEvent event) {
        AdaptyOnboardingConfiguration adaptyOnboardingConfiguration;
        this._analytics.mo6630b(new SessionedEmission(event, this.currentSessionId));
        if (!(event instanceof AdaptyOnboardingAnalyticsEvent.ScreenPresented) || (adaptyOnboardingConfiguration = this.onboardingConfig) == null) {
            return;
        }
        Adapty.INSTANCE.logShowOnboardingInternal$adapty_release(adaptyOnboardingConfiguration.getOnboarding(), event.getMeta().getScreenClientId(), event.getMeta().getScreenIndex(), event.getMeta().isLastScreen());
    }

    public final void clearState() {
        this.hasFinishedLoading = false;
        this.onboardingConfig = null;
        this.safeAreaPaddings = true;
        this.currentSessionId = this.sessionCounter.incrementAndGet();
    }

    public final void emitError(AdaptyOnboardingError error) {
        AbstractC10379bz0.m10865q(error, "error");
        this._errors.mo6630b(new SessionedEmission(error, this.currentSessionId));
    }

    public final InterfaceC13999y90 getActions() {
        return this.actions;
    }

    public final InterfaceC13999y90 getAnalytics() {
        return this.analytics;
    }

    public final InterfaceC13999y90 getErrors() {
        return this.errors;
    }

    public final boolean getHasFinishedLoading() {
        return this.hasFinishedLoading;
    }

    public final AdaptyOnboardingConfiguration getOnboardingConfig() {
        return this.onboardingConfig;
    }

    public final InterfaceC13999y90 getOnboardingLoaded() {
        return this.onboardingLoaded;
    }

    public final boolean getSafeAreaPaddings() {
        return this.safeAreaPaddings;
    }

    public final void processMessage(String message) {
        AbstractC10379bz0.m10865q(message, "message");
        Object mo36626deserializeIoAF18A = this.deserializer.mo36626deserializeIoAF18A(message);
        Throwable m31478a = C11574jI1.m31478a(mo36626deserializeIoAF18A);
        if (m31478a != null) {
            emitError(new AdaptyOnboardingError.Unknown(m31478a));
            return;
        }
        OneOf oneOf = (OneOf) mo36626deserializeIoAF18A;
        if (!(oneOf instanceof OneOf.First)) {
            if (!(oneOf instanceof OneOf.Second)) {
                throw new NoWhenBranchMatchedException();
            }
            handleAnalyticsEvent((AdaptyOnboardingAnalyticsEvent) ((OneOf.Second) oneOf).getValue());
        } else {
            OneOf.First first = (OneOf.First) oneOf;
            if (((AdaptyOnboardingAction) first.getValue()) instanceof AdaptyOnboardingLoadedAction) {
                this._onboardingLoaded.mo6630b(new SessionedEmission(first.getValue(), this.currentSessionId));
            } else {
                this._actions.mo6630b(new SessionedEmission(first.getValue(), this.currentSessionId));
            }
        }
    }

    public final void setHasFinishedLoading(boolean z) {
        this.hasFinishedLoading = z;
    }

    public final void setOnboardingConfig(AdaptyOnboardingConfiguration adaptyOnboardingConfiguration) {
        this.onboardingConfig = adaptyOnboardingConfiguration;
    }

    public final void setSafeAreaPaddings(boolean z) {
        this.safeAreaPaddings = z;
    }
}
