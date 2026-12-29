package com.ironsource;

import com.ironsource.mediationsdk.ISBannerSize;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;

/* renamed from: com.ironsource.p3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5229p3 extends C3444Id {

    /* renamed from: b */
    private final C5413x0 f36986b;

    /* renamed from: c */
    private final ISBannerSize f36987c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5229p3(C5413x0 c5413x0, ISBannerSize iSBannerSize, String str) {
        super(str);
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(iSBannerSize, "size");
        AbstractC10379bz0.m10865q(str, "placement");
        this.f36986b = c5413x0;
        this.f36987c = iSBannerSize;
    }

    @Override // com.ironsource.C3444Id, com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        LinkedHashMap m29450w0 = AbstractC10949fW0.m29450w0(super.mo17867a(enumC3449J0));
        this.f36986b.m24629a(m29450w0, this.f36987c);
        return m29450w0;
    }
}
