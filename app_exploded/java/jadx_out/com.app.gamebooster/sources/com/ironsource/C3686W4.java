package com.ironsource;

import java.io.InputStream;
import java.net.URL;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.W4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C3686W4 implements InterfaceC4990f4 {

    /* renamed from: a */
    public static final C3686W4 f30111a = new C3686W4();

    private C3686W4() {
    }

    @Override // com.ironsource.InterfaceC4990f4
    /* renamed from: a */
    public InputStream mo20035a(String str) {
        AbstractC10379bz0.m10865q(str, "url");
        InputStream openStream = new URL(str).openStream();
        AbstractC10379bz0.m10864p(openStream, "openStream(...)");
        return openStream;
    }
}
