package com.unity3d.services.core.p020di;

import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = 176)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class IServiceComponentKt$inject$1 implements InterfaceC13254te0 {
    final /* synthetic */ String $named;
    final /* synthetic */ IServiceComponent $this_inject;

    public IServiceComponentKt$inject$1(IServiceComponent iServiceComponent, String str) {
        this.$this_inject = iServiceComponent;
        this.$named = str;
    }

    @Override // p000.InterfaceC13254te0
    public final T invoke() {
        this.$this_inject.getServiceProvider().getRegistry();
        AbstractC10379bz0.m10849c0();
        throw null;
    }
}
