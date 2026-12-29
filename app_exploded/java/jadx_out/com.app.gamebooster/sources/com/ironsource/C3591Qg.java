package com.ironsource;

import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.Qg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3591Qg implements InterfaceC5194n6 {

    /* renamed from: a */
    private final C5444yd f29631a;

    /* renamed from: b */
    private final String f29632b;

    public C3591Qg(C5444yd c5444yd, String str) {
        AbstractC10379bz0.m10865q(c5444yd, "folderRootUrl");
        AbstractC10379bz0.m10865q(str, "version");
        this.f29631a = c5444yd;
        this.f29632b = str;
    }

    /* renamed from: a */
    public final String m19424a() {
        return this.f29632b;
    }

    @Override // com.ironsource.InterfaceC5194n6
    public String value() {
        return AbstractC13186t92.m34592j(this.f29631a.m24842a(), "/versions/", this.f29632b, "/mobileController.html");
    }
}
