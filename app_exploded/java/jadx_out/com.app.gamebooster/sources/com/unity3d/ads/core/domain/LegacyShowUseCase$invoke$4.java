package com.unity3d.ads.core.domain;

import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.Listeners;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.A90;
import p000.EnumC11377i51;
import p000.InterfaceC9202Ke0;
import p000.TE1;
import p000.W31;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyShowUseCase$invoke$4<T> implements A90 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ TE1 $displayReadyEventSent;
    final /* synthetic */ boolean $isBanner;
    final /* synthetic */ Listeners $listeners;
    final /* synthetic */ EnumC11377i51 $nativeStartMode;
    final /* synthetic */ String $placement;
    final /* synthetic */ InterfaceC9202Ke0 $reportShowError;
    final /* synthetic */ long $startTime;
    final /* synthetic */ W31 $timedOut;
    final /* synthetic */ UnityAdsShowOptions $unityAdsShowOptions;
    final /* synthetic */ LegacyShowUseCase this$0;

    public LegacyShowUseCase$invoke$4(W31 w31, TE1 te1, boolean z, EnumC11377i51 enumC11377i51, LegacyShowUseCase legacyShowUseCase, AdObject adObject, long j, String str, Listeners listeners, UnityAdsShowOptions unityAdsShowOptions, InterfaceC9202Ke0 interfaceC9202Ke0) {
        this.$timedOut = w31;
        this.$displayReadyEventSent = te1;
        this.$isBanner = z;
        this.$nativeStartMode = enumC11377i51;
        this.this$0 = legacyShowUseCase;
        this.$adObject = adObject;
        this.$startTime = j;
        this.$placement = str;
        this.$listeners = listeners;
        this.$unityAdsShowOptions = unityAdsShowOptions;
        this.$reportShowError = interfaceC9202Ke0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|8|(1:(1:(1:(1:(2:14|15)(2:17|18))(2:19|20))(5:21|22|23|(2:25|26)|15))(3:27|28|29))(3:35|(3:39|(3:41|(1:54)(1:48)|(2:50|(1:52)(2:53|29)))(2:55|(2:57|58)(2:59|(2:61|62)(2:63|(2:65|66)(2:67|(2:69|(2:71|72)(4:73|(1:75)|23|(0)))(2:76|(2:78|79)(2:80|(2:82|83)(2:84|85)))))))|26)|15)|(2:33|34)|15))|89|6|7|8|(0)(0)|(1:31)|33|34) */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x004b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0212, code lost:
    
        r4 = r27.$reportShowError;
        r6 = com.unity3d.ads.UnityAds.UnityAdsShowError.INTERNAL_ERROR;
        r9 = com.unity3d.ads.core.extensions.ExceptionExtensionsKt.getShortenedStackTrace$default(r0, 0, 1, null);
        r10.L$0 = null;
        r10.label = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0227, code lost:
    
        if (r4.invoke("uncaught_exception", r6, com.unity3d.services.UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, r9, r10) == r3) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    @Override // p000.A90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(com.unity3d.ads.core.data.model.ShowEvent r28, p000.InterfaceC8489yF r29) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$4.emit(com.unity3d.ads.core.data.model.ShowEvent, yF):java.lang.Object");
    }
}
