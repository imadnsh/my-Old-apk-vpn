package com.adapty.internal.domain;

import com.adapty.internal.data.models.InstallData;
import com.android.installreferrer.api.ReferrerDetails;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9094Ie0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$1", m28806f = "UserAcquisitionInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/models/InstallRegistrationData;", "adId", "", "referrerDetails", "Lcom/android/installreferrer/api/ReferrerDetails;", "appSetId"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UserAcquisitionInteractor$registerInstall$1 extends P32 implements InterfaceC9094Ie0 {
    final /* synthetic */ InstallData $installData;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ UserAcquisitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserAcquisitionInteractor$registerInstall$1(UserAcquisitionInteractor userAcquisitionInteractor, InstallData installData, InterfaceC8489yF interfaceC8489yF) {
        super(4, interfaceC8489yF);
        this.this$0 = userAcquisitionInteractor;
        this.$installData = installData;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.UserAcquisitionInteractor$registerInstall$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(String str, ReferrerDetails referrerDetails, String str2, InterfaceC8489yF interfaceC8489yF) {
        UserAcquisitionInteractor$registerInstall$1 userAcquisitionInteractor$registerInstall$1 = new UserAcquisitionInteractor$registerInstall$1(this.this$0, this.$installData, interfaceC8489yF);
        userAcquisitionInteractor$registerInstall$1.L$0 = str;
        userAcquisitionInteractor$registerInstall$1.L$1 = referrerDetails;
        userAcquisitionInteractor$registerInstall$1.L$2 = str2;
        return userAcquisitionInteractor$registerInstall$1.invokeSuspend(Ti2.f14964a);
    }
}
