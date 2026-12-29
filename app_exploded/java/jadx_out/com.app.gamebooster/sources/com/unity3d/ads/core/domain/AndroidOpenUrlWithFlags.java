package com.unity3d.ads.core.domain;

import android.content.Intent;
import android.os.Build;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.AndroidOpenUrlWithFlags;
import com.unity3d.ads.core.domain.IntentCreation;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B+\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0096B¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001d"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidOpenUrlWithFlags;", "Lcom/unity3d/ads/core/domain/OpenUrlWithFlags;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/domain/IntentCreation;", "intentCreation", "Lcom/unity3d/ads/core/log/Logger;", "logger", "", "sdkInt", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/IntentCreation;Lcom/unity3d/ads/core/log/Logger;I)V", "mask", "withFlags", "(Lcom/unity3d/ads/core/domain/IntentCreation;I)Lcom/unity3d/ads/core/domain/IntentCreation;", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "", "url", "", "Lcom/unity3d/ads/core/domain/LaunchFlag;", HandleInvocationsFromAdViewer.KEY_FLAGS, "", "invoke", "(Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/String;Ljava/util/List;LyF;)Ljava/lang/Object;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/domain/IntentCreation;", "Lcom/unity3d/ads/core/log/Logger;", "I", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidOpenUrlWithFlags implements OpenUrlWithFlags {
    private final ApplicationContextProvider contextProvider;
    private final IntentCreation intentCreation;
    private final Logger logger;
    private final int sdkInt;

    public AndroidOpenUrlWithFlags(ApplicationContextProvider applicationContextProvider, IntentCreation intentCreation, Logger logger, int i) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(intentCreation, "intentCreation");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.contextProvider = applicationContextProvider;
        this.intentCreation = intentCreation;
        this.logger = logger;
        this.sdkInt = i;
    }

    private final IntentCreation withFlags(final IntentCreation intentCreation, final int i) {
        return new IntentCreation() { // from class: Y9
            @Override // com.unity3d.ads.core.domain.IntentCreation
            public final Intent invoke(String str, String str2, String str3, Map map) {
                Intent withFlags$lambda$1;
                withFlags$lambda$1 = AndroidOpenUrlWithFlags.withFlags$lambda$1(IntentCreation.this, i, str, str2, str3, map);
                return withFlags$lambda$1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent withFlags$lambda$1(IntentCreation intentCreation, int i, String str, String str2, String str3, Map map) {
        AbstractC10379bz0.m10865q(str, "url");
        Intent invoke = intentCreation.invoke(str, str2, str3, map);
        if (i != 0) {
            invoke.addFlags(i);
        }
        return invoke;
    }

    @Override // com.unity3d.ads.core.domain.OpenUrlWithFlags
    public Object invoke(AdObject adObject, String str, List<LaunchFlag> list, InterfaceC8489yF interfaceC8489yF) {
        Integer maskFor = OpenUrlWithFlagsKt.maskFor(list, this.sdkInt);
        if (maskFor == null) {
            return Boolean.FALSE;
        }
        return new AndroidHandleOpenUrl(this.contextProvider, withFlags(this.intentCreation, maskFor.intValue()), this.logger).invoke(adObject, str, null, "android.intent.action.VIEW", null, false, interfaceC8489yF);
    }

    public /* synthetic */ AndroidOpenUrlWithFlags(ApplicationContextProvider applicationContextProvider, IntentCreation intentCreation, Logger logger, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(applicationContextProvider, intentCreation, logger, (i2 & 8) != 0 ? Build.VERSION.SDK_INT : i);
    }
}
