package com.vungle.ads.internal;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.protos.Sdk;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.b0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5852b0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Sdk.SDKError.Reason f41619a;

    /* renamed from: b */
    public final /* synthetic */ String f41620b;

    /* renamed from: c */
    public final /* synthetic */ Sdk.SDKError.Builder f41621c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5852b0(Sdk.SDKError.Reason reason, String str, Sdk.SDKError.Builder builder) {
        super(0);
        this.f41619a = reason;
        this.f41620b = str;
        this.f41621c = builder;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        StringBuilder m17298a = AbstractC3251l.m17298a("Logging error: ");
        m17298a.append(this.f41619a);
        m17298a.append(" with message: ");
        m17298a.append(this.f41620b);
        m17298a.append(", mediation: ");
        m17298a.append(this.f41621c.getMediationName());
        return m17298a.toString();
    }
}
