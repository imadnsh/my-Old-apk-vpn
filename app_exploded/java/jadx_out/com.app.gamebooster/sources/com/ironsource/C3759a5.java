package com.ironsource;

import p000.AbstractC13426uh0;

/* renamed from: com.ironsource.a5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3759a5 implements InterfaceC3366E7 {

    /* renamed from: a */
    private final Boolean f30400a;

    public C3759a5(Boolean bool) {
        this.f30400a = bool;
    }

    @Override // com.ironsource.InterfaceC3366E7
    /* renamed from: a */
    public Object mo18201a() {
        Boolean bool = this.f30400a;
        return bool == null ? AbstractC13426uh0.m34972o(new Exception("enabled flag is not provided or invalid")) : bool;
    }
}
