package com.ironsource;

import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.Sc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3622Sc implements InterfaceC3749Zd {

    /* renamed from: a */
    private final String f29831a;

    /* renamed from: com.ironsource.Sc$a */
    public static final class a {

        /* renamed from: a */
        public static final a f29832a = new a();

        /* renamed from: b */
        public static final String f29833b = "IronSource";

        private a() {
        }
    }

    public C3622Sc(String str) {
        AbstractC10379bz0.m10865q(str, "networkInstanceId");
        this.f29831a = str;
    }

    @Override // com.ironsource.InterfaceC3749Zd
    public String value() {
        return this.f29831a.length() == 0 ? "" : (AbstractC10379bz0.m10859k(this.f29831a, "0") || AbstractC10379bz0.m10859k(this.f29831a, "IronSource")) ? "IronSource" : AbstractC8323vk.m35202m("IronSource_", this.f29831a);
    }
}
