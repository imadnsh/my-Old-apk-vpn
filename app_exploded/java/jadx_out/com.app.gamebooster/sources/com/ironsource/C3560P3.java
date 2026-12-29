package com.ironsource;

import p000.AbstractC13426uh0;

/* renamed from: com.ironsource.P3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3560P3 implements InterfaceC3366E7 {

    /* renamed from: a */
    private final Boolean f29561a;

    /* renamed from: b */
    private final Integer f29562b;

    /* renamed from: c */
    private final EnumC3685W3 f29563c;

    public C3560P3(Boolean bool, Integer num, EnumC3685W3 enumC3685W3) {
        this.f29561a = bool;
        this.f29562b = num;
        this.f29563c = enumC3685W3;
    }

    @Override // com.ironsource.InterfaceC3366E7
    /* renamed from: a */
    public Object mo18201a() {
        Boolean bool = this.f29561a;
        if (bool == null) {
            return AbstractC13426uh0.m34972o(new Exception("enabled flag is not provided or invalid"));
        }
        if (!bool.booleanValue()) {
            return Boolean.FALSE;
        }
        Integer num = this.f29562b;
        return (num == null || num.intValue() <= 0) ? AbstractC13426uh0.m34972o(new Exception("limit flag is not provided or invalid")) : this.f29563c == null ? AbstractC13426uh0.m34972o(new Exception("unit flag is not provided or invalid")) : Boolean.TRUE;
    }
}
