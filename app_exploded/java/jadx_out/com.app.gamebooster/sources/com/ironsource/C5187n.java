package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.Map;
import java.util.UUID;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5187n extends AbstractC3651U5 {

    /* renamed from: a */
    private final IronSource.EnumC5137a f36664a;

    /* renamed from: b */
    private final UUID f36665b;

    /* renamed from: c */
    private final String f36666c;

    public C5187n(IronSource.EnumC5137a enumC5137a, UUID uuid, String str) {
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(uuid, "adId");
        AbstractC10379bz0.m10865q(str, "adUnitId");
        this.f36664a = enumC5137a;
        this.f36665b = uuid;
        this.f36666c = str;
    }

    @Override // com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        return m19844a(new C5005g0(this.f36664a, this.f36665b, this.f36666c, null, null, null, 56, null));
    }
}
