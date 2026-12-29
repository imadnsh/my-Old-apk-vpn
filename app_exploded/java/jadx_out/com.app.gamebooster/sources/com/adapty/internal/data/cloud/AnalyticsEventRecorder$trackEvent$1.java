package com.adapty.internal.data.cloud;

import com.adapty.utils.ErrorCallback;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.P32;
import p000.Ti2;
import p000.W90;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventRecorder$trackEvent$1", m28806f = "AnalyticsEventRecorder.kt", m28807l = {65}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AnalyticsEventRecorder$trackEvent$1 extends P32 implements Function2 {
    final /* synthetic */ ErrorCallback $completion;
    final /* synthetic */ String $eventName;
    final /* synthetic */ Function2 $onEventRegistered;
    final /* synthetic */ Map<String, Object> $subMap;
    int label;
    final /* synthetic */ AnalyticsEventRecorder this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.AnalyticsEventRecorder$trackEvent$1$1", m28806f = "AnalyticsEventRecorder.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.SDK_INIT_API_VALUE, Sdk.SDKMetric.SDKMetricType.AD_START_EVENT_VALUE, Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LA90;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.data.cloud.AnalyticsEventRecorder$trackEvent$1$1 */
    public static final class C20951 extends P32 implements Function2 {
        final /* synthetic */ String $eventName;
        final /* synthetic */ Function2 $onEventRegistered;
        final /* synthetic */ Map<String, Object> $subMap;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AnalyticsEventRecorder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20951(AnalyticsEventRecorder analyticsEventRecorder, String str, Map<String, ? extends Object> map, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = analyticsEventRecorder;
            this.$eventName = str;
            this.$subMap = map;
            this.$onEventRegistered = function2;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C20951 c20951 = new C20951(this.this$0, this.$eventName, this.$subMap, this.$onEventRegistered, interfaceC8489yF);
            c20951.L$0 = obj;
            return c20951;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
            return ((C20951) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
        
            if (r6 == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0085 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0086 A[RETURN] */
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
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L34
                if (r1 == r6) goto L27
                if (r1 == r5) goto L1f
                if (r1 != r4) goto L17
                p000.AbstractC13426uh0.m34954S(r10)
                goto L86
            L17:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1f:
                java.lang.Object r1 = r9.L$0
                A90 r1 = (p000.A90) r1
                p000.AbstractC13426uh0.m34954S(r10)
                goto L7a
            L27:
                java.lang.Object r1 = r9.L$1
                com.adapty.internal.data.models.AnalyticsEvent r1 = (com.adapty.internal.data.models.AnalyticsEvent) r1
                java.lang.Object r6 = r9.L$0
                A90 r6 = (p000.A90) r6
                p000.AbstractC13426uh0.m34954S(r10)
                r10 = r6
                goto L6a
            L34:
                p000.AbstractC13426uh0.m34954S(r10)
                java.lang.Object r10 = r9.L$0
                A90 r10 = (p000.A90) r10
                com.adapty.internal.data.cloud.AnalyticsEventRecorder r1 = r9.this$0
                com.adapty.internal.data.cache.CacheRepository r1 = com.adapty.internal.data.cloud.AnalyticsEventRecorder.access$getCacheRepository$p(r1)
                com.adapty.internal.data.models.NetConfig r1 = r1.getNetConfig()
                java.util.List r1 = r1.getEventsExcludedFromRecording()
                java.lang.String r7 = r9.$eventName
                boolean r1 = r1.contains(r7)
                if (r1 != 0) goto L7b
                com.adapty.internal.data.cloud.AnalyticsEventRecorder r1 = r9.this$0
                java.lang.String r7 = r9.$eventName
                java.util.Map<java.lang.String, java.lang.Object> r8 = r9.$subMap
                com.adapty.internal.data.models.AnalyticsEvent r1 = com.adapty.internal.data.cloud.AnalyticsEventRecorder.access$createEvent(r1, r7, r8)
                com.adapty.internal.data.cloud.AnalyticsEventRecorder r7 = r9.this$0
                r9.L$0 = r10
                r9.L$1 = r1
                r9.label = r6
                java.lang.Object r6 = com.adapty.internal.data.cloud.AnalyticsEventRecorder.access$retainEvent(r7, r1, r9)
                if (r6 != r0) goto L6a
                goto L85
            L6a:
                kotlin.jvm.functions.Function2 r6 = r9.$onEventRegistered
                r9.L$0 = r10
                r9.L$1 = r3
                r9.label = r5
                java.lang.Object r1 = r6.invoke(r1, r9)
                if (r1 != r0) goto L79
                goto L85
            L79:
                r1 = r10
            L7a:
                r10 = r1
            L7b:
                r9.L$0 = r3
                r9.label = r4
                java.lang.Object r10 = r10.emit(r2, r9)
                if (r10 != r0) goto L86
            L85:
                return r0
            L86:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.AnalyticsEventRecorder$trackEvent$1.C20951.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsEventRecorder$trackEvent$1(AnalyticsEventRecorder analyticsEventRecorder, String str, Map<String, ? extends Object> map, Function2 function2, ErrorCallback errorCallback, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = analyticsEventRecorder;
        this.$eventName = str;
        this.$subMap = map;
        this.$onEventRegistered = function2;
        this.$completion = errorCallback;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AnalyticsEventRecorder$trackEvent$1(this.this$0, this.$eventName, this.$subMap, this.$onEventRegistered, this.$completion, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AnalyticsEventRecorder$trackEvent$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C6556fK c6556fK = new C6556fK(new C20951(this.this$0, this.$eventName, this.$subMap, this.$onEventRegistered, null));
            ErrorCallback errorCallback = this.$completion;
            InterfaceC13999y90 w90 = errorCallback != null ? new W90(new J90(c6556fK, new AnalyticsEventRecorder$trackEvent$1$2$1(errorCallback, null)), new AnalyticsEventRecorder$trackEvent$1$2$2(errorCallback, null), 2) : new J90(c6556fK, new AnalyticsEventRecorder$trackEvent$1$2$3(null));
            this.label = 1;
            if (C90.m1105r(w90, this) == enumC1281TG) {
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
