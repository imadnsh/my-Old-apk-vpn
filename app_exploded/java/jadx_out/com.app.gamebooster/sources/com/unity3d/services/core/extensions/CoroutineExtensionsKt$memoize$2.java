package com.unity3d.services.core.extensions;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.C11537j41;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8235uQ;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2", m28806f = "CoroutineExtensions.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.SDK_INIT_API_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LSG;", "<anonymous>"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CoroutineExtensionsKt$memoize$2 extends P32 implements Function2 {
    final /* synthetic */ Function1 $action;
    final /* synthetic */ Object $key;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineExtensionsKt$memoize$2(Object obj, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$key = obj;
        this.$action = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        CoroutineExtensionsKt$memoize$2 coroutineExtensionsKt$memoize$2 = new CoroutineExtensionsKt$memoize$2(this.$key, this.$action, interfaceC8489yF);
        coroutineExtensionsKt$memoize$2.L$0 = obj;
        return coroutineExtensionsKt$memoize$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((CoroutineExtensionsKt$memoize$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC1218SG interfaceC1218SG;
        Object obj2;
        Function1 function1;
        Mutex mutex;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                interfaceC1218SG = (InterfaceC1218SG) this.L$0;
                Mutex mutex2 = CoroutineExtensionsKt.getMutex();
                Object obj3 = this.$key;
                Function1 function12 = this.$action;
                this.L$0 = interfaceC1218SG;
                this.L$1 = mutex2;
                this.L$2 = obj3;
                this.L$3 = function12;
                this.label = 1;
                C11537j41 c11537j41 = (C11537j41) mutex2;
                if (c11537j41.m31419e(this) != enumC1281TG) {
                    obj2 = obj3;
                    function1 = function12;
                    mutex = c11537j41;
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                return obj;
            }
            function1 = (Function1) this.L$3;
            obj2 = this.L$2;
            mutex = (Mutex) this.L$1;
            interfaceC1218SG = (InterfaceC1218SG) this.L$0;
            AbstractC13426uh0.m34954S(obj);
            LinkedHashMap<Object, InterfaceC8235uQ> deferreds = CoroutineExtensionsKt.getDeferreds();
            InterfaceC8235uQ interfaceC8235uQ = deferreds.get(obj2);
            if (interfaceC8235uQ == null) {
                interfaceC8235uQ = AbstractC13263th0.m34710c(interfaceC1218SG, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(function1, null));
                deferreds.put(obj2, interfaceC8235uQ);
            }
            InterfaceC8235uQ interfaceC8235uQ2 = interfaceC8235uQ;
            ((C11537j41) mutex).m31421g(null);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 2;
            Object mo5929G = interfaceC8235uQ2.mo5929G(this);
            return mo5929G == enumC1281TG ? enumC1281TG : mo5929G;
        } catch (Throwable th) {
            ((C11537j41) mutex).m31421g(null);
            throw th;
        }
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.L$0;
        Mutex mutex = CoroutineExtensionsKt.getMutex();
        Object obj2 = this.$key;
        Function1 function1 = this.$action;
        C11537j41 c11537j41 = (C11537j41) mutex;
        c11537j41.m31419e(this);
        try {
            LinkedHashMap<Object, InterfaceC8235uQ> deferreds = CoroutineExtensionsKt.getDeferreds();
            InterfaceC8235uQ interfaceC8235uQ = deferreds.get(obj2);
            if (interfaceC8235uQ == null) {
                interfaceC8235uQ = AbstractC13263th0.m34710c(interfaceC1218SG, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(function1, null));
                deferreds.put(obj2, interfaceC8235uQ);
            }
            InterfaceC8235uQ interfaceC8235uQ2 = interfaceC8235uQ;
            c11537j41.m31421g(null);
            return interfaceC8235uQ2.mo5929G(this);
        } catch (Throwable th) {
            c11537j41.m31421g(null);
            throw th;
        }
    }
}
