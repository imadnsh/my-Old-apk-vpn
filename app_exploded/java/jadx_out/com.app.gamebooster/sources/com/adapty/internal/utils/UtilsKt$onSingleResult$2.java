package com.adapty.internal.utils;

import com.adapty.utils.AdaptyResult;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.UtilsKt$onSingleResult$2", m28806f = "utils.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.NATIVE_AD_CREATIVE_SIZE_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LA90;", "Lcom/adapty/utils/AdaptyResult;", "", "error", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UtilsKt$onSingleResult$2 extends P32 implements InterfaceC9040He0 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public UtilsKt$onSingleResult$2(InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        UtilsKt$onSingleResult$2 utilsKt$onSingleResult$2 = new UtilsKt$onSingleResult$2(interfaceC8489yF);
        utilsKt$onSingleResult$2.L$0 = a90;
        utilsKt$onSingleResult$2.L$1 = th;
        return utilsKt$onSingleResult$2.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a90 = (A90) this.L$0;
            AdaptyResult.Error error = new AdaptyResult.Error(UtilsKt.asAdaptyError((Throwable) this.L$1));
            this.L$0 = null;
            this.label = 1;
            if (a90.emit(error, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
