package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import org.apache.commons.net.ftp.FTPReply;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.LegacyShowUseCase", m28806f = "LegacyShowUseCase.kt", m28807l = {FTPReply.FILE_STATUS_OK, 152}, m28808m = "invoke$failExpired")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyShowUseCase$invoke$failExpired$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public LegacyShowUseCase$invoke$failExpired$1(InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object invoke$failExpired;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        invoke$failExpired = LegacyShowUseCase.invoke$failExpired(null, null, null, null, this);
        return invoke$failExpired;
    }
}
