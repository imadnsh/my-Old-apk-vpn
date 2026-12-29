package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Ja */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3459Ja implements InterfaceC5096kf<JSONObject> {

    /* renamed from: a */
    private final InterfaceC5096kf<String> f28770a;

    public C3459Ja(InterfaceC5096kf<String> interfaceC5096kf) {
        AbstractC10379bz0.m10865q(interfaceC5096kf, "serverResponse");
        this.f28770a = interfaceC5096kf;
    }

    @Override // com.ironsource.InterfaceC5096kf
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo18708a() {
        return IronSourceNetworkBridge.jsonObjectInit(this.f28770a.mo18708a());
    }
}
