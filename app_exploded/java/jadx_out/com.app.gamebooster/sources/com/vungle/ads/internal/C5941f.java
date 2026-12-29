package com.vungle.ads.internal;

import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5941f extends EnumC5949h {
    public C5941f() {
        super("PLAYING", 3, 0);
    }

    @Override // com.vungle.ads.internal.EnumC5949h
    /* renamed from: a */
    public final boolean mo27619a(EnumC5949h enumC5949h) {
        AbstractC10379bz0.m10865q(enumC5949h, "adState");
        return enumC5949h == EnumC5949h.f41821e || enumC5949h == EnumC5949h.f41822f || enumC5949h == EnumC5949h.f41823g || enumC5949h == EnumC5949h.f41819c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "playing";
    }
}
