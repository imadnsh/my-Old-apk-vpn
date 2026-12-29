package com.adapty.internal.utils;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.models.AdaptyInstallationDetails;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C11574jI1;
import p000.C13157t00;
import p000.C9696Ti0;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR#\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\f0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/internal/utils/InstallationPayloadMapper;", "", "LTi0;", "gson", "<init>", "(LTi0;)V", "", "json", "Lcom/adapty/models/AdaptyInstallationDetails$Payload;", AdaptyImmutableMapTypeAdapterFactory.MAP, "(Ljava/lang/String;)Lcom/adapty/models/AdaptyInstallationDetails$Payload;", "LTi0;", "Ljava/lang/reflect/Type;", "kotlin.jvm.PlatformType", "dataMapType$delegate", "Lkotlin/Lazy;", "getDataMapType", "()Ljava/lang/reflect/Type;", "dataMapType", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class InstallationPayloadMapper {

    /* renamed from: dataMapType$delegate, reason: from kotlin metadata */
    private final Lazy dataMapType;
    private final C9696Ti0 gson;

    public InstallationPayloadMapper(C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.gson = c9696Ti0;
        this.dataMapType = AbstractC13019s81.m34078U(InstallationPayloadMapper$dataMapType$2.INSTANCE);
    }

    private final Type getDataMapType() {
        return (Type) this.dataMapType.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Map] */
    public final AdaptyInstallationDetails.Payload map(String json) {
        Object m34972o;
        AbstractC10379bz0.m10865q(json, "json");
        try {
            m34972o = (Map) this.gson.m7075e(json, getDataMapType());
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        C13157t00 c13157t00 = C13157t00.f57499a;
        if (m31478a != null) {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35202m("Couldn't parse installation payload json: ", m31478a.getLocalizedMessage()), logger.getLogExecutor());
            }
            m34972o = c13157t00;
        }
        ?? r0 = (Map) m34972o;
        if (r0 != 0) {
            c13157t00 = r0;
        }
        return new AdaptyInstallationDetails.Payload(json, UtilsKt.immutableWithInterop(c13157t00));
    }
}
