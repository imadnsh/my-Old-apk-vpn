package com.vungle.ads.internal.downloader;

import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.downloader.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5884o extends Exception {

    /* renamed from: a */
    public final C5872c f41675a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5884o(String str, C5872c c5872c) {
        super("Template download failed: " + str + ", error: " + c5872c, c5872c.m27646a());
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(c5872c, "downloadError");
        this.f41675a = c5872c;
    }

    /* renamed from: a */
    public final C5872c m27670a() {
        return this.f41675a;
    }
}
