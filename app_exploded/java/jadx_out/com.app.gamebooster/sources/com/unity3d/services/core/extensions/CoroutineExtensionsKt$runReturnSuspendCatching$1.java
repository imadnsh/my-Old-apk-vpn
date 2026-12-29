package com.unity3d.services.core.extensions;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.C11574jI1;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt", m28806f = "CoroutineExtensions.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_VALIDATION_TO_PRESENT_DURATION_MS_VALUE}, m28808m = "runReturnSuspendCatching")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = 176)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CoroutineExtensionsKt$runReturnSuspendCatching$1<R> extends AbstractC0017AF {
    int label;
    /* synthetic */ Object result;

    public CoroutineExtensionsKt$runReturnSuspendCatching$1(InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object runReturnSuspendCatching = CoroutineExtensionsKt.runReturnSuspendCatching(null, this);
        return runReturnSuspendCatching == EnumC1281TG.f14601a ? runReturnSuspendCatching : new C11574jI1(runReturnSuspendCatching);
    }
}
