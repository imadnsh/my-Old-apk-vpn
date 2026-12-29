package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Id */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3444Id implements InterfaceC3485L0 {

    /* renamed from: a */
    private final String f28620a;

    public C3444Id(String str) {
        AbstractC10379bz0.m10865q(str, "placementName");
        this.f28620a = str;
    }

    @Override // com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", this.f28620a);
        return hashMap;
    }
}
