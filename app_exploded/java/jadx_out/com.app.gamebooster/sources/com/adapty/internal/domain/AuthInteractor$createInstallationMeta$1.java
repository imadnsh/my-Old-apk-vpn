package com.adapty.internal.domain;

import com.adapty.internal.utils.InstallationMetaCreator;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9094Ie0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.AuthInteractor$createInstallationMeta$1", m28806f = "AuthInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/models/InstallationMeta;", "adId", "", "storeCountry", "appSetId"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AuthInteractor$createInstallationMeta$1 extends P32 implements InterfaceC9094Ie0 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ AuthInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthInteractor$createInstallationMeta$1(AuthInteractor authInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(4, interfaceC8489yF);
        this.this$0 = authInteractor;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InstallationMetaCreator installationMetaCreator;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        String str = (String) this.L$0;
        String str2 = (String) this.L$1;
        String str3 = (String) this.L$2;
        installationMetaCreator = this.this$0.installationMetaCreator;
        return installationMetaCreator.create(str, str3, str2);
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(String str, String str2, String str3, InterfaceC8489yF interfaceC8489yF) {
        AuthInteractor$createInstallationMeta$1 authInteractor$createInstallationMeta$1 = new AuthInteractor$createInstallationMeta$1(this.this$0, interfaceC8489yF);
        authInteractor$createInstallationMeta$1.L$0 = str;
        authInteractor$createInstallationMeta$1.L$1 = str2;
        authInteractor$createInstallationMeta$1.L$2 = str3;
        return authInteractor$createInstallationMeta$1.invokeSuspend(Ti2.f14964a);
    }
}
