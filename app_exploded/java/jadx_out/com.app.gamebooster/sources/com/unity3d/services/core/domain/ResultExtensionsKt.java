package com.unity3d.services.core.domain;

import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C11574jI1;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u000e\b\u0000\u0010\u0002\u0018\u0001*\u00060\u0000j\u0002`\u0001*\u0006\u0012\u0002\b\u00030\u0003H\u0086\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a(\u0010\u0006\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0002\u0018\u0001*\u00060\u0000j\u0002`\u0001*\u0006\u0012\u0002\b\u00030\u0003H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0017\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m32050d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", "E", "LjI1;", "getCustomExceptionOrNull", "(Ljava/lang/Object;)Ljava/lang/Exception;", "getCustomExceptionOrThrow", "Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "getInitializationExceptionOrNull", "(Ljava/lang/Object;)Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "getInitializationExceptionOrThrow", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ResultExtensionsKt {
    public static final <E extends Exception> E getCustomExceptionOrNull(Object obj) {
        C11574jI1.m31478a(obj);
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static final <E extends Exception> E getCustomExceptionOrThrow(Object obj) {
        C11574jI1.m31478a(obj);
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static final InitializationException getInitializationExceptionOrNull(Object obj) {
        Throwable m31478a = C11574jI1.m31478a(obj);
        if (m31478a instanceof InitializationException) {
            return (InitializationException) m31478a;
        }
        return null;
    }

    public static final InitializationException getInitializationExceptionOrThrow(Object obj) {
        Throwable m31478a = C11574jI1.m31478a(obj);
        if (m31478a instanceof InitializationException) {
            return (InitializationException) m31478a;
        }
        throw new IllegalArgumentException("Wrong Exception type found");
    }
}
