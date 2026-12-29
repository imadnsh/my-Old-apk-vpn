package com.adapty.internal.utils;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.models.FlowDto;
import com.adapty.internal.data.models.Onboarding;
import com.adapty.internal.data.models.RemoteConfigDto;
import com.adapty.internal.data.models.Variation;
import com.adapty.models.AdaptyIntegrationIdentifier;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ImmutableList;
import com.adapty.utils.ImmutableMap;
import com.adapty.utils.TimeInterval;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5611t;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0624JU;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10541cy1;
import p000.AbstractC10794ea0;
import p000.AbstractC11112gW0;
import p000.AbstractC11925lV0;
import p000.AbstractC13019s81;
import p000.AbstractC13032sC2;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C0027AP;
import p000.C10612dQ1;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C11698k32;
import p000.C12505p00;
import p000.C12994s00;
import p000.C1691ZX;
import p000.C6556fK;
import p000.C8467xv;
import p000.C90;
import p000.EnumC1281TG;
import p000.EnumC6392cr;
import p000.ExecutorC0554IO;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.O90;
import p000.TE1;
import p000.Ti2;
import p000.Uv2;
import p000.W90;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000à\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u0011*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012H\u0000¢\u0006\u0004\b\u000e\u0010\u0014\u001a%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001aE\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f0\u0015\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00152\u0018\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\u0004\u0012\u00020\u001b0\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010\b*\u0006\u0012\u0002\b\u00030\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010%\u001a\u00020\u001b*\u00020$H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010(\u001a\u00020\u001b*\u00020'H\u0007¢\u0006\u0004\b(\u0010)\u001a+\u0010+\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b*\u00020'2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0080\bø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a6\u00103\u001a\u0002022\"\u00101\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0/\u0012\u0006\u0012\u0004\u0018\u0001000-H\u0000ø\u0001\u0001¢\u0006\u0004\b3\u00104\u001a.\u00106\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u000b\u0018\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00122\u0006\u00105\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b6\u00107\u001a\u0013\u00109\u001a\u000208*\u00020\u0000H\u0000¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010<\u001a\u00020\u0000*\u00020;H\u0000¢\u0006\u0004\b<\u0010=\u001a'\u0010?\u001a\u0004\u0018\u00010\u00002\u0014\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u000200\u0018\u00010\u0012H\u0000¢\u0006\u0004\b?\u0010@\u001a\u0019\u0010B\u001a\u0004\u0018\u00010\u00002\u0006\u0010A\u001a\u00020\u0000H\u0000¢\u0006\u0004\bB\u0010C\u001a\u001f\u0010F\u001a\u00020D*\u0004\u0018\u00010D2\b\b\u0002\u0010E\u001a\u00020DH\u0000¢\u0006\u0004\bF\u0010G\u001a\u0013\u0010J\u001a\u00020I*\u00020HH\u0000¢\u0006\u0004\bJ\u0010K\u001a1\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u000b2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010M\u001a\u00020IH\u0000¢\u0006\u0004\bM\u0010N\u001a#\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u000b2\u0006\u0010M\u001a\u00020IH\u0002¢\u0006\u0004\bO\u0010P\u001a9\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00152\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u001eH\u0000¢\u0006\u0004\bR\u0010!\u001a\u0017\u0010T\u001a\u00020D2\u0006\u0010S\u001a\u00020DH\u0000¢\u0006\u0004\bT\u0010U\u001a\u0013\u0010W\u001a\u000208*\u00020VH\u0000¢\u0006\u0004\bW\u0010X\u001aC\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010Y\u001a\u00020D2\u0014\b\u0002\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u001eH\u0000¢\u0006\u0004\b[\u0010\\\u001a\u0011\u0010]\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b]\u0010\u0002\u001a\u0015\u0010_\u001a\u0004\u0018\u00010\u0000*\u00020^H\u0000¢\u0006\u0004\b_\u0010`\u001a!\u0010c\u001a\u00020\u00002\u0006\u0010a\u001a\u00020\u00002\b\u0010b\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\bc\u0010d\u001a%\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0012*\b\u0012\u0004\u0012\u00020e0\fH\u0000¢\u0006\u0004\bf\u0010g\u001a \u0010k\u001a\u00020j*\u00020h2\b\u0010i\u001a\u0004\u0018\u00010\u0000H\u0000ø\u0001\u0001¢\u0006\u0004\bk\u0010l\"\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o\"\u0014\u0010p\u001a\u00020.8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\bp\u0010q\"\u0014\u0010r\u001a\u00020D8\u0000X\u0080T¢\u0006\u0006\n\u0004\br\u0010s\"\u0014\u0010t\u001a\u00020D8\u0000X\u0080T¢\u0006\u0006\n\u0004\bt\u0010s\"\u0014\u0010u\u001a\u00020D8\u0000X\u0080T¢\u0006\u0006\n\u0004\bu\u0010s\"\u0014\u0010v\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\bv\u0010w\"\u0014\u0010x\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\bx\u0010w\" \u0010y\u001a\u00020H8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\by\u0010z\u0012\u0004\b}\u0010~\u001a\u0004\b{\u0010|\"\u001b\u0010\u007f\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\r\n\u0004\b\u007f\u0010z\u001a\u0005\b\u0080\u0001\u0010|\"\u0017\u0010\u0081\u0001\u001a\u00020I8\u0000X\u0080T¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0017\u0010\u0083\u0001\u001a\u00020I8\u0000X\u0080T¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0082\u0001\"+\u0010\u008a\u0001\u001a\r \u0085\u0001*\u0005\u0018\u00010\u0084\u00010\u0084\u00018@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006\u008b\u0001"}, m32050d2 = {"", "generateUuid", "()Ljava/lang/String;", "className", "Ljava/lang/Class;", "getClassForNameOrNull", "(Ljava/lang/String;)Ljava/lang/Class;", "", "Lcom/adapty/errors/AdaptyError;", "asAdaptyError", "(Ljava/lang/Throwable;)Lcom/adapty/errors/AdaptyError;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/adapty/utils/ImmutableList;", "immutableWithInterop", "(Ljava/util/List;)Lcom/adapty/utils/ImmutableList;", "K", "V", "", "Lcom/adapty/utils/ImmutableMap;", "(Ljava/util/Map;)Lcom/adapty/utils/ImmutableMap;", "Ly90;", "flowOnIO", "(Ly90;)Ly90;", "flowOnMain", "Ljava/lang/Runnable;", "action", "LTi2;", "runOnMain", "(Ljava/lang/Runnable;)V", "Lkotlin/Function1;", "Lcom/adapty/utils/AdaptyResult;", "onSingleResult", "(Ly90;Lkotlin/jvm/functions/Function1;)Ly90;", "errorOrNull", "(Lcom/adapty/utils/AdaptyResult;)Lcom/adapty/errors/AdaptyError;", "LaQ1;", "releaseQuietly", "(LaQ1;)V", "Ljava/util/concurrent/locks/Lock;", "unlockQuietly", "(Ljava/util/concurrent/locks/Lock;)V", "Lkotlin/Function0;", "withLockSafe", "(Ljava/util/concurrent/locks/Lock;Lte0;)Ljava/lang/Object;", "Lkotlin/Function2;", "LSG;", "LyF;", "", "block", "LZA0;", "execute", "(Lkotlin/jvm/functions/Function2;)LZA0;", "key", "getAs", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;", "", "isValidUUID", "(Ljava/lang/String;)Z", "Lcom/adapty/internal/data/models/Variation;", "getLanguageCode", "(Lcom/adapty/internal/data/models/Variation;)Ljava/lang/String;", "viewConfig", "getLocaleFromViewConfig", "(Ljava/util/Map;)Ljava/lang/String;", "locale", "extractLanguageCode", "(Ljava/lang/String;)Ljava/lang/String;", "", BuildConfig.FLAVOR, "orDefault", "(Ljava/lang/Long;J)J", "Lcom/adapty/utils/TimeInterval;", "", "toMillis", "(Lcom/adapty/utils/TimeInterval;)I", "flow", "timeout", "(Ly90;I)Ly90;", "getTimeoutFlow", "(I)Ly90;", "nextValue", "recoverOnReachabilityError", "attempt", "getServerErrorDelay", "(J)J", "Ljava/io/IOException;", "isServerUnreachableError", "(Ljava/io/IOException;)Z", "maxAttemptCount", "getDelay", "retryIfNecessary", "(Ly90;JLkotlin/jvm/functions/Function1;)Ly90;", "getCurrentProcessName", "Landroid/content/Context;", "getMainProcessName", "(Landroid/content/Context;)Ljava/lang/String;", "vendorProductId", "basePlanId", "combinedProductId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/adapty/models/AdaptyIntegrationIdentifier;", "toKeyValueMap", "(Ljava/util/List;)Ljava/util/Map;", "LYX;", C5126m4.i.f35977m, "LZX;", "fromProductType", "(LYX;Ljava/lang/String;)J", "Landroid/os/Handler;", "uiHandler", "Landroid/os/Handler;", "adaptyScope", "LSG;", "NETWORK_ERROR_DELAY_MILLIS", "J", "INFINITE_RETRY", "DEFAULT_RETRY_COUNT", "DEFAULT_PLACEMENT_LOCALE", "Ljava/lang/String;", C5611t.f40057f, "DEFAULT_PLACEMENT_TIMEOUT", "Lcom/adapty/utils/TimeInterval;", "getDEFAULT_PLACEMENT_TIMEOUT", "()Lcom/adapty/utils/TimeInterval;", "getDEFAULT_PLACEMENT_TIMEOUT$annotations", "()V", "MIN_PLACEMENT_TIMEOUT", "getMIN_PLACEMENT_TIMEOUT", "PLACEMENT_TIMEOUT_MILLIS_SHIFT", "I", "INF_PLACEMENT_TIMEOUT_MILLIS", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "noLetterRegex$delegate", "Lkotlin/Lazy;", "getNoLetterRegex", "()Ljava/util/regex/Pattern;", "noLetterRegex", "adapty_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UtilsKt {
    public static final String DEFAULT_PLACEMENT_LOCALE = "en";
    private static final TimeInterval DEFAULT_PLACEMENT_TIMEOUT;
    public static final long DEFAULT_RETRY_COUNT = 3;
    public static final long INFINITE_RETRY = -1;
    public static final int INF_PLACEMENT_TIMEOUT_MILLIS = Integer.MAX_VALUE;
    private static final TimeInterval MIN_PLACEMENT_TIMEOUT;
    public static final long NETWORK_ERROR_DELAY_MILLIS = 2000;
    public static final int PLACEMENT_TIMEOUT_MILLIS_SHIFT = 500;
    public static final String VERSION_NAME = "4.0.2";
    public static final InterfaceC1218SG adaptyScope;
    private static final Lazy noLetterRegex$delegate;
    private static final Handler uiHandler = new Handler(Looper.getMainLooper());

    static {
        TimeInterval seconds;
        TimeInterval seconds2;
        C11698k32 m8520b = AbstractC1609YI.m8520b();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        adaptyScope = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(m8520b, ExecutorC0554IO.f6345b));
        seconds = TimeInterval.INSTANCE.seconds(5);
        DEFAULT_PLACEMENT_TIMEOUT = seconds;
        seconds2 = TimeInterval.INSTANCE.seconds(1);
        MIN_PLACEMENT_TIMEOUT = seconds2;
        noLetterRegex$delegate = AbstractC13019s81.m34078U(UtilsKt$noLetterRegex$2.INSTANCE);
    }

    public static final AdaptyError asAdaptyError(Throwable th) {
        AbstractC10379bz0.m10865q(th, "<this>");
        AdaptyError adaptyError = th instanceof AdaptyError ? (AdaptyError) th : null;
        return adaptyError == null ? new AdaptyError(th, null, AdaptyErrorCode.UNKNOWN, 2, null) : adaptyError;
    }

    public static final String combinedProductId(String str, String str2) {
        String m35212w;
        AbstractC10379bz0.m10865q(str, "vendorProductId");
        return (str2 == null || (m35212w = AbstractC8323vk.m35212w(str, ":", str2)) == null) ? str : m35212w;
    }

    public static final AdaptyError errorOrNull(AdaptyResult<?> adaptyResult) {
        AbstractC10379bz0.m10865q(adaptyResult, "<this>");
        AdaptyResult.Error error = adaptyResult instanceof AdaptyResult.Error ? (AdaptyResult.Error) adaptyResult : null;
        if (error != null) {
            return error.getError();
        }
        return null;
    }

    public static final ZA0 execute(Function2 function2) {
        AbstractC10379bz0.m10865q(function2, "block");
        InterfaceC1218SG interfaceC1218SG = adaptyScope;
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return AbstractC13263th0.m34687G(interfaceC1218SG, ExecutorC0554IO.f6345b, null, function2, 2);
    }

    public static final String extractLanguageCode(String str) {
        AbstractC10379bz0.m10865q(str, "locale");
        Pattern noLetterRegex = getNoLetterRegex();
        AbstractC10379bz0.m10864p(noLetterRegex, "noLetterRegex");
        AbstractC13814x12.m35610V0(0);
        String[] split = noLetterRegex.split(str, -1);
        AbstractC10379bz0.m10864p(split, "split(...)");
        String str2 = (String) AbstractC8207tz.m34797S0(AbstractC7626li.m32282a0(split));
        if (str2 == null) {
            return null;
        }
        Locale locale = Locale.ENGLISH;
        return AbstractC8432xM.m35723i(locale, "ENGLISH", str2, locale, "this as java.lang.String).toLowerCase(locale)");
    }

    public static final <T> InterfaceC13999y90 flowOnIO(InterfaceC13999y90 interfaceC13999y90) {
        AbstractC10379bz0.m10865q(interfaceC13999y90, "<this>");
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return C90.m1055G(interfaceC13999y90, ExecutorC0554IO.f6345b);
    }

    public static final <T> InterfaceC13999y90 flowOnMain(InterfaceC13999y90 interfaceC13999y90) {
        AbstractC10379bz0.m10865q(interfaceC13999y90, "<this>");
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return C90.m1055G(interfaceC13999y90, AbstractC11925lV0.f51611a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r3.equals("consumable") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
    
        if (r3.equals("uncategorised") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r3.equals("nonsubscriptions") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0085, code lost:
    
        r2 = p000.C1691ZX.f19391b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0087, code lost:
    
        return 0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long fromProductType(p000.C1624YX r2, java.lang.String r3) {
        /*
            java.lang.String r0 = "<this>"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            r0 = 0
            if (r3 == 0) goto Lac
            int r2 = r3.hashCode()
            switch(r2) {
                case -1663981566: goto L9a;
                case -1412959777: goto L88;
                case -1411860373: goto L7c;
                case -791707519: goto L6b;
                case -720111923: goto L59;
                case -166371741: goto L50;
                case 158956358: goto L3e;
                case 960570313: goto L2f;
                case 1236635661: goto L1c;
                case 1720833353: goto L12;
                default: goto L10;
            }
        L10:
            goto Lac
        L12:
            java.lang.String r2 = "nonsubscriptions"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L85
            goto Lac
        L1c:
            java.lang.String r2 = "monthly"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L26
            goto Lac
        L26:
            r2 = 30
            dY r3 = p000.EnumC6439dY.f43425h
            long r2 = p000.Y51.m8413T(r2, r3)
            return r2
        L2f:
            java.lang.String r2 = "lifetime"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L39
            goto Lac
        L39:
            YX r2 = p000.C1691ZX.f19391b
            long r2 = p000.C1691ZX.f19392c
            return r2
        L3e:
            java.lang.String r2 = "two_months"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L47
            goto Lac
        L47:
            r2 = 60
            dY r3 = p000.EnumC6439dY.f43425h
            long r2 = p000.Y51.m8413T(r2, r3)
            return r2
        L50:
            java.lang.String r2 = "consumable"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L85
            goto Lac
        L59:
            java.lang.String r2 = "semiannual"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L62
            goto Lac
        L62:
            r2 = 180(0xb4, float:2.52E-43)
            dY r3 = p000.EnumC6439dY.f43425h
            long r2 = p000.Y51.m8413T(r2, r3)
            return r2
        L6b:
            java.lang.String r2 = "weekly"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L74
            goto Lac
        L74:
            r2 = 7
            dY r3 = p000.EnumC6439dY.f43425h
            long r2 = p000.Y51.m8413T(r2, r3)
            return r2
        L7c:
            java.lang.String r2 = "uncategorised"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L85
            goto Lac
        L85:
            YX r2 = p000.C1691ZX.f19391b
            return r0
        L88:
            java.lang.String r2 = "annual"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L91
            goto Lac
        L91:
            r2 = 365(0x16d, float:5.11E-43)
            dY r3 = p000.EnumC6439dY.f43425h
            long r2 = p000.Y51.m8413T(r2, r3)
            return r2
        L9a:
            java.lang.String r2 = "trimonthly"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto La3
            goto Lac
        La3:
            r2 = 90
            dY r3 = p000.EnumC6439dY.f43425h
            long r2 = p000.Y51.m8413T(r2, r3)
            return r2
        Lac:
            YX r2 = p000.C1691ZX.f19391b
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.UtilsKt.fromProductType(YX, java.lang.String):long");
    }

    public static final String generateUuid() {
        return AbstractC8432xM.m35719e("randomUUID().toString()");
    }

    public static final <T> T getAs(Map<?, ?> map, String str) {
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(str, "key");
        map.get(str);
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    @InternalAdaptyApi
    public static final Class<?> getClassForNameOrNull(String str) {
        AbstractC10379bz0.m10865q(str, "className");
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final String getCurrentProcessName() {
        Object m34972o;
        String processName;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
            return processName;
        }
        Object obj = null;
        try {
            Object invoke = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
            m34972o = invoke instanceof String ? (String) invoke : null;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            obj = m34972o;
        } else {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.WARN;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35202m("Couldn't retrieve current process name: ", m31478a.getLocalizedMessage()), logger.getLogExecutor());
            }
        }
        return (String) obj;
    }

    public static final TimeInterval getDEFAULT_PLACEMENT_TIMEOUT() {
        return DEFAULT_PLACEMENT_TIMEOUT;
    }

    @InternalAdaptyApi
    public static /* synthetic */ void getDEFAULT_PLACEMENT_TIMEOUT$annotations() {
    }

    public static final String getLanguageCode(Variation variation) {
        Iterable iterable;
        AbstractC10379bz0.m10865q(variation, "<this>");
        String str = null;
        if (variation instanceof Onboarding) {
            RemoteConfigDto remoteConfig = variation.getRemoteConfig();
            iterable = Uv2.m7485T(remoteConfig != null ? remoteConfig.getLang() : null);
        } else {
            if (!(variation instanceof FlowDto)) {
                throw new NoWhenBranchMatchedException();
            }
            iterable = C12994s00.f56619a;
        }
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String extractLanguageCode = extractLanguageCode((String) it.next());
            if (extractLanguageCode == null || extractLanguageCode.equals(DEFAULT_PLACEMENT_LOCALE)) {
                extractLanguageCode = null;
            }
            if (extractLanguageCode != null) {
                str = extractLanguageCode;
                break;
            }
        }
        return str == null ? DEFAULT_PLACEMENT_LOCALE : str;
    }

    public static final String getLocaleFromViewConfig(Map<String, ? extends Object> map) {
        Object obj = map != null ? map.get("lang") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final TimeInterval getMIN_PLACEMENT_TIMEOUT() {
        return MIN_PLACEMENT_TIMEOUT;
    }

    public static final String getMainProcessName(Context context) {
        AbstractC10379bz0.m10865q(context, "<this>");
        String str = context.getApplicationInfo().processName;
        if (str != null) {
            return str;
        }
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.WARN;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "Couldn't retrieve main process name", logger.getLogExecutor());
        }
        return null;
    }

    public static final Pattern getNoLetterRegex() {
        return (Pattern) noLetterRegex$delegate.getValue();
    }

    public static final long getServerErrorDelay(long j) {
        float pow = (float) Math.pow(2.0f, (int) j);
        if (pow > 30.0f) {
            pow = 30.0f;
        }
        long mo8015e = AbstractC10541cy1.f42956a.mo8015e(((long) (pow * 1000)) + 1);
        if (mo8015e < 500) {
            return 500L;
        }
        return mo8015e;
    }

    private static final <T> InterfaceC13999y90 getTimeoutFlow(int i) {
        return new C6556fK(new UtilsKt$getTimeoutFlow$1(i, null));
    }

    public static final <T> ImmutableList<T> immutableWithInterop(List<? extends T> list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        return new ImmutableList<>(list);
    }

    public static final boolean isServerUnreachableError(IOException iOException) {
        AbstractC10379bz0.m10865q(iOException, "<this>");
        return (iOException instanceof ConnectException) || (iOException instanceof NoRouteToHostException) || (iOException instanceof SocketTimeoutException);
    }

    public static final boolean isValidUUID(String str) {
        Object m34972o;
        AbstractC10379bz0.m10865q(str, "<this>");
        try {
            UUID.fromString(str);
            m34972o = Boolean.TRUE;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object obj = Boolean.FALSE;
        if (m34972o instanceof C11411iI1) {
            m34972o = obj;
        }
        return ((Boolean) m34972o).booleanValue();
    }

    public static final <T> InterfaceC13999y90 onSingleResult(final InterfaceC13999y90 interfaceC13999y90, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC13999y90, "<this>");
        AbstractC10379bz0.m10865q(function1, "action");
        return new W90(new J90(new InterfaceC13999y90() { // from class: com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1$2 */
            public static final class C21972<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1$2", m28806f = "utils.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21972.this.emit(null, this);
                    }
                }

                public C21972(A90 a90) {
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
                        boolean r0 = r6 instanceof com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1.C21972.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1$2$1 r0 = (com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1.C21972.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1$2$1 r0 = new com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L42
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        com.adapty.utils.AdaptyResult$Success r2 = new com.adapty.utils.AdaptyResult$Success
                        r2.<init>(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r2, r0)
                        if (r5 != r1) goto L42
                        return r1
                    L42:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.UtilsKt$onSingleResult$$inlined$map$1.C21972.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21972(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new UtilsKt$onSingleResult$2(null)), new UtilsKt$onSingleResult$3(new TE1(), function1, null), 2);
    }

    public static final long orDefault(Long l, long j) {
        return l != null ? l.longValue() : j;
    }

    public static /* synthetic */ long orDefault$default(Long l, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        return orDefault(l, j);
    }

    public static final <T> InterfaceC13999y90 recoverOnReachabilityError(InterfaceC13999y90 interfaceC13999y90, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC13999y90, "<this>");
        AbstractC10379bz0.m10865q(function1, "nextValue");
        return new J90(interfaceC13999y90, new UtilsKt$recoverOnReachabilityError$1(function1, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void releaseQuietly(InterfaceC10122aQ1 interfaceC10122aQ1) {
        AbstractC10379bz0.m10865q(interfaceC10122aQ1, "<this>");
        try {
            ((C10612dQ1) interfaceC10122aQ1).m28821c();
        } catch (Throwable unused) {
        }
    }

    public static final <T> InterfaceC13999y90 retryIfNecessary(InterfaceC13999y90 interfaceC13999y90, long j, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC13999y90, "<this>");
        AbstractC10379bz0.m10865q(function1, "getDelay");
        return new J90(interfaceC13999y90, new UtilsKt$retryIfNecessary$2(j, function1, null));
    }

    public static /* synthetic */ InterfaceC13999y90 retryIfNecessary$default(InterfaceC13999y90 interfaceC13999y90, long j, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = UtilsKt$retryIfNecessary$1.INSTANCE;
        }
        return retryIfNecessary(interfaceC13999y90, j, function1);
    }

    public static final void runOnMain(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        uiHandler.post(runnable);
    }

    public static final <T> InterfaceC13999y90 timeout(InterfaceC13999y90 interfaceC13999y90, int i) {
        AbstractC10379bz0.m10865q(interfaceC13999y90, "flow");
        InterfaceC13999y90[] interfaceC13999y90Arr = {interfaceC13999y90, getTimeoutFlow(i)};
        int i2 = AbstractC10794ea0.f44237a;
        return new O90(new C8467xv(AbstractC7626li.m32281Z(interfaceC13999y90Arr), C12505p00.f54523a, -2, EnumC6392cr.f42842a), 1);
    }

    public static final Map<String, String> toKeyValueMap(List<AdaptyIntegrationIdentifier> list) {
        AbstractC10379bz0.m10865q(list, "<this>");
        List<AdaptyIntegrationIdentifier> list2 = list;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list2, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        for (AdaptyIntegrationIdentifier adaptyIntegrationIdentifier : list2) {
            linkedHashMap.put(adaptyIntegrationIdentifier.getKey().getValue(), adaptyIntegrationIdentifier.getValue());
        }
        return linkedHashMap;
    }

    public static final int toMillis(TimeInterval timeInterval) {
        AbstractC10379bz0.m10865q(timeInterval, "<this>");
        if (timeInterval.equals(TimeInterval.INFINITE)) {
            return Integer.MAX_VALUE;
        }
        long m9000f = C1691ZX.m9000f(timeInterval.getDuration());
        if (m9000f > 2147483647L) {
            m9000f = 2147483647L;
        }
        return (int) m9000f;
    }

    @InternalAdaptyApi
    public static final void unlockQuietly(Lock lock) {
        AbstractC10379bz0.m10865q(lock, "<this>");
        try {
            lock.unlock();
        } catch (Throwable unused) {
        }
    }

    public static final <T> T withLockSafe(Lock lock, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(lock, "<this>");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "action");
        try {
            lock.lock();
            return (T) interfaceC13254te0.invoke();
        } finally {
            unlockQuietly(lock);
        }
    }

    public static final <K, V> ImmutableMap<K, V> immutableWithInterop(Map<K, ? extends V> map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        return new ImmutableMap<>(map);
    }
}
