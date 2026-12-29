package com.google.firebase.datastorage;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10356br1;
import p000.AbstractC10379bz0;
import p000.C10037Zq1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lbr1;", "LZq1;", "key", "defaultValue", "getOrDefault", "(Lbr1;LZq1;Ljava/lang/Object;)Ljava/lang/Object;", "com.google.firebase-firebase-common"}, m32051k = 2, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class JavaDataStorageKt {
    public static final <T> T getOrDefault(AbstractC10356br1 abstractC10356br1, C10037Zq1 c10037Zq1, T t) {
        AbstractC10379bz0.m10865q(abstractC10356br1, "<this>");
        AbstractC10379bz0.m10865q(c10037Zq1, "key");
        T t2 = (T) abstractC10356br1.mo3410b(c10037Zq1);
        return t2 == null ? t : t2;
    }
}
