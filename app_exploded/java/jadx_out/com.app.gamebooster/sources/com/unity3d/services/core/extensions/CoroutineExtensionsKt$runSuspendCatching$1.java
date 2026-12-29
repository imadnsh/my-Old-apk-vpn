package com.unity3d.services.core.extensions;

import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.C11574jI1;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt", m28806f = "CoroutineExtensions.kt", m28807l = {15}, m28808m = "runSuspendCatching")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = 176)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CoroutineExtensionsKt$runSuspendCatching$1<R> extends AbstractC0017AF {
    int label;
    /* synthetic */ Object result;

    public CoroutineExtensionsKt$runSuspendCatching$1(InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object runSuspendCatching = CoroutineExtensionsKt.runSuspendCatching(null, this);
        return runSuspendCatching == EnumC1281TG.f14601a ? runSuspendCatching : new C11574jI1(runSuspendCatching);
    }
}
