package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidRecoverAdPlayer", m28806f = "AndroidRecoverAdPlayer.kt", m28807l = {Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE}, m28808m = "cleanUpAndFail")
@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidRecoverAdPlayer$cleanUpAndFail$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidRecoverAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidRecoverAdPlayer$cleanUpAndFail$1(AndroidRecoverAdPlayer androidRecoverAdPlayer, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = androidRecoverAdPlayer;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object cleanUpAndFail;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        cleanUpAndFail = this.this$0.cleanUpAndFail(null, null, null, null, null, null, null, this);
        return cleanUpAndFail;
    }
}
