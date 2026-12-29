package com.unity3d.ads.core.extensions;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.C12505p00;
import p000.C8467xv;
import p000.EnumC6392cr;
import p000.InterfaceC13999y90;

@Metadata(m32049d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a_\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042(\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ly90;", "", "timeoutMillis", "", "active", "Lkotlin/Function2;", "Lkotlin/Function0;", "LTi2;", "LyF;", "", "block", "timeoutAfter", "(Ly90;JZLkotlin/jvm/functions/Function2;)Ly90;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FlowExtensionsKt {
    public static final <T> InterfaceC13999y90 timeoutAfter(InterfaceC13999y90 interfaceC13999y90, long j, boolean z, Function2 function2) {
        AbstractC10379bz0.m10865q(interfaceC13999y90, "<this>");
        AbstractC10379bz0.m10865q(function2, "block");
        return new C8467xv(new FlowExtensionsKt$timeoutAfter$1(j, z, function2, interfaceC13999y90, null), C12505p00.f54523a, -2, EnumC6392cr.f42842a);
    }

    public static /* synthetic */ InterfaceC13999y90 timeoutAfter$default(InterfaceC13999y90 interfaceC13999y90, long j, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return timeoutAfter(interfaceC13999y90, j, z, function2);
    }
}
