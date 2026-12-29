package com.adapty.internal.utils;

import com.adapty.internal.data.cloud.CloudRepository;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.InterfaceC9094Ie0;
import p000.J90;
import p000.P32;
import p000.Ti2;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R.\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R0\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, m32050d2 = {"Lcom/adapty/internal/utils/IPv4Retriever;", "", "", C5266r2.f37147e, "Lcom/adapty/internal/data/cloud/CloudRepository;", "cloudRepository", "Lcom/adapty/internal/utils/ConnectivityHelper;", "connectivityHelper", "<init>", "(ZLcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/utils/ConnectivityHelper;)V", "Ly90;", "", "getIPv4", "()Ly90;", "Z", "getDisabled", "()Z", "Lcom/adapty/internal/data/cloud/CloudRepository;", "Lcom/adapty/internal/utils/ConnectivityHelper;", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "LTi2;", "onValueReceived", "Lkotlin/jvm/functions/Function1;", "getOnValueReceived", "()Lkotlin/jvm/functions/Function1;", "setOnValueReceived", "(Lkotlin/jvm/functions/Function1;)V", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IPv4Retriever {
    private final CloudRepository cloudRepository;
    private final ConnectivityHelper connectivityHelper;
    private final boolean disabled;
    private Function1 onValueReceived;
    private volatile String value;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.IPv4Retriever$1", m28806f = "IPv4Retriever.kt", m28807l = {36}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.IPv4Retriever$1 */
    public static final class C21811 extends P32 implements Function2 {
        int label;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.IPv4Retriever$1$1", m28806f = "IPv4Retriever.kt", m28807l = {33, 34}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m32050d2 = {"LA90;", "", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "", "<anonymous>", "(LA90;Ljava/lang/Throwable;J)Z"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.utils.IPv4Retriever$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends P32 implements InterfaceC9094Ie0 {
            int label;
            final /* synthetic */ IPv4Retriever this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(IPv4Retriever iPv4Retriever, InterfaceC8489yF interfaceC8489yF) {
                super(4, interfaceC8489yF);
                this.this$0 = iPv4Retriever;
            }

            public final Object invoke(A90 a90, Throwable th, long j, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass1(this.this$0, interfaceC8489yF).invokeSuspend(Ti2.f14964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
            
                if (r6.waitForInternetConnectivity(r5) == r0) goto L15;
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
            
                return r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
            
                if (p000.FB1.m2152Y(1000, r5) == r0) goto L15;
             */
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
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 != r2) goto L10
                    p000.AbstractC13426uh0.m34954S(r6)
                    goto L39
                L10:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L18:
                    p000.AbstractC13426uh0.m34954S(r6)
                    goto L2a
                L1c:
                    p000.AbstractC13426uh0.m34954S(r6)
                    r5.label = r3
                    r3 = 1000(0x3e8, double:4.94E-321)
                    java.lang.Object r6 = p000.FB1.m2152Y(r3, r5)
                    if (r6 != r0) goto L2a
                    goto L38
                L2a:
                    com.adapty.internal.utils.IPv4Retriever r6 = r5.this$0
                    com.adapty.internal.utils.ConnectivityHelper r6 = com.adapty.internal.utils.IPv4Retriever.access$getConnectivityHelper$p(r6)
                    r5.label = r2
                    java.lang.Object r6 = r6.waitForInternetConnectivity(r5)
                    if (r6 != r0) goto L39
                L38:
                    return r0
                L39:
                    java.lang.Boolean r6 = java.lang.Boolean.TRUE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.IPv4Retriever.C21811.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // p000.InterfaceC9094Ie0
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return invoke((A90) obj, (Throwable) obj2, ((Number) obj3).longValue(), (InterfaceC8489yF) obj4);
            }
        }

        @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.IPv4Retriever$1$2", m28806f = "IPv4Retriever.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.utils.IPv4Retriever$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends P32 implements InterfaceC9040He0 {
            int label;

            public AnonymousClass2(InterfaceC8489yF interfaceC8489yF) {
                super(3, interfaceC8489yF);
            }

            @Override // p000.InterfaceC9040He0
            public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass2(interfaceC8489yF).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                return Ti2.f14964a;
            }
        }

        public C21811(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return IPv4Retriever.this.new C21811(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C21811) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                J90 j90 = new J90(new J90(IPv4Retriever.this.getIPv4(), new AnonymousClass1(IPv4Retriever.this, null)), new AnonymousClass2(null));
                this.label = 1;
                if (C90.m1105r(j90, this) == enumC1281TG) {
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

    public IPv4Retriever(boolean z, CloudRepository cloudRepository, ConnectivityHelper connectivityHelper) {
        AbstractC10379bz0.m10865q(cloudRepository, "cloudRepository");
        AbstractC10379bz0.m10865q(connectivityHelper, "connectivityHelper");
        this.disabled = z;
        this.cloudRepository = cloudRepository;
        this.connectivityHelper = connectivityHelper;
        if (z) {
            return;
        }
        UtilsKt.execute(new C21811(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 getIPv4() {
        return new C6556fK(new IPv4Retriever$getIPv4$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setValue(String str) {
        Function1 function1;
        this.value = str;
        if (str == null || (function1 = this.onValueReceived) == null) {
            return;
        }
        function1.invoke(str);
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    public final Function1 getOnValueReceived() {
        return this.onValueReceived;
    }

    public final String getValue() {
        return this.value;
    }

    public final void setOnValueReceived(Function1 function1) {
        this.onValueReceived = function1;
    }
}
