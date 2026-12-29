package com.adapty.internal.utils;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ImmutableList;
import com.google.android.gms.ads.RequestConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC8539yz;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000V\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u001a+\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a1\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000f\u001a%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \"\u001a\u0010%\u001a\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"¨\u0006&"}, m32050d2 = {"", "originalError", "", "message", "Lcom/adapty/errors/AdaptyErrorCode;", "adaptyErrorCode", "Lcom/adapty/errors/AdaptyError;", "adaptyError", "(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;)Lcom/adapty/errors/AdaptyError;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "value", "Lcom/adapty/utils/AdaptyResult;", "adaptyResult", "(Ljava/lang/Object;)Lcom/adapty/utils/AdaptyResult;", "", "(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;)Lcom/adapty/utils/AdaptyResult;", "Lcom/adapty/utils/AdaptyLogLevel;", "messageLogLevel", "Lkotlin/Function0;", "msg", "LTi2;", CreativeInfo.f40177f, "(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V", "Lcom/adapty/models/AdaptyFlow;", "flow", "", "Lcom/adapty/internal/domain/models/BackendProduct;", "extractProducts", "(Lcom/adapty/models/AdaptyFlow;)Ljava/util/List;", "", "responseCode", "errorCodeFromNetwork", "(I)Lcom/adapty/errors/AdaptyErrorCode;", "getAdaptySdkVersion", "()Ljava/lang/String;", "getAdaptySdkVersion$annotations", "()V", "adaptySdkVersion", "adapty_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LibraryGroupInternalsKt {
    @InternalAdaptyApi
    public static final /* synthetic */ AdaptyError adaptyError(Throwable th, String str, AdaptyErrorCode adaptyErrorCode) {
        AbstractC10379bz0.m10865q(str, "message");
        AbstractC10379bz0.m10865q(adaptyErrorCode, "adaptyErrorCode");
        return new AdaptyError(th, str, adaptyErrorCode);
    }

    public static /* synthetic */ AdaptyError adaptyError$default(Throwable th, String str, AdaptyErrorCode adaptyErrorCode, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        return adaptyError(th, str, adaptyErrorCode);
    }

    @InternalAdaptyApi
    public static final /* synthetic */ AdaptyResult adaptyResult(Object obj) {
        return new AdaptyResult.Success(obj);
    }

    public static /* synthetic */ AdaptyResult adaptyResult$default(Throwable th, String str, AdaptyErrorCode adaptyErrorCode, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        return adaptyResult(th, str, adaptyErrorCode);
    }

    @InternalAdaptyApi
    public static final /* synthetic */ List extractProducts(AdaptyFlow adaptyFlow) {
        AbstractC10379bz0.m10865q(adaptyFlow, "flow");
        ImmutableList<AdaptyFlowPaywall> paywalls = adaptyFlow.getPaywalls();
        ArrayList arrayList = new ArrayList();
        Iterator<AdaptyFlowPaywall> it = paywalls.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(it.next().getProducts(), arrayList);
        }
        return arrayList;
    }

    public static final /* synthetic */ String getAdaptySdkVersion() {
        return "4.0.2";
    }

    @InternalAdaptyApi
    public static /* synthetic */ void getAdaptySdkVersion$annotations() {
    }

    @InternalAdaptyApi
    public static final /* synthetic */ void log(AdaptyLogLevel adaptyLogLevel, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(adaptyLogLevel, "messageLogLevel");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "msg");
        Logger logger = Logger.INSTANCE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, (String) interfaceC13254te0.invoke(), logger.getLogExecutor());
        }
    }

    @InternalAdaptyApi
    public static final /* synthetic */ AdaptyResult adaptyResult(Throwable th, String str, AdaptyErrorCode adaptyErrorCode) {
        AbstractC10379bz0.m10865q(str, "message");
        AbstractC10379bz0.m10865q(adaptyErrorCode, "adaptyErrorCode");
        return new AdaptyResult.Error(new AdaptyError(th, str, adaptyErrorCode));
    }
}
