package com.adapty.internal.data.cloud;

import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.utils.LifecycleManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C10612dQ1;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.O90;
import p000.P32;
import p000.S31;
import p000.Ti2;
import p000.W90;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1", m28806f = "AnalyticsEventQueueDispatcher.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AnalyticsEventQueueDispatcher$startProcessingEvents$1 extends P32 implements Function2 {
    int label;
    final /* synthetic */ AnalyticsEventQueueDispatcher this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1", m28806f = "AnalyticsEventQueueDispatcher.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/AnalyticsEvent;", "event", "Ly90;", "LTi2;", "<anonymous>", "(Lcom/adapty/internal/data/models/AnalyticsEvent;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1 */
    public static final class C20941 extends P32 implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AnalyticsEventQueueDispatcher this$0;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$1", m28806f = "AnalyticsEventQueueDispatcher.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m32050d2 = {"<anonymous>", "", "", "it", ""}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends P32 implements Function2 {
            int label;
            final /* synthetic */ AnalyticsEventQueueDispatcher this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher, InterfaceC8489yF interfaceC8489yF) {
                super(2, interfaceC8489yF);
                this.this$0 = analyticsEventQueueDispatcher;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass1(this.this$0, interfaceC8489yF);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (InterfaceC8489yF) obj2);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                List fetchEventsExcludedFromSending;
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                fetchEventsExcludedFromSending = this.this$0.fetchEventsExcludedFromSending();
                return fetchEventsExcludedFromSending;
            }

            public final Object invoke(boolean z, InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }
        }

        @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$2", m28806f = "AnalyticsEventQueueDispatcher.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_START_EVENT_VALUE, Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT_VALUE}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"", "", "excludedEvents", "Ly90;", "LTi2;", "<anonymous>", "(Ljava/util/List;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends P32 implements Function2 {
            final /* synthetic */ AnalyticsEvent $event;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AnalyticsEventQueueDispatcher this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher, AnalyticsEvent analyticsEvent, InterfaceC8489yF interfaceC8489yF) {
                super(2, interfaceC8489yF);
                this.this$0 = analyticsEventQueueDispatcher;
                this.$event = analyticsEvent;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$event, interfaceC8489yF);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
            
                if (r8 == r0) goto L15;
             */
            @Override // p000.AbstractC7556km
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    TG r0 = p000.EnumC1281TG.f14601a
                    int r1 = r7.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r3) goto L1c
                    if (r1 != r2) goto L14
                    java.lang.Object r0 = r7.L$0
                    java.util.List r0 = (java.util.List) r0
                    p000.AbstractC13426uh0.m34954S(r8)
                    goto L51
                L14:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r0)
                    throw r8
                L1c:
                    p000.AbstractC13426uh0.m34954S(r8)
                    goto L38
                L20:
                    p000.AbstractC13426uh0.m34954S(r8)
                    java.lang.Object r8 = r7.L$0
                    java.util.List r8 = (java.util.List) r8
                    com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher r1 = r7.this$0
                    com.adapty.internal.data.models.AnalyticsEvent r4 = r7.$event
                    boolean r4 = r4.isSystemLog()
                    r7.label = r3
                    java.lang.Object r8 = com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher.access$prepareData(r1, r8, r4, r7)
                    if (r8 != r0) goto L38
                    goto L4e
                L38:
                    kotlin.Pair r8 = (kotlin.Pair) r8
                    java.lang.Object r1 = r8.f51157a
                    java.util.List r1 = (java.util.List) r1
                    java.lang.Object r8 = r8.f51158b
                    java.util.List r8 = (java.util.List) r8
                    com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher r3 = r7.this$0
                    r7.L$0 = r8
                    r7.label = r2
                    java.lang.Object r1 = com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher.access$sendData(r3, r1, r7)
                    if (r1 != r0) goto L4f
                L4e:
                    return r0
                L4f:
                    r0 = r8
                    r8 = r1
                L51:
                    r1 = r8
                    y90 r1 = (p000.InterfaceC13999y90) r1
                    r5 = 2
                    r6 = 0
                    r2 = 3
                    r4 = 0
                    y90 r8 = com.adapty.internal.utils.UtilsKt.retryIfNecessary$default(r1, r2, r4, r5, r6)
                    com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher r1 = r7.this$0
                    com.adapty.internal.data.models.AnalyticsEvent r2 = r7.$event
                    com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$2$invokeSuspend$$inlined$map$1 r3 = new com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$2$invokeSuspend$$inlined$map$1
                    r3.<init>()
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1.C20941.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(List<String> list, InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass2) create(list, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }
        }

        @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$3", m28806f = "AnalyticsEventQueueDispatcher.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LTi2;", "it", "<anonymous>", "(V)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends P32 implements Function2 {
            int label;
            final /* synthetic */ AnalyticsEventQueueDispatcher this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher, InterfaceC8489yF interfaceC8489yF) {
                super(2, interfaceC8489yF);
                this.this$0 = analyticsEventQueueDispatcher;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass3(this.this$0, interfaceC8489yF);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Ti2 ti2, InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass3) create(ti2, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                obj2 = this.this$0.dataRemoteSemaphore;
                ((C10612dQ1) obj2).m28821c();
                return Ti2.f14964a;
            }
        }

        @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$4", m28806f = "AnalyticsEventQueueDispatcher.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "LTi2;", "", "it", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher$startProcessingEvents$1$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends P32 implements InterfaceC9040He0 {
            int label;
            final /* synthetic */ AnalyticsEventQueueDispatcher this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher, InterfaceC8489yF interfaceC8489yF) {
                super(3, interfaceC8489yF);
                this.this$0 = analyticsEventQueueDispatcher;
            }

            @Override // p000.InterfaceC9040He0
            public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass4(this.this$0, interfaceC8489yF).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                obj2 = this.this$0.dataRemoteSemaphore;
                ((C10612dQ1) obj2).m28821c();
                return Ti2.f14964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20941(AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = analyticsEventQueueDispatcher;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C20941 c20941 = new C20941(this.this$0, interfaceC8489yF);
            c20941.L$0 = obj;
            return c20941;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AnalyticsEvent analyticsEvent, InterfaceC8489yF interfaceC8489yF) {
            return ((C20941) create(analyticsEvent, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            AnalyticsEvent analyticsEvent;
            LifecycleManager lifecycleManager;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                AnalyticsEvent analyticsEvent2 = (AnalyticsEvent) this.L$0;
                obj2 = this.this$0.dataRemoteSemaphore;
                this.L$0 = analyticsEvent2;
                this.label = 1;
                if (((C10612dQ1) obj2).m28819a(this) == enumC1281TG) {
                    return enumC1281TG;
                }
                analyticsEvent = analyticsEvent2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                analyticsEvent = (AnalyticsEvent) this.L$0;
                AbstractC13426uh0.m34954S(obj);
            }
            lifecycleManager = this.this$0.lifecycleManager;
            return new J90(new W90(C90.m1054F(C90.m1068T(lifecycleManager.onActivateAllowed(), new AnonymousClass1(this.this$0, null)), new AnonymousClass2(this.this$0, analyticsEvent, null)), new AnonymousClass3(this.this$0, null), 2), new AnonymousClass4(this.this$0, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEventQueueDispatcher$startProcessingEvents$1(AnalyticsEventQueueDispatcher analyticsEventQueueDispatcher, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = analyticsEventQueueDispatcher;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AnalyticsEventQueueDispatcher$startProcessingEvents$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AnalyticsEventQueueDispatcher$startProcessingEvents$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        S31 s31;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            s31 = this.this$0.eventFlow;
            O90 m1054F = C90.m1054F(s31, new C20941(this.this$0, null));
            this.label = 1;
            if (C90.m1105r(m1054F, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
