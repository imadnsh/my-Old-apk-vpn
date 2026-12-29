package com.unity3d.ads.core.domain;

import android.content.Context;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.core.LegacyHttpClient;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidHttpClientProvider$createHttpClient$client$1", m28806f = "AndroidHttpClientProvider.kt", m28807l = {100}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/services/core/network/core/HttpClient;", "<anonymous>", "(LSG;)Lcom/unity3d/services/core/network/core/HttpClient;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidHttpClientProvider$createHttpClient$client$1 extends P32 implements Function2 {
    final /* synthetic */ HttpClientSelection $selectedHttpClient;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidHttpClientProvider this$0;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HttpClientSelection.values().length];
            try {
                iArr[HttpClientSelection.OKHTTP3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpClientSelection.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidHttpClientProvider$createHttpClient$client$1(HttpClientSelection httpClientSelection, AndroidHttpClientProvider androidHttpClientProvider, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$selectedHttpClient = httpClientSelection;
        this.this$0 = androidHttpClientProvider;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AndroidHttpClientProvider$createHttpClient$client$1 androidHttpClientProvider$createHttpClient$client$1 = new AndroidHttpClientProvider$createHttpClient$client$1(this.$selectedHttpClient, this.this$0, interfaceC8489yF);
        androidHttpClientProvider$createHttpClient$client$1.L$0 = obj;
        return androidHttpClientProvider$createHttpClient$client$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidHttpClientProvider$createHttpClient$client$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ISDKDispatchers iSDKDispatchers;
        ApplicationContextProvider applicationContextProvider;
        ISDKDispatchers iSDKDispatchers2;
        Logger logger;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.$selectedHttpClient.ordinal()];
            if (i2 == 1) {
                return this.this$0.getOkHttp3Client();
            }
            if (i2 == 2) {
                iSDKDispatchers = this.this$0.dispatchers;
                return new LegacyHttpClient(iSDKDispatchers);
            }
            applicationContextProvider = this.this$0.contextProvider;
            Context applicationContext = applicationContextProvider.getApplicationContext();
            if (applicationContext == null) {
                AndroidHttpClientProvider androidHttpClientProvider = this.this$0;
                logger = androidHttpClientProvider.logger;
                Logger.DefaultImpls.error$default(logger, "AndroidHttpClientProvider: ApplicationContext not initialized", null, 2, null);
                return androidHttpClientProvider.getOkHttp3Client();
            }
            AndroidHttpClientProvider androidHttpClientProvider2 = this.this$0;
            iSDKDispatchers2 = androidHttpClientProvider2.dispatchers;
            HttpClientSelection httpClientSelection = this.$selectedHttpClient;
            this.label = 1;
            obj = androidHttpClientProvider2.buildNetworkClient(applicationContext, iSDKDispatchers2, httpClientSelection, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return (HttpClient) obj;
    }
}
